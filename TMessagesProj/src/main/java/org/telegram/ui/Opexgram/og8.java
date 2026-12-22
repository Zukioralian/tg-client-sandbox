package org.telegram.ui.Opexgram;
import org.scilab.forge.jlatexmath.FontInfo;

public final class og8 extends fh8 {
    public final char[] e;

    public og8(ig8 ig8Var) {
        super(ig8Var, (Character) null);
        this.e = new char[t90.AUDIO_CONTENT_BUFFER_SIZE];
        if (ig8Var.b.length != 16) {
            eu4.f();
            throw null;
        }
        for (int i = 0; i < 256; i++) {
            char[] cArr = this.e;
            char[] cArr2 = ig8Var.b;
            cArr[i] = cArr2[i >>> 4];
            cArr[i | FontInfo.NUMBER_OF_CHAR_CODES] = cArr2[i & 15];
        }
    }

    @Override // fh8
    public final void a(StringBuilder sb, byte[] bArr, int i) {
        d59.b(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.e;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | FontInfo.NUMBER_OF_CHAR_CODES]);
        }
    }
}
