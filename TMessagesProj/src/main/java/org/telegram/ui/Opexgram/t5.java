package org.telegram.ui.Opexgram;

import android.view.ViewGroup;

public final class t5 extends dv2 {
    public boolean a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;

    public t5(int i, int i2) {
        super(i, i2);
    }

    public t5(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public static t5 i() {
        t5 t5Var = new t5(-2, -2);
        t5Var.a = false;
        t5Var.gravity = 16;
        return t5Var;
    }

    public static t5 j(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return i();
        }
        t5 t5Var;
        if (layoutParams instanceof t5) {
            t5Var = new t5(layoutParams);
            t5Var.a = ((t5) layoutParams).a;
        } else {
            t5Var = new t5(layoutParams);
        }
        if (t5Var.gravity <= 0) {
            t5Var.gravity = 16;
        }
        return t5Var;
    }
}
