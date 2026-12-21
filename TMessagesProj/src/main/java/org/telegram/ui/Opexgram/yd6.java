package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class yd6 implements te {
    public static final yd6 b = new yd6(null);
    public final String a;

    public /* synthetic */ yd6(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yd6) {
            return rx8.a(this.a, ((yd6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
