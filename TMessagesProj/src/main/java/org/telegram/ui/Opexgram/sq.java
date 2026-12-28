package org.telegram.ui.Opexgram;

public final class sq implements l44 {
    public static final sq a = new sq();
    public static final zt1 b = new zt1("logSource", yz4.o(yz4.n(t45.class, new fl(1))));
    public static final zt1 c = new zt1("logEventDropped", yz4.o(yz4.n(t45.class, new fl(2))));

    @Override
    public final void a(Object value, Object context) {
        u03 metrics = (u03) value;
        m44 output = (m44) context;
        output.a(b, metrics.a);
        output.a(c, metrics.b);
    }
}
