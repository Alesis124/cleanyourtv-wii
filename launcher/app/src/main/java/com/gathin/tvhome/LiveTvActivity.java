package com.gathin.tvhome;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
public final class LiveTvActivity extends Activity {
    @Override protected void onCreate(Bundle b){super.onCreate(b);try{
        Intent i=CustomMode.xiaomiTv(this);
        if(i!=null) {
            try { startActivity(i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)); return; }
            catch (RuntimeException ignored) { }
        }
        i=getPackageManager().getLeanbackLaunchIntentForPackage("com.mediatek.wwtv.tvcenter");
        if(i==null) i=getPackageManager().getLaunchIntentForPackage("com.mediatek.wwtv.tvcenter");
        if(i==null) throw new IllegalStateException();
        startActivity(i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
    }catch(RuntimeException e){Toast.makeText(this,com.gathin.tvhome.CustomText.tr("Live TV no disponible en este dispositivo","Live TV is not available on this device"),Toast.LENGTH_SHORT).show();}finally{finish();}}
}
