package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.Objects;

public final class z06 extends f85 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = et6.a;
        d = "1";
        e = "2";
    }

    public z06(int i, float f) {
        boolean z = false;
        wy8.f("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        wy8.f("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // f85
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // f85
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(f85.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z06)) {
            return false;
        }
        z06 z06Var = (z06) obj;
        return this.b == z06Var.b && this.c == z06Var.c;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.b), Float.valueOf(this.c)});
    }

    public z06(int i) {
        wy8.f("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
