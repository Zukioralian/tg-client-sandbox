package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;

public final class g90 extends ux0 {
    public static final /* synthetic */ long c = ak.a.objectFieldOffset(g90.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g90(c90 c90Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + c90Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}
