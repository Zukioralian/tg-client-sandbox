package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.PathInterpolator;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.PhotoViewer;

public final class ti4 extends ViewOutlineProvider implements OnBackAnimationCallback {
    public final View a;
    public final rv4 b;
    public final aw4 c;
    public ValueAnimator d;
    public boolean e;
    public boolean f;
    public boolean g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public final /* synthetic */ ui4 n;

    public ti4(ui4 ui4Var, View view, rv4 rv4Var, aw4 aw4Var) {
        this.n = ui4Var;
        this.a = view;
        this.b = rv4Var;
        this.c = aw4Var;
    }

    public final void a(float f, float f2) {
        ui4 ui4Var = this.n;
        ui4Var.a = f;
        View view = this.a;
        float width = view.getWidth();
        float height = view.getHeight();
        float D = of4.D(1.0f, this.j, f, 1.0f);
        float dpf2 = AndroidUtilities.dpf2(8.0f);
        float f3 = 0.0f;
        float max = Math.max(0.0f, ((width - (width * D)) / 2.0f) - dpf2);
        float max2 = Math.max(0.0f, ((height - (height * D)) / 2.0f) - dpf2);
        if (height > 0.0f) {
            float f4 = (f2 - this.h) / (height * 0.35f);
            PathInterpolator pathInterpolator = bl4.t;
            f3 = f4 < -1.0f ? -1.0f : Math.min(f4, 1.0f);
        }
        float a = bl4.a(f);
        view.setScaleX(D);
        view.setScaleY(D);
        view.setTranslationX(max * a * (this.g ? 1.0f : -1.0f));
        view.setTranslationY(Math.min(this.l, max2) * f3);
        this.m = (bl4.a(f * 1.6f) * this.k) / D;
        view.invalidateOutline();
        if (!this.f) {
            ui4Var.b = 1.0f - (a * 0.55f);
        }
        b();
    }

    public final void b() {
        View view = this.a;
        view.invalidate();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                viewGroup.getChildAt(i).invalidate();
            }
        }
    }

    public final void c() {
        this.e = false;
        this.f = false;
        ui4 ui4Var = this.n;
        ui4Var.a = 0.0f;
        ui4Var.b = 1.0f;
        this.m = 0.0f;
        this.a.setScaleX(1.0f);
        this.a.setScaleY(1.0f);
        this.a.setTranslationX(0.0f);
        this.a.setTranslationY(0.0f);
        this.a.setClipToOutline(false);
        this.a.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        b();
    }

    public final void d(boolean z, al4 al4Var) {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            this.d = null;
            valueAnimator.cancel();
            c();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new xm2(al4Var, (byte) 12));
        this.d.addListener(new c5(this, (byte) 3));
        ValueAnimator valueAnimator2 = this.d;
        bl4.e(z, valueAnimator2);
        valueAnimator2.start();
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.m);
    }

    public final void onBackCancelled() {
        if (this.e) {
            d(true, new si4(this, this.n.a, this.i, (byte) 1));
        }
    }

    public final void onBackInvoked() {
        if (!this.e) {
            this.c.run();
            return;
        }
        this.f = true;
        this.n.b = 1.0f;
        this.c.run();
        d(false, new si4(this, this.n.a, this.i, (byte) 0));
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.e) {
            this.i = backEvent.getTouchY();
            a(bl4.t.getInterpolation(backEvent.getProgress()), this.i);
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            this.d = null;
            valueAnimator.cancel();
            c();
        }
        this.e = false;
        if (backEvent.getSwipeEdge() == 2 || !PhotoViewer.v0(this.b.a)) {
            return;
        }
        PathInterpolator pathInterpolator = bl4.t;
        AtomicLong atomicLong = uf4.a;
        boolean z = of4.h(1, 0, 1, -144355871561256L) == 1;
        this.g = backEvent.getSwipeEdge() == 0;
        float touchY = backEvent.getTouchY();
        this.i = touchY;
        this.h = touchY;
        this.j = z ? 0.86f : 0.9f;
        this.k = AndroidUtilities.dpf2(z ? 36.0f : 28.0f);
        this.l = AndroidUtilities.dpf2(z ? 36.0f : 24.0f);
        View view = this.a;
        view.setOutlineProvider(this);
        view.setClipToOutline(true);
        this.e = true;
    }
}
