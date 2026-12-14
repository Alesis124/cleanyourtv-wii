package com.gathin.tvhome;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Lightweight D-pad-first channel panels. No WebView or external UI libraries. */
abstract class CustomPanel extends Activity {
    LinearLayout body;
    @Override protected void onCreate(Bundle b) { super.onCreate(b); }
    int dp(float v) { return Math.round(v * getResources().getDisplayMetrics().density); }
    void panel(String title, String subtitle) {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(36),dp(20),dp(36),dp(18));
        root.setBackgroundColor(Color.rgb(231,241,247));
        TextView t = text(title,30); t.setTypeface(Typeface.DEFAULT, Typeface.BOLD); root.addView(t);
        if (!subtitle.isEmpty()) root.addView(text(subtitle,15));
        ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true);
        body = new LinearLayout(this); body.setOrientation(LinearLayout.VERTICAL); body.setPadding(0,dp(8),0,dp(8));
        scroll.addView(body); root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        setContentView(root);
    }
    TextView text(String s,int size) {
        TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(Color.rgb(35,67,86));
        t.setPadding(0,dp(4),0,dp(4)); return t;
    }
    private GradientDrawable shape(int color,int edge) {
        GradientDrawable g=new GradientDrawable();g.setColor(color);g.setCornerRadius(dp(14));g.setStroke(dp(2),edge);return g;
    }
    Button button(LinearLayout parent,String name,Runnable action) {
        Button b=new Button(this);b.setAllCaps(false);b.setText(name);b.setTextSize(17);b.setTextColor(0xff24435a);
        b.setGravity(Gravity.CENTER);b.setFocusable(true);b.setPadding(dp(14),dp(6),dp(14),dp(6));
        StateListDrawable bg=new StateListDrawable();bg.addState(new int[]{android.R.attr.state_focused},shape(0xffc7ebff,0xff3296c5));
        bg.addState(new int[]{},shape(Color.WHITE,0xffadc8d5));b.setBackground(bg);
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,dp(48));lp.setMargins(0,dp(3),0,dp(3));parent.addView(b,lp);
        b.setOnClickListener(v->action.run());return b;
    }
    void closeButton() { button(body,com.gathin.tvhome.CustomText.tr("Volver","Back"),this::finish); }
}
