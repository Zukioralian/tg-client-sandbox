package org.telegram.ui.Opexgram;

public final class ew5 {
    public static final ew5 c = new ew5(-1, -1);
    public final int a;
    public final int b;

    static {
        new ew5(0, 0);
        String str = et6.a;
    }

    public ew5(int i, int i2) {
        wy8.g((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof ew5) {
            ew5 ew5Var = (ew5) obj;
            if (this.a == ew5Var.a && this.b == ew5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return this.b ^ ((i << 16) | (i >>> 16));
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
