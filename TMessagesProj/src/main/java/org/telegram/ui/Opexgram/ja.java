package org.telegram.ui.Opexgram;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.EmojiThemes;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.SharedMediaLayout;

public final /* synthetic */ class ja implements AlertDialog.OnButtonClickListener, lx2, ImageReceiver.ImageReceiverDelegate, lk3, ok3, MessagesStorage.StringCallback, m01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ja(wc wcVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = wcVar;
        this.c = i;
        this.b = j;
    }

    @Override // m01
    public final void accept(Object obj) {
        xa6 xa6Var = (xa6) this.d;
        p61 p61Var = (p61) obj;
        xa6Var.h.getClass();
        byte[] d = su0.d(p61Var.a, p61Var.c);
        sr4 sr4Var = xa6Var.c;
        sr4Var.L(d.length, d);
        xa6Var.a.sampleData(sr4Var, d.length);
        long j = p61Var.b;
        t02 t02Var = xa6Var.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            wy8.p(t02Var.y == Long.MAX_VALUE);
        } else {
            long j3 = t02Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        xa6Var.a.sampleMetadata(j2, this.c | 1, d.length, 0, null);
    }

    @Override // lk3
    public final void c(ky4 ky4Var, rh3 rh3Var) {
        rk3 rk3Var = (rk3) this.d;
        ky4Var.h(rk3Var.f(rh3Var, ky4Var, this.c), this.b);
    }

    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        EmojiThemes.f((Utilities.Callback) this.d, this.c, this.b, imageReceiver, z, z2, z3);
    }

    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
    }

    @Override // ok3
    public final Object e(wi3 wi3Var, rh3 rh3Var, int i) {
        long j;
        try {
            sj2 a = c50.a((IBinder) this.d);
            pj2 p = sj2.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(zd3.a(rh3Var.c, bundle));
            }
            gb5 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                wi3Var.t();
                i3 = wi3Var.t.e0();
                wi3Var.t();
                j = wi3Var.t.getCurrentPosition();
            } else {
                j = this.b;
            }
            return wi3Var.o(rh3Var, f, i3, j);
        } catch (RuntimeException e) {
            ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return lo8.b(e);
        }
    }

    public final void invoke(Object obj) {
        ((xc) obj).k((wc) this.d, this.c, this.b);
    }

    public final void onAnimationReady(ImageReceiver imageReceiver) {
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                AlertsCreator.J1(this.b, this.c, (EditText) obj, alertDialog, i);
                break;
            default:
                AlertsCreator.q2(this.b, this.c, (Runnable) obj, alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.messenger.MessagesStorage.StringCallback
    public final void run(String str) {
        SharedMediaLayout.Y0((SharedMediaLayout) this.d, this.b, this.c, str);
    }

    public /* synthetic */ ja(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ ja(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ ja(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }
}
