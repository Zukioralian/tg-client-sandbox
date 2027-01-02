package org.telegram.ui.Opexgram;
import android.content.Context;
import android.net.Uri;
import java.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public final class id1 implements tk3 {
    public final wv0 a;
    public final ni3 b;
    public do9 c;

    public id1(Context context, cc1 cc1Var) {
        ni3 ni3Var = new ni3(context, (byte) 22);
        do9 do9Var = new do9();
        this.b = ni3Var;
        this.c = do9Var;
        wv0 wv0Var = new wv0();
        wv0Var.a = cc1Var;
        wv0Var.e = do9Var;
        wv0Var.b = new HashMap();
        wv0Var.c = new HashMap();
        this.a = wv0Var;
        if (ni3Var != ((ni3) wv0Var.d)) {
            wv0Var.d = ni3Var;
            ((HashMap) wv0Var.b).clear();
            ((HashMap) wv0Var.c).clear();
        }
    }

    public static tk3 e(Class cls, ni3 ni3Var) {
        try {
            return (tk3) cls.getConstructor(q81.class).newInstance(ni3Var);
        } catch (Exception e) {
            fi5.e(e);
            return null;
        }
    }

    @Override // tk3
    public final tk3 a() {
        wv0 wv0Var = this.a;
        synchronized (((cc1) wv0Var.a)) {
        }
        Iterator it = ((HashMap) wv0Var.c).values().iterator();
        while (it.hasNext()) {
            ((tk3) it.next()).a();
        }
        return this;
    }

    @Override // tk3
    public final tk3 b() {
        synchronized (((cc1) this.a.a)) {
        }
        return this;
    }

    @Override // tk3
    public final tk3 c(do9 do9Var) {
        this.c = do9Var;
        wv0 wv0Var = this.a;
        wv0Var.e = do9Var;
        cc1 cc1Var = (cc1) wv0Var.a;
        synchronized (cc1Var) {
            cc1Var.b = do9Var;
        }
        Iterator it = ((HashMap) wv0Var.c).values().iterator();
        while (it.hasNext()) {
            ((tk3) it.next()).c(do9Var);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tk3
    public final wk3 d(zd3 zd3Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        ld3 ld3Var;
        String str2;
        qd3 qd3Var;
        zd3 zd3Var2 = zd3Var;
        zd3Var2.b.getClass();
        String scheme = zd3Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(zd3Var2.b.b, "application/x-image-uri");
        ud3 ud3Var = zd3Var2.b;
        if (equals) {
            long j2 = ud3Var.h;
            String str3 = et6.a;
            throw null;
        }
        int M = et6.M(ud3Var.a, ud3Var.b);
        if (zd3Var2.b.h != -9223372036854775807L) {
            cc1 cc1Var = (cc1) this.a.a;
            synchronized (cc1Var) {
                cc1Var.c = true;
            }
            this.a.n();
        }
        try { if (false) OpexgramThrow.declare(ClassNotFoundException.class);
            wv0 wv0Var = this.a;
            HashMap hashMap = (HashMap) wv0Var.c;
            tk3 tk3Var = (tk3) hashMap.get(Integer.valueOf(M));
            if (tk3Var == null) {
                tk3Var = (tk3) wv0Var.h(M).get();
                tk3Var.c((do9) wv0Var.e);
                tk3Var.a();
                tk3Var.b();
                hashMap.put(Integer.valueOf(M), tk3Var);
            }
            sd3 a = zd3Var2.c.a();
            td3 td3Var = zd3Var2.c;
            if (td3Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (td3Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (td3Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (td3Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (td3Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            td3 td3Var2 = new td3(a);
            if (td3Var2.equals(zd3Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                qd3 qd3Var2 = new qd3();
                List list = Collections.EMPTY_LIST;
                qj2 qj2Var = sj2.b;
                sj2 sj2Var = gb5.e;
                vd3 vd3Var = vd3.d;
                nd3 a2 = zd3Var2.e.a();
                String str4 = zd3Var2.a;
                he3 he3Var = zd3Var2.d;
                zd3Var2.c.a();
                vd3 vd3Var2 = zd3Var2.f;
                ud3 ud3Var2 = zd3Var2.b;
                if (ud3Var2 != null) {
                    String str5 = ud3Var2.f;
                    String str6 = ud3Var2.b;
                    Uri uri3 = ud3Var2.a;
                    list = ud3Var2.e;
                    sj2Var = ud3Var2.g;
                    uri = null;
                    rd3 rd3Var = ud3Var2.c;
                    if (rd3Var != null) {
                        i = 0;
                        qd3 qd3Var3 = new qd3();
                        z = true;
                        qd3Var3.a = rd3Var.a;
                        qd3Var3.b = rd3Var.b;
                        qd3Var3.c = rd3Var.c;
                        qd3Var3.d = rd3Var.d;
                        qd3Var3.e = rd3Var.e;
                        qd3Var3.f = rd3Var.f;
                        qd3Var3.g = rd3Var.g;
                        qd3Var3.h = rd3Var.h;
                        qd3Var = qd3Var3;
                    } else {
                        z = true;
                        i = 0;
                        qd3Var = new qd3();
                    }
                    ld3 ld3Var2 = ud3Var2.d;
                    j = ud3Var2.h;
                    qd3Var2 = qd3Var;
                    ld3Var = ld3Var2;
                    str = str6;
                    uri2 = uri3;
                    str2 = str5;
                } else {
                    uri = null;
                    z = true;
                    i = 0;
                    j = -9223372036854775807L;
                    uri2 = null;
                    str = null;
                    ld3Var = null;
                    str2 = null;
                }
                List list2 = list;
                sj2 sj2Var2 = sj2Var;
                sd3 a3 = td3Var2.a();
                wy8.p(qd3Var2.b == null || qd3Var2.a != null);
                ud3 ud3Var3 = uri2 != null ? new ud3(uri2, str, qd3Var2.a != null ? new rd3(qd3Var2) : null, ld3Var, list2, str2, sj2Var2, j) : null;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                pd3 pd3Var = new pd3(a2);
                td3 td3Var3 = new td3(a3);
                if (he3Var == null) {
                    he3Var = he3.M;
                }
                zd3Var2 = new zd3(str7, pd3Var, ud3Var3, td3Var3, he3Var, vd3Var2);
            }
            wk3 d = tk3Var.d(zd3Var2);
            sj2 sj2Var3 = zd3Var2.b.g;
            if (!sj2Var3.isEmpty()) {
                wk3[] wk3VarArr = new wk3[sj2Var3.size() + 1];
                wk3VarArr[i] = d;
                for (int i2 = i; i2 < sj2Var3.size(); i2++) {
                    s02 s02Var = new s02();
                    s02Var.s = ev3.n(((yd3) sj2Var3.get(i2)).b);
                    s02Var.d = ((yd3) sj2Var3.get(i2)).c;
                    s02Var.e = ((yd3) sj2Var3.get(i2)).d;
                    s02Var.f = ((yd3) sj2Var3.get(i2)).e;
                    s02Var.b = ((yd3) sj2Var3.get(i2)).f;
                    s02Var.a = ((yd3) sj2Var3.get(i2)).g;
                    t02 t02Var = new t02(s02Var);
                    x01 x01Var = new x01(this, t02Var, (byte) 9);
                    ni3 ni3Var = this.b;
                    gs4 gs4Var = new gs4(x01Var, (byte) 17);
                    di diVar = new di((byte) 16);
                    kf9 kf9Var = new kf9((byte) 16);
                    if (this.c.supportsFormat(t02Var)) {
                        s02 a4 = t02Var.a();
                        a4.s = ev3.n("application/x-media3-cues");
                        a4.k = t02Var.t;
                        a4.T = this.c.g(t02Var);
                        t02Var = new t02(a4);
                    }
                    t02 t02Var2 = t02Var;
                    int i3 = i2 + 1;
                    String uri4 = ((yd3) sj2Var3.get(i2)).a.toString();
                    nd3 nd3Var = new nd3();
                    qd3 qd3Var4 = new qd3();
                    List list3 = Collections.EMPTY_LIST;
                    qj2 qj2Var2 = sj2.b;
                    gb5 gb5Var = gb5.e;
                    sd3 sd3Var = new sd3();
                    vd3 vd3Var3 = vd3.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    wy8.p(qd3Var4.b == null || qd3Var4.a != null);
                    zd3 zd3Var3 = new zd3("", new pd3(nd3Var), parse != null ? new ud3(parse, null, qd3Var4.a != null ? new rd3(qd3Var4) : null, null, list3, null, gb5Var, -9223372036854775807L) : null, new td3(sd3Var), he3.M, vd3Var3);
                    zd3Var3.b.getClass();
                    wk3VarArr[i3] = new k45(zd3Var3, ni3Var, gs4Var, diVar.x(zd3Var3), kf9Var, 1048576, t02Var2);
                }
                d = new cn3(wk3VarArr);
            }
            pd3 pd3Var2 = zd3Var2.e;
            if (pd3Var2.b != 0 || pd3Var2.d != Long.MIN_VALUE || pd3Var2.f) {
                zk zkVar = new zk(d);
                pd3 pd3Var3 = zd3Var2.e;
                wy8.p(!zkVar.b);
                zkVar.d = pd3Var3.a();
                wy8.p(!zkVar.b);
                zkVar.b = z;
                d = new ou0(zkVar);
            }
            zd3Var2.b.getClass();
            if (zd3Var2.b.d == null) {
                return d;
            }
            ak7.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            fi5.e(e);
            return null;
        }
    }
}
