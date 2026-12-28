package org.telegram.ui.Opexgram;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.glass.GlassTabView;
import org.telegram.ui.MainTabsLayout;

import java.util.HashSet;

public final class mi4 extends FrameLayout implements Theme.Colorable {
    public final int a;
    public final Theme.ResourcesProvider b;
    public final MainTabsLayout c;
    public final GlassTabView[] d;
    public final GradientDrawable e;
    public final ca4 f;
    public final Paint h;
    public Drawable l;
    public final Paint n;
    public Bitmap p;
    public ValueAnimator r;
    public float s;
    public boolean t;
    public int v;
    public boolean w;
    public int x;
    public int y;

    public mi4(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        GlassTabView[] glassTabViewArr = new GlassTabView[6];
        this.d = glassTabViewArr;
        this.e = new GradientDrawable();
        this.f = new ca4(0);
        this.h = new Paint(1);
        this.n = new Paint(2);
        this.v = 0;
        this.x = -1;
        this.y = -1;
        this.a = i;
        this.b = resourcesProvider;
        MainTabsLayout mainTabsLayout = new MainTabsLayout(context, resourcesProvider);
        this.c = mainTabsLayout;
        mainTabsLayout.setClipChildren(false);
        glassTabViewArr[5] = GlassTabView.createMainTab(context, resourcesProvider, GlassTabView.TabAnimation.NEWS, R.string.NewsTitle);
        glassTabViewArr[0] = GlassTabView.createMainTab(context, resourcesProvider, GlassTabView.TabAnimation.CHATS, R.string.MainTabsChats);
        glassTabViewArr[1] = GlassTabView.createMainTab(context, resourcesProvider, GlassTabView.TabAnimation.CONTACTS, R.string.MainTabsContacts);
        glassTabViewArr[2] = GlassTabView.createMainTab(context, resourcesProvider, GlassTabView.TabAnimation.CALLS, R.string.MainTabsCalls);
        glassTabViewArr[3] = GlassTabView.createMainTab(context, resourcesProvider, GlassTabView.TabAnimation.SETTINGS, R.string.Settings);
        glassTabViewArr[4] = GlassTabView.createAvatar(context, resourcesProvider, i, R.string.MainTabsProfile);
        for (int i2 : li4.a) {
            this.d[i2].setOnClickListener(new e7(this, i2, (byte) 19));
        }
        for (int i3 : li4.c()) {
            this.c.addView(this.d[i3]);
        }
        addView(this.c, d());
        b();
        updateColors();
        e(false);
    }

    public static FrameLayout.LayoutParams d() {
        if (g73.e()) {
            return LayoutHelper.createFrame(-2, g73.q(), (LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT) | Gravity.BOTTOM);
        }
        return LayoutHelper.createFrame(-1, g73.q(), Gravity.CENTER_HORIZONTAL | Gravity.BOTTOM);
    }

    public final void a() {
        int color = Theme.getColor(Theme.key_windowBackgroundWhite, this.b);
        GradientDrawable gradientDrawable = this.e;
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(AndroidUtilities.dp(g73.p()));
        int dp = AndroidUtilities.dp(g73.o());
        int i = this.y;
        MainTabsLayout mainTabsLayout = this.c;
        if (i == dp && mainTabsLayout.getBackground() != null) {
            return;
        }
        this.y = dp;
        mainTabsLayout.setBackground(new InsetDrawable(gradientDrawable, dp));
    }

    @Override
    public final void addColorKeys(HashSet<Integer> hashSet) {
    }

    public final void b() {
        int g = g73.g();
        boolean z = getContext().getResources().getConfiguration().screenWidthDp >= 600;
        MainTabsLayout mainTabsLayout = this.c;
        if (g == 2) {
            int dp = AndroidUtilities.dp(g73.o() + 8);
            mainTabsLayout.setPadding(dp, dp, dp, dp);
        } else if (g == 0) {
            int dp2 = AndroidUtilities.dp(g73.o() + 4);
            mainTabsLayout.setPadding(dp2, dp2, dp2, dp2);
            mainTabsLayout.setMaxWidth(AndroidUtilities.dp((g73.o() << 1) + 328));
        }
        mainTabsLayout.setMainNavigationStyle(g, z);
        if (this.x != g) {
            this.x = g;
            this.w = g == 1;
            mainTabsLayout.setLayoutParams(d());
        }
        this.f.m(uf4.p(), false);
        a();
        invalidate();
    }

