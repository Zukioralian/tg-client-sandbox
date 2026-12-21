package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.HashSet;

public final class mr5 {
    public static final mr5 b = new mr5(new HashSet());
    public static final String c;
    public final ek2 a;

    static {
        String str = et6.a;
        c = "0";
    }

    public mr5(HashSet hashSet) {
        this.a = ek2.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mr5) {
            return this.a.equals(((mr5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a});
    }
}
