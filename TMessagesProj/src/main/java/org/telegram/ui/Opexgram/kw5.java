package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Locale;

public final class kw5 {
    public final long a;
    public final long b;
    public final int c;

    public kw5(long j, long j2, int i) {
        wy8.g(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kw5.class == obj.getClass()) {
            kw5 kw5Var = (kw5) obj;
            if (this.a == kw5Var.a && this.b == kw5Var.b && this.c == kw5Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c)});
    }

    public final String toString() {
        String str = et6.a;
        Locale locale = Locale.US;
        StringBuilder k = yz4.k(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        k.append(this.b);
        k.append(", speedDivisor=");
        k.append(this.c);
        return k.toString();
    }
}
