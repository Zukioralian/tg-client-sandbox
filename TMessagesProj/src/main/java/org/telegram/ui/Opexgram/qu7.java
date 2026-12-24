package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class qu7 extends xu7 implements Serializable {
    public static final qu7 b = new qu7((byte) 0);
    public static final qu7 c = new qu7((byte) 1);
    public final /* synthetic */ byte a;

    public /* synthetic */ qu7(byte b2) {
        this.a = b2;
    }

    @Override // xu7
    public final xu7 a() {
        switch (this.a) {
            case 0:
                return c;
            default:
                return b;
        }
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
