package org.telegram.ui.Opexgram;

public final class rq implements l44 {
    public static final rq a = new rq();
    public static final zt1 b = new zt1("eventsDroppedCount", yz4.o(yz4.n(t45.class, new fl(1))));
    public static final zt1 c = new zt1("reason", yz4.o(yz4.n(t45.class, new fl(3))));

    @Override
    public final void a(Object value, Object context) {
        s03 metrics = (s03) value;
        m44 output = (m44) context;
        output.d(b, metrics.a);
        output.a(c, metrics.b);
    }
}
