package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

public final class uz4 extends w52 {
    private static final uz4 DEFAULT_INSTANCE;
    private static volatile vr4 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private x53 preferences_ = x53.b;

    static {
        uz4 uz4Var = new uz4();
        DEFAULT_INSTANCE = uz4Var;
        w52.j(uz4.class, uz4Var);
    }

    public static sz4 n() {
        return (sz4) ((u52) DEFAULT_INSTANCE.c(5));
    }

    public static uz4 o(FileInputStream fileInputStream) {
        try {
        uz4 uz4Var = DEFAULT_INSTANCE;
        gv0 gv0Var = new gv0(fileInputStream);
        ss1 a = ss1.a();
        w52 i = uz4Var.i();
        try {
            u45 u45Var = u45.c;
            u45Var.getClass();
            ik5 a2 = u45Var.a(i.getClass());
            fu fuVar = gv0Var.b;
            if (fuVar == null) {
                fuVar = new fu(gv0Var);
            }
            a2.i(i, fuVar, a);
            a2.c(i);
            if (w52.f(i, true)) {
                return (uz4) i;
            }
            throw new im2(new jr6().getMessage());
        } catch (im2 e) {
            if (e.a) {
                throw new im2(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof im2) {
                throw ((im2) e2.getCause());
            }
            throw new im2(e2.getMessage(), e2);
        } catch (jr6 e3) {
            throw new im2(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof im2) {
                throw ((im2) e4.getCause());
            }
            throw e4;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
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
                return new i85(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", tz4.a});
            case 3:
                return new uz4();
            case 4:
                return new sz4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                vr4 vr4Var2 = PARSER;
                if (vr4Var2 != null) {
                    return vr4Var2;
                }
                synchronized (uz4.class) {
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

    public final Map l() {
        return Collections.unmodifiableMap(this.preferences_);
    }

    public final x53 m() {
        x53 x53Var = this.preferences_;
        if (x53Var.a) {
            return x53Var;
        }
        x53 b = x53Var.b();
        this.preferences_ = b;
        return b;
    }
}
