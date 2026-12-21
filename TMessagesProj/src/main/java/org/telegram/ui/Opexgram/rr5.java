package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.SystemClock;

public final class rr5 {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final nr5 d;

    static {
        String str = et6.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public rr5(int i, Bundle bundle, long j, nr5 nr5Var) {
        boolean z = true;
        if (nr5Var != null && i >= 0 && i != 1) {
            z = false;
        }
        wy8.g(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (nr5Var == null && i < 0) {
            nr5Var = new nr5(i);
        }
        this.d = nr5Var;
    }

    public static rr5 a(Bundle bundle) {
        nr5 nr5Var;
        int i = bundle.getInt(e, -1);
        Bundle o = et6.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(nr5.d, 1000);
            String string = bundle2.getString(nr5.e, "");
            Bundle o2 = et6.o(bundle2.getBundle(nr5.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            nr5Var = new nr5(string, i2, o2);
        } else {
            nr5Var = i != 0 ? new nr5(i) : null;
        }
        nr5 nr5Var2 = nr5Var;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new rr5(i, o, j, nr5Var2);
    }

    public rr5(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
