package org.telegram.ui.Opexgram;

import android.media.AudioRouting;

public final class fp implements Runnable {
    public final gp a;
    public final AudioRouting b;

    public fp(gp gpVar, AudioRouting audioRouting) {
        this.a = gpVar;
        this.b = audioRouting;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.b);
    }
}
