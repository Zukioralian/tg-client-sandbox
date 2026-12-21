package org.telegram.ui.Opexgram;
import android.media.Spatializer;
import android.media.Spatializer.OnSpatializerStateChangedListener;

public final class kx5 implements Spatializer.OnSpatializerStateChangedListener {
    public final /* synthetic */ Runnable a;

    public kx5(Runnable runnable) {
        this.a = runnable;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        this.a.run();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        this.a.run();
    }
}
