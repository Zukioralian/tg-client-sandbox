package org.telegram.ui.Opexgram;

public final class xq implements l44 {
    public static final xq a = new xq();
    public static final zt1 b = new zt1("currentCacheSizeBytes", yz4.o(yz4.n(t45.class, new fl(1))));
    public static final zt1 c = new zt1("maxCacheSizeBytes", yz4.o(yz4.n(t45.class, new fl(2))));

    @Override
    public final void a(Object value, Object context) {
        y66 metrics = (y66) value;
        m44 output = (m44) context;
        output.d(b, metrics.a);
        output.d(c, metrics.b);
    }
}
