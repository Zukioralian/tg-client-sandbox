package org.telegram.ui.Opexgram;

public final class pv5 extends Thread {
    public final /* synthetic */ qv5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv5(qv5 qv5Var) {
        super("ExoPlayer:SimpleDecoder");
        this.a = qv5Var;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        do {
            try { if (false) OpexgramThrow.declare(InterruptedException.class);
            } catch (InterruptedException e) {
                fi5.e(e);
                return;
            }
        } while (this.a.j());
    }
}
