package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class ia7 extends ea7 {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ ea7 l;
    public final /* synthetic */ t87 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia7(t87 t87Var, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, ea7 ea7Var) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.l = ea7Var;
        this.n = t87Var;
    }

    @Override // ea7
    public final void b() {
        synchronized (this.n.f) {
            t87 t87Var = this.n;
            TaskCompletionSource taskCompletionSource = this.h;
            t87Var.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new by5(t87Var, taskCompletionSource, (byte) 7));
            if (this.n.l.getAndIncrement() > 0) {
                this.n.b.b("Already connected to the service.", new Object[0]);
            }
            t87.b(this.n, this.l);
        }
    }
}
