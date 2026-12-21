package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.function.IntConsumer;
import java.lang.ref.WeakReference;

public final class wr1 {
    public final WeakReference a;
    public final vr1 b;
    public final /* synthetic */ xr1 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, vr1] */
    public wr1(xr1 xr1Var, Context context) {
        this.c = xr1Var;
        this.a = new WeakReference(context);
        IntConsumer r0 = new IntConsumer() { // from class: vr1
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                xr1 xr1Var2 = wr1.this.c;
                if (xr1Var2.i0) {
                    return;
                }
                xr1Var2.e1(1, 19, Integer.valueOf(i));
            }

            @Override // java.util.function.IntConsumer
            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return i -> {
                    accept(i);
                    intConsumer.accept(i);
                };
            }
        };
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
