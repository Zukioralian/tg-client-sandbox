package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;

public final /* synthetic */ class xi4 implements Runnable {
    public final /* synthetic */ ej4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Bitmap d;
    public final /* synthetic */ Bitmap e;
    public final /* synthetic */ float f;

    public /* synthetic */ xi4(ej4 ej4Var, int i, int i2, Bitmap bitmap, Bitmap bitmap2, float f) {
        this.a = ej4Var;
        this.b = i;
        this.c = i2;
        this.d = bitmap;
        this.e = bitmap2;
        this.f = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.u(this.b, (String) null, this.c, this.d, this.e, this.f, true, false, false, true);
    }
}
