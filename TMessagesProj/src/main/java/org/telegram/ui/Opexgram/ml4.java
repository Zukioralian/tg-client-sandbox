package org.telegram.ui.Opexgram;

import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public final class ml4 extends FrameLayout implements Theme.Colorable {
    public final Theme.ResourcesProvider a;
    public final int b;
    public final HorizontalScrollView c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final HashMap<String, sl4> h = new HashMap<>();
    public final ArrayList<String> l = new ArrayList<>();
    public boolean n;

    public ml4(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.b = i;
        this.a = resourcesProvider;
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.c = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setPadding(AndroidUtilities.dp(16.0f), 0, AndroidUtilities.dp(16.0f), 0);
        addView(horizontalScrollView, LayoutHelper.createFrame(-1, 52, Gravity.CENTER));
        LinearLayout g = w80.g(context, 0, Gravity.CENTER);
        horizontalScrollView.addView(g, new FrameLayout.LayoutParams(-2, AndroidUtilities.dp(52.0f), Gravity.CENTER_VERTICAL));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(LinearLayout.HORIZONTAL);
        linearLayout.setGravity(Gravity.CENTER_VERTICAL);
        linearLayout.setPadding(AndroidUtilities.dp(10.0f), 0, AndroidUtilities.dp(10.0f), 0);
        g.addView(linearLayout, LayoutHelper.createLinear(-2, 52, Gravity.CENTER_VERTICAL));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 15.0f);
        textView.setText("•••");
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 15.0f);
        textView2.setGravity(Gravity.CENTER);
        textView2.setText(LocaleController.getString(R.string.OpexgramQuickReactionsEmpty));
        textView2.setVisibility(View.GONE);
        addView(textView2, LayoutHelper.createFrame(-1, -2.0f, Gravity.CENTER, 32.0f, 0.0f, 32.0f, 0.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        float f = z ? 0.45f : 1.0f;
        HorizontalScrollView horizontalScrollView = this.c;
        horizontalScrollView.animate().cancel();
        if (z2) {
            horizontalScrollView.animate().alpha(f).setDuration(180L).start();
        } else {
            horizontalScrollView.setAlpha(f);
        }
    }

    @Override
    public final void addColorKeys(HashSet<Integer> hashSet) {
    }

    public final void b(boolean z) {
        ArrayList<String> g = jl4.g();
        boolean z2 = this.n;
        ArrayList<String> arrayList = this.l;
        if (!z2 || !g.equals(arrayList)) {
            this.n = true;
            if (z) {
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.addTransition(new Fade(2));
                transitionSet.addTransition(new ChangeBounds());
                transitionSet.addTransition(new Fade(1));
                transitionSet.setOrdering(0);
                transitionSet.setDuration(240L);
                transitionSet.setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT);
                TransitionManager.beginDelayedTransition(this, transitionSet);
            }
            arrayList.clear();
            arrayList.addAll(g);
            LinearLayout linearLayout = this.d;
            linearLayout.removeAllViews();
            int size = g.size();
            for (int i = 0; i < size; i++) {
                String str = g.get(i);
                HashMap<String, sl4> hashMap = this.h;
                sl4 sl4Var = hashMap.get(str);
                if (sl4Var == null) {
                    sl4Var = new sl4(getContext(), 32);
                    sl4Var.a(this.b, str);
                    hashMap.put(str, sl4Var);
                }
                ViewParent parent = sl4Var.getParent();
                if (parent instanceof LinearLayout) {
                    ((LinearLayout) parent).removeView(sl4Var);
                }
                linearLayout.addView(sl4Var, LayoutHelper.createLinear(32, 32, Gravity.CENTER_VERTICAL, 4, 0, 4, 0));
            }
            if (!g.isEmpty()) {
                linearLayout.addView(this.f, LayoutHelper.createLinear(-2, -2, Gravity.CENTER_VERTICAL, 6, 0, 4, 0));
            }
            boolean isEmpty = g.isEmpty();
            this.c.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
            this.e.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
            if (!isEmpty) {
                AndroidUtilities.runOnUIThread(new e74(this, (byte) 18));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(108.0f), View.MeasureSpec.EXACTLY));
    }

    @Override
    public final void updateColors() {
        Theme.ResourcesProvider resourcesProvider = this.a;
        setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider));
        int i = Theme.key_windowBackgroundWhiteGrayText;
        this.e.setTextColor(Theme.getColor(i, resourcesProvider));
        this.f.setTextColor(Theme.getColor(i, resourcesProvider));
        this.d.setBackground(Theme.createRoundRectDrawable(AndroidUtilities.dp(52.0f) / 2, Theme.getColor(Theme.key_actionBarDefaultSubmenuBackground, resourcesProvider)));
        this.h.clear();
        this.l.clear();
        this.n = false;
        b(false);
    }
}
