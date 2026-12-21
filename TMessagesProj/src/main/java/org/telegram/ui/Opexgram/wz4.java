package org.telegram.ui.Opexgram;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

public final class wz4 extends w52 {
    private static final wz4 DEFAULT_INSTANCE;
    private static volatile vr4 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private yl2 strings_ = v45.d;

    static {
        wz4 wz4Var = new wz4();
        DEFAULT_INSTANCE = wz4Var;
        w52.j(wz4.class, wz4Var);
    }

    public static wz4 m() {
        return DEFAULT_INSTANCE;
    }

    public static vz4 o() {
        return (vz4) ((u52) DEFAULT_INSTANCE.c(5));
    }

    @Override // w52
    public final Object c(int i) {
        vr4 vr4Var;
        switch (yz4.E(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new i85(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new wz4();
            case 4:
                return new vz4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                vr4 vr4Var2 = PARSER;
                if (vr4Var2 != null) {
                    return vr4Var2;
                }
                synchronized (wz4.class) {
                    vr4Var = PARSER;
                    if (vr4Var == null) {
                        vr4Var = new v52();
                        PARSER = vr4Var;
                    }
                }
                return vr4Var;
            default:
                f67.c();
                return null;
        }
    }

    public final void l(Set set) {
        yl2 yl2Var = this.strings_;
        boolean z = ((o2) yl2Var).a;
        yl2 yl2Var2 = yl2Var;
        if (!z) {
            int size = yl2Var.size();
            v45 j = ((v45) yl2Var).j(size == 0 ? 10 : size << 1);
            this.strings_ = j;
            yl2Var2 = j;
        }
        Charset charset = zl2.a;
        if (yl2Var2 instanceof ArrayList) {
            ((ArrayList) yl2Var2).ensureCapacity(set.size() + yl2Var2.size());
        }
        int size2 = yl2Var2.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (yl2Var2.size() - size2) + " is null.";
                for (int size3 = yl2Var2.size() - 1; size3 >= size2; size3--) {
                    yl2Var2.remove(size3);
                }
                f67.j(str);
                return;
            }
            yl2Var2.add(obj);
        }
    }

    public final yl2 n() {
        return this.strings_;
    }
}
