package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;

public abstract class i82 {
    public final Context a;
    public final String b;
    public final pl c;
    public final ve d;
    public final te e;
    public final cf f;
    public final Looper g;
    public final int h;
    public final kb7 i;
    public final b99 j;
    public final o82 k;

    public i82(Context context, ve veVar, te teVar, h82 h82Var) {
        vy8.i(context, "Null context is not permitted.");
        vy8.i(veVar, "Api must not be null.");
        vy8.i(h82Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        vy8.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        String attributionTag = (i < 30 || i < 30) ? null : context.getAttributionTag();
        this.b = attributionTag;
        this.c = i >= 31 ? new pl(context.getAttributionSource()) : null;
        this.d = veVar;
        this.e = teVar;
        this.g = h82Var.b;
        this.f = new cf(veVar, teVar, attributionTag);
        this.i = new kb7(this);
        o82 e = o82.e(applicationContext);
        this.k = e;
        this.h = e.l.getAndIncrement();
        this.j = h82Var.a;
        ya5 ya5Var = e.t;
        ya5Var.sendMessage(ya5Var.obtainMessage(7, this));
    }

    public final di a() {
        di diVar = new di((byte) 12, false);
        Set set = Collections.EMPTY_SET;
        ri riVar = (ri) diVar.b;
        if (riVar == null) {
            riVar = new ri(0);
            diVar.b = riVar;
        }
        riVar.addAll(set);
        Context context = this.a;
        diVar.d = context.getClass().getName();
        diVar.c = context.getPackageName();
        return diVar;
    }

    public final Task b(pr1 pr1Var) {
        vy8.i(((ub7) pr1Var.b).a.b, "Listener has already been released.");
        by5 by5Var = (by5) pr1Var.c;
        vy8.i((ix2) by5Var.b, "Listener has already been released.");
        ub7 ub7Var = (ub7) pr1Var.b;
        o82 o82Var = this.k;
        o82Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        o82Var.c(taskCompletionSource, ub7Var.d, this);
        sb7 sb7Var = new sb7(new fc7(new tb7(ub7Var, by5Var), taskCompletionSource), o82Var.n.get(), this);
        ya5 ya5Var = o82Var.t;
        ya5Var.sendMessage(ya5Var.obtainMessage(8, sb7Var));
        return taskCompletionSource.getTask();
    }

    public final Task c(ix2 ix2Var, int i) {
        vy8.i(ix2Var, "Listener key cannot be null.");
        o82 o82Var = this.k;
        o82Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        o82Var.c(taskCompletionSource, i, this);
        sb7 sb7Var = new sb7(new fc7(ix2Var, taskCompletionSource), o82Var.n.get(), this);
        ya5 ya5Var = o82Var.t;
        ya5Var.sendMessage(ya5Var.obtainMessage(13, sb7Var));
        return taskCompletionSource.getTask();
    }

    public final void d(int i, wu wuVar) {
        wuVar.l();
        o82 o82Var = this.k;
        o82Var.getClass();
        sb7 sb7Var = new sb7(new bc7(i, wuVar), o82Var.n.get(), this);
        ya5 ya5Var = o82Var.t;
        ya5Var.sendMessage(ya5Var.obtainMessage(4, sb7Var));
    }

    public final Task e(int i, sd6 sd6Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        o82 o82Var = this.k;
        o82Var.getClass();
        o82Var.c(taskCompletionSource, sd6Var.c, this);
        sb7 sb7Var = new sb7(new jc7(i, sd6Var, taskCompletionSource, this.j), o82Var.n.get(), this);
        ya5 ya5Var = o82Var.t;
        ya5Var.sendMessage(ya5Var.obtainMessage(4, sb7Var));
        return taskCompletionSource.getTask();
    }

    public i82(Context context, ve veVar, te teVar, b99 b99Var) {
        this(context, veVar, teVar, new h82(b99Var, Looper.getMainLooper()));
    }
}
