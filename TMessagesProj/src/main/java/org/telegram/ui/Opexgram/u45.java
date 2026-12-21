package org.telegram.ui.Opexgram;
import java.util.concurrent.ConcurrentHashMap;

public final class u45 {
    public static final u45 c = new u45();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final zd7 a = new zd7((byte) 1);

    public final ik5 a(Class cls) {
        ts1 ts1Var;
        ik5 w;
        Class cls2;
        zl2.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        ik5 ik5Var = (ik5) concurrentHashMap.get(cls);
        if (ik5Var != null) {
            return ik5Var;
        }
        Class cls3 = lk5.a;
        if (!w52.class.isAssignableFrom(cls) && (cls2 = lk5.a) != null && !cls2.isAssignableFrom(cls)) {
            bq2.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        i85 a = ((u53) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (w52.class.isAssignableFrom(cls)) {
                w = new do3(lk5.c, us1.a, a.a);
            } else {
                rr6 rr6Var = lk5.b;
                ts1 ts1Var2 = us1.b;
                if (ts1Var2 == null) {
                    le6.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new do3(rr6Var, ts1Var2, a.a);
            }
        } else if (w52.class.isAssignableFrom(cls)) {
            w = xn3.w(a, d04.b, rw2.b, lk5.c, yz4.E(a.a()) != 1 ? us1.a : null, z53.b);
        } else {
            c04 c04Var = d04.a;
            qw2 qw2Var = rw2.a;
            rr6 rr6Var2 = lk5.b;
            if (yz4.E(a.a()) != 1) {
                ts1 ts1Var3 = us1.b;
                if (ts1Var3 == null) {
                    le6.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                ts1Var = ts1Var3;
            } else {
                ts1Var = null;
            }
            w = xn3.w(a, c04Var, qw2Var, rr6Var2, ts1Var, z53.a);
        }
        ik5 ik5Var2 = (ik5) concurrentHashMap.putIfAbsent(cls, w);
        return ik5Var2 != null ? ik5Var2 : w;
    }
}
