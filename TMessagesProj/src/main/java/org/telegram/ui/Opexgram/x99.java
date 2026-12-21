package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

public final class x99 {
    public static final y03 d = new y03("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public x99(String str, Bundle bundle) {
        this.a = str;
        this.b = k49.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = k49.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ud9 a(g69 g69Var, int i) {
        int i2;
        Map map;
        int i3;
        sd9 b = b(g69Var);
        gd9 m = hd9.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                vy8.h(num);
                i2 = num.intValue();
                m.c();
                hd9.r((hd9) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        vy8.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        hd9.s((hd9) m.b, i3);
                        b.e((hd9) m.a());
                        return (ud9) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                hd9.s((hd9) m.b, i3);
                b.e((hd9) m.a());
                return (ud9) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        hd9.r((hd9) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        hd9.s((hd9) m.b, i3);
        b.e((hd9) m.a());
        return (ud9) b.a();
    }

    public final sd9 b(g69 g69Var) {
        long j;
        sd9 m = ud9.m();
        long j2 = g69Var.d;
        m.c();
        ud9.t((ud9) m.b, j2);
        int i = g69Var.e;
        g69Var.e = i + 1;
        m.c();
        ud9.o((ud9) m.b, i);
        String str = g69Var.c;
        if (str != null) {
            m.c();
            ud9.y((ud9) m.b, str);
        }
        String str2 = g69Var.h;
        if (str2 != null) {
            m.c();
            ud9.u((ud9) m.b, str2);
        }
        bd9 l = ed9.l();
        l.c();
        ed9.n((ed9) l.b, e);
        l.c();
        ed9.m((ed9) l.b, this.a);
        ed9 ed9Var = (ed9) l.a();
        m.c();
        ud9.r((ud9) m.b, ed9Var);
        gd9 l2 = hd9.l();
        if (g69Var.b != null) {
            bg9 l3 = dg9.l();
            String str3 = g69Var.b;
            l3.c();
            dg9.m((dg9) l3.b, str3);
            dg9 dg9Var = (dg9) l3.a();
            l2.c();
            hd9.o((hd9) l2.b, dg9Var);
        }
        l2.c();
        hd9.p((hd9) l2.b, false);
        String str4 = g69Var.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                y03 y03Var = d;
                Log.w(y03Var.a, y03Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            hd9.q((hd9) l2.b, j);
        }
        int i2 = g69Var.g;
        l2.c();
        hd9.t((hd9) l2.b, i2);
        boolean z = g69Var.a.c == 2;
        l2.c();
        hd9.u((hd9) l2.b, z);
        boolean z2 = g69Var.i;
        l2.c();
        hd9.x((hd9) l2.b, z2);
        m.c();
        ud9.p((ud9) m.b, (hd9) l2.a());
        return m;
    }
}
