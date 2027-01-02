package org.telegram.ui.Opexgram;

public final class ea6 extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String formatMsg(int i, int i2) {
        if (i == 0) {
            return nv1.j(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            return nv1.j(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            return nv1.j(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            return nv1.j(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                le6.d();
                throw null;
            }
            return nv1.j(i2, "Player stuck suppressed for ", " ms");
        }
    }

    public ea6(int i, int i2) {
        super(formatMsg(i, i2));
        this.a = (byte) (i);
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ea6.class != obj.getClass()) {
            return false;
        }
        ea6 ea6Var = (ea6) obj;
        return this.a == ea6Var.a && this.b == ea6Var.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
