package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.function.IntConsumer;
import java.lang.ref.WeakReference;

public final class wr1 {
    public final WeakReference a;
    public final vr1 b;
    public final /* synthetic */ xr1 c;

    public wr1(xr1 xr1Var, Context context) {
        this.c = xr1Var;
        this.a = new WeakReference(context);
        vr1 r0 = new vr1(this);
        this.b = r0;
        context.registerDeviceIdChangeListener(new zr0(xr1Var.v.a(xr1Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
