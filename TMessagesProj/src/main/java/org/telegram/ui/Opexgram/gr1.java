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

    public gr1(int i, Throwable th, int i2, String str, int i3, t02 t02Var, int i4, uk3 uk3Var, boolean z) {
        this(createMessage(i, str, i3, t02Var, i4), th, i2, i, str, i3, t02Var, i4, uk3Var, SystemClock.elapsedRealtime(), z);
    }

    private static String createMessage(int type, String rendererName, int rendererIndex, t02 format, int formatSupport) {
        if (type == 0) {
            return "Source error";
        }
        if (type != 1) {
            return type == 3 ? "Remote error" : "Unexpected runtime error";
        }
        StringBuilder message = new StringBuilder();
        message.append(rendererName);
        message.append(" error, index=");
        message.append(rendererIndex);
        message.append(", format=");
        message.append(format);
        message.append(", format_supported=");
        String unused = et6.a;
        String support;
        switch (formatSupport) {
            case 0:
                support = "NO";
                break;
            case 1:
                support = "NO_UNSUPPORTED_SUBTYPE";
                break;
            case 2:
                support = "NO_UNSUPPORTED_DRM";
                break;
            case 3:
                support = "NO_EXCEEDS_CAPABILITIES";
                break;
            case 4:
                support = "YES";
                break;
            default:
                le6.d();
                throw null;
        }
        message.append(support);
        return message.toString();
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
