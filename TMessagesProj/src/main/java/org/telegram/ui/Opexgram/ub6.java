package org.telegram.ui.Opexgram;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;

public final class ub6 extends BroadcastReceiver {
    public final /* synthetic */ byte a = 0;
    public Context b;
    public Object c;

    public ub6(e49 e49Var) {
        this.c = e49Var;
    }

    public final void a() {
        if (Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3))) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        vb6 vb6Var = (vb6) this.c;
        if (vb6Var != null) {
            Context context = vb6Var.c.b;
            this.b = context;
            context.registerReceiver(this, intentFilter);
        }
    }

    public final synchronized void b() {
        Context context = this.b;
        if (context != null) {
            context.unregisterReceiver(this);
        }
        this.b = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                vb6 vb6Var = (vb6) this.c;
                if (vb6Var != null && vb6Var.a()) {
                    if (Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3))) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    vb6 vb6Var2 = (vb6) this.c;
                    FirebaseMessaging firebaseMessaging = vb6Var2.c;
                    FirebaseMessaging.b(vb6Var2, 0L);
                    Context context2 = this.b;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.c = null;
                    break;
                }
                break;
            default:
                Uri data = intent.getData();
                if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
                    ((e49) this.c).a();
                    b();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ub6() {
    }
}
