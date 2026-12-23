package org.telegram.ui.Opexgram;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

public final class ah3 {
    public final ug3 a;
    public final int b;
    public final ch3 c;
    public final ch3 d;
    public final ch3 e;
    public final ArrayList f;
    public final WeakReference g;
    public c80 h = null;
    public boolean i = false;
    public boolean j = false;

    public ah3(a82 a82Var, ch3 ch3Var, ug3 ug3Var, int i, ch3 ch3Var2, ArrayList arrayList) {
        this.g = new WeakReference(a82Var);
        this.d = ch3Var;
        this.a = ug3Var;
        this.b = i;
        this.c = a82Var.d;
        this.e = ch3Var2;
        this.f = arrayList != null ? new ArrayList(arrayList) : null;
        a82Var.a.postDelayed(new zg3(this, (byte) 1), 15000L);
    }

    public final void a() {
        if (this.i || this.j) {
            return;
        }
        this.j = true;
        ug3 ug3Var = this.a;
        if (ug3Var != null) {
            ug3Var.h(0);
            ug3Var.d();
        }
    }

    public final void b() {
        c80 c80Var;
        eh3.b();
        if (this.i || this.j) {
            return;
        }
        WeakReference weakReference = this.g;
        a82 a82Var = (a82) weakReference.get();
        if (a82Var == null || a82Var.g != this || ((c80Var = this.h) != null && c80Var.isCancelled())) {
            a();
            return;
        }
        this.i = true;
        a82Var.g = null;
        a82 a82Var2 = (a82) weakReference.get();
        ch3 ch3Var = this.c;
        int i = this.b;
        if (a82Var2 != null) {
            HashMap hashMap = a82Var2.b;
            if (a82Var2.d == ch3Var) {
                Message obtainMessage = a82Var2.a.obtainMessage(263, ch3Var);
                obtainMessage.arg1 = i;
                obtainMessage.sendToTarget();
                ug3 ug3Var = a82Var2.e;
                if (ug3Var != null) {
                    ug3Var.h(i);
                    a82Var2.e.d();
                }
                if (!hashMap.isEmpty()) {
                    for (Object value : hashMap.values()) {
                        ug3 ug3Var2 = (ug3) value;
                        ug3Var2.h(i);
                        ug3Var2.d();
                    }
                    hashMap.clear();
                }
                a82Var2.e = null;
            }
        }
        a82 a82Var3 = (a82) weakReference.get();
        if (a82Var3 != null) {
            ch3 ch3Var2 = this.d;
            a82Var3.d = ch3Var2;
            a82Var3.e = this.a;
            x72 x72Var = a82Var3.a;
            ch3 ch3Var3 = this.e;
            if (ch3Var3 == null) {
                Message obtainMessage2 = x72Var.obtainMessage(262, new hr4(ch3Var, ch3Var2));
                obtainMessage2.arg1 = i;
                obtainMessage2.sendToTarget();
            } else {
                Message obtainMessage3 = x72Var.obtainMessage(264, new hr4(ch3Var3, ch3Var2));
                obtainMessage3.arg1 = i;
                obtainMessage3.sendToTarget();
            }
            a82Var3.b.clear();
            a82Var3.g();
            a82Var3.l();
            ArrayList arrayList = this.f;
            if (arrayList != null) {
                a82Var3.d.n(arrayList);
            }
        }
    }
}
