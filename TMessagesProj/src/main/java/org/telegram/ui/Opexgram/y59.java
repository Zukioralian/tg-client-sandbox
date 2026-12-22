package org.telegram.ui.Opexgram;
import java.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

public final class y59 {
    public static final y59 c = new y59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final j53 a = new j53((byte) 1);

    public final q69 a(Class cls) {
        q69 l;
        Class cls2;
        Charset charset = ay8.a;
        if (cls == null) {
            f67.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        q69 q69Var = (q69) concurrentHashMap.get(cls);
        if (q69Var != null) {
            return q69Var;
        }
        Class cls3 = y69.a;
        if (!hx8.class.isAssignableFrom(cls) && (cls2 = y69.a) != null && !cls2.isAssignableFrom(cls)) {
            bq2.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        l69 zzb = ((o29) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (hx8.class.isAssignableFrom(cls)) {
                l = new r49(y69.d, zu8.a, zzb.a);
            } else {
                f99 f99Var = y69.b;
                qu8 qu8Var = zu8.b;
                if (qu8Var == null) {
                    le6.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new r49(f99Var, qu8Var, zzb.a);
            }
        } else if (hx8.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? j49.l(zzb, i59.b, t09.b, y69.d, zu8.a, n39.b) : j49.l(zzb, i59.b, t09.b, y69.d, null, n39.b);
        } else if ((zzb.d & 1) == 1) {
            m59 m59Var = i59.a;
            d19 d19Var = t09.a;
            f99 f99Var2 = y69.b;
            qu8 qu8Var2 = zu8.b;
            if (qu8Var2 == null) {
                le6.f("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = j49.l(zzb, m59Var, d19Var, f99Var2, qu8Var2, n39.a);
        } else {
            l = j49.l(zzb, i59.a, t09.a, y69.c, null, n39.a);
        }
        q69 q69Var2 = (q69) concurrentHashMap.putIfAbsent(cls, l);
        return q69Var2 != null ? q69Var2 : l;
    }
}
