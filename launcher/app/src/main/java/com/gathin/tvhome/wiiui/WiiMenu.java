package com.gathin.tvhome.wiiui;

import com.gathin.tvhome.R;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The Wii menu's channels without the Home activity: the apps in Wii order and the owner's saved layout.
 * WiiHome builds its live strip from these.
 */
final class WiiMenu {
    private WiiMenu() { }

    /** The tile source of the Wii menu: grouped by category, no tiles for the apps the side buttons open. */
    static AppAdapter apps(Context ctx, AppAdapter.TileListener listener, Config cfg) {
        AppAdapter apps = new AppAdapter(ctx, listener, 0, cfg);
        apps.setGroupByCategory(true);
        apps.hidePackages(WiiOrder.NO_TILE);
        apps.hidePackages(java.util.Collections.singleton("com.gathin.tvhome.wii"));
        return apps;
    }

    /** Reloads the installed TV apps (banners and all), then pins the Protector de pantalla channel first. */
    static void reload(Context ctx, AppAdapter apps) {
        List<ResolveInfo> leanback = ctx.getPackageManager().queryIntentActivities(
                new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LEANBACK_LAUNCHER), 0);
        apps.reload(Collections.<Cards.Card>emptyList(), leanback);
        pin(ctx, apps, com.gathin.tvhome.CustomText.tr("Canal Mii","Mii Channel"), com.gathin.tvhome.MiiActivity.class, R.drawable.custom_banner_mii);
        pin(ctx, apps, com.gathin.tvhome.CustomText.tr("Canal del Tiempo","Weather Channel"), com.gathin.tvhome.WeatherActivity.class, R.drawable.custom_banner_weather);
        pin(ctx, apps, com.gathin.tvhome.CustomText.tr("Protector de pantalla","Screensaver"), com.gathin.tvhome.SaverSettingsActivity.class, R.drawable.custom_banner_saver);
        pin(ctx, apps, com.gathin.tvhome.CustomText.tr("Música Wii","Wii Music"), com.gathin.tvhome.WiiAudioActivity.class, R.drawable.custom_banner_music);
        pin(ctx, apps, "Live TV", com.gathin.tvhome.LiveTvActivity.class, R.drawable.custom_banner_tv);
        pin(ctx, apps, com.gathin.tvhome.CustomText.tr("Temas","Themes"), com.gathin.tvhome.ThemeChoiceActivity.class, R.drawable.custom_banner_themes);
        WiiShortcuts.populate(ctx,apps);
    }

    private static void pin(Context ctx, AppAdapter apps, String label, Class<?> cls, int icon) {
        apps.pinFirst(new AppAdapter.Entry(label, new ComponentName(ctx, cls), ctx.getDrawable(icon), null));
    }

    /** The slots as the owner arranged them (WiiLayout), new apps added, removed ones gone; saved back if it changed. */
    static List<String> layout(Context ctx, AppAdapter apps, boolean save) {
        List<String> keys = new ArrayList<>();
        for (int i = 0; i < apps.appCount(); i++) keys.add(apps.keyAt(i));
        List<String> saved = WiiLayout.load(ctx);
        List<String> layout = WiiLayout.arrange(keys, saved, key -> installed(ctx, key));
        if (save && saved != null && !layout.equals(saved)) WiiLayout.save(ctx, layout);
        return layout;
    }

    static boolean installed(Context ctx, String key) {
        ComponentName cn = ComponentName.unflattenFromString(key);
        if (cn == null) return false;
        if (WiiShortcuts.isShortcut(cn.getClassName())) return WiiShortcuts.exists(ctx,cn.getClassName());
        try {
            ctx.getPackageManager().getPackageInfo(cn.getPackageName(), 0);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }
}
