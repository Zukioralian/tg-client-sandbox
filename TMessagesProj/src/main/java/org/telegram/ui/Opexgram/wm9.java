package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;

public final class wm9 extends zh3 {
    public final /* synthetic */ lq9 a;

    public wm9(lq9 lq9Var) {
        this.a = lq9Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // zh3
    public final void onCustomAction(String str, Bundle bundle) {
        lq9.v.b("onCustomAction with action = %s", str);
        int hashCode = str.hashCode();
        lq9 lq9Var = this.a;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    long j = -lq9Var.e.c;
                    sb5 sb5Var = lq9Var.n;
                    if (sb5Var != null) {
                        long min = Math.min(sb5Var.g(), Math.max(0L, sb5Var.a() + j));
                        sb5 sb5Var2 = lq9Var.n;
                        if (sb5Var2 == null) {
                            return;
                        }
                        sb5Var2.q(new mh3(min));
                        return;
                    }
                    return;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    or5 or5Var = lq9Var.d;
                    if (or5Var != null) {
                        or5Var.b(true);
                        return;
                    }
                    return;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    or5 or5Var2 = lq9Var.d;
                    if (or5Var2 != null) {
                        or5Var2.b(false);
                        return;
                    }
                    return;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    long j2 = lq9Var.e.c;
                    sb5 sb5Var3 = lq9Var.n;
                    if (sb5Var3 != null) {
                        long min2 = Math.min(sb5Var3.g(), Math.max(0L, sb5Var3.a() + j2));
                        sb5 sb5Var4 = lq9Var.n;
                        if (sb5Var4 != null) {
                            sb5Var4.q(new mh3(min2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                break;
        }
        Intent intent = new Intent(str);
        intent.setComponent(lq9Var.g);
        lq9Var.a.sendBroadcast(intent);
    }

    @Override // zh3
    public final boolean onMediaButtonEvent(Intent intent) {
        sb5 sb5Var;
        lq9.v.b("onMediaButtonEvent", new Object[0]);
        KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
        if (keyEvent == null) {
            return true;
        }
        if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (sb5Var = this.a.n) == null) {
            return true;
        }
        sb5Var.r();
        return true;
    }

    @Override // zh3
    public final void onPause() {
        lq9.v.b("onPause", new Object[0]);
        sb5 sb5Var = this.a.n;
        if (sb5Var != null) {
            sb5Var.r();
        }
    }

    @Override // zh3
    public final void onPlay() {
        lq9.v.b("onPlay", new Object[0]);
        sb5 sb5Var = this.a.n;
        if (sb5Var != null) {
            sb5Var.r();
        }
    }

    @Override // zh3
    public final void onSeekTo(long j) {
        lq9.v.b("onSeekTo %d", Long.valueOf(j));
        sb5 sb5Var = this.a.n;
        if (sb5Var == null) {
            return;
        }
        sb5Var.q(new mh3(j));
    }

    @Override // zh3
    public final void onSkipToNext() {
        lq9.v.b("onSkipToNext", new Object[0]);
        sb5 sb5Var = this.a.n;
        if (sb5Var != null) {
            vy8.e("Must be called from the main thread.");
            if (sb5Var.w()) {
                sb5.x(new of7(sb5Var, (byte) 2));
            } else {
                sb5.t();
            }
        }
    }

    @Override // zh3
    public final void onSkipToPrevious() {
        lq9.v.b("onSkipToPrevious", new Object[0]);
        sb5 sb5Var = this.a.n;
        if (sb5Var != null) {
            vy8.e("Must be called from the main thread.");
            if (sb5Var.w()) {
                sb5.x(new of7(sb5Var, (byte) 1));
            } else {
                sb5.t();
            }
        }
    }
}
