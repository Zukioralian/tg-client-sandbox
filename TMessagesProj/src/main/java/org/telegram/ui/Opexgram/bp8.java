package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class bp8 extends mp8 {
    public final String a;

    public bp8(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        mp8 mp8Var = (mp8) obj;
        int zza = mp8Var.zza();
        int c = mp8.c((byte) 96);
        if (c != zza) {
            return c - mp8Var.zza();
        }
        String str = ((bp8) mp8Var).a;
        int length = str.length();
        String str2 = this.a;
        if (str2.length() == length) {
            return str2.compareTo(str);
        }
        return str2.length() - str.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bp8.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((bp8) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mp8.c((byte) 96)), this.a});
    }

    public final String toString() {
        return w80.m(new StringBuilder("\""), this.a, "\"");
    }

    @Override // mp8
    public final int zza() {
        return mp8.c((byte) 96);
    }
}
