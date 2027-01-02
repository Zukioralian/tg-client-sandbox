package org.telegram.ui.Opexgram;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import java.util.WeakHashMap;

public final class gx2 implements View.OnTouchListener {
    public static final int y = ViewConfiguration.getTapTimeout();
    public final ar a;
    public final AccelerateInterpolator b;
    public final pl1 c;
    public cn2 d;
    public final float[] e;
    public final float[] f;
    public final int h;
    public final float[] l;
    public final float[] n;
    public final float[] p;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean v;
    public boolean w;
    public final pl1 x;

    public gx2(pl1 pl1Var) {
        ar arVar = new ar();
        arVar.d = Long.MIN_VALUE;
        arVar.f = -1L;
        arVar.e = 0L;
        this.a = arVar;
        this.b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.l = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.n = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.p = fArr5;
        this.c = pl1Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.h = y;
        arVar.a = (short) 500;
        arVar.b = (short) 500;
        this.x = pl1Var;
    }

    public static float b(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(float f, float f2, float f3, int i) {
        float f4;
        float interpolation;
        float b = b(this.e[i] * f2, 0.0f, this.f[i]);
        float c = c(f2 - f, b) - c(f, b);
        AccelerateInterpolator accelerateInterpolator = this.b;
        if (c < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-c);
        } else {
            if (c <= 0.0f) {
                f4 = 0.0f;
                if (f4 != 0.0f) {
                    return 0.0f;
                }
                float f5 = this.l[i];
                float f6 = this.n[i];
                float f7 = this.p[i];
                float f8 = f5 * f3;
                return f4 > 0.0f ? b(f4 * f8, f6, f7) : -b((-f4) * f8, f6, f7);
            }
            interpolation = accelerateInterpolator.getInterpolation(c);
        }
        f4 = b(interpolation, -1.0f, 1.0f);
        if (f4 != 0.0f) {
        }

        return 0.0f;
        }

    public final float c(float f, float f2) {
        if (f2 != 0.0f && f < f2) {
            if (f >= 0.0f) {
                return 1.0f - (f / f2);
            }
            if (this.v) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i = 0;
        if (this.s) {
            this.v = false;
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        ar arVar = this.a;
        int i2 = (int) (currentAnimationTimeMillis - arVar.d);
        short s = arVar.b;
        if (i2 > s) {
            i = s;
        } else if (i2 >= 0) {
            i = i2;
        }
        arVar.h = i;
        arVar.g = arVar.a(currentAnimationTimeMillis);
        arVar.f = currentAnimationTimeMillis;
    }

    public final boolean e() {
        pl1 pl1Var;
        int count;
        float f = this.a.c;
        int abs = (int) (f / Math.abs(f));
        if (abs != 0 && (count = (pl1Var = this.x).getCount()) != 0) {
            int childCount = pl1Var.getChildCount();
            int firstVisiblePosition = pl1Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && pl1Var.getChildAt(0).getTop() >= 0)) : !(i >= count && pl1Var.getChildAt(childCount - 1).getBottom() <= pl1Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:

        if (r0 == 3) goto L11;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        if (this.w) {
            int actionMasked = motionEvent.getActionMasked();
            byte b = 1;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                d();
                return false;
            }
            this.t = true;
            this.r = false;
            float x = motionEvent.getX();
            float width = view.getWidth();
            pl1 pl1Var = this.c;
            a(x, width, pl1Var.getWidth(), 0);
            this.a.c = a(motionEvent.getY(), view.getHeight(), pl1Var.getHeight(), 1);
            if (!this.v && e()) {
                cn2 cn2Var = this.d;
                if (cn2Var == null) {
                    cn2Var = new cn2(this, b);
                    this.d = cn2Var;
                }
                this.v = true;
                this.s = true;
                if (this.r || (i = this.h) <= 0) {
                    cn2Var.run();
                } else {
                    long j = i;
                    WeakHashMap weakHashMap = mw6.a;
                    pl1Var.postOnAnimationDelayed(cn2Var, j);
                }
                this.r = true;
            }
        }
        return false;
    }
}
