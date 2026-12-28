package org.telegram.ui.Opexgram;

public final /* synthetic */ class m40 extends v42 implements j42 {
    public m40(int arity, Class owner, String name, String signature, int flags) {
        super(arity, owner, name, signature, flags);
    }
    public static final m40 a = new m40(2, n40.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        long longValue = ((Number) obj).longValue();
        ud0 ud0Var = (ud0) obj2;
        ud0 ud0Var2 = n40.a;
        l40 l40Var = ud0Var.g;
        l40Var.getClass();
        return new ud0(longValue, ud0Var, l40Var, 0);
    }
}
