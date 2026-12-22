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

    public gp(AudioTrack audioTrack, j53 j53Var) {
        this.a = audioTrack;
        this.b = j53Var;
        Handler q = et6.q(null);
        this.c = q;
        ep r0 = new ep(this);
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
