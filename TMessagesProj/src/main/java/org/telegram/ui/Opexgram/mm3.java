package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import java.util.WeakHashMap;

public class mm3 {
    public final Context a;
    public final zl3 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public sm3 h;
    public jm3 i;
    public km3 j;
    public int f = 8388611;
    public final km3 k = new km3(this);

    public mm3(Context context, zl3 zl3Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = zl3Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final jm3 a() {
        jm3 jm3Var = this.i;
        if (jm3Var == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131165206);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                jm3Var = new ma0(context2, this.e, this.d, this.c);
            } else {
                jm3Var = new az5(context2, this.b, this.e, this.d, this.c);
            }
            jm3Var.k(this.b);
            jm3Var.q(this.k);
            jm3Var.m(this.e);
            jm3Var.g(this.h);
            jm3Var.n(this.g);
            jm3Var.o(this.f);
            this.i = jm3Var;
        }
        return jm3Var;
    }

    public final boolean b() {
        jm3 jm3Var = this.i;
        return jm3Var != null && jm3Var.a();
    }

    public void c() {
        this.i = null;
        km3 km3Var = this.j;
        if (km3Var != null) {
            km3Var.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        jm3 a = a();
        a.r(z2);
        if (z) {
            int i3 = this.f;
            View view = this.e;
            WeakHashMap weakHashMap = mw6.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.p(i);
            a.s(i2);
            int i4 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.a = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        a.e();
    }
}
