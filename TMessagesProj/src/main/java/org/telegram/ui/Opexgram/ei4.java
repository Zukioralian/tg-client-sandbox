package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Map;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.PasscodeView;

public final class ei4 extends FrameLayout implements NotificationCenter.NotificationCenterDelegate {
    public final BaseFragment a;
    public final String b;
    public final di4 c;
    public final ImageView d;
    public final ci4 e;
    public int f;
    public boolean h;
    public boolean l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [android.view.View, di4, org.telegram.ui.Components.PasscodeView] */
    public ei4(Context context, BaseFragment baseFragment, String str, String str2) {
        super(context);
        this.e = new ci4(this, (byte) 1);
        this.f = 0;
        this.a = baseFragment;
        this.b = str2;
        setClickable(true);
        setFocusable(true);
        di4 di4Var = new di4(this, context, str, (byte) 0);
        this.c = di4Var;
        di4Var.setDelegate(new xx3(this, (byte) 17));
        addView((View) di4Var, LayoutHelper.createFrame(-1, -1.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(Theme.createSelectorDrawable(654311423, 1));
        imageView.setContentDescription(LocaleController.getString(R.string.AccDescrGoBack));
        imageView.setOnClickListener(new ce1(baseFragment, (byte) 1));
        addView(imageView, LayoutHelper.createFrame(54, 54.0f, 51, 3.0f, 3.0f, 0.0f, 0.0f));
        ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).topMargin = AndroidUtilities.dp(3.0f) + AndroidUtilities.statusBarHeight;
        di4Var.onShow(false, false);
    }

    public static void a(BaseFragment baseFragment, View view, String str, String str2) {
        if (!(view instanceof ViewGroup) || baseFragment.getContext() == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) instanceof ei4) {
                return;
            }
        }
        ei4 ei4Var = new ei4(baseFragment.getContext(), baseFragment, str, str2);
        viewGroup.addView(ei4Var, LayoutHelper.createFrame(-1, -1.0f));
        BaseFragment baseFragment2 = ei4Var.a;
        if (baseFragment2.getActionBar() != null) {
            ei4Var.f = baseFragment2.getActionBar().getVisibility();
            baseFragment2.getActionBar().setVisibility(4);
        }
    }

    public final void b(boolean z) {
        String str;
        if (this.l) {
            return;
        }
        this.l = true;
        removeCallbacks(this.e);
        Map map = zh4.a;
        zh4.b = SystemClock.elapsedRealtime();
        BaseFragment baseFragment = this.a;
        if (baseFragment != null && (str = this.b) != null) {
            zh4.a.put(baseFragment, str);
        }
        if (baseFragment.getActionBar() != null) {
            baseFragment.getActionBar().setVisibility(this.f);
        }
        this.d.animate().alpha(0.0f).setDuration(150L).start();
        if (z) {
            animate().alpha(0.0f).setDuration(180L).withEndAction(new ci4(this, (byte) 0)).start();
        }
    }

    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == NotificationCenter.passcodeDismissed || (i == NotificationCenter.didSetPasscode && !zh4.a())) {
            b(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        NotificationCenter.getGlobalInstance().addObserver(this, NotificationCenter.passcodeDismissed);
        NotificationCenter.getGlobalInstance().addObserver(this, NotificationCenter.didSetPasscode);
        if (this.l) {
            return;
        }
        if (this.h) {
            PasscodeView passcodeView = this.c;
            passcodeView.setVisibility(8);
            passcodeView.onShow(false, false);
        }
        this.h = true;
        ci4 ci4Var = this.e;
        removeCallbacks(ci4Var);
        postDelayed(ci4Var, 100L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.e);
        NotificationCenter.getGlobalInstance().removeObserver(this, NotificationCenter.passcodeDismissed);
        NotificationCenter.getGlobalInstance().removeObserver(this, NotificationCenter.didSetPasscode);
    }
}
