package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.uf3;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

public final class rf3 implements IBinder.DeathRecipient {
    public final aa3 a = new aa3(this);
    public qb1 b;
    public ba3 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ zf e;

    public rf3(zf zfVar, byte b) {
        this.d = b;
        this.e = zfVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        zf zfVar = this.e;
        switch (b) {
            case 0:
                uf3 uf3Var = (uf3) zfVar;
                uf3Var.g0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                uf3Var.p();
                uf3Var.o(false);
                break;
            default:
                qg3 qg3Var = (qg3) zfVar;
                qg3Var.W = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                qg3Var.f();
                qg3Var.j();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                uf3 uf3Var = (uf3) this.e;
                uf3Var.f0 = playbackStateCompat;
                uf3Var.o(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        zf zfVar = this.e;
        switch (b) {
            case 0:
                uf3 uf3Var = (uf3) zfVar;
                pr1 pr1Var = uf3Var.d0;
                if (pr1Var != null) {
                    pr1Var.O(uf3Var.e0);
                    uf3Var.d0 = null;
                    break;
                }
                break;
            default:
                qg3 qg3Var = (qg3) zfVar;
                pr1 pr1Var2 = qg3Var.U;
                if (pr1Var2 != null) {
                    pr1Var2.O(qg3Var.V);
                    qg3Var.U = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        qb1 qb1Var = this.b;
        if (qb1Var != null) {
            Message obtainMessage = qb1Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            qb1 qb1Var = new qb1(this, handler.getLooper());
            this.b = qb1Var;
            qb1Var.b = true;
        } else {
            qb1 qb1Var2 = this.b;
            if (qb1Var2 != null) {
                qb1Var2.b = false;
                qb1Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
