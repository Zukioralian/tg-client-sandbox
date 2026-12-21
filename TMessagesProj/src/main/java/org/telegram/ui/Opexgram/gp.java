package org.telegram.ui.Opexgram;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

public final class gp {
    public final AudioTrack a;
    public final j53 b;
    public final Handler c;
    public ep d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, ep] */
    public gp(AudioTrack audioTrack, j53 j53Var) {
        this.a = audioTrack;
        this.b = j53Var;
        Handler q = et6.q(null);
        this.c = q;
        AudioRouting.OnRoutingChangedListener r0 = new AudioRouting.OnRoutingChangedListener() { // from class: ep
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final gp gpVar = gp.this;
                if (gpVar.d == null) {
                    return;
                }
                dt.a().execute(new Runnable() { // from class: fp
                    @Override // java.lang.Runnable
                    public final void run() {
                        gp.this.a(audioRouting);
                    }
                });
            }
        };
        this.d = r0;
        audioTrack.addOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) r0, q);
    }

    public final /* synthetic */ void a(AudioRouting audioRouting) {
        AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            this.c.post(new m(this, routedDevice, (byte) 17));
        }
    }

    public final void b() {
        ep epVar = this.d;
        epVar.getClass();
        this.a.removeOnRoutingChangedListener(epVar);
        this.d = null;
    }
}
