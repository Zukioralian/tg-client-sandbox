package org.telegram.ui.Opexgram;
import java.util.concurrent.ConcurrentHashMap;

public final class kp2 implements ap6 {
    public static final jp2 c;
    public static final jp2 d;
    public final ni3 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        int i = 0;
        c = new jp2(i);
        d = new jp2(i);
    }

    public kp2(ni3 ni3Var) {
        this.a = ni3Var;
    }

    public final zo6 a(ni3 ni3Var, fd2 fd2Var, kq6 kq6Var, ip2 ip2Var, boolean z) {
        zo6 zo6Var;
        Object J = ni3Var.q(new kq6(ip2Var.value())).J();
        boolean nullSafe = ip2Var.nullSafe();
        if (J instanceof zo6) {
            zo6Var = (zo6) J;
        } else if (J instanceof ap6) {
            ap6 ap6Var = (ap6) J;
            if (z) {
                ap6 ap6Var2 = (ap6) this.b.putIfAbsent(kq6Var.a, ap6Var);
                if (ap6Var2 != null) {
                    ap6Var = ap6Var2;
                }
            }
            zo6Var = ap6Var.create(fd2Var, kq6Var);
        } else {
            boolean z2 = J instanceof wp2;
            if (!z2) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + J.getClass().getName() + " as a @JsonAdapter for " + we1.k(kq6Var.b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            sn6 sn6Var = new sn6(z2 ? (wp2) J : null, fd2Var, kq6Var, z ? c : d, nullSafe);
            nullSafe = false;
            zo6Var = sn6Var;
        }
        return (zo6Var == null || !nullSafe) ? zo6Var : zo6Var.nullSafe();
    }

    @Override // ap6
    public final zo6 create(fd2 fd2Var, kq6 kq6Var) {
        ip2 ip2Var = (ip2) kq6Var.a.getAnnotation(ip2.class);
        if (ip2Var == null) {
            return null;
        }
        return a(this.a, fd2Var, kq6Var, ip2Var, true);
    }
}
