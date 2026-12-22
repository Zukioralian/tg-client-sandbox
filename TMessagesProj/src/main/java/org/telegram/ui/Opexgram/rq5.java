package org.telegram.ui.Opexgram;
import android.graphics.Paint;
import android.view.View;

public abstract /* synthetic */ class rq5 {
    public static float A(float f, float f2, float f3, float f4) {
        return f4 - ((f + f2) / f3);
    }

    public static float C(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static float D(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static q61 d(wa6 parser, byte[] data, int length) {
        pj2 builder = sj2.p();
        parser.C(data, 0, length, va6.c, new o76(builder, (byte) 4));
        return new q61(builder.f());
    }

    public static int i(int visibility) {
        if (visibility == View.VISIBLE) {
            return 2;
        }
        if (visibility == View.INVISIBLE) {
            return 4;
        }
        if (visibility == View.GONE) {
            return 3;
        }
        bq2.j(o(visibility, "Unknown visibility "));
        return 0;
    }

    public static String o(int i, String str) {
        return str + i;
    }

    public static String p(int i, String str, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder r(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static void t(float f, float f2, Paint paint) {
        paint.setAlpha(Math.round(f * f2));
    }

    public static float z(float f, float f2, float f3, float f4) {
        return ((f + f2) * f3) + f4;
    }
}
