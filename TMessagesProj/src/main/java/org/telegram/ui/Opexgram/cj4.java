package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import java.nio.IntBuffer;

public final class cj4 {
    public int[] a;
    public int[] b;
    public IntBuffer c;
    public IntBuffer d;
    public int e;
    public int f;
    public int g;

    public final void a(Bitmap bitmap, int i) {
        int height = bitmap.getHeight() * bitmap.getWidth();
        boolean z = (this.a != null && i == this.g && bitmap.getWidth() == this.e && bitmap.getHeight() == this.f) ? false : true;
        int[] iArr = this.a;
        if (iArr == null || iArr.length < height) {
            int[] iArr2 = new int[height];
            this.a = iArr2;
            this.b = new int[height];
            this.c = IntBuffer.wrap(iArr2);
            this.d = IntBuffer.wrap(this.b);
        }
        this.g = i;
        this.e = bitmap.getWidth();
        this.f = bitmap.getHeight();
        this.c.rewind();
        if (z) {
            bitmap.copyPixelsToBuffer(this.c);
            return;
        }
        this.d.rewind();
        bitmap.copyPixelsToBuffer(this.d);
        for (int i2 = 0; i2 < height; i2++) {
            int i3 = this.a[i2];
            int i4 = this.b[i2];
            int i5 = 0;
            for (int i6 = 0; i6 < 32; i6 += 8) {
                int i7 = (i3 >>> i6) & 255;
                i5 |= (i7 + (xu0.m((i4 >>> i6) & 255, i7, 90, 128) >> 8)) << i6;
            }
            this.a[i2] = i5;
        }
        this.c.rewind();
        bitmap.copyPixelsFromBuffer(this.c);
    }
}
