package org.telegram.ui.Opexgram;
import java.math.RoundingMode;

public abstract class ek8 {
    public static boolean a(double d) {
        if (kk8.b(d)) {
            return d == 0.0d || 52 - Long.numberOfTrailingZeros(kk8.a(d)) <= Math.getExponent(d);
        }
        return false;
    }

    public static boolean b(double d) {
        if (d > 0.0d && kk8.b(d)) {
            long a = kk8.a(d);
            if ((a & (a - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    public static int c(double d) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        wy8.f("x must be positive and finite", d > 0.0d && kk8.b(d));
        int exponent = Math.getExponent(d);
        if (exponent < -1022) {
            return c(d * 4.503599627370496E15d) - 52;
        }
        boolean increment = false;
        switch (mk1.a[roundingMode.ordinal()]) {
            case 1:
                bv8.b(b(d));
                break;
            case 2:
                break;
            case 3:
                increment = !b(d);
                break;
            case 4:
                increment = (exponent < 0) & !b(d);
                break;
            case 5:
                increment = (exponent >= 0) & !b(d);
                break;
            case 6:
            case 7:
            case 8:
                double significand = Double.longBitsToDouble((Double.doubleToRawLongBits(d) & 0xfffffffffffffL) | 0x3ff0000000000000L);
                increment = significand * significand > 2.0d;
                break;
            default:
                h12.d();
                return 0;
        }
        return increment ? exponent + 1 : exponent;
    }
}
