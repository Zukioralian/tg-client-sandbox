package org.telegram.ui.Opexgram;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

public final class jx1 extends BroadcastReceiver {
    public static final AtomicReference b = new AtomicReference();
    public final Context a;

    public jx1(Context context) {
        this.a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (kx1.j) {
            Iterator it = ((ki) kx1.k.values()).iterator();
            while (it.hasNext()) {
                ((kx1) it.next()).e();
            }
        }
        this.a.unregisterReceiver(this);
    }
}
