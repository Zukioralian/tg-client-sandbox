package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

public final class gc1 implements le2, me2 {
    public final ut2 a;
    public final Context b;
    public final a55 c;
    public final Set d;
    public final Executor e;

    public gc1(Context context, String str, Set set, a55 a55Var, Executor executor) {
        this.a = new ut2(new my0(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = a55Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        oe2 oe2Var = (oe2) this.a.get();
        if (!oe2Var.g(currentTimeMillis)) {
            return 1;
        }
        oe2Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? sv.i(this.b) : true) {
            return Tasks.call(this.e, new fc1(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? sv.i(this.b) : true) {
            Tasks.call(this.e, new fc1(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
