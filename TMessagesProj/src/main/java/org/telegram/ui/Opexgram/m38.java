package org.telegram.ui.Opexgram;

import java.nio.charset.Charset;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class m38 {
    public static final m38 c = new m38();
    public final zx7 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public m38() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        zx7 zx7Var = null;
        for (int i = 0; i <= 0; i++) {
            try {
                zx7Var = (zx7) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                zx7Var = null;
            }
            if (zx7Var != null) {
                break;
            }
        }
        this.a = zx7Var == null ? new zx7() : zx7Var;
    }

    public final o48 a(Class cls) {
        h28 h28Var;
        jw7 jw7Var;
        d88 d88Var;
        wo7 wo7Var;
        rz7 rz7Var;
        o48 n;
        Class cls2;
        Charset charset = ss7.a;
        if (cls == null) {
            f67.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        o48 o48Var = (o48) concurrentHashMap.get(cls);
        if (o48Var != null) {
            return o48Var;
        }
        zx7 zx7Var = this.a;
        zx7Var.getClass();
        Class cls3 = z48.a;
        if (!js7.class.isAssignableFrom(cls) && (cls2 = z48.a) != null && !cls2.isAssignableFrom(cls)) {
            bq2.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        y38 zzb = zx7Var.a.zzb(cls);
        if (!((zzb.b.d & 2) == 2)) {
            if (js7.class.isAssignableFrom(cls)) {
                int i = zzb.b.d & 1;
                h28Var = o28.b;
                if (i == 1) {
                    jw7Var = jw7.b;
                    d88Var = z48.d;
                    wo7Var = gp7.a;
                } else {
                    jw7Var = jw7.b;
                    d88Var = z48.d;
                    wo7Var = null;
                }
                rz7Var = xz7.b;
            } else {
                if ((zzb.b.d & 1) == 1) {
                    h28Var = o28.a;
                    jw7Var = jw7.a;
                    d88Var = z48.b;
                    wo7Var = gp7.b;
                    if (wo7Var == null) {
                        le6.f("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    h28Var = o28.a;
                    jw7Var = jw7.a;
                    d88Var = z48.c;
                    wo7Var = null;
                }
                rz7Var = xz7.a;
            }
            n = e18.n(zzb, h28Var, jw7Var, d88Var, wo7Var, rz7Var);
        } else if (js7.class.isAssignableFrom(cls)) {
            n = new q18(z48.d, gp7.a, zzb.a);
        } else {
            d88 d88Var2 = z48.b;
            wo7 wo7Var2 = gp7.b;
            if (wo7Var2 == null) {
                le6.f("Protobuf runtime is not correctly loaded.");
                return null;
            }
            n = new q18(d88Var2, wo7Var2, zzb.a);
        }
        o48 o48Var2 = (o48) concurrentHashMap.putIfAbsent(cls, n);
        return o48Var2 != null ? o48Var2 : n;
    }
}
