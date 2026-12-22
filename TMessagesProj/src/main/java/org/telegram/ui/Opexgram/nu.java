package org.telegram.ui.Opexgram;
import org.scilab.forge.jlatexmath.FontInfo;

public final class nu extends pu {
    public final char[] e;

    public nu(mu muVar) {
        super(muVar, (Character) null);
        this.e = new char[t90.AUDIO_CONTENT_BUFFER_SIZE];
        char[] cArr = muVar.b;
        wy8.g(cArr.length == 16);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.e;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | FontInfo.NUMBER_OF_CHAR_CODES] = cArr[i & 15];
        }
    }

    @Override // pu
    public final void b(StringBuilder sb, byte[] bArr, int i) {
        wy8.n(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.e;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | FontInfo.NUMBER_OF_CHAR_CODES]);
        }
    }
}
