package org.telegram.ui.Opexgram;
import android.os.Bundle;

public final class yc7 implements l82, m82 {
    public final ve a;
    public final boolean b;
    public db7 c;

    public yc7(ve veVar, boolean z) {
        this.a = veVar;
        this.b = z;
    }

    @Override // l82
    public final void onConnected(Bundle bundle) {
        vy8.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // m82
    public final void onConnectionFailed(sz0 sz0Var) {
        ve veVar = this.a;
        boolean z = this.b;
        vy8.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        db7 db7Var = this.c;
        db7Var.a.lock();
        try {
            db7Var.m.t(sz0Var, veVar, z);
        } finally {
            db7Var.a.unlock();
        }
    }

    @Override // l82
    public final void onConnectionSuspended(int i) {
        vy8.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
