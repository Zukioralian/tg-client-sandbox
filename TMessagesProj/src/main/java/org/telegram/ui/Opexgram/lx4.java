package org.telegram.ui.Opexgram;
import android.media.session.PlaybackState;
import android.os.Bundle;

public abstract class lx4 {
    public static Bundle a(PlaybackState playbackState) {
        return playbackState.getExtras();
    }

    public static void b(PlaybackState.Builder builder, Bundle bundle) {
        builder.setExtras(bundle);
    }
}
