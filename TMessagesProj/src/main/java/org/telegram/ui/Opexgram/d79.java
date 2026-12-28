package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class d79 {
    public final Float a;

    public d79(yp8 builder) {
        this.a = builder.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d79) {
            return rx8.a(null, null) && rx8.a(this.a, ((d79) obj).a) && rx8.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, this.a, null});
    }
}
