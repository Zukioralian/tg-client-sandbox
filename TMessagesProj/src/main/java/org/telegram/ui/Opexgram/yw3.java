package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class yw3 implements su3 {
    public final float a;
    public final xw3 b;
    public final xw3 c;

    public yw3(float f, xw3 xw3Var, xw3 xw3Var2) {
        this.a = f;
        this.b = xw3Var;
        this.c = xw3Var2;
    }

    @Override // su3
    public final t02 a() {
        return null;
    }

    @Override // su3
    public final void b(fe3 fe3Var) {
    }

    @Override // su3
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yw3)) {
            return false;
        }
        yw3 yw3Var = (yw3) obj;
        return Float.compare(this.a, yw3Var.a) == 0 && Objects.equals(this.b, yw3Var.b) && Objects.equals(this.c, yw3Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        xw3 xw3Var = this.b;
        int hashCode = (floatToIntBits + (xw3Var != null ? xw3Var.hashCode() : 0)) * 31;
        xw3 xw3Var2 = this.c;
        return hashCode + (xw3Var2 != null ? xw3Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }
}
