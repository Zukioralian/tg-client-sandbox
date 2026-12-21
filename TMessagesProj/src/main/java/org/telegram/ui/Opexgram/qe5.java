package org.telegram.ui.Opexgram;

public abstract class qe5 {
    public final float a;
    public final float b;

    public qe5(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(qe5 qe5Var, qe5 qe5Var2) {
        return cv8.a(qe5Var.a, qe5Var.b, qe5Var2.a, qe5Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qe5) {
            qe5 qe5Var = (qe5) obj;
            if (this.a == qe5Var.a && this.b == qe5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) + (Float.floatToIntBits(this.a) * 31);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
