package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.Objects;

public final class yf6 extends f85 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = et6.a;
        d = "1";
        e = "2";
    }

    public yf6() {
        this.b = false;
        this.c = false;
    }

    @Override // f85
    public final boolean b() {
        return this.b;
    }

    @Override // f85
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(f85.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yf6)) {
            return false;
        }
        yf6 yf6Var = (yf6) obj;
        return this.c == yf6Var.c && this.b == yf6Var.b;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public yf6(boolean z) {
        this.b = true;
        this.c = z;
    }
}
