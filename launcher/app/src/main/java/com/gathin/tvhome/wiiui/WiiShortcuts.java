package com.gathin.tvhome.wiiui;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import com.gathin.tvhome.CustomMode;
import com.gathin.tvhome.R;
final class WiiShortcuts {
    private static final String PREFIX="com.gathin.tvhome.wiiui.WebShortcut_";
    static boolean isShortcut(String cls){return cls!=null&&cls.startsWith(PREFIX);}
    private static JSONObject data(Context c){try{return new JSONObject(CustomMode.prefs(c).getString("web_shortcuts","{}"));}catch(Exception e){return new JSONObject();}}
    private static void save(Context c,JSONObject d){CustomMode.prefs(c).edit().putString("web_shortcuts",d.toString()).apply();}
    static boolean valid(String url){try{Uri u=Uri.parse(url);return ("http".equalsIgnoreCase(u.getScheme())||"https".equalsIgnoreCase(u.getScheme()))&&u.getHost()!=null&&!u.getHost().isEmpty();}catch(Exception e){return false;}}
    static String add(Context c,String name,String url){try{String cls=PREFIX+UUID.randomUUID().toString().replace("-","");JSONObject d=data(c);d.put(cls,new JSONObject().put("name",name).put("url",url));save(c,d);return new ComponentName(c,cls).flattenToShortString();}catch(Exception e){return null;}}
    static boolean exists(Context c,String cls){return data(c).has(cls);}
    static void remove(Context c,String cls){JSONObject d=data(c);d.remove(cls);save(c,d);}
    static void populate(Context c,AppAdapter apps){JSONObject d=data(c);Iterator<String> it=d.keys();while(it.hasNext()){String cls=it.next();JSONObject v=d.optJSONObject(cls);if(v!=null)apps.pinFirst(new AppAdapter.Entry(v.optString("name","Web"),new ComponentName(c,cls),null,c.getDrawable(R.drawable.custom_web_icon)));}}
    static boolean open(Activity a,String cls){if(!isShortcut(cls))return false;JSONObject v=data(a).optJSONObject(cls);String url=v==null?"":v.optString("url","");if(valid(url)){try{a.startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(url)));return true;}catch(RuntimeException ignored){}}Toast.makeText(a,"No hay un navegador disponible para este acceso",Toast.LENGTH_SHORT).show();return true;}
}
