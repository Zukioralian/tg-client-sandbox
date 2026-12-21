package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.SimpleTextView;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class dk4 {
    public static final float[] r = {1.0f, 0.65f};
    public final bk4 a;
    public boolean c;
    public float e;
    public float f;
    public float g;
    public float h;
    public VelocityTracker k;
    public boolean l;
    public float m;
    public float n;
    public boolean p;
    public ValueAnimator q;
    public final ck4[] b = new ck4[2];
    public byte d = 0;
    public final int[] i = new int[2];
    public final int[] j = new int[2];
    public int o = -1;

    public dk4(bk4 bk4Var) {
        this.a = bk4Var;
    }

    public final float a(boolean z) {
        float f = this.n;
        float f2 = z ? (f - 0.25f) / 0.75f : 1.0f - (f / 0.75f);
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        if (f2 >= 1.0f) {
            return 1.0f;
        }
        return rq5.D(f2, 2.0f, 3.0f, f2 * f2);
    }

    public final void b(float f, long j) {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            this.q = null;
            valueAnimator.cancel();
        }
        float f2 = this.n;
        if (f2 != f) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.q = ofFloat;
            ofFloat.addUpdateListener(new xm2(this, (byte) 14));
            this.q.addListener(new ak4(this, f));
            this.q.setDuration(((long) (Math.abs(f - f2) * (j - 150))) + 150);
            this.q.setInterpolator(CubicBezierInterpolator.DEFAULT);
            this.q.start();
            return;
        }
        this.n = 0.0f;
        this.p = false;
        for (ck4 ck4Var : this.b) {
            if (ck4Var != null) {
                ck4Var.d = null;
            }
        }
        f();
    }

    public final void c() {
        if (this.p) {
            this.n = 0.0f;
            this.p = false;
        }
        for (ck4 ck4Var : this.b) {
            if (ck4Var != null) {
                SimpleTextView simpleTextView = ck4Var.a;
                ck4Var.d = simpleTextView.getLayout();
                ck4Var.e = simpleTextView.getLayoutX();
                ck4Var.f = simpleTextView.getLayoutY();
            }
        }
        this.c = !this.c;
        this.p = true;
        this.a.onNameSwitched();
        b(1.0f, 340L);
    }

    public final void d(Canvas canvas, SimpleTextView simpleTextView, int i) {
        ck4 ck4Var;
        canvas.restoreToCount(i);
        ck4[] ck4VarArr = this.b;
        int length = ck4VarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                ck4Var = ck4VarArr[i2];
                if (ck4Var != null && ck4Var.a == simpleTextView) {
                    break;
                } else {
                    i2++;
                }
            } else {
                ck4Var = null;
                break;
            }
        }
        if (ck4Var == null || ck4Var.d == null || this.n <= 0.0f || a(!this.p) <= 0.01f) {
            return;
        }
        int g = g(canvas, ck4Var, !this.p);
        canvas.translate(ck4Var.e, ck4Var.f);
        ck4Var.d.draw(canvas);
        canvas.restoreToCount(g);
    }

    public final void e(MotionEvent motionEvent, boolean z) {
        View scrollHost = this.a.getScrollHost();
        if (scrollHost == null) {
            return;
        }
        if (z) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 0, this.e + this.g, this.f + this.h, motionEvent.getMetaState());
            scrollHost.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
        obtain2.offsetLocation(this.g, this.h);
        scrollHost.dispatchTouchEvent(obtain2);
        obtain2.recycle();
    }

    public final void f() {
        for (ck4 ck4Var : this.b) {
            if (ck4Var != null) {
                ck4Var.a.invalidate();
            }
        }
    }

    public final int g(Canvas canvas, ck4 ck4Var, boolean z) {
        int save = canvas.save();
        float a = a(z);
        int i = 0;
        if (a <= 0.01f) {
            canvas.clipRect(0, 0, 0, 0);
            return save;
        }
        float f = this.n;
        if (z) {
            f = 1.0f - f;
        }
        SimpleTextView simpleTextView = ck4Var.a;
        int max = Math.max(simpleTextView.getTextWidth(), AndroidUtilities.dp(1.0f));
        int max2 = Math.max(simpleTextView.getMeasuredHeight(), AndroidUtilities.dp(1.0f));
        float f2 = max;
        float min = Math.min(AndroidUtilities.dp(12.0f), 0.09f * f2) * ck4Var.c;
        int i2 = this.o;
        if (z) {
            i2 = -i2;
        }
        float f3 = 1.0f - (0.07f * f);
        canvas.translate(min * i2 * f, 0.0f);
        if (this.o > 0) {
            f2 = 0.0f;
        }
        float f4 = max2;
        canvas.scale(f3, f3, f2, f4 / 2.0f);
        if (a < 1.0f) {
            int measuredWidth = simpleTextView.getMeasuredWidth();
            Layout layout = ck4Var.d;
            if (layout != null) {
                i = layout.getWidth() + ((int) ck4Var.e);
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, Math.max(measuredWidth, i), f4, (int) (a * 255.0f), 31);
        }
        return save;
    }
}
