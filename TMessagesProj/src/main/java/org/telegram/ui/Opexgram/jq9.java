package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.HandlerThread;
import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public final class jq9 implements OnSuccessListener {
    public static jq9 e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public jq9(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new hh9(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public static synchronized jq9 b(Context context) {
        jq9 jq9Var;
        synchronized (jq9.class) {
            jq9Var = e;
            if (jq9Var == null) {
                jq9Var = new jq9(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new w34("MessengerIpcClient"))));
                e = jq9Var;
            }
        }
        return jq9Var;
    }

    public final void a() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            wy8.p(this.a > 0);
            int i = this.a - 1;
            this.a = i;
            if (i == 0 && (handlerThread = (HandlerThread) this.d) != null) {
                handlerThread.quit();
                this.d = null;
                this.c = null;
            }
        }
    }

    public final synchronized Task c(al9 al9Var) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(al9Var.toString()));
        }
        if (!((hh9) this.d).a(al9Var)) {
            hh9 hh9Var = new hh9(this);
            this.d = hh9Var;
            hh9Var.a(al9Var);
        }
        return al9Var.b.getTask();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        ag8 ag8Var = (ag8) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        or5 or5Var = ag8Var.a;
        vy8.h(or5Var);
        kn7 kn7Var = ag8Var.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                x19 x19Var = new x19(sharedPreferences, ag8Var, ag8Var.c, bundle, str);
                or5Var.a(new a76((Object) x19Var, (byte) 12));
                if (kn7Var == null) {
                    sw8 sw8Var = new sw8(x19Var, (byte) 0);
                    kn7.i.b("register callback = %s", sw8Var);
                    vy8.e("Must be called from the main thread.");
                    kn7Var.b.add(sw8Var);
                    return;
                }
                return;
            }
            return;
        }
        dg7 dg7Var = ag8Var.c;
        wv0 wv0Var = new wv0();
        wv0Var.a = ag8Var;
        wv0Var.b = dg7Var;
        wv0Var.c = str;
        wv0Var.e = new j95((Object) wv0Var, (byte) 18);
        or5Var.a(new k95((Object) wv0Var, (byte) 23));
        if (kn7Var != null) {
            sw8 sw8Var2 = new sw8(wv0Var, (byte) 1);
            kn7.i.b("register callback = %s", sw8Var2);
            vy8.e("Must be called from the main thread.");
            kn7Var.b.add(sw8Var2);
        }
        if (i != 1) {
        }
        x19 x19Var2 = new x19(sharedPreferences, ag8Var, ag8Var.c, bundle, str);
        or5Var.a(new a76((Object) x19Var2, (byte) 12));
        if (kn7Var == null) {
        }
    }

    public /* synthetic */ jq9(ag8 ag8Var, String str, int i, SharedPreferences sharedPreferences) {
        this.b = ag8Var;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }

    public jq9(String str, ArrayList arrayList, ArrayList arrayList2, int i) {
        this.a = i;
        this.d = str;
        this.b = arrayList;
        this.c = arrayList2;
    }

    public jq9() {
        this.b = new Object();
        this.c = null;
        this.d = null;
        this.a = 0;
    }
}
