package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

public final class fh3 implements l83 {
    public boolean a;
    public long b;
    public long c;
    public final Object d;
    public Object e;

    public fh3(m72 m72Var) {
        this.d = new Handler(Looper.getMainLooper());
        this.e = m72Var;
    }

    public final void a(long j) {
        this.b = j;
        if (this.a) {
            ((ac6) this.d).getClass();
            this.c = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.a) {
            return;
        }
        ((ac6) this.d).getClass();
        this.c = SystemClock.elapsedRealtime();
        this.a = true;
    }

    @Override // l83
    public final jx4 getPlaybackParameters() {
        return (jx4) this.e;
    }

    @Override // l83
    public final long getPositionUs() {
        long j = this.b;
        if (!this.a) {
            return j;
        }
        ((ac6) this.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.c;
        jx4 parameters = (jx4) this.e;
        return (parameters.a == 1.0f ? et6.T(elapsedRealtime) : elapsedRealtime * parameters.c) + j;
    }

    @Override // l83
    public final boolean hasSkippedSilenceSinceLastCall() {
        return false;
    }

    @Override // l83
    public final void setPlaybackParameters(jx4 jx4Var) {
        if (this.a) {
            a(getPositionUs());
        }
        this.e = jx4Var;
    }

    public fh3(ac6 ac6Var) {
        this.d = ac6Var;
        this.e = jx4.d;
    }
}
