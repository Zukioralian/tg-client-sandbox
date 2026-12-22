package android.support.v4.media.session;

import android.media.session.MediaController;
import android.os.Bundle;

public abstract class c extends b {
    public final MediaController.TransportControls a;

    public c(MediaController.TransportControls transportControls) {
        this.a = transportControls;
    }

    @Override
    public void playFromMediaId(String str, Bundle bundle) {
        this.a.playFromMediaId(str, bundle);
    }
}
