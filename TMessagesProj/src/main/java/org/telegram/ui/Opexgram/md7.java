package org.telegram.ui.Opexgram;
import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

public final class md7 {
    public vy2 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile wk g;
    public volatile wk h;
    public final Semaphore i;
    public final Set j;

    public md7(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.i = new Semaphore(0);
        this.j = set;
    }

    public final void a() {
        if (this.h != null || this.g == null) {
            return;
        }
        this.g.getClass();
        if (this.f == null) {
            this.f = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        wk wkVar = this.g;
        Executor executor = this.f;
        if (wkVar.b == 1) {
            wkVar.b = 2;
            executor.execute(wkVar.a);
            return;
        }
        int E = yz4.E(wkVar.b);
        if (E == 1) {
            le6.f("Cannot execute task: the task is already running.");
        } else if (E != 2) {
            le6.f("We should never reach this state");
        } else {
            le6.f("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
    }

    public final boolean b() {
        if (this.g == null) {
            return false;
        }
        boolean z = this.b;
        if (!z) {
            if (z) {
                c();
            } else {
                this.e = true;
            }
        }
        wk wkVar = this.h;
        wk wkVar2 = this.g;
        if (wkVar != null) {
            wkVar2.getClass();
            this.g = null;
            return false;
        }
        wkVar2.getClass();
        wk wkVar3 = this.g;
        wkVar3.c.set(true);
        boolean cancel = wkVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new wk(this);
        a();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=0}");
        return sb.toString();
    }
}
