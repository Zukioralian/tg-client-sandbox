package org.telegram.ui.Opexgram;

import android.media.AudioRouting;

public final class ep implements AudioRouting.OnRoutingChangedListener {
    public final gp a;

    public ep(gp gpVar) {
        this.a = gpVar;
    }

    @Override // android.media.AudioRouting.OnRoutingChangedListener
    public final void onRoutingChanged(AudioRouting audioRouting) {
        if (this.a.d == null) {
            return;
        }
        dt.a().execute(new fp(this.a, audioRouting));
    }
}
