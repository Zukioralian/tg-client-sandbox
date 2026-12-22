package org.telegram.ui.Opexgram;
import android.os.Handler;

public final class i15 implements qu2 {
    public static final i15 n = new i15();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final su2 f = new su2(this);
    public final as4 h = new as4(this, (byte) 18);
    public final zd7 l = new zd7(this);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(gu2.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // qu2
    public final iu2 getLifecycle() {
        return this.f;
    }
}
