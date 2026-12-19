package org.telegram.ui.Opexgram;

public class ay3 extends by2 {
    public final void i(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == by2.k;
            this.f = obj;
        }
        if (z) {
            hi.a().b(this.j);
        }
    }
}
