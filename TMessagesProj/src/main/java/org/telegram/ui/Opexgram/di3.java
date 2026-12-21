package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;

public class di3 {
    public final MediaSession a;
    public final ci3 b;
    public final mi3 c;
    public final Bundle e;
    public nx4 g;
    public ArrayList h;
    public ie3 i;
    public byte j;
    public int k;
    public yh3 l;
    public qj3 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public di3(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        ci3 ci3Var = new ci3(this);
        this.b = ci3Var;
        this.c = new mi3(a.getSessionToken(), ci3Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final yh3 b() {
        yh3 yh3Var;
        synchronized (this.d) {
            yh3Var = this.l;
        }
        return yh3Var;
    }

    public qj3 c() {
        qj3 qj3Var;
        synchronized (this.d) {
            qj3Var = this.m;
        }
        return qj3Var;
    }

    public void d(qj3 qj3Var) {
        synchronized (this.d) {
            this.m = qj3Var;
        }
    }
}
