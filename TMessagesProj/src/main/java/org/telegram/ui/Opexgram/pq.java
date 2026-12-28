package org.telegram.ui.Opexgram;

public final class pq implements l44 {
    public static final pq a = new pq();
    public static final zt1 b = new zt1("window", yz4.o(yz4.n(t45.class, new fl(1))));
    public static final zt1 c = new zt1("logSourceMetrics", yz4.o(yz4.n(t45.class, new fl(2))));
    public static final zt1 d = new zt1("globalMetrics", yz4.o(yz4.n(t45.class, new fl(3))));
    public static final zt1 e = new zt1("appNamespace", yz4.o(yz4.n(t45.class, new fl(4))));

    @Override
    public final void a(Object value, Object context) {
        ju0 metrics = (ju0) value;
        m44 output = (m44) context;
        output.a(b, metrics.a);
        output.a(c, metrics.b);
        output.a(d, metrics.c);
        output.a(e, metrics.d);
    }
}
