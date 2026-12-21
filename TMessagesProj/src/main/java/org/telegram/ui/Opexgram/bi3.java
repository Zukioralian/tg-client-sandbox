package org.telegram.ui.Opexgram;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.content.Context;
import android.media.session.MediaSession;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.d;
import java.util.ArrayList;

public class bi3 implements ai3 {
    public final MediaSession a;
    public final d b;
    public final MediaSessionCompat.Token c;
    public final Object d = new Object();
    public final RemoteCallbackList e = new RemoteCallbackList();
    public PlaybackStateCompat f;
    public ArrayList g;
    public MediaMetadataCompat h;
    public byte i;
    public int j;
    public zh3 k;
    public rj3 l;

    public bi3(Context context, String str) {
        MediaSession c = c(context, str);
        this.a = c;
        d dVar = new d(this);
        this.b = dVar;
        this.c = new MediaSessionCompat.Token(c.getSessionToken(), dVar);
        c.setFlags(3);
    }

    @Override // ai3
    public void a(rj3 rj3Var) {
        synchronized (this.d) {
            this.l = rj3Var;
        }
    }

    @Override // ai3
    public rj3 b() {
        rj3 rj3Var;
        synchronized (this.d) {
            rj3Var = this.l;
        }
        return rj3Var;
    }

    public MediaSession c(Context context, String str) {
        return new MediaSession(context, str);
    }

    public final zh3 d() {
        zh3 zh3Var;
        synchronized (this.d) {
            zh3Var = this.k;
        }
        return zh3Var;
    }

    public final void e(zh3 zh3Var, Handler handler) {
        synchronized (this.d) {
            this.k = zh3Var;
            this.a.setCallback(zh3Var == null ? null : zh3Var.mCallbackFwk, handler);
            if (zh3Var != null) {
                zh3Var.setSessionImpl(this, handler);
            }
        }
    }
}
