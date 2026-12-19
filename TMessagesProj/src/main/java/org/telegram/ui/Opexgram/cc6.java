package org.telegram.ui.Opexgram;
import android.os.Handler;
import java.util.ArrayList;

public final class cc6 {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public cc6(Handler handler) {
        this.a = handler;
    }

    public static bc6 d() {
        bc6 bc6Var;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            bc6Var = arrayList.isEmpty() ? new bc6() : (bc6) arrayList.remove(arrayList.size() - 1);
        }
        return bc6Var;
    }

    public final bc6 a(int i) {
        bc6 d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final bc6 b(int i, int i2, int i3) {
        bc6 d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final bc6 c(int i, Object obj) {
        bc6 d = d();
        d.a = this.a.obtainMessage(i, obj);
        return d;
    }

    public final void e(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void f() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void g(int i) {
        wy8.g(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
