package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.Comparator;

public final class zw1 implements Comparator, Serializable {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((yw1) obj).c, ((yw1) obj2).c);
    }
}
