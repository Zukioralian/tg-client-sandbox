package org.telegram.ui.Opexgram;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

public final class jp extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ kp a;

    public jp(kp kpVar) {
        this.a = kpVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        this.a.c.i.e(-1, new sl((byte) 5));
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new sl((byte) 6));
    }

    public final void onTearDown(AudioTrack audioTrack) {
        this.a.c.i.e(-1, new sl((byte) 5));
    }
}
