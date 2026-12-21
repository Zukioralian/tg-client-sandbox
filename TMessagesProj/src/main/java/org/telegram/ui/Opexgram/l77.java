package org.telegram.ui.Opexgram;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

public final class l77 {
    public static final l77 b;
    public final i77 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = h77.s;
        } else if (i >= 30) {
            b = g77.r;
        } else {
            b = i77.b;
        }
    }

    public l77(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new h77(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new g77(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new f77(this, windowInsets);
        } else if (i >= 28) {
            this.a = new e77(this, windowInsets);
        } else {
            this.a = new d77(this, windowInsets);
        }
    }

    public static ml2 e(ml2 ml2Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, ml2Var.a - i);
        int max2 = Math.max(0, ml2Var.b - i2);
        int max3 = Math.max(0, ml2Var.c - i3);
        int max4 = Math.max(0, ml2Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? ml2Var : ml2.b(max, max2, max3, max4);
    }

    public static l77 h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        l77 l77Var = new l77(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = mw6.a;
            l77 a = fw6.a(view);
            i77 i77Var = l77Var.a;
            i77Var.r(a);
            i77Var.d(view.getRootView());
            i77Var.t(view.getWindowSystemUiVisibility());
        }
        return l77Var;
    }

    public final int a() {
        return this.a.k().d;
    }

    public final int b() {
        return this.a.k().a;
    }

    public final int c() {
        return this.a.k().c;
    }

    public final int d() {
        return this.a.k().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l77) {
            return Objects.equals(this.a, ((l77) obj).a);
        }
        return false;
    }

    public final l77 f(int i, int i2, int i3, int i4) {
        int i5 = Build.VERSION.SDK_INT;
        b77 a77Var = i5 >= 34 ? new a77(this) : i5 >= 30 ? new z67(this) : i5 >= 29 ? new y67(this) : new x67(this);
        a77Var.g(ml2.b(i, i2, i3, i4));
        return a77Var.b();
    }

    public final WindowInsets g() {
        i77 i77Var = this.a;
        if (i77Var instanceof c77) {
            return ((c77) i77Var).c;
        }
        return null;
    }

    public final int hashCode() {
        i77 i77Var = this.a;
        if (i77Var == null) {
            return 0;
        }
        return i77Var.hashCode();
    }

    public l77() {
        this.a = new i77(this);
    }
}
