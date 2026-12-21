package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.PopupWindow;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedDispatcher;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.Components.ChatScrimPopupContainerLayout;

public final class yk4 implements OnBackAnimationCallback {
    public final WeakReference a;
    public final View b;
    public final int[] c = new int[2];
    public OnBackInvokedDispatcher d;
    public ValueAnimator e;
    public float f;
    public float g;

    public yk4(ActionBarPopupWindow actionBarPopupWindow, View view, OnBackInvokedDispatcher onBackInvokedDispatcher) {
        this.a = new WeakReference(actionBarPopupWindow);
        this.b = view;
        this.d = onBackInvokedDispatcher;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(float f) {
        this.g = f;
        View view = this.b;
        if (!(view instanceof zk4)) {
            float f2 = 1.0f - (this.f * f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            view.setAlpha(Math.min(1.0f, 1.0f - (f * 0.25f)));
            return;
        }
        tz1 tz1Var = (tz1) ((zk4) view);
        ChatScrimPopupContainerLayout chatScrimPopupContainerLayout = tz1Var.b;
        View view2 = tz1Var.c;
        if (tz1Var.I == null) {
            PathInterpolator pathInterpolator = bl4.t;
            AtomicLong atomicLong = uf4.a;
            float f3 = 1.0f - ((of4.h(1, 0, 1, -144355871561256L) == 1 ? 0.14f : 0.1f) * f);
            float min = Math.min(1.0f, 1.0f - (0.25f * f));
            int childCount = chatScrimPopupContainerLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = chatScrimPopupContainerLayout.getChildAt(i);
                if (childAt != view2) {
                    childAt.setScaleX(f3);
                    childAt.setScaleY(f3);
                    childAt.setAlpha(min);
                }
            }
            if (view2 != null) {
                view2.setPivotX(view2.getWidth() / 2.0f);
                view2.setPivotY(view2.getHeight());
                view2.setScaleX(f3);
                view2.setScaleY(f3);
                view2.setAlpha(min);
            }
            qn3 qn3Var = tz1Var.a;
            if (!qn3Var.h || qn3Var.i) {
                return;
            }
            ValueAnimator valueAnimator = qn3Var.q;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                gy5 gy5Var = qn3Var.r;
                if (gy5Var == null || !gy5Var.f) {
                    float min2 = Math.min(1.0f, f);
                    float min3 = Math.min(1.0f, 1.0f - (0.35f * min2));
                    qn3Var.l = min3;
                    qn3Var.m = min3;
                    if (qn3Var.j) {
                        qn3Var.n = rq5.D(min2, 0.18f, 1.0f, qn3Var.b.d);
                    }
                    qn3Var.k();
                }
            }
        }
    }

    public final void b() {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.d;
        if (onBackInvokedDispatcher == null) {
            return;
        }
        try {
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this);
        } catch (Throwable unused) {
        }
        this.d = null;
    }

    public final void onBackCancelled() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.e.cancel();
            this.e = null;
        }
        float f = this.g;
        if (f == 0.0f) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e = ofFloat;
        ofFloat.addUpdateListener(new kg0(this, f, (byte) 3));
        ValueAnimator valueAnimator2 = this.e;
        bl4.e(true, valueAnimator2);
        valueAnimator2.start();
    }

    public final void onBackInvoked() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.e.cancel();
            this.e = null;
        }
        b();
        PopupWindow popupWindow = (PopupWindow) this.a.get();
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        popupWindow.dismiss();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        a(bl4.t.getInterpolation(backEvent.getProgress()));
    }

    public final void onBackStarted(BackEvent backEvent) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.e.cancel();
            this.e = null;
        }
        PathInterpolator pathInterpolator = bl4.t;
        AtomicLong atomicLong = uf4.a;
        this.f = of4.h(1, 0, 1, -144355871561256L) == 1 ? 0.14f : 0.1f;
        View view = this.b;
        if (view instanceof zk4) {
            return;
        }
        int[] iArr = this.c;
        view.getLocationOnScreen(iArr);
        int width = view.getWidth();
        int height = view.getHeight();
        float f = width;
        if ((f / 2.0f) + iArr[0] < AndroidUtilities.displaySize.x / 2.0f) {
            f = 0.0f;
        }
        view.setPivotX(f);
        float f2 = height;
        view.setPivotY((f2 / 2.0f) + ((float) iArr[1]) >= ((float) AndroidUtilities.displaySize.y) / 2.0f ? f2 : 0.0f);
    }
}
