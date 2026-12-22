package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;

public abstract class yh3 {
    public boolean c;
    public bl e;
    public final Object a = new Object();
    public final xh3 b = new xh3(this, (byte) 1);
    public WeakReference d = new WeakReference(null);

    public final void C(di3 di3Var, Handler handler) {
        synchronized (this.a) {
            this.d = new WeakReference(di3Var);
            bl blVar = this.e;
            if (blVar != null) {
                blVar.removeCallbacksAndMessages(null);
            }
            this.e = new bl(this, handler.getLooper(), (byte) 8);
        }
    }

    public final void a(di3 di3Var, Handler handler) {
        if (this.c) {
            this.c = false;
            handler.removeMessages(1);
            nx4 nx4Var = di3Var.g;
            long j = nx4Var == null ? 0L : nx4Var.e;
            boolean z = nx4Var != null && nx4Var.a == 3;
            boolean z2 = (516 & j) != 0;
            boolean z3 = (j & 514) != 0;
            if (z) {
                if (z3) {
                    h();
                }
            } else if (z2) {
                i();
            }
        }
    }

    public boolean g(Intent intent) {
        di3 di3Var;
        bl blVar;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT < 27) {
            synchronized (this.a) {
                di3Var = (di3) this.d.get();
                blVar = this.e;
            }
            if (di3Var != null && blVar != null && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
                qj3 c = di3Var.c();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    a(di3Var, blVar);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    a(di3Var, blVar);
                    return true;
                }
                if (!this.c) {
                    this.c = true;
                    blVar.sendMessageDelayed(blVar.obtainMessage(1, c), ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                blVar.removeMessages(1);
                this.c = false;
                nx4 nx4Var = di3Var.g;
                if (((nx4Var == null ? 0L : nx4Var.e) & 32) != 0) {
                    y();
                }
                return true;
            }
        }
        return false;
    }

    public void B() {
    }

    public void f() {
    }

    public void h() {
    }

    public void i() {
    }

    public void m() {
    }

    public void r() {
    }

    public void y() {
    }

    public void z() {
    }

    public void A(long j) {
    }

    public void b(hd3 hd3Var) {
    }

    public void q(hd3 hd3Var) {
    }

    public void s(long j) {
    }

    public void t(float f) {
    }

    public void u(h85 h85Var) {
    }

    public void v(h85 h85Var) {
    }

    public void w(int i) {
    }

    public void x(int i) {
    }

    public void c(hd3 hd3Var, int i) {
    }

    public void e(String str, Bundle bundle) {
    }

    public void j(String str, Bundle bundle) {
    }

    public void k(String str, Bundle bundle) {
    }

    public void l(Uri uri, Bundle bundle) {
    }

    public void n(String str, Bundle bundle) {
    }

    public void o(String str, Bundle bundle) {
    }

    public void p(Uri uri, Bundle bundle) {
    }

    public void d(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }
}
