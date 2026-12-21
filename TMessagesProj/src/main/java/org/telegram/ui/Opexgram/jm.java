package org.telegram.ui.Opexgram;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

public final class jm extends AudioDeviceCallback {
    public final /* synthetic */ lm a;

    public jm(lm lmVar) {
        this.a = lmVar;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.c();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        lm lmVar = this.a;
        if (et6.l(audioDeviceInfoArr, lmVar.i)) {
            lmVar.i = null;
        }
        lmVar.c();
    }
}
