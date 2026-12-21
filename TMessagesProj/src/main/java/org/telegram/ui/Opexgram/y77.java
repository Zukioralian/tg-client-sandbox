package org.telegram.ui.Opexgram;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

public final class y77 extends Binder {
    public final j53 a;

    public y77(j53 j53Var) {
        this.a = j53Var;
    }

    public final void a(a87 a87Var) {
        Task b;
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        b = ((pp1) this.a.b).b(a87Var.a);
        b.addOnCompleteListener((Executor) new p7((byte) 1), (OnCompleteListener) new o76(a87Var, (byte) 29));
    }
}
