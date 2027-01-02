package org.telegram.ui.Opexgram;

public final class om2 extends mo2 {
    public static final /* synthetic */ long f;
    static {
        try {
            f = ak.a.objectFieldOffset(om2.class.getDeclaredField("_invoked$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final v32 e;

    public om2(v32 v32Var) {
        this.e = v32Var;
    }

    @Override // mo2
    public final boolean k() {
        return true;
    }

    @Override // mo2
    public final void l(Throwable th) {
        if (ak.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
