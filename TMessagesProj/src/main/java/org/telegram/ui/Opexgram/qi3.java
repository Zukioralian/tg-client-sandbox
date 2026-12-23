package org.telegram.ui.Opexgram;

import android.os.RemoteException;

public final class qi3 implements vi3 {
    public final qr5 a;
    public final boolean b;
    public final boolean c;
    public final rh3 d;

    public qi3(qr5 position, boolean canAccessCurrentMediaItem, boolean canAccessTimeline, rh3 controller) {
        this.a = position;
        this.b = canAccessCurrentMediaItem;
        this.c = canAccessTimeline;
        this.d = controller;
    }

    @Override
    public final void a(qh3 callback, int sequence) throws RemoteException {
        int version = this.d.c;
        qr5 position = this.a;
        boolean canAccessCurrentMediaItem = this.b;
        boolean canAccessTimeline = this.c;
        callback.i(sequence, position, canAccessCurrentMediaItem, canAccessTimeline, version);
    }
}
