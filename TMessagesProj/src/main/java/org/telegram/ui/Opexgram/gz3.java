package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class gz3 extends cq4 implements Serializable {
    public static final gz3 b = new gz3((byte) (0));
    public static final gz3 c = new gz3((byte) (1));
    public final /* synthetic */ byte a;

    public /* synthetic */ gz3(byte b2) {
        this.a = b2;
    }

    @Override // cq4
    public final cq4 a() {
        switch (this.a) {
            case 0:
                return c;
            default:
                return b;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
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
