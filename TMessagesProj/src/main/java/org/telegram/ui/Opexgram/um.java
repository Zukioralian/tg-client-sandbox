package org.telegram.ui.Opexgram;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import java.util.Objects;

public final class um {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final fm d;
    public final boolean e;
    public final Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public um(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, fm fmVar, boolean z, boolean z2) {
        this.a = (byte) i;
        this.c = handler;
        this.d = fmVar;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new tm(onAudioFocusChangeListener, handler);
            this.f = null;
        } else {
            this.b = onAudioFocusChangeListener;
            this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(fmVar.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um)) {
            return false;
        }
        um umVar = (um) obj;
        return this.a == umVar.a && this.e == umVar.e && Objects.equals(this.b, umVar.b) && this.c.equals(umVar.c) && Objects.equals(this.d, umVar.d);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e)});
    }
}