    public final void c() {
        float lerp = AndroidUtilities.lerp(1.0f, 0.96f, this.s);
        MainTabsLayout mainTabsLayout = this.c;
        mainTabsLayout.setScaleX(lerp);
        mainTabsLayout.setScaleY(lerp);
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        MainTabsLayout mainTabsLayout = this.c;
        if (z) {
            float top = mainTabsLayout.getTop();
            canvas.drawLine(0.0f, top, getMeasuredWidth(), top, Theme.dividerPaint);
        }
        super.dispatchDraw(canvas);
        if (g73.k()) {
            float dp = AndroidUtilities.dp(g73.m());
            float dp2 = AndroidUtilities.dp(g73.e() ? 12 : 20) + (Math.max(0, getMeasuredWidth() - g73.r(getMeasuredWidth())) / 2.0f);
            float measuredWidth = LocaleController.isRTL ? dp2 : (getMeasuredWidth() - dp2) - dp;
            float A = rq5.A(AndroidUtilities.dp(g73.n()), dp, 2.0f, mainTabsLayout.getBottom() - AndroidUtilities.dp(g73.o()));
            int save = canvas.save();
            float f = this.s;
            if (f > 0.0f) {
                float lerp = AndroidUtilities.lerp(1.0f, 0.96f, f);
                float f2 = dp / 2.0f;
                canvas.scale(lerp, lerp, measuredWidth + f2, A + f2);
            }
            canvas.drawPath(this.f.j(measuredWidth, A, measuredWidth + dp, A + dp, dp / 2.0f, 1.0f), this.h);
            if (this.l == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.filled_fab_compose_32).mutate();
                this.l = mutate;
                mutate.setColorFilter(Theme.getColor(Theme.key_chats_actionIcon, this.b), PorterDuff.Mode.SRC_IN);
            }
            int dp3 = AndroidUtilities.dp(28.0f);
            float f3 = (dp - dp3) / 2.0f;
            int round = Math.round(measuredWidth + f3);
            int round2 = Math.round(A + f3);
            this.l.setBounds(round, round2, round + dp3, dp3 + round2);
            this.l.draw(canvas);
            canvas.restoreToCount(save);
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, Theme.dividerPaint);
        if (this.t || this.p == null) {
            return;
        }
        float f4 = this.s;
        if (f4 > 0.0f) {
            Paint paint = this.n;
            paint.setAlpha((int) (f4 * 255.0f));
            canvas.drawBitmap(this.p, 0.0f, 0.0f, paint);
        }
    }

    public final void e(boolean z) {
        b();
        GlassTabView[] glassTabViewArr = this.d;
        GlassTabView[] glassTabViewArr2 = new GlassTabView[glassTabViewArr.length];
        int[] c = li4.c();
        int i = 0;
        for (int i2 : c) {
            glassTabViewArr2[i] = glassTabViewArr[i2];
            i++;
        }
        MainTabsLayout mainTabsLayout = this.c;
        mainTabsLayout.setTabsOrder(glassTabViewArr2);
        int[] iArr = li4.a;
        int length = iArr.length;
        int i3 = 0;
        int i4;
        while (true) {
            i4 = this.a;
            if (i3 >= length) {
                break;
            }
            int i5 = iArr[i3];
            mainTabsLayout.setViewVisible(glassTabViewArr[i5], li4.b(i4, i5), z);
            i3++;
        }
        if (li4.b(i4, this.v)) {
            int i6 = this.v;
            this.v = i6;
            mainTabsLayout.setTabSelected(glassTabViewArr[i6], false);
            return;
        }
        this.v = 0;
        mainTabsLayout.setTabSelected(glassTabViewArr[0], z);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Bitmap bitmap = this.p;
        if (bitmap != null) {
            bitmap.recycle();
            this.p = null;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float max = Math.max(0, getMeasuredWidth() - g73.r(getMeasuredWidth())) / 2.0f;
        if (LocaleController.isRTL) {
            max = -max;
        }
        this.c.setTranslationX(max);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(104.0f), View.MeasureSpec.EXACTLY));
    }

    @Override
    public final void updateColors() {
        int[] iArr = g73.a;
        Theme.ResourcesProvider resourcesProvider = this.b;
        setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider));
        this.h.setColor(Theme.getColor(Theme.key_featuredStickers_addButton, resourcesProvider));
        Drawable drawable = this.l;
        if (drawable != null) {
            drawable.setColorFilter(Theme.getColor(Theme.key_chats_actionIcon, resourcesProvider), PorterDuff.Mode.SRC_IN);
        }
        a();
        for (GlassTabView glassTabView : this.d) {
            glassTabView.updateColorsLottie();
        }
    }
}
