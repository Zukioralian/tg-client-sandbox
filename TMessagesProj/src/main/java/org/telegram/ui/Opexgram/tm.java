package org.telegram.ui.Opexgram;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

public final class tm implements AudioManager.OnAudioFocusChangeListener {
    public final Handler a;
    public final AudioManager.OnAudioFocusChangeListener b;

    public tm(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
        this.b = onAudioFocusChangeListener;
        Looper looper = handler.getLooper();
        String str = et6.a;
        this.a = new Handler(looper, null);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        et6.X(this.a, new v8((Object) this, i, (byte) 3));
    }
}
