package org.telegram.ui.Opexgram;

import java.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class rq9 {
    public static final rq9 c = new rq9();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final zd7 a = new zd7((byte) 2);

    public final uq9 a(Class cls) {
        uq9 j;
        Class cls2;
        Charset charset = ep9.a;
        if (cls == null) {
            f67.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        uq9 uq9Var = (uq9) concurrentHashMap.get(cls);
        if (uq9Var != null) {
            return uq9Var;
        }
        Class cls3 = vq9.a;
        if (!vo9.class.isAssignableFrom(cls) && (cls2 = vq9.a) != null && !cls2.isAssignableFrom(cls)) {
            bq2.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        tq9 zzb = ((bq9) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (vo9.class.isAssignableFrom(cls)) {
                j = new nq9(vq9.c, po9.a, zzb.a);
            } else {
                dr9 dr9Var = vq9.b;
                oo9 oo9Var = po9.b;
                if (oo9Var == null) {
                    le6.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j = new nq9(dr9Var, oo9Var, zzb.a);
            }
        } else if (vo9.class.isAssignableFrom(cls)) {
            if (zzb.a() - 1 != 1) {
                int i = pq9.a;
                yp9 yp9Var = zp9.b;
                dr9 dr9Var2 = vq9.c;
                oo9 oo9Var2 = po9.a;
                int i2 = dq9.a;
                j = mq9.j(zzb, yp9Var, dr9Var2, oo9Var2);
            } else {
                int i3 = pq9.a;
                yp9 yp9Var2 = zp9.b;
                dr9 dr9Var3 = vq9.c;
                int i4 = dq9.a;
                j = mq9.j(zzb, yp9Var2, dr9Var3, null);
            }
        } else if (zzb.a() - 1 != 1) {
            int i5 = pq9.a;
            wp9 wp9Var = zp9.a;
            dr9 dr9Var4 = vq9.b;
            oo9 oo9Var3 = po9.b;
            if (oo9Var3 == null) {
                le6.f("Protobuf runtime is not correctly loaded.");
                return null;
            }
            int i6 = dq9.a;
            j = mq9.j(zzb, wp9Var, dr9Var4, oo9Var3);
        } else {
            int i7 = pq9.a;
            wp9 wp9Var2 = zp9.a;
            dr9 dr9Var5 = vq9.b;
            int i8 = dq9.a;
            j = mq9.j(zzb, wp9Var2, dr9Var5, null);
        }
        uq9 uq9Var2 = (uq9) concurrentHashMap.putIfAbsent(cls, j);
        return uq9Var2 == null ? j : uq9Var2;
    }
}
