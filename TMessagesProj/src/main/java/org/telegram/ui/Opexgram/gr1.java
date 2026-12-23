package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.SystemClock;

public final class gr1 extends hx4 {
    public final byte p;
    public final String r;
    public final int s;
    public final t02 t;
    public final int v;
    public final uk3 w;
    public final boolean x;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gr1(int i, Throwable th, int i2, String str, int i3, t02 t02Var, int i4, uk3 uk3Var, boolean z) {
        this(r0, th, i2, i, r5, r6, r7, i4, uk3Var, SystemClock.elapsedRealtime(), z);
        String str2;
        int i5;
        t02 t02Var2;
        String str3;
        String str4;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            t02Var2 = t02Var;
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            t02Var2 = t02Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            t02Var2 = t02Var;
            sb.append(t02Var2);
            sb.append(", format_supported=");
            String str5 = et6.a;
            if (i4 == 0) {
                str4 = "NO";
            } else if (i4 == 1) {
                str4 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i4 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i4 != 4) {
                    le6.d();
                    throw null;
                }
                str4 = "YES";
            }
            sb.append(str4);
            str3 = sb.toString();
        }
    }

    public final gr1 a(uk3 uk3Var) {
        String message = getMessage();
        String str = et6.a;
        return new gr1(message, getCause(), this.a, this.p, this.r, this.s, this.t, this.v, uk3Var, this.b, this.x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gr1(String str, Throwable th, int i, int i2, String str2, int i3, t02 t02Var, int i4, uk3 uk3Var, long j, boolean z) {
        super(str, th, i, j);
        Bundle bundle = Bundle.EMPTY;
        wy8.g(!z || i2 == 1);
        wy8.g(th != null || i2 == 3);
        this.p = (byte) i2;
        this.r = str2;
        this.s = i3;
        this.t = t02Var;
        this.v = i4;
        this.w = uk3Var;
        this.x = z;
    }

    public gr1(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
