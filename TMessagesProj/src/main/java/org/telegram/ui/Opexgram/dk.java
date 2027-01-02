package org.telegram.ui.Opexgram;

import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Arrays;

public final class dk implements Closeable {
    public final BufferedOutputStream a;
    public int c;
    public double d;
    public int e;
    public int h;
    public int l;
    public final byte[] b = new byte[8192];
    public float[] f = new float[8192];

    public dk(File file) {
        try {
        this.a = new BufferedOutputStream(new FileOutputStream(file), 8192);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void a(float f) {
        try {
        if (f > 1.0f || f < -1.0f) {
            f = f > 1.0f ? 1.0f : -1.0f;
        }
        int round = Math.round(32767.0f * f);
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        byte[] bArr = this.b;
        bArr[i] = (byte) round;
        int i3 = i + 2;
        this.c = i3;
        bArr[i2] = (byte) (round >> 8);
        if (i3 == bArr.length) {
            this.a.write(bArr, 0, i3);
            this.c = 0;
        }
        this.d += (double) (f * f);
        int i4 = this.e + 1;
        this.e = i4;
        if (i4 == 160) {
            int i5 = this.h;
            float[] fArr = this.f;
            if (i5 == fArr.length) {
                fArr = Arrays.copyOf(fArr, i5 << 1);
                this.f = fArr;
            }
            int i6 = this.h;
            this.h = i6 + 1;
            fArr[i6] = (float) Math.sqrt(this.d / 160.0d);
            this.d = 0.0d;
            this.e = 0;
        }
        this.l++;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override
    public final void close() {
        try {
        this.a.close();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
