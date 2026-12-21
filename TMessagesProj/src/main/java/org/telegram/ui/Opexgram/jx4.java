package org.telegram.ui.Opexgram;
import java.util.Locale;

public final class jx4 {
    public static final jx4 d = new jx4(1.0f);
    public static final String e;
    public static final String f;
    public final float a;
    public final float b;
    public final int c;

    static {
        String str = et6.a;
        e = "0";
        f = "1";
    }

    public jx4(float f2, float f3) {
        wy8.g(f2 > 0.0f);
        wy8.g(f3 > 0.0f);
        this.a = f2;
        this.b = f3;
        this.c = Math.round(f2 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jx4.class == obj.getClass()) {
            jx4 jx4Var = (jx4) obj;
            if (this.a == jx4Var.a && this.b == jx4Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.b) + ((Float.floatToRawIntBits(this.a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.a), Float.valueOf(this.b)};
        String str = et6.a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public jx4(float f2) {
        this(f2, 1.0f);
    }
}
