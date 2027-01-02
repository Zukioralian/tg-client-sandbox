package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.io.IOException;
import java.math.RoundingMode;

public class fh8 {
    public static final og8 d;
    public final ig8 a;
    public final Character b;
    public volatile fh8 c;

    static {
        new ug8("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new ug8("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new fh8("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new fh8("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new og8(new ig8("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public fh8(ig8 ig8Var, Character ch) {
        this.a = ig8Var;
        if (ch != null) {
            byte[] bArr = ig8Var.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                bq2.j(e59.a("Padding character %s was already in alphabet", ch));
                throw null;
            }
        }
        this.b = ch;
    }

    public void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        d59.b(0, i, bArr.length);
        while (i2 < i) {
            ig8 ig8Var = this.a;
            b(i2, Math.min(ig8Var.f, i - i2), sb, bArr);
            i2 += ig8Var.f;
        }
    }

    public final void b(int i, int i2, StringBuilder sb, byte[] bArr) {
        d59.b(i, i + i2, bArr.length);
        ig8 ig8Var = this.a;
        int i3 = ig8Var.f;
        int i4 = ig8Var.d;
        if (i2 > i3) {
            eu4.f();
            return;
        }
        int i5 = 0;
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = (i2 + 1) << 3;
        while (i5 < (i2 << 3)) {
            sb.append(ig8Var.b[((int) (j >>> ((i7 - i4) - i5))) & ig8Var.c]);
            i5 += i4;
        }
        if (this.b != null) {
            while (i5 < (ig8Var.f << 3)) {
                sb.append('=');
                i5 += i4;
            }
        }
    }

    public final String c(int i, byte[] bArr) {
        d59.b(0, i, bArr.length);
        ig8 ig8Var = this.a;
        int i2 = ig8Var.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(ig8Var.e * h89.a(i, i2));
        try { if (false) OpexgramThrow.declare(IOException.class);
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            gk3.d(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fh8) {
            fh8 fh8Var = (fh8) obj;
            if (this.a.equals(fh8Var.a) && Objects.equals(this.b, fh8Var.b)) {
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
        ig8 ig8Var = this.a;
        sb.append(ig8Var);
        if (8 % ig8Var.d != 0) {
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

    public fh8(String str, String str2) {
        this(new ig8(str, str2.toCharArray()), (Character) '=');
    }
}
