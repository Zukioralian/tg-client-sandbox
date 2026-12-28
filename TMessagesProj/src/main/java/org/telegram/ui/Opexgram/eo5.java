package org.telegram.ui.Opexgram;

public final /* synthetic */ class eo5 extends v42 implements j42 {
    public eo5(int arity, Class owner, String name, String signature, int flags) {
        super(arity, owner, name, signature, flags);
    }
    public static final eo5 a = new eo5(2, ho5.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        int i = ho5.a;
        return new io5(((Number) obj).longValue(), (io5) obj2, 0);
    }
}
