package org.telegram.ui.Opexgram;
import android.os.Bundle;

public final class td3 {
    public static final td3 f = new td3(new sd3());
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;

    static {
        String str = et6.a;
        g = "0";
        h = "1";
        i = "2";
        j = "3";
        k = "4";
    }

    public td3(sd3 sd3Var) {
        long j2 = sd3Var.a;
        long j3 = sd3Var.b;
        long j4 = sd3Var.c;
        float f2 = sd3Var.d;
        float f3 = sd3Var.e;
        this.a = j2;
        this.b = j3;
        this.c = j4;
        this.d = f2;
        this.e = f3;
    }

    public final sd3 a() {
        sd3 sd3Var = new sd3();
        sd3Var.a = this.a;
        sd3Var.b = this.b;
        sd3Var.c = this.c;
        sd3Var.d = this.d;
        sd3Var.e = this.e;
        return sd3Var;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        td3 td3Var = f;
        long j2 = td3Var.a;
        long j3 = this.a;
        if (j3 != j2) {
            bundle.putLong(g, j3);
        }
        long j4 = td3Var.b;
        long j5 = this.b;
        if (j5 != j4) {
            bundle.putLong(h, j5);
        }
        long j6 = td3Var.c;
        long j7 = this.c;
        if (j7 != j6) {
            bundle.putLong(i, j7);
        }
        float f2 = td3Var.d;
        float f3 = this.d;
        if (f3 != f2) {
            bundle.putFloat(j, f3);
        }
        float f4 = td3Var.e;
        float f5 = this.e;
        if (f5 != f4) {
            bundle.putFloat(k, f5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td3)) {
            return false;
        }
        td3 td3Var = (td3) obj;
        return this.a == td3Var.a && this.b == td3Var.b && this.c == td3Var.c && this.d == td3Var.d && this.e == td3Var.e;
    }

    public final int hashCode() {
        long j2 = this.a;
        long j3 = this.b;
        int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.c;
        int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        float f2 = this.d;
        int floatToIntBits = (i3 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.e;
        return floatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }
}
