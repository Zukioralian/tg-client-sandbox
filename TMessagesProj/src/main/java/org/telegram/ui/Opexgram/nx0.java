package org.telegram.ui.Opexgram;
import java.util.Comparator;

public abstract class nx0 {
    public static final lx0 a = new lx0();
    public static final mx0 b = new mx0(-1);
    public static final mx0 c = new mx0(1);

    public nx0 a(int i, int i2) {
        return lx0.f(Integer.compare(i, i2));
    }

    public nx0 b(Object obj, Object obj2, Comparator comparator) {
        return lx0.f(comparator.compare(obj, obj2));
    }

    public nx0 c(boolean z, boolean z2) {
        return lx0.f(Boolean.compare(z, z2));
    }

    public nx0 d(boolean z, boolean z2) {
        return lx0.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}
