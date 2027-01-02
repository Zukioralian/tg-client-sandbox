package org.telegram.ui.Opexgram;

import java.nio.ByteBuffer;
import org.scilab.forge.jlatexmath.FontInfo;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class sx {
    public final ByteBuffer a;
    public final int b;
    public int c;

    public sx(ByteBuffer byteBuffer, byte b) {
        switch (b) {
            case 1:
                this.c = 0;
                this.a = byteBuffer;
                this.b = byteBuffer.position();
                break;
            default:
                this.a = byteBuffer;
                this.b = byteBuffer.position();
                break;
        }
    }

    public final int a(int i) {
        int a;
        int i2 = this.c / 8;
        int i3 = this.b;
        ByteBuffer byteBuffer = this.a;
        int i4 = byteBuffer.get(i2 + i3);
        if (i4 < 0) {
            i4 += FontInfo.NUMBER_OF_CHAR_CODES;
        }
        int i5 = this.c;
        int i6 = 8 - (i5 % 8);
        if (i <= i6) {
            a = ((i4 << (i5 % 8)) & 255) >> ((i6 - i) + (i5 % 8));
            this.c = i5 + i;
        } else {
            int i7 = i - i6;
            a = (a(i6) << i7) + a(i7);
        }
        byteBuffer.position(i3 + ((int) Math.ceil(this.c / 8.0d)));
        return a;
    }

    public final boolean b() {
        return a(1) == 1;
    }

    public final void c(int i, int i2) {
        int i3 = this.c;
        int i4 = 8 - (i3 % 8);
        int i5 = this.b;
        ByteBuffer byteBuffer = this.a;
        if (i2 <= i4) {
            int i6 = byteBuffer.get((i3 / 8) + i5);
            if (i6 < 0) {
                i6 += FontInfo.NUMBER_OF_CHAR_CODES;
            }
            int i7 = i6 + (i << (i4 - i2));
            int i8 = (this.c / 8) + i5;
            if (i7 > 127) {
                i7 -= 256;
            }
            byteBuffer.put(i8, (byte) i7);
            this.c += i2;
        } else {
            int i9 = i2 - i4;
            c(i >> i9, i4);
            c(i & ((1 << i9) - 1), i9);
        }
        int i10 = this.c;
        byteBuffer.position((i10 / 8) + i5 + (i10 % 8 <= 0 ? 0 : 1));
    }
}
