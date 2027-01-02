package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class dt1 extends x41 {
    public final ni3 b;
    public final yk7 c;
    public final Object d;
    public boolean e;

    public dt1(yk7 yk7Var) {
        super((byte) 1);
        this.b = new ni3((byte) 4);
        this.d = new Object();
        this.e = true;
        this.c = yk7Var;
    }

    @Override // org.telegram.ui.Opexgram.x41
    public final void c() {
        super.c();
        synchronized (this.d) {
            if (this.e) {
                this.c.l();
                this.e = false;
            }
        }
    }

    public final void finalize() {
        try {
        try {
            synchronized (this.d) {
                if (this.e) {
                    Log.w("FaceDetector", "FaceDetector was not released with FaceDetector.release()");
                    c();
                }
            }
        } finally {
            super.finalize();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final SparseArray g(di diVar) {
        ByteBuffer C;
        bt1[] n;
        Bitmap bitmap = (Bitmap) diVar.d;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = width * height;
            C = ByteBuffer.allocateDirect(((((height + 1) / 2) * ((width + 1) / 2)) << 1) + i);
            int i2 = i;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 % width;
                int i5 = i3 / width;
                int pixel = bitmap.getPixel(i4, i5);
                float red = Color.red(pixel);
                float green = Color.green(pixel);
                float blue = Color.blue(pixel);
                C.put(i3, (byte) ((0.114f * blue) + (0.587f * green) + (0.299f * red)));
                if (i5 % 2 == 0 && i4 % 2 == 0) {
                    float B = xu0.B(blue, 0.5f, ((-0.331f) * green) + ((-0.169f) * red), 128.0f);
                    float B2 = xu0.B(blue, -0.081f, (green * (-0.419f)) + (red * 0.5f), 128.0f);
                    int i6 = i2 + 1;
                    C.put(i2, (byte) B);
                    i2 += 2;
                    C.put(i6, (byte) B2);
                }
            }
        } else {
            C = diVar.C();
        }
        synchronized (this.d) {
            if (!this.e) {
                throw new IllegalStateException("Cannot use detector after release()");
            }
            yk7 yk7Var = this.c;
            vy8.h(C);
            n = yk7Var.n(C, rm9.b(diVar));
        }
        HashSet hashSet = new HashSet();
        SparseArray sparseArray = new SparseArray(n.length);
        int i7 = 0;
        for (bt1 bt1Var : n) {
            int i8 = bt1Var.a;
            i7 = Math.max(i7, i8);
            if (hashSet.contains(Integer.valueOf(i8))) {
                i8 = i7 + 1;
                i7 = i8;
            }
            hashSet.add(Integer.valueOf(i8));
            sparseArray.append(this.b.N(i8), bt1Var);
        }
        return sparseArray;
    }
}
