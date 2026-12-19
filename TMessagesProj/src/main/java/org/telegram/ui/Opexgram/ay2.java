package org.telegram.ui.Opexgram;

public abstract class ay2 {
    public final q44 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ by2 d;

    public ay2(by2 by2Var, q44 q44Var) {
        this.d = by2Var;
        this.a = q44Var;
    }

    public final void a(boolean z) {
        if (z != this.b) {
            this.b = z;
            int i = z ? 1 : -1;
            by2 by2Var = this.d;
            int i2 = by2Var.c;
            by2Var.c = i + i2;
            if (!by2Var.d) {
                by2Var.d = true;
                while (true) {
                    try {
                        int i3 = by2Var.c;
                        if (i2 == i3) {
                            break;
                        }
                        boolean z2 = i2 == 0 && i3 > 0;
                        boolean z3 = i2 > 0 && i3 == 0;
                        if (z2) {
                            by2Var.e();
                        } else if (z3) {
                            by2Var.f();
                        }
                        i2 = i3;
                    } finally {
                        by2Var.d = false;
                    }
                }
            }
            if (this.b) {
                by2Var.c(this);
            }
        }
    }

    public boolean d(qu2 qu2Var) {
        return false;
    }

    public boolean e() {
        return true;
    }

    public void c() {
    }
}
