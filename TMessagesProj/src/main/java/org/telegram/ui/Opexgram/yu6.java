package org.telegram.ui.Opexgram;
import android.hardware.display.DisplayManager;
import android.view.Choreographer;

public final class yu6 extends xu6 implements Choreographer.FrameCallback {
    public yu6(Choreographer choreographer, DisplayManager displayManager) {
        super(choreographer, displayManager);
    }
    @Override // xu6
    public final void a() {
        long j;
        this.b.registerDisplayListener(this, et6.q(null));
        this.a.removeFrameCallback(this);
        this.a.postFrameCallback(this);
        android.view.Display r0 = this.b.getDisplay(0);
        if (r0 != null) {
            j = (long) (1.0E9d / r0.getRefreshRate());
        } else {
            ak7.f("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            j = -9223372036854775807L;
        }
        this.d = j;
    }

    @Override // xu6
    public final void b() {
        this.b.unregisterDisplayListener(this);
        this.a.removeFrameCallback(this);
        this.c = -9223372036854775807L;
        this.d = -9223372036854775807L;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.c = j;
        this.a.removeFrameCallback(this);
        this.a.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        long j;
        if (i == 0) {
            this.a.removeFrameCallback(this);
            this.a.postFrameCallback(this);
            android.view.Display r5 = this.b.getDisplay(0);
            if (r5 != null) {
                j = (long) (1.0E9d / r5.getRefreshRate());
            } else {
                ak7.f("VideoFrameReleaseHelper", "Unable to query display refresh rate");
                j = -9223372036854775807L;
            }
            this.d = j;
        }
    }
}
