package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

import java.util.HashSet;

/** Opexgram settings root header: 3D nut, app name and version. */
public final class fn4 extends LinearLayout implements Theme.Colorable {
    public final Theme.ResourcesProvider a;
    public final gk4 b;
    public final TextView c;
    public final TextView d;

    public fn4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.a = resourcesProvider;
        setOrientation(VERTICAL);
        setGravity(Gravity.CENTER_HORIZONTAL);
        gk4 gk4Var = new gk4(context);
        this.b = gk4Var;
        addView(gk4Var, LayoutHelper.createLinear(165, 165, 1, 0, 8, 0, 0));

        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 24.0f);
        textView.setTypeface(AndroidUtilities.bold());
        textView.setGravity(Gravity.CENTER_HORIZONTAL);
        textView.setText(context.getString(R.string.AppName));
        addView(textView, LayoutHelper.createLinear(-2, -2, 1, 20, 4, 20, 0));

        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(Gravity.CENTER_HORIZONTAL);
        textView2.setText(gn4.h());
        addView(textView2, LayoutHelper.createLinear(-2, -2, 1, 20, 4, 20, 0));
        updateColors();
    }

    @Override
    public void addColorKeys(HashSet<Integer> hashSet) {
    }

    public void setPaused(boolean paused) {
        gk4 gk4Var = this.b;
        gk4Var.setPaused(paused);
        gk4Var.setDialogVisible(paused);
    }

    @Override
    public void updateColors() {
        this.b.mRenderer.updateColors();
        int color = Theme.key_windowBackgroundWhiteBlackText;
        Theme.ResourcesProvider resourcesProvider = this.a;
        this.c.setTextColor(Theme.getColor(color, resourcesProvider));
        this.d.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, resourcesProvider));
    }
}
