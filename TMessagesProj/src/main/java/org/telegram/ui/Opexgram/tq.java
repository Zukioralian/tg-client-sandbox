package org.telegram.ui.Opexgram;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class tq implements l44 {
    public static final tq a = new tq();
    public static final zt1 b = new zt1("projectNumber", yz4.o(yz4.n(t45.class, new fl(1))));
    public static final zt1 c = new zt1("messageId", yz4.o(yz4.n(t45.class, new fl(2))));
    public static final zt1 d = new zt1("instanceId", yz4.o(yz4.n(t45.class, new fl(3))));
    public static final zt1 e = new zt1("messageType", yz4.o(yz4.n(t45.class, new fl(4))));
    public static final zt1 f = new zt1("sdkPlatform", yz4.o(yz4.n(t45.class, new fl(5))));
    public static final zt1 g = new zt1("packageName", yz4.o(yz4.n(t45.class, new fl(6))));
    public static final zt1 h = new zt1("collapseKey", yz4.o(yz4.n(t45.class, new fl(7))));
    public static final zt1 i = new zt1("priority", yz4.o(yz4.n(t45.class, new fl(8))));
    public static final zt1 j = new zt1("ttl", yz4.o(yz4.n(t45.class, new fl(9))));
    public static final zt1 k = new zt1("topic", yz4.o(yz4.n(t45.class, new fl(10))));
    public static final zt1 l = new zt1("bulkId", yz4.o(yz4.n(t45.class, new fl(11))));
    public static final zt1 m = new zt1("event", yz4.o(yz4.n(t45.class, new fl(12))));
    public static final zt1 n = new zt1("analyticsLabel", yz4.o(yz4.n(t45.class, new fl(13))));
    public static final zt1 o = new zt1("campaignId", yz4.o(yz4.n(t45.class, new fl(14))));
    public static final zt1 p = new zt1("composerLabel", yz4.o(yz4.n(t45.class, new fl(15))));

    @Override // org.telegram.ui.Opexgram.jp1
    public final void a(Object obj, Object obj2) {
        pu3 pu3Var = (pu3) obj;
        m44 m44Var = (m44) obj2;
        m44Var.d(b, pu3Var.a);
        m44Var.a(c, pu3Var.b);
        m44Var.a(d, pu3Var.c);
        m44Var.a(e, pu3Var.d);
        m44Var.a(f, ou3.ANDROID);
        m44Var.a(g, pu3Var.e);
        m44Var.a(h, pu3Var.f);
        m44Var.c(i, pu3Var.g);
        m44Var.c(j, pu3Var.h);
        m44Var.a(k, pu3Var.i);
        m44Var.d(l, 0L);
        m44Var.a(m, mu3.MESSAGE_DELIVERED);
        m44Var.a(n, pu3Var.j);
        m44Var.d(o, 0L);
        m44Var.a(p, pu3Var.k);
    }
}
