package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

public final class pc9 extends Handler {
    public boolean a;
    public final v99 b;
    public final /* synthetic */ r37 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc9(r37 r37Var, Looper looper) {
        super(looper);
        this.c = r37Var;
        this.b = new v99();
    }

    public final synchronized void a(String str) {
        ComponentName componentName;
        if (this.a) {
            if (Log.isLoggable("WearableLS", 2)) {
                componentName = this.c.zza;
                Log.v("WearableLS", "unbindService: " + str + ", " + String.valueOf(componentName));
            }
            try {
                this.c.unbindService(this.b);
            } catch (RuntimeException e) {
                Log.e("WearableLS", "Exception when unbinding from local service", e);
            }
            this.a = false;
        }
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        Intent intent;
        ComponentName componentName;
        synchronized (this) {
            if (!this.a) {
                if (Log.isLoggable("WearableLS", 2)) {
                    componentName = this.c.zza;
                    Log.v("WearableLS", "bindService: ".concat(String.valueOf(componentName)));
                }
                r37 r37Var = this.c;
                intent = r37Var.zzd;
                r37Var.bindService(intent, this.b, 1);
                this.a = true;
            }
        }
        try {
            super.dispatchMessage(message);
        } finally {
            if (!hasMessages(0)) {
                a("dispatch");
            }
        }
    }
}
