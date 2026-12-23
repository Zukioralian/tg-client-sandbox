package org.telegram.ui.Opexgram;

import android.os.Bundle;

public final class bk3 implements ok3 {
    public final byte a;
    public final Bundle b;

    public bk3(Bundle bundle, byte kind) {
        this.a = kind;
        this.b = bundle;
    }

    @Override
    public final Object e(wi3 session, rh3 controller, int sequence) {
        switch (this.a) {
            case 0:
            case 1:
            case 2: {
                zd3 item;
                try {
                    item = zd3.a(controller.c, this.b);
                } catch (RuntimeException error) {
                    ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", error);
                    return lo8.b(error);
                }
                return session.k(controller, sj2.u(item));
            }
            default: {
                he3 metadata;
                try {
                    metadata = he3.b(controller.c, this.b);
                } catch (RuntimeException error) {
                    ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", error);
                    return lo8.b(error);
                }
                session.t();
                session.t.c0(metadata);
                return lo8.c(new rr5(0));
            }
        }
    }
}
