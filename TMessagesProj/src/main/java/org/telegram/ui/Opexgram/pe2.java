package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.Objects;

public final class pe2 extends f85 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = et6.a;
        d = "1";
        e = "2";
    }

    public pe2() {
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
        bundle.putInt(f85.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pe2)) {
            return false;
        }
        pe2 pe2Var = (pe2) obj;
        return this.c == pe2Var.c && this.b == pe2Var.b;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public pe2(boolean z) {
        this.b = true;
        this.c = z;
    }
}
