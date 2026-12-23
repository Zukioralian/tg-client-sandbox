package org.telegram.ui.Opexgram;

import android.os.Bundle;
import android.os.IBinder;

public final class yj3 implements ok3 {
    public final byte a;
    public final IBinder b;

    public yj3(IBinder binder, byte kind) {
        this.a = kind;
        this.b = binder;
    }

    @Override
    public final Object e(wi3 session, rh3 controller, int sequence) {
        gb5 items;
        try {
            sj2 bundles = c50.a(this.b);
            pj2 builder = sj2.p();
            for (int index = 0; index < bundles.size(); index++) {
                Bundle bundle = (Bundle) bundles.get(index);
                bundle.getClass();
                builder.c(zd3.a(controller.c, bundle));
            }
            items = builder.f();
        } catch (RuntimeException error) {
            ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", error);
            return lo8.b(error);
        }
        return session.k(controller, items);
    }
}
