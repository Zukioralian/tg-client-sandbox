package org.telegram.ui.Opexgram;

public final class o57 implements Comparable {
    public final int a;
    public final k57 b;

    public o57(int i, k57 k57Var) {
        this.a = i;
        this.b = k57Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((o57) obj).a);
    }
}
