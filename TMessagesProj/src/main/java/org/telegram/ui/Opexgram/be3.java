package org.telegram.ui.Opexgram;
import android.os.Bundle;

public final class be3 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = et6.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static be3 a(Bundle bundle) {
        Bundle o = et6.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        be3 be3Var = new be3();
        new Bundle(o);
        return be3Var;
    }
}
