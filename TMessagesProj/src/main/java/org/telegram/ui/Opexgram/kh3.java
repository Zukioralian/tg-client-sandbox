package org.telegram.ui.Opexgram;

import android.media.MediaRouter;

public final class kh3 extends MediaRouter.VolumeCallback {
    public final jh3 a;

    public kh3(jh3 callback) {
        this.a = callback;
    }

    @Override
    public final void onVolumeSetRequest(MediaRouter.RouteInfo route, int volume) {
        this.a.a(route, volume);
    }

    @Override
    public final void onVolumeUpdateRequest(MediaRouter.RouteInfo route, int direction) {
        this.a.b(route, direction);
    }
}
