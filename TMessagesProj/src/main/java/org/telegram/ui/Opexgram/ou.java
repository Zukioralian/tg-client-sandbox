package org.telegram.ui.Opexgram;

public final class ou extends pu {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ou(String str, String str2) {
        this(new mu(str, str2.toCharArray()));
    }

    private ou(mu muVar) {
        super(muVar, Character.valueOf('='));
        wy8.g(muVar.b.length == 64);
    }

    @Override // pu
    public final void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        wy8.n(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2] & 255) << 16) | ((bArr[i2 + 1] & 255) << 8);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            mu muVar = this.a;
            char[] cArr = muVar.b;
            char[] cArr2 = muVar.b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            a(i2, i - i2, sb, bArr);
        }
    }
}
