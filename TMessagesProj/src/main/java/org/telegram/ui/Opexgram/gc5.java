package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class gc5 {
    public final cc5 a;
    public final int b;
    public final cc5 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public gc5(cc5 cc5Var, cc5 cc5Var2, int i) {
        this.a = cc5Var;
        this.b = i;
        this.c = cc5Var2;
    }

    public static boolean j(cc5 cc5Var) {
        return cc5Var.getState() != 0;
    }

    public static void n(cc5 cc5Var, long j) {
        cc5Var.setCurrentStreamFinal();
        if (cc5Var instanceof me6) {
            me6 me6Var = (me6) cc5Var;
            wy8.p(me6Var.isCurrentStreamFinal());
            me6Var.E = j;
        }
    }

    public final void a(cc5 cc5Var, ed1 ed1Var) {
        wy8.p(this.a == cc5Var || this.c == cc5Var);
        if (j(cc5Var)) {
            if (cc5Var == ((cc5) ed1Var.e)) {
                ed1Var.f = null;
                ed1Var.e = null;
                ed1Var.a = true;
            }
            if (cc5Var.getState() == 2) {
                cc5Var.stop();
            }
            cc5Var.disable();
        }
    }

    public final int b() {
        boolean j = j(this.a);
        cc5 cc5Var = this.c;
        return (j ? 1 : 0) + ((cc5Var == null || !j(cc5Var)) ? 0 : 1);
    }

    public final cc5 c(se3 se3Var) {
        if (se3Var == null) {
            return null;
        }
        ij5[] ij5VarArr = se3Var.c;
        int i = this.b;
        if (ij5VarArr[i] == null) {
            return null;
        }
        cc5 cc5Var = this.a;
        if (cc5Var.getStream() == ij5VarArr[i]) {
            return cc5Var;
        }
        cc5 cc5Var2 = this.c;
        if (cc5Var2 == null || cc5Var2.getStream() != ij5VarArr[i]) {
            return null;
        }
        return cc5Var2;
    }

    public final boolean d(se3 se3Var, cc5 cc5Var) {
        if (cc5Var == null) {
            return true;
        }
        ij5[] ij5VarArr = se3Var.c;
        int i = this.b;
        ij5 ij5Var = ij5VarArr[i];
        if (cc5Var.getStream() == null) {
            return true;
        }
        if (cc5Var.getStream() == ij5Var) {
            if (ij5Var == null || cc5Var.hasReadStreamToEnd()) {
                return true;
            }
            se3 se3Var2 = se3Var.m;
            if (se3Var.g.f && se3Var2 != null && se3Var2.e && ((cc5Var instanceof me6) || (cc5Var instanceof zu3) || cc5Var.getReadingPositionUs() >= se3Var2.e())) {
                return true;
            }
        }
        do {
            se3Var = se3Var.m;
            if (se3Var == null) {
                return false;
            }
        } while (!Objects.equals(se3Var.c[i], cc5Var.getStream()));
        return true;
    }

    public final boolean e() {
        cc5 cc5Var = this.a;
        boolean isEnded = j(cc5Var) ? cc5Var.isEnded() : true;
        cc5 cc5Var2 = this.c;
        return (cc5Var2 == null || cc5Var2.getState() == 0) ? isEnded : isEnded & cc5Var2.isEnded();
    }

    public final boolean f() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean g(se3 se3Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && c(se3Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && c(se3Var) == this.c);
    }

    public final boolean h(se3 se3Var) {
        return c(se3Var) != null;
    }

    public final boolean i() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return j(this.a);
        }
        cc5 cc5Var = this.c;
        cc5Var.getClass();
        return cc5Var.getState() != 0;
    }

    public final void k(boolean z) {
        if (z) {
            if (this.e) {
                this.a.reset();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            cc5 cc5Var = this.c;
            cc5Var.getClass();
            cc5Var.reset();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int l(cc5 cc5Var, se3 se3Var, lm6 lm6Var, ed1 ed1Var) {
        cc5 cc5Var2;
        byte b;
        byte b2;
        ij5[] ij5VarArr = se3Var.c;
        if (cc5Var == null || cc5Var.getState() == 0 || (cc5Var == (cc5Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (cc5Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        ij5 stream = cc5Var.getStream();
        int i = this.b;
        Object[] objArr = stream != ij5VarArr[i];
        boolean d = lm6Var.d(i);
        if (!d || objArr != false) {
            if (!cc5Var.isCurrentStreamFinal()) {
                is1 is1Var = ((is1[]) lm6Var.d)[i];
                int length = is1Var != null ? is1Var.length() : 0;
                t02[] t02VarArr = new t02[length];
                for (int i2 = 0; i2 < length; i2++) {
                    is1Var.getClass();
                    t02VarArr[i2] = is1Var.i(i2);
                }
                ij5 ij5Var = ij5VarArr[i];
                ij5Var.getClass();
                cc5Var.replaceStream(t02VarArr, ij5Var, se3Var.e(), se3Var.p, se3Var.g.a);
                return 3;
            }
            if (!cc5Var.isEnded()) {
                return 0;
            }
            a(cc5Var, ed1Var);
            if (!d || f()) {
                k(cc5Var == cc5Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void m() {
        if (!j(this.a)) {
            k(true);
        }
        cc5 cc5Var = this.c;
        if (cc5Var == null || cc5Var.getState() != 0) {
            return;
        }
        k(false);
    }

    public final void o() {
        cc5 cc5Var = this.a;
        if (cc5Var.getState() == 1 && this.d != 5) {
            cc5Var.start();
            return;
        }
        cc5 cc5Var2 = this.c;
        if (cc5Var2 == null || cc5Var2.getState() != 1 || this.d == 4) {
            return;
        }
        cc5Var2.start();
    }
}
