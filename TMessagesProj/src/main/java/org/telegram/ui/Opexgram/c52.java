package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RuntimeShader;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.R;

public final class c52 {
    public static String b;
    public static boolean c;
    public final RuntimeShader a;

    public c52(RuntimeShader runtimeShader) {
        this.a = runtimeShader;
    }

    public static c52 b() {
        if (c) {
            return null;
        }
        try {
            if (b == null) {
                b = AndroidUtilities.readRes(R.raw.opexgram_fx_glow);
            }
            dj1.c();
            RuntimeShader b2 = dj1.b(b);
            b2.setFloatUniform("density", AndroidUtilities.density);
            b2.setFloatUniform("time", 0.0f);
            b2.setFloatUniform("shown", 0.0f);
            b2.setFloatUniform("progress", 0.0f);
            b2.setFloatUniform("fail", 0.0f);
            b2.setFloatUniform("comet", 0.0f);
            return new c52(b2);
        } catch (Throwable th) {
            FileLog.e(th);
            c = true;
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

    public final void c(Canvas canvas, Paint paint, RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, float f, float f2, float f3, float f4, float f5) {
        this.a.setFloatUniform("time", f);
        this.a.setFloatUniform("shown", f2);
        this.a.setFloatUniform("progress", f3);
        this.a.setFloatUniform("fail", f4);
        this.a.setFloatUniform("comet", f5);
        canvas.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
    }

    public final void d(float f, float f2, float f3, float f4) {
        this.a.setFloatUniform("size", f, f2);
        this.a.setFloatUniform("corner", f3);
        this.a.setFloatUniform("band", f4);
    }
}
