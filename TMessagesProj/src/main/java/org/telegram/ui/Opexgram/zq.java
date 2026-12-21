package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.app.FragmentTransaction;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.tasks.Task;

public abstract class zq {
    public static final long a = SystemClock.elapsedRealtime();
    public static final /* synthetic */ int b = 0;

    public static void a(Task task, Activity activity) {
        rq7 rq7Var = new rq7();
        int incrementAndGet = rq7.f.incrementAndGet();
        rq7Var.a = incrementAndGet;
        rq7.e.put(incrementAndGet, rq7Var);
        rq7.d.postDelayed(rq7Var, 600000L);
        task.addOnCompleteListener(rq7Var);
        FragmentTransaction beginTransaction = activity.getFragmentManager().beginTransaction();
        int i = rq7Var.a;
        Bundle bundle = new Bundle();
        bundle.putInt("resolveCallId", i);
        bundle.putInt("requestCode", 991);
        bundle.putLong("initializationElapsedRealtime", a);
        ww7 ww7Var = new ww7();
        ww7Var.setArguments(bundle);
        int i2 = rq7Var.a;
        StringBuilder sb = new StringBuilder(58);
        sb.append("com.google.android.gms.wallet.AutoResolveHelper");
        sb.append(i2);
        beginTransaction.add(ww7Var, sb.toString()).commit();
    }

    public static void b(Activity activity, int i, int i2, Intent intent) {
        PendingIntent createPendingResult = activity.createPendingResult(i, intent, 1073741824);
        if (createPendingResult == null) {
            if (Log.isLoggable("AutoResolveHelper", 5)) {
                Log.w("AutoResolveHelper", "Null pending result returned when trying to deliver task result!");
            }
        } else {
            try {
                createPendingResult.send(i2);
            } catch (PendingIntent.CanceledException e) {
                if (Log.isLoggable("AutoResolveHelper", 6)) {
                    Log.e("AutoResolveHelper", "Exception sending pending result", e);
                }
            }
        }
    }
}
