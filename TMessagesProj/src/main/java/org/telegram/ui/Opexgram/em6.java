package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class em6 {
    public final byte a;
    public final byte[] b;
    public final int c;
    public final int d;

    /* JADX WARN: Multi-variable type inference failed */
    public em6(int i, int i2, int i3, byte[] bArr) {
        this.a = (byte) i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || em6.class != obj.getClass()) {
            return false;
        }
        em6 em6Var = (em6) obj;
        return this.a == em6Var.a && this.c == em6Var.c && this.d == em6Var.d && Arrays.equals(this.b, em6Var.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
