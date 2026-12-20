package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

public final class ed0 implements x42 {
    public final t21 a;
    public final int b;
    public final j40 c;
    public final bz1 d;

    public ed0(bz1 bz1Var, t21 t21Var, int i, j40 j40Var) {
        this.a = t21Var;
        this.b = i;
        this.c = j40Var;
        this.d = bz1Var;
    }

    public final String a() {
        ArrayList arrayList = new ArrayList(4);
        zo1 zo1Var = zo1.a;
        t21 t21Var = this.a;
        if (t21Var != zo1Var) {
            arrayList.add("context=" + t21Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        j40 j40Var = j40.a;
        j40 j40Var2 = this.c;
        if (j40Var2 != j40Var) {
            arrayList.add("onBufferOverflow=" + j40Var2);
        }
        return getClass().getSimpleName() + '[' + ov0.e(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // bz1
    public final Object g(cz1 cz1Var, j21 j21Var) {
        int i = this.b;
        byte b = 0;
        c31 c31Var = c31.a;
        j21 j21Var2 = null;
        kr6 kr6Var = kr6.a;
        if (i == -3) {
            t21 context = j21Var.getContext();
            Boolean bool = Boolean.FALSE;
            dw0 dw0Var = new dw0((byte) 2);
            t21 t21Var = this.a;
            t21 plus = !((Boolean) t21Var.fold(bool, dw0Var)).booleanValue() ? context.plus(t21Var) : w08.a(context, t21Var, false);
            if (em2.a(plus, context)) {
                Object g = this.d.g(cz1Var, j21Var);
                if (g != c31Var) {
                    g = kr6Var;
                }
                if (g == c31Var) {
                    return g;
                }
            } else {
                su0 su0Var = su0.b;
                if (em2.a(plus.get(su0Var), context.get(su0Var))) {
                    t21 context2 = j21Var.getContext();
                    if (!(cz1Var instanceof wq5)) {
                        cz1Var = new jz1(cz1Var, context2);
                    }
                    Object a = jy7.a(plus, cz1Var, qm7.b(plus), new dd0(this, null, (byte) 1), j21Var);
                    if (a == c31Var) {
                        return a;
                    }
                }
            }
        }
        Object b2 = i18.b(new cd0(cz1Var, this, j21Var2, b), j21Var);
        if (b2 != c31Var) {
            b2 = kr6Var;
        }
        return b2 == c31Var ? b2 : kr6Var;
    }

    @Override // x42
    public final bz1 k(int i, j40 j40Var) {
        t21 t21Var = this.a;
        t21Var.getClass();
        j40 j40Var2 = j40.a;
        j40 j40Var3 = this.c;
        int i2 = this.b;
        if (j40Var == j40Var2) {
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                        }
                    }
                }
                i = i2;
            }
            j40Var = j40Var3;
        }
        return (t21Var.equals(t21Var) && i == i2 && j40Var == j40Var3) ? this : new ed0(this.d, t21Var, i, j40Var);
    }

    public final String toString() {
        return this.d + " -> " + a();
    }
}
