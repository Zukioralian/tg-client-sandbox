package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;

public final class i52 {
    public static final WeakHashMap h = new WeakHashMap();
    public static String i;
    public static boolean j;
    public final WeakReference a;
    public final RuntimeShader b;
    public final ArrayList c = new ArrayList();
    public final float[] d = new float[4];
    public final float[] e = new float[4];
    public final float[] f = new float[4];
    public final float[] g = new float[4];

    public i52(View view, RuntimeShader runtimeShader) {
        this.a = new WeakReference(view);
        this.b = runtimeShader;
        runtimeShader.setFloatUniform("density", AndroidUtilities.density);
    }

    public static boolean b(View view, float f, float f2, int[] iArr) {
        if (!j) {
            WeakHashMap weakHashMap = h;
            i52 i52Var = (i52) weakHashMap.get(view);
            if (i52Var == null) {
                try {
                    if (i == null) {
                        i = AndroidUtilities.readRes(R.raw.opexgram_fx_wave);
                    }
                    dj1.c();
                    i52Var = new i52(view, dj1.b(i));
                    weakHashMap.put(view, i52Var);
                } catch (Throwable th) {
                    FileLog.e(th);
                    j = true;
                    return false;
                }
            }
            ArrayList arrayList = i52Var.c;
            View view2 = (View) i52Var.a.get();
            if (view2 != null && view2.getWidth() > 0 && view2.getHeight() > 0) {
                if (arrayList.size() >= 4) {
                    return true;
                }
                try {
                    i52Var.b.setColorUniform("c0", iArr[0]);
                    i52Var.b.setColorUniform("c1", iArr[1]);
                    i52Var.b.setColorUniform("c2", iArr[2]);
                    i52Var.b.setColorUniform("c3", iArr[3]);
                    float width = view2.getWidth();
                    float height = view2.getHeight();
                    float max = Math.max(f, width - f);
                    float max2 = Math.max(f2, height - f2);
                    float sqrt = (float) Math.sqrt((max2 * max2) + (max * max));
                    h52 h52Var = new h52(f, f2, sqrt);
                    float clamp = Utilities.clamp((sqrt / (AndroidUtilities.density * 900.0f)) * 1000.0f, 1500.0f, 700.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat.setDuration((long) clamp);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new jd(i52Var, h52Var, (byte) 14));
                    ofFloat.addListener(new g52(i52Var, h52Var));
                    arrayList.add(h52Var);
                    i52Var.a();
                    ofFloat.start();
                    return true;
                } catch (Throwable th2) {
                    FileLog.e(th2);
                    j = true;
                }
            }
        }
        return false;
    }

    public final void a() {
        View view = (View) this.a.get();
        if (view == null) {
            return;
        }
        boolean z = j;
        ArrayList arrayList = this.c;
        int i2 = 0;
        int min = z ? 0 : Math.min(4, arrayList.size());
        if (min == 0) {
            view.setRenderEffect(null);
            return;
        }
        while (true) {
            float[] fArr = this.g;
            float[] fArr2 = this.f;
            float[] fArr3 = this.e;
            float[] fArr4 = this.d;
            if (i2 >= 4) {
                try {
                    this.b.setIntUniform("count", min);
                    this.b.setFloatUniform("size", view.getWidth(), view.getHeight());
                    this.b.setFloatUniform("centerX", fArr4);
                    this.b.setFloatUniform("centerY", fArr3);
                    this.b.setFloatUniform("front", fArr2);
                    this.b.setFloatUniform("fade", fArr);
                    view.setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.b, "img"));
                    return;
                } catch (Throwable th) {
                    FileLog.e(th);
                    j = true;
                    view.setRenderEffect(null);
                    return;
                }
            }
            if (i2 < min) {
                h52 h52Var = (h52) arrayList.get(i2);
                float f = h52Var.d;
                float f2 = 1.0f - f;
                fArr4[i2] = h52Var.a;
                fArr3[i2] = h52Var.b;
                fArr2[i2] = (1.0f - ((f2 * f2) * f2)) * h52Var.c;
                fArr[i2] = Math.min(1.0f, f / 0.05f) * 1.0f * f2 * f2;
            } else {
                fArr4[i2] = 0.0f;
                fArr3[i2] = 0.0f;
                fArr2[i2] = 0.0f;
                fArr[i2] = 0.0f;
            }
            i2++;
        }
    }
}
