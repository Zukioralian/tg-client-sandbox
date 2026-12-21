package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import org.telegram.messenger.AndroidUtilities;

public final class wo4 implements pa4 {
    public final vo4 a;
    public ValueAnimator b;
    public boolean c;
    public float d;

    public wo4(vo4 vo4Var) {
        this.a = vo4Var;
    }

    public final boolean a(float f, boolean z) {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            this.b = null;
            valueAnimator.cancel();
        }
        boolean canPeek = this.a.canPeek();
        this.c = canPeek;
        this.d = 0.0f;
        return canPeek;
    }

    public final void b() {
        if (this.c) {
            this.c = false;
            e();
        }
    }

    public final void c() {
        if (this.c) {
            this.c = false;
            AndroidUtilities.runOnUIThread(new e74(this, (byte) 25));
        }
    }

    public final void d(float f, float f2) {
        if (this.c) {
            float dpf2 = AndroidUtilities.dpf2(96.0f) * f;
            this.d = dpf2;
            this.a.setPeek(dpf2);
        }
    }

    public final void e() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            this.b = null;
            valueAnimator.cancel();
        }
        float f = this.d;
        if (f == 0.0f) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.b = ofFloat;
        ofFloat.addUpdateListener(new kg0(this, f, (byte) 4));
        this.b.addListener(new c5(this, (byte) 7));
        ValueAnimator valueAnimator2 = this.b;
        bl4.e(true, valueAnimator2);
        valueAnimator2.start();
    }
}
