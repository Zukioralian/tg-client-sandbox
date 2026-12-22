package org.telegram.ui.Opexgram;
import java.util.Objects;

public class pu {
    public static final nu d;
    public final mu a;
    public final Character b;
    public volatile pu c;

    static {
        new ou("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new ou("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new pu("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new pu("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new nu(new mu("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public pu(mu muVar, Character ch) {
        boolean z;
        muVar.getClass();
        this.a = muVar;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = muVar.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                wy8.h(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        wy8.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        wy8.n(i, i + i2, bArr.length);
        mu muVar = this.a;
        int i3 = muVar.f;
        int i4 = muVar.d;
        int i5 = 0;
        wy8.g(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) << 3) - i4;
        while (i5 < (i2 << 3)) {
            sb.append(muVar.b[((int) (j >>> (i7 - i5))) & muVar.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < (muVar.f << 3)) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        wy8.n(0, i, bArr.length);
        while (i2 < i) {
            mu muVar = this.a;
            a(i2, Math.min(muVar.f, i - i2), sb, bArr);
            i2 += muVar.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pu) {
            pu puVar = (pu) obj;
            if (this.a.equals(puVar.a) && Objects.equals(this.b, puVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ Objects.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        mu muVar = this.a;
        sb.append(muVar);
        if (8 % muVar.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public pu(String str, String str2) {
        this(new mu(str, str2.toCharArray()), (Character) '=');
    }
}
