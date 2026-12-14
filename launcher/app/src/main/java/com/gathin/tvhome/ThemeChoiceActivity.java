package com.gathin.tvhome;
import android.os.Bundle;
import android.widget.Button;

public final class ThemeChoiceActivity extends CustomPanel {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b); panel(com.gathin.tvhome.CustomText.tr("Temas","Themes"), com.gathin.tvhome.CustomText.tr("Cambia la interfaz con el mando. El botón HOME seguirá usando TV Home.","Change the interface with the remote. HOME will keep opening TV Home."));
        android.widget.LinearLayout grid=new android.widget.LinearLayout(this);
        grid.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        body.addView(grid,new android.widget.LinearLayout.LayoutParams(-1,-2));
        boolean wii=CustomMode.isWii(this);
        android.view.View classic=themeCard(grid,R.drawable.theme_preview_classic,"Original",!wii,()->{if(wii)CustomMode.backToClassic(this);else finish();});
        android.view.View wiiCard=themeCard(grid,R.drawable.theme_preview_wii,"Wii",wii,()->{CustomMode.choose(this,true);finish();});
        classic.setId(android.view.View.generateViewId());wiiCard.setId(android.view.View.generateViewId());
        classic.setNextFocusRightId(wiiCard.getId());wiiCard.setNextFocusLeftId(classic.getId());
        final Button[] restore=new Button[1];
        restore[0]=button(body,restoreLabel(),()->{
            boolean active=CustomMode.isWii(this);
            boolean value=!CustomMode.prefs(this).getBoolean("classic_on_boot",true);
            CustomMode.prefs(this).edit().putBoolean("classic_on_boot",value).apply();
            // Record the current selection for this boot when enabling restore.
            if (value) CustomMode.choose(this,active);
            restore[0].setText(restoreLabel());
        });
        final Button[] appearance=new Button[1];
        appearance[0]=button(body,appearanceLabel(),()->{
            String[] values={"auto","light","dark"};
            String[] labels={com.gathin.tvhome.CustomText.tr("Automático (según la hora)","Automatic (by time)"),com.gathin.tvhome.CustomText.tr("Claro","Light"),com.gathin.tvhome.CustomText.tr("Oscuro","Dark")};
            String selected=CustomMode.prefs(this).getString("wii_appearance","auto");
            int at="light".equals(selected)?1:"dark".equals(selected)?2:0;
            new android.app.AlertDialog.Builder(this).setTitle(com.gathin.tvhome.CustomText.tr("Apariencia del menú Wii","Wii Menu appearance"))
                .setSingleChoiceItems(labels,at,(d,w)->{CustomMode.prefs(this).edit().putString("wii_appearance",values[w]).apply();appearance[0].setText(appearanceLabel());d.dismiss();})
                .setNegativeButton(com.gathin.tvhome.CustomText.tr("Cancelar","Cancel"),null).show();
        });
        closeButton();(wii?wiiCard:classic).requestFocus();
    }
    private android.view.View themeCard(android.widget.LinearLayout grid,int image,String label,boolean active,Runnable click){
        android.widget.LinearLayout card=new android.widget.LinearLayout(this);card.setOrientation(android.widget.LinearLayout.VERTICAL);card.setPadding(dp(8),dp(8),dp(8),dp(8));card.setFocusable(true);card.setClickable(true);card.setContentDescription(label+(active?CustomText.tr(", activo",", active"):""));
        android.graphics.drawable.StateListDrawable bg=new android.graphics.drawable.StateListDrawable();bg.addState(new int[]{android.R.attr.state_focused},cardBg(0xffc7ebff,0xff168cb8));bg.addState(new int[]{},cardBg(active?0xffd6f1ed:0xffffffff,active?0xff168cb8:0xffadc8d5));card.setBackground(bg);
        android.widget.LinearLayout.LayoutParams lp=new android.widget.LinearLayout.LayoutParams(0,-2,1);lp.setMargins(dp(5),dp(4),dp(5),dp(8));grid.addView(card,lp);
        android.widget.ImageView preview=new android.widget.ImageView(this);preview.setImageResource(image);preview.setScaleType(android.widget.ImageView.ScaleType.FIT_CENTER);preview.setAdjustViewBounds(true);
        android.widget.FrameLayout art=new android.widget.FrameLayout(this);
        card.addView(art,new android.widget.LinearLayout.LayoutParams(-1,dp(190)));
        art.addView(preview,new android.widget.FrameLayout.LayoutParams(-1,-1));
        if(active){android.widget.TextView check=text("✓",20);check.setTextColor(0xffffffff);check.setGravity(android.view.Gravity.CENTER);check.setPadding(0,0,0,0);check.setBackground(cardBg(0xff168cb8,0xff168cb8));android.widget.FrameLayout.LayoutParams badge=new android.widget.FrameLayout.LayoutParams(dp(32),dp(32),android.view.Gravity.TOP|android.view.Gravity.RIGHT);badge.setMargins(0,dp(4),dp(4),0);art.addView(check,badge);}
        android.widget.TextView title=text(label,20);title.setGravity(android.view.Gravity.CENTER);card.addView(title);android.widget.TextView status=text(active?CustomText.tr("Tema activo","Active theme"):CustomText.tr("Seleccionar","Select"),14);status.setGravity(android.view.Gravity.CENTER);card.addView(status);card.setOnClickListener(v->click.run());return card;
    }
    private android.graphics.drawable.GradientDrawable cardBg(int color,int edge){android.graphics.drawable.GradientDrawable g=new android.graphics.drawable.GradientDrawable();g.setColor(color);g.setCornerRadius(dp(14));g.setStroke(dp(3),edge);return g;}
    private String appearanceLabel(){String s=CustomMode.prefs(this).getString("wii_appearance","auto");return com.gathin.tvhome.CustomText.tr("Apariencia Wii: ","Wii appearance: ")+("dark".equals(s)?com.gathin.tvhome.CustomText.tr("Oscuro","Dark"):"light".equals(s)?com.gathin.tvhome.CustomText.tr("Claro","Light"):com.gathin.tvhome.CustomText.tr("Automático","Automatic"));}
    private String restoreLabel(){return com.gathin.tvhome.CustomText.tr("Volver a Classic al reiniciar: ","Return to Classic on reboot: ")+(CustomMode.prefs(this).getBoolean("classic_on_boot",true)?com.gathin.tvhome.CustomText.tr("Sí","Yes"):com.gathin.tvhome.CustomText.tr("No","No"));}
}
