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

    public final zo6 b(kq6 type) {
        Objects.requireNonNull(type, "type must not be null");
        ConcurrentHashMap cache = this.b;
        zo6 cached = (zo6) cache.get(type);
        if (cached != null) {
            return cached;
        }
        ThreadLocal calls = this.a;
        Map ongoing = (Map) calls.get();
        boolean outermost;
        if (ongoing == null) {
            ongoing = new HashMap();
            calls.set(ongoing);
            outermost = true;
        } else {
            zo6 recursive = (zo6) ongoing.get(type);
            if (recursive != null) {
                return recursive;
            }
            outermost = false;
        }
        zo6 adapter = null;
        try {
            ed2 future = new ed2();
            ongoing.put(type, future);
            for (Object entry : this.e) {
                adapter = ((ap6) entry).create(this, type);
                if (adapter != null) {
                    if (future.a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    future.a = adapter;
                    ongoing.put(type, adapter);
                    break;
                }
            }
        } finally {
            if (outermost) {
                calls.remove();
            }
        }
        if (adapter != null) {
            if (outermost) {
                cache.putAll(ongoing);
            }
            return adapter;
        }
        h12.m(type, "GSON (2.11.0) cannot handle ");
        return null;
    }

    public final zo6 c(ap6 skipPast, kq6 type) {
        Objects.requireNonNull(skipPast, "skipPast must not be null");
        Objects.requireNonNull(type, "type must not be null");
        kp2 annotationFactory = this.d;
        ConcurrentHashMap annotationCache = annotationFactory.b;
        if (skipPast == kp2.c) {
            skipPast = annotationFactory;
        } else {
            Class rawType = type.a;
            ap6 cached = (ap6) annotationCache.get(rawType);
            if (cached != null) {
                if (cached == skipPast) {
                    skipPast = annotationFactory;
                }
            } else {
                ip2 annotation = (ip2) rawType.getAnnotation(ip2.class);
                if (annotation != null) {
                    Class adapterType = annotation.value();
                    if (ap6.class.isAssignableFrom(adapterType)) {
                        ap6 created = (ap6) annotationFactory.a.q(new kq6(adapterType)).J();
                        ap6 existing = (ap6) annotationCache.putIfAbsent(rawType, created);
                        if (existing != null) {
                            created = existing;
                        }
                        if (created == skipPast) {
                            skipPast = annotationFactory;
                        }
                    }
                }
            }
        }
        boolean found = false;
        for (Object entry : this.e) {
            ap6 factory = (ap6) entry;
            if (!found) {
                if (factory == skipPast) {
                    found = true;
                }
            } else {
                zo6 adapter = factory.create(this, type);
                if (adapter != null) {
                    return adapter;
                }
            }
        }
        if (!found) {
            return b(type);
        }
        h12.m(type, "GSON cannot serialize or deserialize ");
        return null;
    }

    public final cq2 d(Writer writer) throws IOException {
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
            b.write(cq2Var, obj);
        } catch (IOException e) {
            throw new rp2(e);
        } catch (AssertionError e2) {
            throw new AssertionError("AssertionError (GSON 2.11.0): " + e2.getMessage(), e2);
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
