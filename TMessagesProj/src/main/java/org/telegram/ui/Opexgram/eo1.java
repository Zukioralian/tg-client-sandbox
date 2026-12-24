package org.telegram.ui.Opexgram;
import android.media.VolumeProvider;
import android.os.Build;

public final class eo1 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public eo1(di diVar, int i, int i2, int i3, String str) {
        this.f = diVar;
        this.a = (byte) (i);
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        av3 av3Var = (av3) ((av3) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a == 2) {
            if (av3Var != null) {
                this.e = av3Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                av3 av3Var2 = (av3) this.e;
                if (av3Var2.b != null) {
                    i3 = 3;
                    if (this.c != 1) {
                        this.f = av3Var2;
                        c();
                    } else if (d()) {
                        this.f = (av3) this.e;
                        c();
                    } else {
                        c();
                    }
                } else {
                    c();
                }
            }
            i2 = i3;
        } else if (av3Var == null) {
            c();
        } else {
            this.a = (byte) 2;
            this.e = av3Var;
            this.c = 1;
            i2 = i3;
        }
        this.b = i;
        return i2;
    }

    public final VolumeProvider b() {
        eo1 eo1Var;
        if (((VolumeProvider) this.e) != null) {
            eo1Var = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            eo1Var = this;
            eo1Var.e = new wz6(eo1Var, this.a, this.b, this.c, (String) this.d);
        } else {
            eo1Var = this;
            eo1Var.e = new xz6(eo1Var, eo1Var.a, eo1Var.b, eo1Var.c);
        }
        return (VolumeProvider) eo1Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (av3) this.d;
        this.c = 0;
    }

    public final boolean d() {
        wu3 b = ((av3) this.e).b.b();
        int a = b.a(6);
        return !(a == 0 || b.b.get(a + b.a) == 0) || this.b == 65039;
    }

    public eo1(av3 av3Var) {
        this.a = (byte) 1;
        this.d = av3Var;
        this.e = av3Var;
    }
}
