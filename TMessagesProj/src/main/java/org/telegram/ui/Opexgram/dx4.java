package org.telegram.ui.Opexgram;
import android.media.MediaRouter;

public final class dx4 extends ug3 {
    public final MediaRouter.RouteInfo a;

    public dx4(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // ug3
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // ug3
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
