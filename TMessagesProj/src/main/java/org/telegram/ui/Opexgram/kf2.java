package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class kf2 {
    public final String a;
    public final byte b;
    public final double c;
    public final String d;

    /* JADX WARN: Multi-variable type inference failed */
    public kf2(int i, String str, String str2) {
        boolean z = true;
        if (i == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z = false;
        }
        wy8.p(z);
        this.a = str;
        this.b = (byte) (i);
        this.d = str2;
        this.c = 0.0d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kf2)) {
            return false;
        }
        kf2 kf2Var = (kf2) obj;
        return this.b == kf2Var.b && Double.compare(this.c, kf2Var.c) == 0 && this.a.equals(kf2Var.a) && Objects.equals(this.d, kf2Var.d);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, Integer.valueOf(this.b), Double.valueOf(this.c), this.d});
    }

    public kf2(String str, double d) {
        this.a = str;
        this.b = (byte) 2;
        this.c = d;
        this.d = null;
    }
}
