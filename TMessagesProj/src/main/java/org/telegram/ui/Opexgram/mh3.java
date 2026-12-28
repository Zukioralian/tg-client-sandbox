package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class mh3 {
    public final long a;

    public mh3(long value) {
        this.a = value;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof mh3) && this.a == ((mh3) obj).a && rx8.a(null, null);
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), 0, Boolean.FALSE, null});
    }
}
