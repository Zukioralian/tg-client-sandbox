package org.telegram.ui.Opexgram;

public abstract class w21 extends a1 implements r21 {
    public static final v21 b = new v21(su0.b, new u21());

    public w21() {
        super(su0.b);
    }

    public void c(t21 t21Var, Runnable runnable) {
        pc1.d.c(t21Var, runnable);
    }

    public boolean d(t21 t21Var) {
        return !(this instanceof zq6);
    }

    public w21 e(int i) {
        qt8.a(i);
        return new cv2(this, i);
    }

    @Override // a1, t21
    public final r21 get(s21 s21Var) {
        r21 r21Var;
        s21Var.getClass();
        if (!(s21Var instanceof v21)) {
            if (su0.b == s21Var) {
                return this;
            }
            return null;
        }
        v21 v21Var = (v21) s21Var;
        s21 s21Var2 = this.a;
        if ((s21Var2 == v21Var || v21Var.b == s21Var2) && (r21Var = (r21) v21Var.a.invoke(this)) != null) {
            return r21Var;
        }
        return null;
    }

    @Override // a1, t21
    public final t21 minusKey(s21 s21Var) {
        s21Var.getClass();
        if (s21Var instanceof v21) {
            v21 v21Var = (v21) s21Var;
            s21 s21Var2 = this.a;
            if (s21Var2 != v21Var && v21Var.b != s21Var2) {
                return this;
            }
            if (((r21) v21Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (su0.b != s21Var) {
            return this;
        }
        return zo1.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + ea1.a(this);
    }
}
