package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class i07 implements te {
    public final byte a;

    public i07(sm smVar) {
        this.a = smVar.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i07) || !rx8.a(Integer.valueOf(this.a), Integer.valueOf(((i07) obj).a)) || !rx8.a(1, 1) || !rx8.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return rx8.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
