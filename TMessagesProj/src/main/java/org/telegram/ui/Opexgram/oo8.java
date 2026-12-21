package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class oo8 extends mp8 {
    public final long a;

    public oo8(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        mp8 mp8Var = (mp8) obj;
        if (zza() != mp8Var.zza()) {
            return zza() - mp8Var.zza();
        }
        long abs = Math.abs(this.a);
        long abs2 = Math.abs(((oo8) mp8Var).a);
        if (abs < abs2) {
            return -1;
        }
        return abs > abs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && oo8.class == obj.getClass() && this.a == ((oo8) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zza()), Long.valueOf(this.a)});
    }

    public final String toString() {
        return Long.toString(this.a);
    }

    @Override // mp8
    public final int zza() {
        return mp8.c(this.a >= 0 ? (byte) 0 : (byte) 32);
    }
}
