package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

public final class lr5 {
    public static final gb5 d;
    public static final gb5 e;
    public static final gb5 f;
    public static final gb5 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        qj2 qj2Var = sj2.b;
        gb5 gb5Var = gb5.e;
        d = gb5Var;
        e = sj2.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        mx8.a(7, objArr);
        f = sj2.o(7, objArr);
        g = gb5Var;
        String str = et6.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public lr5(int i2) {
        wy8.f("commandCode shouldn't be COMMAND_CODE_CUSTOM", i2 != 0);
        this.a = i2;
        this.b = "";
        this.c = Bundle.EMPTY;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putInt(h, this.a);
        bundle.putString(i, this.b);
        bundle.putBundle(j, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lr5)) {
            return false;
        }
        lr5 lr5Var = (lr5) obj;
        return this.a == lr5Var.a && TextUtils.equals(this.b, lr5Var.b);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.b, Integer.valueOf(this.a)});
    }

    public lr5(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
