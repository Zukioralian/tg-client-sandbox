package org.telegram.ui.Opexgram;

public final class yq implements l44 {
    public static final yq a = new yq();
    public static final zt1 b = new zt1("startMs", yz4.o(yz4.n(t45.class, new fl(1))));
    public static final zt1 c = new zt1("endMs", yz4.o(yz4.n(t45.class, new fl(2))));

    @Override
    public final void a(Object value, Object context) {
        fg6 metrics = (fg6) value;
        m44 output = (m44) context;
        output.d(b, metrics.a);
        output.d(c, metrics.b);
    }
}
