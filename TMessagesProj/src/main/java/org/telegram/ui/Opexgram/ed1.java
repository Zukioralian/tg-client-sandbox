package org.telegram.ui.Opexgram;

import android.text.TextUtils;
import java.util.ArrayList;

public final class ed1 implements l83 {
    public boolean a;
    public boolean b;
    public Object c;
    public final Object d;
    public Object e;
    public Object f;

    public ed1() {
        this.d = new ArrayList<k84>();
        this.f = "image/jpeg";
    }

    public ed1(gs1 player, ac6 clock) {
        this.d = player;
        this.c = new fh3(clock);
        this.a = true;
    }

    public final void a(cc5 renderer) throws gr1 {
        l83 rendererClock = renderer.getMediaClock();
        if (rendererClock == null || rendererClock == (l83) this.f) {
            return;
        }
        if (this.f != null) {
            throw new gr1(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f = rendererClock;
        this.e = renderer;
        rendererClock.setPlaybackParameters((jx4) ((fh3) this.c).e);
    }

    public final void b(String userMessage) {
        if (!TextUtils.isEmpty(userMessage)) {
            ((ArrayList<k84>) this.d).add(new k84(userMessage, true));
        }
    }

    @Override
    public final jx4 getPlaybackParameters() {
        l83 rendererClock = (l83) this.f;
        return rendererClock != null ? rendererClock.getPlaybackParameters() : (jx4) ((fh3) this.c).e;
    }

    @Override
    public final long getPositionUs() {
        if (this.a) {
            return ((fh3) this.c).getPositionUs();
        }
        l83 rendererClock = (l83) this.f;
        rendererClock.getClass();
        return rendererClock.getPositionUs();
    }

    @Override
    public final boolean hasSkippedSilenceSinceLastCall() {
        if (this.a) {
            return false;
        }
        l83 rendererClock = (l83) this.f;
        rendererClock.getClass();
        return rendererClock.hasSkippedSilenceSinceLastCall();
    }

    @Override
    public final void setPlaybackParameters(jx4 parameters) {
        l83 rendererClock = (l83) this.f;
        if (rendererClock != null) {
            rendererClock.setPlaybackParameters(parameters);
            parameters = rendererClock.getPlaybackParameters();
        }
        ((fh3) this.c).setPlaybackParameters(parameters);
    }
}
