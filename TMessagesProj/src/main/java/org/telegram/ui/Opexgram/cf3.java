package org.telegram.ui.Opexgram;
import android.media.MediaRouter2;
import android.media.MediaRouter2.RouteCallback;
import java.util.List;

public final class cf3 extends MediaRouter2.RouteCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef3 b;

    public /* synthetic */ cf3(ef3 ef3Var, byte b) {
        this.a = b;
        this.b = ef3Var;
    }

    public final void onRoutesAdded(List list) {
        switch (this.a) {
            case 0:
                this.b.q();
                break;
            default:
                super.onRoutesAdded(list);
                break;
        }
    }

    public final void onRoutesChanged(List list) {
        switch (this.a) {
            case 0:
                this.b.q();
                break;
            default:
                super.onRoutesChanged(list);
                break;
        }
    }

    public final void onRoutesRemoved(List list) {
        switch (this.a) {
            case 0:
                this.b.q();
                break;
            default:
                super.onRoutesRemoved(list);
                break;
        }
    }

    public final void onRoutesUpdated(List list) {
        switch (this.a) {
            case 1:
                this.b.q();
                break;
            default:
                super.onRoutesUpdated(list);
                break;
        }
    }
}
