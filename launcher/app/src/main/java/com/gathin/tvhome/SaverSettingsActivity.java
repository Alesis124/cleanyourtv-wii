package com.gathin.tvhome;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import java.io.File;

public final class SaverSettingsActivity extends CustomPanel {
    @Override protected void onCreate(Bundle b){super.onCreate(b);panel(com.gathin.tvhome.CustomText.tr("Protector de pantalla","Screensaver"),com.gathin.tvhome.CustomText.tr("Se activa tras 5 minutos en el menú Wii; no interrumpe la TDT ni otras aplicaciones.","Starts after 5 minutes in the Wii Menu; does not interrupt live TV or other apps."));
        File root=HybridSaverActivity.folder(this);if(root!=null){new File(root,"images").mkdirs();new File(root,"videos").mkdirs();}
        body.addView(text(com.gathin.tvhome.CustomText.tr("Imágenes: ","Images: ")+HybridSaverActivity.media(this,false).size()+com.gathin.tvhome.CustomText.tr("   Vídeos: ","   Videos: ")+HybridSaverActivity.media(this,true).size(),18));
        final Button[] toggle=new Button[1];toggle[0]=button(body,toggleText(),()->{CustomMode.prefs(this).edit().putBoolean("saver_on",!CustomMode.prefs(this).getBoolean("saver_on",true)).apply();toggle[0].setText(toggleText());});
        final Button[] seconds=new Button[1];seconds[0]=button(body,secondsText(),()->{int n=CustomMode.prefs(this).getInt("saver_seconds",20);CustomMode.prefs(this).edit().putInt("saver_seconds",n>=30?10:n+5).apply();seconds[0].setText(secondsText());});
        final Button[] count=new Button[1];count[0]=button(body,countText(),()->{int n=CustomMode.prefs(this).getInt("saver_count",5);CustomMode.prefs(this).edit().putInt("saver_count",n>=8?3:n+1).apply();count[0].setText(countText());});
        button(body,com.gathin.tvhome.CustomText.tr("Ver ahora","Preview now"),()->startActivity(new Intent(this,HybridSaverActivity.class)));
        button(body,CustomText.tr("Elegir vídeo del protector del sistema","Choose system screensaver video"),()->startActivity(new Intent(this,com.gathin.tvhome.wiiui.ScreensaverActivity.class)));
        body.addView(text(com.gathin.tvhome.CustomText.tr("Carpetas: Android/data/","Folders: Android/data/")+getPackageName()+com.gathin.tvhome.CustomText.tr("/files/wii-saver/images y videos. MP4 H.264 recomendado. Sin archivos se conserva la atenuación original.","/files/wii-saver/images and videos. MP4 H.264 recommended. With no files, the original dimming is used."),15));closeButton();toggle[0].requestFocus();}
    private String toggleText(){return com.gathin.tvhome.CustomText.tr("Protector híbrido: ","Hybrid screensaver: ")+(CustomMode.prefs(this).getBoolean("saver_on",true)?com.gathin.tvhome.CustomText.tr("Activado","Enabled"):com.gathin.tvhome.CustomText.tr("Desactivado","Disabled"));}
    private String secondsText(){return com.gathin.tvhome.CustomText.tr("Duración de cada imagen: ","Image duration: ")+CustomMode.prefs(this).getInt("saver_seconds",20)+" s";}
    private String countText(){return com.gathin.tvhome.CustomText.tr("Imágenes por vídeo: ","Images per video: ")+CustomMode.prefs(this).getInt("saver_count",5);}
}
