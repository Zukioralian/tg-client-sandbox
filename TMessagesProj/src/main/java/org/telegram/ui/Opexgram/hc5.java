package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class hc5 implements Comparable {
    public long b = -9223372036854775807L;
    public final ArrayList a = new ArrayList();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.b, ((hc5) obj).b);
    }
}
