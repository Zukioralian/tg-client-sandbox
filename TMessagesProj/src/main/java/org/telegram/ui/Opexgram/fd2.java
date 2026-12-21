package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import org.telegram.tgnet.TLObject;

public final class fd2 {
    public static final x02 g = x02.d;
    public static final int h = 1;
    public static final int i = 2;
    public final ThreadLocal a = new ThreadLocal();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ni3 c;
    public final kp2 d;
    public final List e;
    public final x02 f;

    public fd2(nq1 nq1Var, HashMap hashMap, x02 x02Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i2, int i3, ArrayList arrayList4) {
        ni3 ni3Var = new ni3((Object) hashMap, (Object) arrayList4, (byte) 19);
        this.c = ni3Var;
        this.f = x02Var;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(iq6.A);
        byte b = 1;
        arrayList5.add(i2 == 1 ? o44.b : new n44(i2));
        arrayList5.add(nq1Var);
        arrayList5.addAll(arrayList3);
        arrayList5.add(iq6.p);
        arrayList5.add(iq6.g);
        arrayList5.add(iq6.d);
        arrayList5.add(iq6.e);
        arrayList5.add(iq6.f);
        dp6 dp6Var = iq6.k;
        arrayList5.add(new zp6(Long.TYPE, Long.class, dp6Var));
        arrayList5.add(new zp6(Double.TYPE, Double.class, new v34(b)));
        arrayList5.add(new zp6(Float.TYPE, Float.class, new v34((byte) 2)));
        byte b2 = 0;
        arrayList5.add(i3 == 2 ? v34.b : new u34(new v34(b2), b2));
        arrayList5.add(iq6.h);
        arrayList5.add(iq6.i);
        arrayList5.add(new yp6(AtomicLong.class, new dd2(dp6Var, (byte) 0).nullSafe(), b2));
        arrayList5.add(new yp6(AtomicLongArray.class, new dd2(dp6Var, (byte) 1).nullSafe(), b2));
        arrayList5.add(iq6.j);
        arrayList5.add(iq6.l);
        arrayList5.add(iq6.q);
        arrayList5.add(iq6.r);
        arrayList5.add(new yp6(BigDecimal.class, iq6.m, b2));
        arrayList5.add(new yp6(BigInteger.class, iq6.n, b2));
        arrayList5.add(new yp6(st2.class, iq6.o, b2));
        arrayList5.add(iq6.s);
        arrayList5.add(iq6.t);
        arrayList5.add(iq6.v);
        arrayList5.add(iq6.w);
        arrayList5.add(iq6.y);
        arrayList5.add(iq6.u);
        arrayList5.add(iq6.b);
        arrayList5.add(pb1.b);
        arrayList5.add(iq6.x);
        if (ny5.a) {
            arrayList5.add(ny5.c);
            arrayList5.add(ny5.b);
            arrayList5.add(ny5.d);
        }
        arrayList5.add(ti.b);
        arrayList5.add(iq6.a);
        arrayList5.add(new nv0(ni3Var, b2));
        arrayList5.add(new nv0(ni3Var, b));
        kp2 kp2Var = new kp2(ni3Var);
        this.d = kp2Var;
        arrayList5.add(kp2Var);
        arrayList5.add(iq6.B);
        arrayList5.add(new qa5(ni3Var, nq1Var, kp2Var, arrayList4));
        this.e = Collections.unmodifiableList(arrayList5);
    }

