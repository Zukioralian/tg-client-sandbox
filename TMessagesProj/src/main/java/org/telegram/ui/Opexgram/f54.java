package org.telegram.ui.Opexgram;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayDeque;
import java.util.Iterator;

public final class f54 {
    public final Runnable a;
    public final yj c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public final ArrayDeque b = new ArrayDeque();
    public boolean f = false;

    public f54(Runnable runnable) {
        this.a = runnable;
        if (o40.a()) {
            this.c = new yj(this, (byte) 10);
            this.d = c54.a(new j43(this, (byte) 28));
        }
    }

    public final void a() {
        Iterator descendingIterator = this.b.descendingIterator();
        while (descendingIterator.hasNext()) {
            e22 e22Var = (e22) descendingIterator.next();
            if (e22Var.a) {
                l22 l22Var = e22Var.d;
                l22Var.x(true);
                if (l22Var.h.a) {
                    l22Var.N();
                    return;
                } else {
                    l22Var.g.a();
                    return;
                }
            }
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void b() {
        boolean z;
        Iterator descendingIterator = this.b.descendingIterator();
        while (true) {
            if (!descendingIterator.hasNext()) {
                z = false;
                break;
            } else if (((e22) descendingIterator.next()).a) {
                z = true;
                break;
            }
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher != null) {
            boolean z2 = this.f;
            OnBackInvokedCallback onBackInvokedCallback = this.d;
            if (z) {
                if (z2) {
                    return;
                }
                c54.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.f = true;
                return;
            }
            if (z2) {
                c54.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }
}
