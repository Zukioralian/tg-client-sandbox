package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class wn8 extends mp8 {
    public final boolean a;

    public wn8(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        mp8 mp8Var = (mp8) obj;
        int zza = mp8Var.zza();
        int c = mp8.c((byte) -32);
        if (c != zza) {
            return c - mp8Var.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((wn8) mp8Var).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && wn8.class == obj.getClass() && this.a == ((wn8) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mp8.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // mp8
    public final int zza() {
        return mp8.c((byte) -32);
    }
}
