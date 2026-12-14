package com.gathin.tvhome;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;
import android.view.Gravity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Alternates stills (hardware-accelerated view transform) and clips. Never runs over other apps. */
public final class HybridSaverActivity extends Activity {
    public static File folder(android.content.Context c){File f=c.getExternalFilesDir(null);return f==null?null:new File(f,"wii-saver");}
    public static ArrayList<File> media(android.content.Context c, boolean videos){
        ArrayList<File> out=new ArrayList<>();File root=folder(c);if(root==null)return out;
        File dir=new File(root,videos?"videos":"images");File[] files=dir.listFiles();if(files==null)return out;
        for(File f:files){String n=f.getName().toLowerCase(Locale.ROOT);if(f.isFile()&&(videos?n.endsWith(".mp4"):(n.endsWith(".jpg")||n.endsWith(".jpeg")||n.endsWith(".png")||n.endsWith(".webp"))))out.add(f);}
        return out;
    }
    public static boolean enabled(android.content.Context c){return CustomMode.prefs(c).getBoolean("saver_on",true)&&(!media(c,false).isEmpty()||!media(c,true).isEmpty());}
    private final Handler h=new Handler(Looper.getMainLooper());
    private final ExecutorService io=Executors.newSingleThreadExecutor();
    private FrameLayout root;private ImageView image;private VideoView video;private Bitmap bitmap;
    private ArrayList<File> photos,clips;private int photoAt,clipAt,shown,generation;private boolean active;
    @Override protected void onCreate(Bundle b){super.onCreate(b);root=new FrameLayout(this);root.setBackgroundColor(Color.BLACK);setContentView(root);
        root.setSystemUiVisibility(5894);photos=media(this,false);clips=media(this,true);Collections.shuffle(photos);Collections.shuffle(clips);}
    @Override protected void onResume(){super.onResume();active=true;next();}
    @Override protected void onPause(){active=false;generation++;h.removeCallbacksAndMessages(null);clear();super.onPause();if(!isFinishing())finish();}
    @Override protected void onDestroy(){io.shutdownNow();super.onDestroy();}
    private void clear(){if(video!=null){video.stopPlayback();video=null;}if(image!=null){image.animate().cancel();image.setImageDrawable(null);image=null;}root.removeAllViews();bitmap=null;}
    private void next(){if(!active)return;clear();int count=Math.max(1,CustomMode.prefs(this).getInt("saver_count",5));
        if(photos.isEmpty()&&clips.isEmpty()){TextView msg=new TextView(this);msg.setText(com.gathin.tvhome.CustomText.tr("Añade imágenes o vídeos a wii-saver","Add images or videos to wii-saver"));msg.setTextColor(Color.LTGRAY);msg.setGravity(Gravity.CENTER);root.addView(msg,new FrameLayout.LayoutParams(-1,-1));return;}
        if(!clips.isEmpty()&&(photos.isEmpty()||shown>=count)){shown=0;play();return;}
        shown++;if(photoAt>=photos.size()){Collections.shuffle(photos);photoAt=0;}show(photos.get(photoAt++));
    }
    private void show(File f){final int token=++generation;final int width=getResources().getDisplayMetrics().widthPixels,height=getResources().getDisplayMetrics().heightPixels;
        io.execute(()->{Bitmap loaded=null;try{BitmapFactory.Options o=new BitmapFactory.Options();o.inJustDecodeBounds=true;BitmapFactory.decodeFile(f.getPath(),o);int sample=1;while(o.outWidth/sample>Math.max(1920,width)*2||o.outHeight/sample>Math.max(1080,height)*2)sample*=2;o.inJustDecodeBounds=false;o.inSampleSize=sample;o.inPreferredConfig=Bitmap.Config.RGB_565;loaded=BitmapFactory.decodeFile(f.getPath(),o);}catch(RuntimeException|OutOfMemoryError ignored){}
            final Bitmap result=loaded;h.post(()->{if(!active||token!=generation)return;if(result==null){h.postDelayed(this::next,1000);return;}bitmap=result;image=new ImageView(this);image.setScaleType(ImageView.ScaleType.CENTER_CROP);image.setImageBitmap(bitmap);root.addView(image,new FrameLayout.LayoutParams(-1,-1));
                int duration=Math.max(5,CustomMode.prefs(this).getInt("saver_seconds",20))*1000;
                image.post(()->{if(!active||token!=generation||image==null)return;image.setPivotX(image.getWidth()*(photoAt%2==0?.30f:.70f));image.setPivotY(image.getHeight()*(photoAt%3==0?.35f:.65f));image.setScaleX(1f);image.setScaleY(1f);image.setAlpha(.0f);image.animate().alpha(1f).setDuration(450).start();image.postDelayed(()->{if(active&&token==generation&&image!=null)image.animate().scaleX(1.15f).scaleY(1.15f).setInterpolator(new LinearInterpolator()).setDuration(duration-450).start();},450);});h.postDelayed(this::next,duration);});});
    }
    private void play(){int token=++generation;if(clipAt>=clips.size()){Collections.shuffle(clips);clipAt=0;}File f=clips.get(clipAt++);video=new VideoView(this);root.addView(video,new FrameLayout.LayoutParams(-1,-1,Gravity.CENTER));
        video.setOnPreparedListener(mp->{if(!active||token!=generation)return;mp.setLooping(false);mp.setVolume(0,0);video.start();});
        video.setOnCompletionListener(mp->{if(active&&token==generation){generation++;h.removeCallbacksAndMessages(null);if(photos.isEmpty()){clear();h.postDelayed(this::next,15000);}else next();}});
        video.setOnErrorListener((mp,what,extra)->{if(active&&token==generation){generation++;h.removeCallbacksAndMessages(null);clear();h.postDelayed(this::next,3000);}return true;});
        video.setVideoPath(f.getAbsolutePath());h.postDelayed(()->{if(active&&token==generation){generation++;next();}},300000); // watchdog for broken decoders
    }
    @Override public boolean dispatchKeyEvent(KeyEvent e){if(e.getAction()==KeyEvent.ACTION_DOWN)finish();return true;}
    @Override public boolean onTouchEvent(MotionEvent e){finish();return true;}
}
