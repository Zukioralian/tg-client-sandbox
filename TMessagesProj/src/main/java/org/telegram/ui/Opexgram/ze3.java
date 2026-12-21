package org.telegram.ui.Opexgram;
import android.media.MediaRouter2;
import android.media.MediaRouter2.ControllerCallback;

public final class ze3 extends MediaRouter2.ControllerCallback {
    public final /* synthetic */ ef3 a;

    public ze3(ef3 ef3Var) {
        this.a = ef3Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.r(routingController);
    }
}
