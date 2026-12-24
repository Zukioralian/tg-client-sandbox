package org.telegram.ui.Opexgram;

public final class ug8 extends fh8 {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ug8(String str, String str2) {
        super(new ig8(str, str2.toCharArray()), (Character) '=');
        char[] charArray = str2.toCharArray();
        if (charArray.length == 64) {
            return;
        }
        eu4.f();
        throw null;
    }

    @Override // fh8
    public final void a(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        d59.b(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = ((bArr[i2] & 255) << 16) | ((bArr[i2 + 1] & 255) << 8) | (bArr[i2 + 2] & 255);
            ig8 ig8Var = this.a;
            char[] cArr = ig8Var.b;
            char[] cArr2 = ig8Var.b;
            sb.append(cArr[i4 >>> 18]);
            sb.append(cArr2[(i4 >>> 12) & 63]);
            sb.append(cArr2[(i4 >>> 6) & 63]);
            sb.append(cArr2[i4 & 63]);
            i2 += 3;
        }
        if (i2 < i) {
            b(i2, i - i2, sb, bArr);
        }
    }
}
