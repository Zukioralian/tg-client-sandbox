package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.R;

public final class a52 {
    public static String e;
    public static boolean f;
    public final RuntimeShader a;
    public int b;
    public int c;
    public float d = -1.0f;

    public a52(RuntimeShader runtimeShader) {
        this.a = runtimeShader;
    }

    public static a52 b() {
        if (f) {
            return null;
        }
        try {
            if (e == null) {
                e = AndroidUtilities.readRes(R.raw.opexgram_fx_aurora);
            }
            dj1.c();
            RuntimeShader b = dj1.b(e);
            b.setFloatUniform("density", AndroidUtilities.density);
            b.setFloatUniform("ending", -1.0f);
            return new a52(b);
        } catch (Throwable th) {
            FileLog.e(th);
            f = true;
            return null;
        }
    }

    public final void a(int i, int[] iArr) {
        this.a.setColorUniform("c0", iArr[0]);
        this.a.setColorUniform("c1", iArr[1]);
        this.a.setColorUniform("c2", iArr[2]);
        this.a.setColorUniform("c3", iArr[3]);
        this.a.setColorUniform("cf", i);
    }

    public final void c(Canvas canvas, Paint paint, int i, int i2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        if (i != this.b || i2 != this.c || f2 != this.d) {
            this.b = i;
            this.c = i2;
            this.d = f2;
            this.a.setFloatUniform("size", i, i2);
            this.a.setFloatUniform("corner", f2);
        }
        this.a.setFloatUniform("baseline", f3);
        this.a.setFloatUniform("time", f5);
        this.a.setFloatUniform("shown", f6);
        this.a.setFloatUniform("progress", f7);
        this.a.setFloatUniform("fail", f8);
        this.a.setFloatUniform("ending", f9);
        this.a.setFloatUniform("bloom", f10);
        float max = Math.max(0.0f, f3 - f4);
        float f11 = i;
        canvas.drawRect(0.0f, max, f11, f3, paint);
        if (max > 0.0f) {
            float min = Math.min(AndroidUtilities.dpf2(36.0f), f11 / 2.0f);
            canvas.drawRect(0.0f, 0.0f, min, max, paint);
            float f12 = f11 - min;
            canvas.drawRect(f12, 0.0f, f11, max, paint);
            canvas.drawRect(min, 0.0f, f12, Math.min(AndroidUtilities.dpf2(8.0f), max), paint);
        }
    }
}
