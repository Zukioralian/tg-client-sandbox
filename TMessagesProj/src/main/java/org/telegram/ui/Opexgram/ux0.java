package org.telegram.ui.Opexgram;

public class ux0 {
    public static final /* synthetic */ long b;
    static {
        try {
            b = ak.a.objectFieldOffset(ux0.class.getDeclaredField("_handled$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
    private volatile /* synthetic */ int _handled$volatile;
    public final Throwable a;

    public ux0(Throwable th, boolean z) {
        this.a = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.a + ']';
    }
}
