package org.telegram.ui.Opexgram;

public final class eb0 extends sa6 implements Comparable {
    public long p;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        eb0 eb0Var = (eb0) obj;
        if (isEndOfStream() != eb0Var.isEndOfStream()) {
            return isEndOfStream() ? 1 : -1;
        }
        long j = this.e - eb0Var.e;
        if (j == 0) {
            j = this.p - eb0Var.p;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