    public static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final zo6 b(kq6 kq6Var) {
        boolean z;
        Objects.requireNonNull(kq6Var, "type must not be null");
        ConcurrentHashMap concurrentHashMap = this.b;
        zo6 zo6Var = (zo6) concurrentHashMap.get(kq6Var);
        if (zo6Var != null) {
            return zo6Var;
        }
        ThreadLocal threadLocal = this.a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            zo6 zo6Var2 = (zo6) map.get(kq6Var);
            if (zo6Var2 != null) {
                return zo6Var2;
            }
            z = false;
        }
        try {
            ed2 ed2Var = new ed2();
            map.put(kq6Var, ed2Var);
            Iterator it = this.e.iterator();
            zo6 zo6Var3 = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                zo6Var3 = ((ap6) it.next()).create(this, kq6Var);
                if (zo6Var3 != null) {
                    if (ed2Var.a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    ed2Var.a = zo6Var3;
                    map.put(kq6Var, zo6Var3);
                }
            }
            if (zo6Var3 == null) {
                h12.m(kq6Var, "GSON (2.11.0) cannot handle ");
                return null;
            }
            if (z) {
                concurrentHashMap.putAll(map);
            }
            return zo6Var3;
        } finally {
            if (z) {
                threadLocal.remove();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x004f, code lost:

        if (r3 == r7) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:

        if (r3 == r7) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zo6 c(ap6 ap6Var, kq6 kq6Var) {
        boolean z;
        Objects.requireNonNull(ap6Var, "skipPast must not be null");
        Objects.requireNonNull(kq6Var, "type must not be null");
        kp2 kp2Var = this.d;
        ConcurrentHashMap concurrentHashMap = kp2Var.b;
        if (ap6Var != kp2.c) {
            Class cls = kq6Var.a;
            ap6 ap6Var2 = (ap6) concurrentHashMap.get(cls);
            if (ap6Var2 == null) {
                ip2 ip2Var = (ip2) cls.getAnnotation(ip2.class);
                if (ip2Var != null) {
                    Class value = ip2Var.value();
                    if (ap6.class.isAssignableFrom(value)) {
                        ap6 ap6Var3 = (ap6) kp2Var.a.q(new kq6(value)).J();
                        ap6 ap6Var4 = (ap6) concurrentHashMap.putIfAbsent(cls, ap6Var3);
                        if (ap6Var4 != null) {
                            ap6Var3 = ap6Var4;
                        }
                    }
                }
            }
            z = false;
            for (ap6 ap6Var5 : this.e) {
                if (z) {
                    zo6 create = ap6Var5.create(this, kq6Var);
                    if (create != null) {
                        return create;
                    }
                } else if (ap6Var5 == ap6Var) {
                    z = true;
                }
            }
            if (z) {
                return b(kq6Var);
            }
            h12.m(kq6Var, "GSON cannot serialize or deserialize ");
            return null;
        }
        ap6Var = kp2Var;
        z = false;
        while (r0.hasNext()) {
        }
        if (z) {
        }
    }

    public final cq2 d(Writer writer) {
        cq2 cq2Var = new cq2(writer);
        cq2Var.k(this.f);
        cq2Var.n = true;
        cq2Var.l(2);
        cq2Var.r = false;
        return cq2Var;
    }

    public final String e(TLObject tLObject) {
        if (tLObject == null) {
            StringWriter stringWriter = new StringWriter();
            try {
                f(d(stringWriter));
                return stringWriter.toString();
            } catch (IOException e) {
                throw new rp2(e);
            }
        }
        Class cls = tLObject.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            g(tLObject, cls, d(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e2) {
            throw new rp2(e2);
        }
    }

    public final void f(cq2 cq2Var) {
        sp2 sp2Var = sp2.a;
        int i2 = cq2Var.l;
        boolean z = cq2Var.n;
        boolean z2 = cq2Var.r;
        cq2Var.n = true;
        cq2Var.r = false;
        if (i2 == 2) {
            cq2Var.l = 1;
        }
        try {
            try {
                a19.a(sp2Var, cq2Var);
            } catch (IOException e) {
                throw new rp2(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.11.0): " + e2.getMessage(), e2);
            }
        } finally {
            cq2Var.l(i2);
            cq2Var.n = z;
            cq2Var.r = z2;
        }
    }

    public final void g(Object obj, Class cls, cq2 cq2Var) {
        zo6 b = b(new kq6(cls));
        int i2 = cq2Var.l;
        if (i2 == 2) {
            cq2Var.l = 1;
        }
        boolean z = cq2Var.n;
        boolean z2 = cq2Var.r;
        cq2Var.n = true;
        cq2Var.r = false;
        try {
            try {
                try {
                    b.write(cq2Var, obj);
                } catch (IOException e) {
                    throw new rp2(e);
                }
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.11.0): " + e2.getMessage(), e2);
            }
        } finally {
            cq2Var.l(i2);
            cq2Var.n = z;
            cq2Var.r = z2;
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }
}
