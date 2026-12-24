package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class ew0 implements t21, Serializable {
    public final t21 a;
    public final r21 b;

    public ew0(r21 r21Var, t21 t21Var) {
        t21Var.getClass();
        this.a = t21Var;
        this.b = r21Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof ew0) {
            ew0 ew0Var = (ew0) obj;
            int i = 2;
            ew0 ew0Var2 = ew0Var;
            int i2 = 2;
            while (true) {
                t21 t21Var = ew0Var2.a;
                ew0Var2 = t21Var instanceof ew0 ? (ew0) t21Var : null;
                if (ew0Var2 == null) {
                    break;
                }
                i2++;
            }
            ew0 ew0Var3 = this;
            while (true) {
                t21 t21Var2 = ew0Var3.a;
                ew0Var3 = t21Var2 instanceof ew0 ? (ew0) t21Var2 : null;
                if (ew0Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                ew0 cur = this;
                while (true) {
                    r21 r21Var = cur.b;
                    if (!em2.a(ew0Var.get(r21Var.getKey()), r21Var)) {
                        z = false;
                        break;
                    }
                    t21 t21Var3 = cur.a;
                    if (!(t21Var3 instanceof ew0)) {
                        t21Var3.getClass();
                        r21 r21Var2 = (r21) t21Var3;
                        z = em2.a(ew0Var.get(r21Var2.getKey()), r21Var2);
                        break;
                    }
                    cur = (ew0) t21Var3;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // t21
    public final Object fold(Object obj, j42 j42Var) {
        return j42Var.invoke(this.a.fold(obj, j42Var), this.b);
    }

    @Override // t21
    public final r21 get(s21 s21Var) {
        s21Var.getClass();
        ew0 cur = this;
        while (true) {
            r21 r21Var = cur.b.get(s21Var);
            if (r21Var != null) {
                return r21Var;
            }
            t21 t21Var = cur.a;
            if (!(t21Var instanceof ew0)) {
                return t21Var.get(s21Var);
            }
            cur = (ew0) t21Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // t21
    public final t21 minusKey(s21 s21Var) {
        s21Var.getClass();
        r21 r21Var = this.b;
        r21 r21Var2 = r21Var.get(s21Var);
        t21 t21Var = this.a;
        if (r21Var2 != null) {
            return t21Var;
        }
        t21 minusKey = t21Var.minusKey(s21Var);
        return minusKey == t21Var ? this : minusKey == zo1.a ? r21Var : new ew0(r21Var, minusKey);
    }

    @Override // t21
    public final t21 plus(t21 t21Var) {
        t21Var.getClass();
        return t21Var == zo1.a ? this : (t21) t21Var.fold(this, new dw0((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new dw0((byte) 0))) + ']';
    }
}
