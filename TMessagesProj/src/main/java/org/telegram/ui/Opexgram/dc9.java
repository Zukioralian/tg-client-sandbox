package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

public final class dc9 implements jy0, ei8, g44, ag2, k83, v41, pu0, qu4, cm7, zo9 {
    public static dc9 b;
    public static final dc9 c = new dc9((byte) 1);
    public static final /* synthetic */ dc9 d = new dc9((byte) 3);
    public static final dc9 e = new dc9((byte) 4);
    public static final dc9 f = new dc9((byte) 5);
    public static final dc9 h = new dc9((byte) 6);
    public static final dc9 l = new dc9((byte) 7);
    public static final dc9 n = new dc9((byte) 8);
    public static final dc9 p = new dc9((byte) 9);
    public static final dc9 r = new dc9((byte) 10);
    public static final dc9 s = new dc9((byte) 11);
    public static final dc9 t = new dc9((byte) 12);
    public final /* synthetic */ byte a;

    public /* synthetic */ dc9(byte b2) {
        this.a = b2;
    }

    public static by3 g(FileInputStream fileInputStream) {
        try {
        byte[] bArr;
        try { if (false) OpexgramThrow.declare(im2.class);
            uz4 o = uz4.o(fileInputStream);
            by3 by3Var = new by3(false);
            qz4[] qz4VarArr = (qz4[]) Arrays.copyOf(new qz4[0], 0);
            by3Var.b();
            if (qz4VarArr.length > 0) {
                qz4 qz4Var = qz4VarArr[0];
                throw null;
            }
            Map l2 = o.l();
            l2.getClass();
            for (Object __obj1 : l2.entrySet()) {
                Map.Entry entry = (Map.Entry) __obj1;
                String str = (String) entry.getKey();
                zz4 zz4Var = (zz4) entry.getValue();
                str.getClass();
                zz4Var.getClass();
                int u = zz4Var.u();
                switch (u == 0 ? -1 : rz4.a[yz4.E(u)]) {
                    case -1:
                        throw new g31("Value case is null.", null);
                    case 0:
                    default:
                        throw new vx0();
                    case 1:
                        by3Var.d(new pz4(str), Boolean.valueOf(zz4Var.l()));
                        break;
                    case 2:
                        by3Var.d(new pz4(str), Float.valueOf(zz4Var.p()));
                        break;
                    case 3:
                        by3Var.d(new pz4(str), Double.valueOf(zz4Var.o()));
                        break;
                    case 4:
                        by3Var.d(new pz4(str), Integer.valueOf(zz4Var.q()));
                        break;
                    case 5:
                        by3Var.d(new pz4(str), Long.valueOf(zz4Var.r()));
                        break;
                    case 6:
                        pz4 pz4Var = new pz4(str);
                        String s2 = zz4Var.s();
                        s2.getClass();
                        by3Var.d(pz4Var, s2);
                        break;
                    case 7:
                        pz4 pz4Var2 = new pz4(str);
                        yl2 n2 = zz4Var.t().n();
                        n2.getClass();
                        by3Var.d(pz4Var2, ov0.l(n2));
                        break;
                    case 8:
                        pz4 pz4Var3 = new pz4(str);
                        t60 m = zz4Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = zl2.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        by3Var.d(pz4Var3, bArr);
                        break;
                    case 9:
                        throw new g31("Value not set.", null);
                }
            }
            return new by3(new LinkedHashMap(by3Var.a()), true);
        } catch (im2 e2) {
            throw new g31("Unable to parse preferences proto.", e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static void i(Object obj, yq6 yq6Var) {
        w52 a;
        Map a2 = ((by3) obj).a();
        sz4 n2 = uz4.n();
        for (Object __obj2 : a2.entrySet()) {
            Map.Entry entry = (Map.Entry) __obj2;
            pz4 pz4Var = (pz4) entry.getKey();
            Object value = entry.getValue();
            String str = pz4Var.a;
            if (value instanceof Boolean) {
                xz4 v = zz4.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((zz4) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                xz4 v2 = zz4.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((zz4) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                xz4 v3 = zz4.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((zz4) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                xz4 v4 = zz4.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((zz4) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                xz4 v5 = zz4.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((zz4) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                xz4 v6 = zz4.v();
                v6.c();
                ((zz4) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                xz4 v7 = zz4.v();
                vz4 o = wz4.o();
                o.c();
                ((wz4) o.b).l((Set) value);
                v7.c();
                ((zz4) v7.b).D((wz4) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    le6.f("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                xz4 v8 = zz4.v();
                byte[] bArr = (byte[]) value;
                t60 j = t60.j(0, bArr.length, bArr);
                v8.c();
                ((zz4) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((uz4) n2.b).m().put(str, (zz4) a);
        }
        uz4 uz4Var = (uz4) n2.a();
        int a3 = uz4Var.a(null);
        Logger logger = jv0.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        jv0 jv0Var = new jv0(yq6Var, a3);
        uz4Var.b(jv0Var);
        if (jv0Var.d > 0) {
            jv0Var.j();
        }
    }

    public static synchronized void k() {
        synchronized (dc9.class) {
            if (b == null) {
                b = new dc9((byte) 0);
            }
        }
    }

    @Override // g44
    public final Object J() {
        return new TreeSet();
    }

    @Override // k83
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        switch (this.a) {
            case 1:
                Object e2 = ir5Var.e(new p65(uu2.class, Executor.class));
                e2.getClass();
                return new sq1((Executor) e2);
            case 2:
            default:
                return new su0((byte) 0);
            case 3:
                return new kr2((xf8) ir5Var.a(xf8.class), (tq1) ir5Var.a(tq1.class));
        }
    }

    @Override // k83
    public final long c() {
        throw new NoSuchElementException();
    }

    @Override // cm7
    public final byte[] d(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    public final void e(kp1 kp1Var) {
        kp1Var.a(nf9.class, kq8.a);
        kp1Var.a(an9.class, y79.a);
        kp1Var.a(qf9.class, nq8.a);
        kp1Var.a(xf9.class, zq8.a);
        kp1Var.a(sf9.class, tq8.a);
        kp1Var.a(vf9.class, dr8.a);
        kp1Var.a(pb9.class, dj8.a);
        kp1Var.a(mb9.class, yi8.a);
        kp1Var.a(wd9.class, ho8.a);
        kp1Var.a(vl9.class, q59.a);
        kp1Var.a(kb9.class, si8.a);
        kp1Var.a(ib9.class, ni8.a);
        kp1Var.a(hi9.class, ey8.a);
        kp1Var.a(eo9.class, wm8.a);
        kp1Var.a(ld9.class, in8.a);
        kp1Var.a(dd9.class, qm8.a);
        kp1Var.a(ii9.class, ky8.a);
        kp1Var.a(sl9.class, c59.a);
        kp1Var.a(tl9.class, h59.a);
        kp1Var.a(ql9.class, z49.a);
        kp1Var.a(gg9.class, ps8.a);
        kp1Var.a(co9.class, oe8.a);
        kp1Var.a(hg9.class, ts8.a);
        kp1Var.a(vi9.class, yz8.a);
        kp1Var.a(lj9.class, i09.a);
        kp1Var.a(yi9.class, f09.a);
        kp1Var.a(xi9.class, c09.a);
        kp1Var.a(yj9.class, g29.a);
        kp1Var.a(ak9.class, l29.a);
        kp1Var.a(dk9.class, s29.a);
        kp1Var.a(bk9.class, n29.a);
        kp1Var.a(fg9.class, ls8.a);
        kp1Var.a(ek9.class, y29.a);
        kp1Var.a(gk9.class, a39.a);
        kp1Var.a(hk9.class, e39.a);
        kp1Var.a(jk9.class, j39.a);
        kp1Var.a(pk9.class, v39.a);
        kp1Var.a(nk9.class, z39.a);
        kp1Var.a(xj9.class, g19.a);
        kp1Var.a(ee9.class, gp8.a);
        kp1Var.a(uj9.class, p19.a);
        kp1Var.a(sj9.class, j19.a);
        kp1Var.a(vj9.class, c29.a);
        kp1Var.a(ul9.class, l59.a);
        kp1Var.a(jn9.class, t89.a);
        kp1Var.a(ha9.class, fg8.a);
        kp1Var.a(ba9.class, hf8.a);
        kp1Var.a(l99.class, ze8.a);
        kp1Var.a(fa9.class, mf8.a);
        kp1Var.a(na9.class, sg8.a);
        kp1Var.a(ja9.class, mg8.a);
        kp1Var.a(pa9.class, yg8.a);
        kp1Var.a(sa9.class, eh8.a);
        kp1Var.a(ua9.class, jh8.a);
        kp1Var.a(wa9.class, qh8.a);
        kp1Var.a(ya9.class, uh8.a);
        kp1Var.a(q38.class, sd8.a);
        kp1Var.a(d48.class, ee8.a);
        kp1Var.a(w38.class, zd8.a);
        kp1Var.a(ae9.class, wo8.a);
        kp1Var.a(rb9.class, jj8.a);
        kp1Var.a(zt7.class, m48.a);
        kp1Var.a(tt7.class, r48.a);
        kp1Var.a(yc9.class, sl8.a);
        kp1Var.a(iu7.class, x48.a);
        kp1Var.a(eu7.class, c58.a);
        kp1Var.a(kx7.class, d78.a);
        kp1Var.a(nw7.class, g78.a);
        kp1Var.a(bm2.class, g58.a);
        kp1Var.a(nu7.class, l58.a);
        kp1Var.a(ty7.class, h88.a);
        kp1Var.a(oy7.class, v88.a);
        kp1Var.a(pz7.class, r98.a);
        kp1Var.a(jz7.class, w98.a);
        kp1Var.a(k38.class, gd8.a);
        kp1Var.a(s28.class, md8.a);
        kp1Var.a(a08.class, da8.a);
        kp1Var.a(vz7.class, ja8.a);
        kp1Var.a(l08.class, oa8.a);
        kp1Var.a(e08.class, vb8.a);
        kp1Var.a(un9.class, z59.a);
        kp1Var.a(ln9.class, oj8.a);
        kp1Var.a(qn9.class, fs8.a);
        kp1Var.a(pn9.class, yr8.a);
        kp1Var.a(nn9.class, an8.a);
        kp1Var.a(tn9.class, x59.a);
        kp1Var.a(rn9.class, v59.a);
        kp1Var.a(vn9.class, k69.a);
        kp1Var.a(on9.class, no8.a);
        kp1Var.a(bo9.class, a99.a);
        kp1Var.a(zn9.class, e99.a);
        kp1Var.a(xn9.class, w89.a);
        kp1Var.a(xl9.class, p69.a);
        kp1Var.a(yd9.class, so8.a);
        kp1Var.a(ge9.class, lp8.a);
        kp1Var.a(k99.class, te8.a);
        kp1Var.a(md9.class, nn8.a);
        kp1Var.a(ce9.class, ap8.a);
        kp1Var.a(ad9.class, jm8.a);
        kp1Var.a(wb9.class, bk8.a);
        kp1Var.a(yb9.class, hk8.a);
        kp1Var.a(tb9.class, wj8.a);
        kp1Var.a(bc9.class, nk8.a);
        kp1Var.a(cg9.class, vr8.a);
        kp1Var.a(ag9.class, hr8.a);
        kp1Var.a(nt7.class, i48.a);
        kp1Var.a(en9.class, i89.a);
        kp1Var.a(hn9.class, o89.a);
        kp1Var.a(fn9.class, l89.a);
        kp1Var.a(va9.class, je8.a);
        kp1Var.a(gb9.class, ji8.a);
        kp1Var.a(db9.class, di8.a);
        kp1Var.a(bb9.class, yh8.a);
        kp1Var.a(ci9.class, ox8.a);
        kp1Var.a(fi9.class, yx8.a);
        kp1Var.a(ei9.class, ux8.a);
        kp1Var.a(iw7.class, r68.a);
        kp1Var.a(cw7.class, y68.a);
        kp1Var.a(ki9.class, ny8.a);
        kp1Var.a(oi9.class, dz8.a);
        kp1Var.a(li9.class, ty8.a);
        kp1Var.a(ni9.class, zy8.a);
        kp1Var.a(wx7.class, l78.a);
        kp1Var.a(rx7.class, r78.a);
        kp1Var.a(dm9.class, h79.a);
        kp1Var.a(cm9.class, e79.a);
        kp1Var.a(bn9.class, b89.a);
        kp1Var.a(cn9.class, f89.a);
        kp1Var.a(mj9.class, o09.a);
        kp1Var.a(rj9.class, c19.a);
        kp1Var.a(oj9.class, s09.a);
        kp1Var.a(pj9.class, w09.a);
        kp1Var.a(qd9.class, bo8.a);
        kp1Var.a(cz7.class, c98.a);
        kp1Var.a(xy7.class, i98.a);
        kp1Var.a(od9.class, un8.a);
        kp1Var.a(fd9.class, en8.a);
        kp1Var.a(qi9.class, iz8.a);
        kp1Var.a(ui9.class, tz8.a);
        kp1Var.a(si9.class, pz8.a);
        kp1Var.a(jy7.class, u78.a);
        kp1Var.a(ey7.class, b88.a);
        kp1Var.a(nh9.class, hv8.a);
        kp1Var.a(ph9.class, lv8.a);
        kp1Var.a(qh9.class, qv8.a);
        kp1Var.a(mv7.class, z58.a);
        kp1Var.a(fv7.class, e68.a);
        kp1Var.a(yg9.class, tu8.a);
        kp1Var.a(zg9.class, yu8.a);
        kp1Var.a(mh9.class, dv8.a);
        kp1Var.a(av7.class, p58.a);
        kp1Var.a(vu7.class, u58.a);
        kp1Var.a(sh9.class, vv8.a);
        kp1Var.a(th9.class, xv8.a);
        kp1Var.a(vh9.class, bw8.a);
        kp1Var.a(wh9.class, ew8.a);
        kp1Var.a(xv7.class, i68.a);
        kp1Var.a(rv7.class, n68.a);
        kp1Var.a(zl9.class, v69.a);
        kp1Var.a(yl9.class, x69.a);
        kp1Var.a(ie9.class, qp8.a);
        kp1Var.a(ne9.class, bq8.a);
        kp1Var.a(ke9.class, vp8.a);
        kp1Var.a(pe9.class, fq8.a);
        kp1Var.a(qk9.class, d49.a);
        kp1Var.a(sk9.class, i49.a);
        kp1Var.a(j18.class, lc8.a);
        kp1Var.a(c18.class, pc8.a);
        kp1Var.a(em9.class, l79.a);
        kp1Var.a(kk9.class, m39.a);
        kp1Var.a(mk9.class, q39.a);
        kp1Var.a(w08.class, ac8.a);
        kp1Var.a(p08.class, ec8.a);
        kp1Var.a(am9.class, a79.a);
        kp1Var.a(wg9.class, dt8.a);
        kp1Var.a(vg9.class, ou8.a);
        kp1Var.a(qg9.class, cu8.a);
        kp1Var.a(pg9.class, wt8.a);
        kp1Var.a(sg9.class, fu8.a);
        kp1Var.a(tg9.class, ku8.a);
        kp1Var.a(og9.class, st8.a);
        kp1Var.a(jg9.class, ys8.a);
        kp1Var.a(mg9.class, ot8.a);
        kp1Var.a(lg9.class, jt8.a);
        kp1Var.a(zh9.class, gx8.a);
        kp1Var.a(kc9.class, hl8.a);
        kp1Var.a(yh9.class, yw8.a);
        kp1Var.a(bi9.class, jx8.a);
        kp1Var.a(hc9.class, dl8.a);
        kp1Var.a(nc9.class, ml8.a);
        kp1Var.a(wl9.class, m69.a);
        kp1Var.a(uk9.class, m49.a);
        kp1Var.a(km9.class, w79.a);
        kp1Var.a(il9.class, w49.a);
        kp1Var.a(fl9.class, q49.a);
        kp1Var.a(hm9.class, p79.a);
        kp1Var.a(l28.class, tc8.a);
        kp1Var.a(b28.class, ad8.a);
        kp1Var.a(im9.class, s79.a);
        kp1Var.a(fc9.class, tk8.a);
    }

    @Override // pu0
    public final long f() {
        return SystemClock.elapsedRealtime();
    }

    @Override // ag2
    public final xr4 h(wf2 wf2Var, sf2 sf2Var) {
        return new zf2(wf2Var, sf2Var);
    }

    @Override // qu4
    public final /* bridge */ /* synthetic */ Object j(com.google.android.gms.common.api.Result oe5Var) {
        return null;
    }

    @Override // ag2
    public final xr4 m() {
        return new zf2(wf2.o, null);
    }

    @Override // k83
    public final boolean next() {
        return false;
    }

    @Override // ei8
    public final ok8 zzb(Class cls) {
        if (!wb8.class.isAssignableFrom(cls)) {
            bq2.j("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (ok8) wb8.h(cls.asSubclass(wb8.class)).d(3);
        } catch (Exception e2) {
            le6.g("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // ei8
    public final boolean zzc(Class cls) {
        return wb8.class.isAssignableFrom(cls);
    }
}
