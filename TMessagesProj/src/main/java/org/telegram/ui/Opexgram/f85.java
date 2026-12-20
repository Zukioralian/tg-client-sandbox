package org.telegram.ui.Opexgram;
import android.os.Bundle;

public abstract class f85 {
    public static final String a;

    static {
        String str = et6.a;
        a = "0";
    }

    public static f85 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = pe2.d;
            wy8.g(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(pe2.d, false) ? new pe2(bundle.getBoolean(pe2.e, false)) : new pe2();
        }
        if (i == 1) {
            String str3 = su4.c;
            wy8.g(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(su4.c, -1.0f);
            return f == -1.0f ? new su4() : new su4(f);
        }
        if (i == 2) {
            String str4 = z06.d;
            wy8.g(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(z06.d, 5);
            float f2 = bundle.getFloat(z06.e, -1.0f);
            return f2 == -1.0f ? new z06(i2) : new z06(i2, f2);
        }
        if (i != 3) {
            bq2.j(rq5.o(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = yf6.d;
        wy8.g(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(yf6.d, false) ? new yf6(bundle.getBoolean(yf6.e, false)) : new yf6();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
