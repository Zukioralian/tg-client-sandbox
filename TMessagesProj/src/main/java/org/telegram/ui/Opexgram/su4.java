package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.Objects;

public final class su4 extends f85 {
    public static final String c;
    public final float b;

    static {
        String str = et6.a;
        c = "1";
    }

    public su4(float f) {
        wy8.f("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // f85
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // f85
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(f85.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof su4) {
            return this.b == ((su4) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Float.valueOf(this.b)});
    }

    public su4() {
        this.b = -1.0f;
    }
}
