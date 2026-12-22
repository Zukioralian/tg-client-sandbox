package org.telegram.ui.Opexgram;
import android.os.Build;
import java.util.Objects;
import java.util.Set;

public final class hm {
    public static final hm d;
    public final int a;
    public final int b;
    public final ek2 c;

    static {
        hm hmVar;
        if (Build.VERSION.SDK_INT >= 33) {
            dk2 dk2Var = new dk2(4);
            for (int i = 1; i <= 10; i++) {
                dk2Var.c(Integer.valueOf(et6.t(i)));
            }
            hmVar = new hm(2, dk2Var.g());
        } else {
            hmVar = new hm(2, 10);
        }
        d = hmVar;
    }

    public hm(int i, Set set) {
        this.a = i;
        ek2 q = ek2.q(set);
        this.c = q;
        tr6 it = q.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 = Math.max(i2, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm)) {
            return false;
        }
        hm hmVar = (hm) obj;
        return this.a == hmVar.a && this.b == hmVar.b && Objects.equals(this.c, hmVar.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        ek2 ek2Var = this.c;
        return i + (ek2Var == null ? 0 : ek2Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public hm(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
