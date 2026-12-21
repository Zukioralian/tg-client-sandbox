package org.telegram.ui.Opexgram;
import android.util.Base64;
import java.util.Arrays;

public final class zr {
    public final String a;
    public final byte[] b;
    public final o05 c;

    public zr(String str, byte[] bArr, o05 o05Var) {
        this.a = str;
        this.b = bArr;
        this.c = o05Var;
    }

    public static di a() {
        di diVar = new di((byte) 5, false);
        diVar.d = o05.a;
        return diVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zr) {
            zr zrVar = (zr) obj;
            if (this.a.equals(zrVar.a) && Arrays.equals(this.b, zrVar.b) && this.c.equals(zrVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.b;
        String encodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return w80.m(sb, encodeToString, ")");
    }
}
