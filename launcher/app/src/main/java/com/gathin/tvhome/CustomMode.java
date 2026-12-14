package com.gathin.tvhome;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.widget.Toast;

/** Custom preferences are deliberately separate from the Classic launcher preferences. */
public final class CustomMode {
    private CustomMode() {}
    private static boolean sessionWii;
    public static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("custom_wii_v1", Context.MODE_PRIVATE);
    }
    private static int boot(Context c) {
        try { return Settings.Global.getInt(c.getContentResolver(), "boot_count", -1); }
        catch (RuntimeException e) { return -1; }
    }
    public static boolean isWii(Context c) {
        SharedPreferences p = prefs(c);
        if (!p.getBoolean("wii", false)) return false;
        if (!p.getBoolean("classic_on_boot", true)) return true;
        int now = boot(c);
        return now < 0 ? sessionWii : now == p.getInt("selected_boot", -2);
    }
    public static void choose(Context c, boolean wii) {
        sessionWii = wii;
        prefs(c).edit().putBoolean("wii", wii).putInt("selected_boot", boot(c)).commit();
    }
    public static float musicLevel(Context c) {
        SharedPreferences p = prefs(c);
        return p.getBoolean("mute_music", false) ? 0f : Math.max(0, Math.min(100, p.getInt("music_volume", 30))) / 100f;
    }
    public static Intent xiaomiTv(Context c) {
        Intent i = new Intent(Intent.ACTION_VIEW, android.net.Uri.parse("content://android.media.tv/channel")).setComponent(new ComponentName("com.mediatek.wwtv.tvcenter", "com.mitv.livetv.nav.TurnkeyUiMainActivity"));
        android.content.pm.ResolveInfo info = c.getPackageManager().resolveActivity(i, 0);
        return info != null && info.activityInfo != null && info.activityInfo.exported && info.activityInfo.enabled ? i : null;
    }
    public static boolean openChannel(Activity a, String cls) {
        for (Class<?> target : new Class<?>[] {ThemeChoiceActivity.class, WiiAudioActivity.class, LiveTvActivity.class,
                WeatherActivity.class, MiiActivity.class, SaverSettingsActivity.class}) {
            if (target.getName().equals(cls)) {
                a.startActivity(new Intent(a, target));
                return true;
            }
        }
        return false;
    }
    public static void backToClassic(Activity a) {
        choose(a, false);
        a.startActivity(new Intent(a, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP));
        a.finish();
    }
}
