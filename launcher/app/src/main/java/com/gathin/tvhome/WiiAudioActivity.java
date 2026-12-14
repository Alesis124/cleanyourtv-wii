package com.gathin.tvhome;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public final class WiiAudioActivity extends CustomPanel {
    private Button mute;
    private TextView level;
    @Override protected void onCreate(Bundle b){super.onCreate(b);panel(com.gathin.tvhome.CustomText.tr("Música Wii","Wii Music"),com.gathin.tvhome.CustomText.tr("Solo cambia la música ambiental del menú; no el volumen del televisor.","Changes only the menu background music, not the TV volume."));
        mute=button(body,"",()->{CustomMode.prefs(this).edit().putBoolean("mute_music",!muted()).apply();refresh();});
        level=text("",20);body.addView(level);
        button(body,com.gathin.tvhome.CustomText.tr("Subir música (+10 %)","Music up (+10%)"),()->change(10));button(body,com.gathin.tvhome.CustomText.tr("Bajar música (-10 %)","Music down (-10%)"),()->change(-10));closeButton();refresh();mute.requestFocus();}
    private boolean muted(){return CustomMode.prefs(this).getBoolean("mute_music",false);}
    private int volume(){return CustomMode.prefs(this).getInt("music_volume",30);}
    private void change(int d){CustomMode.prefs(this).edit().putInt("music_volume",Math.min(100,Math.max(0,volume()+d))).apply();refresh();}
    private void refresh(){mute.setText(muted()?com.gathin.tvhome.CustomText.tr("Activar música ambiental","Unmute background music"):com.gathin.tvhome.CustomText.tr("Silenciar música ambiental","Mute background music"));level.setText(com.gathin.tvhome.CustomText.tr("Volumen: ","Volume: ")+volume()+" %"+(muted()?com.gathin.tvhome.CustomText.tr(" (silenciado)"," (muted)"):""));}
}
