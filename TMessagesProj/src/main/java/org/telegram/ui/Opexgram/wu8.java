package org.telegram.ui.Opexgram;
import android.graphics.Path;

public abstract class wu8 {
    public static void a(Path path, float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f;
        path.rewind();
        if (f2 <= f7 || f5 <= 0.0f) {
            path.moveTo(f7, f3);
            path.lineTo(Math.max(f, f2), f3);
            return;
        }
        float max = Math.max(1.0f, f5 / 16.0f);
        float f8 = f7 + f6;
        float ceil = (((float) Math.ceil(f8 / max)) * max) - f6;
        float sin = (((float) Math.sin((f8 / f5) * 3.141592653589793d * 2.0d)) * f4) + f3;
        path.moveTo(f7, sin);
        if (ceil - f7 < 0.05f * max) {
            ceil += max;
        }
        while (true) {
            float min = Math.min(ceil, f2);
            float sin2 = (((float) Math.sin(((min + f6) / f5) * 3.141592653589793d * 2.0d)) * f4) + f3;
            path.quadTo(f7, sin, (f7 + min) / 2.0f, (sin + sin2) / 2.0f);
            if (min >= f2) {
                path.lineTo(min, sin2);
                return;
            } else {
                ceil += max;
                f7 = min;
                sin = sin2;
            }
        }
    }

    public static float b(long j, float f, float f2) {
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        return (float) (((j * f) / 1000.0d) % f2);
    }
}
