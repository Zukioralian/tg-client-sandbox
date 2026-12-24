package org.telegram.ui.Opexgram;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public final class wj4 extends FrameLayout implements Theme.Colorable {
    public final Theme.ResourcesProvider a;
    public final ScrollView b;
    public final LinearLayout c;
    public final TextView d;
    public final HashMap<String, ActionBarMenuSubItem> e = new HashMap<>();
    public final ArrayList<String> f = new ArrayList<>();
    public int h = -1;
    public wz1 l;
    public int n;
    public ValueAnimator p;
    public vj4 r;

    public wj4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.a = resourcesProvider;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, AndroidUtilities.dp(12.0f), 0, AndroidUtilities.dp(12.0f));
        addView(scrollView, LayoutHelper.createFrame(-1, 180, Gravity.TOP));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(LinearLayout.VERTICAL);
        linearLayout.setMinimumWidth(AndroidUtilities.dp(200.0f));
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, Gravity.CENTER_HORIZONTAL | Gravity.TOP));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setGravity(Gravity.CENTER);
        textView.setText(LocaleController.getString(R.string.OpexgramMessageMenuEmpty));
        textView.setVisibility(View.GONE);
        addView(textView, LayoutHelper.createFrame(-1, -2.0f, Gravity.CENTER, 32.0f, 0.0f, 32.0f, 0.0f));
        updateColors();
    }

    public final void a(String str, boolean z) {
        ArrayList<sj4> c;
        synchronized (uj4.class) {
            c = uj4.c();
            for (int size = c.size() - 1; size >= 0; size--) {
                if (uj4.d.contains(c.get(size).b)) {
                    c.remove(size);
                }
            }
        }
        ArrayList<String> arrayList = new ArrayList<>(c.size());
        for (int i = 0; i < c.size(); i++) {
            arrayList.add(c.get(i).b);
        }
        rj4.c();
        int i2 = rj4.e ? rj4.g : 0;
        if (arrayList.equals(this.f) && i2 == this.h) {
            return;
        }
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new Fade(2));
            transitionSet.addTransition(new ChangeBounds());
            transitionSet.addTransition(new Fade(1));
            transitionSet.setOrdering(0);
            transitionSet.setDuration(350L);
            transitionSet.setInterpolator(CubicBezierInterpolator.DEFAULT);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        this.f.clear();
        this.f.addAll(arrayList);
        this.h = i2;
        wz1 wz1Var = this.l;
        if (wz1Var != null) {
            ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout = wz1Var.m;
            ActionBarPopupWindow.GapView gapView = wz1Var.q;
            LinearLayout linearLayout = wz1Var.c;
            vz1 vz1Var = wz1Var.p;
            ArrayList<View> arrayList2 = wz1Var.k;
            ActionBarMenuSubItem[] actionBarMenuSubItemArr = wz1Var.d;
            wz1Var.A = false;
            gy5 gy5Var = wz1Var.B;
            if (gy5Var != null) {
                wz1Var.B = null;
                gy5Var.c();
            }
            wz1Var.y = false;
            wz1Var.z = 0.0f;
            for (int i3 = 0; i3 < actionBarMenuSubItemArr.length; i3++) {
                wz1Var.l(i3, false);
                wz1Var.c(i3, false);
                ActionBarMenuSubItem actionBarMenuSubItem = actionBarMenuSubItemArr[i3];
                if (actionBarMenuSubItem.getAlpha() != 1.0f) {
                    actionBarMenuSubItem.setAlpha(1.0f);
                }
                if (actionBarMenuSubItem.getTranslationY() != 0.0f) {
                    actionBarMenuSubItem.setTranslationY(0.0f);
                }
            }
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                wz1.m(arrayList2.get(i4), true);
            }
            if (vz1Var.getParent() == linearLayout) {
                linearLayout.removeView(vz1Var);
            }
            if (gapView.getParent() == linearLayout) {
                linearLayout.removeView(gapView);
            }
            if (actionBarPopupWindowLayout != null && actionBarPopupWindowLayout.getMinimumWidth() != wz1Var.n) {
                actionBarPopupWindowLayout.setMinimumWidth(wz1Var.n);
            }
            this.l = null;
        }
        this.c.removeAllViews();
        ActionBarMenuSubItem[] actionBarMenuSubItemArr2 = new ActionBarMenuSubItem[c.size()];
        for (int i5 = 0; i5 < c.size(); i5++) {
            sj4 sj4Var = c.get(i5);
            ActionBarMenuSubItem actionBarMenuSubItem2 = this.e.get(sj4Var.b);
            if (actionBarMenuSubItem2 == null) {
                actionBarMenuSubItem2 = new ActionBarMenuSubItem(getContext(), false, false, this.a);
                actionBarMenuSubItem2.setMinimumWidth(AndroidUtilities.dp(200.0f));
                actionBarMenuSubItem2.setTextAndIcon(LocaleController.getString(sj4Var.c), sj4Var.d);
                actionBarMenuSubItem2.setClickable(false);
                actionBarMenuSubItem2.setFocusable(false);
                this.e.put(sj4Var.b, actionBarMenuSubItem2);
            }
            actionBarMenuSubItem2.updateSelectorBackground(i5 == 0, i5 == c.size() - 1);
            this.c.addView(actionBarMenuSubItem2, LayoutHelper.createLinear(-1, -2));
            actionBarMenuSubItemArr2[i5] = actionBarMenuSubItem2;
        }
        int width = getWidth() > 0 ? getWidth() : AndroidUtilities.displaySize.x;
        this.l = i2 == 0 ? null : wz1.d(actionBarMenuSubItemArr2, i2, this.a, null, width - AndroidUtilities.dp(68.0f), false, null);
        boolean isEmpty = c.isEmpty();
        this.c.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        this.d.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        int clamp = isEmpty ? AndroidUtilities.dp(72.0f) : Utilities.clamp(this.c.getMeasuredHeight() + (AndroidUtilities.dp(12.0f) << 1), AndroidUtilities.dp(180.0f), AndroidUtilities.dp(72.0f));
        if (!isEmpty) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.AT_MOST), 0);
            clamp = Utilities.clamp(this.c.getMeasuredHeight() + (AndroidUtilities.dp(12.0f) << 1), AndroidUtilities.dp(180.0f), AndroidUtilities.dp(72.0f));
        }
        boolean z2 = this.p != null;
        if (z2) {
            this.p.cancel();
            this.p = null;
        }
        int i6 = this.n;
        if (clamp == i6) {
            if (z2 && this.r != null) {
                ((j53) this.r).o(clamp, clamp);
                ((j53) this.r).n(clamp);
            }
        } else {
            if (this.r != null) {
                ((j53) this.r).o(i6, clamp);
            }
            if (z && this.n != 0) {
                ValueAnimator ofInt = ValueAnimator.ofInt(this.n, clamp);
                ofInt.addUpdateListener(new xm2(this, (byte) 13));
                ofInt.setDuration(350L);
                ofInt.setInterpolator(CubicBezierInterpolator.DEFAULT);
                this.p = ofInt;
                ofInt.start();
            } else if (clamp != this.n) {
                this.n = clamp;
                requestLayout();
                if (this.r != null) {
                    ((j53) this.r).n(clamp);
                }
            }
        }
        if (str != null) {
            ActionBarMenuSubItem actionBarMenuSubItem3 = this.e.get(str);
            if (actionBarMenuSubItem3 != null) {
                AndroidUtilities.runOnUIThread(new ra4(this, actionBarMenuSubItem3, (byte) 22), z ? 350L : 0L);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet<Integer> hashSet) {
    }

    public int getPreviewHeight() {
        return this.n;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.n, View.MeasureSpec.EXACTLY));
    }

    public void setHeightListener(vj4 vj4Var) {
        this.r = vj4Var;
    }

    @Override
    public final void updateColors() {
        Theme.ResourcesProvider resourcesProvider = this.a;
        setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider));
        this.d.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, resourcesProvider));
        Drawable createPopupShadowDrawable = Theme.createPopupShadowDrawable(getContext(), R.drawable.popup_fixed_alert4);
        createPopupShadowDrawable.setColorFilter(new PorterDuffColorFilter(Theme.getColor(Theme.key_actionBarDefaultSubmenuBackground, resourcesProvider), PorterDuff.Mode.MULTIPLY));
        this.c.setBackground(createPopupShadowDrawable);
        this.e.clear();
        this.f.clear();
        a(null, false);
    }
}
