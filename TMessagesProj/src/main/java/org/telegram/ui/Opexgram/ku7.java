package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class ku7 extends uw8 {
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ tv7 c;

    public ku7(TaskCompletionSource taskCompletionSource, tv7 tv7Var) {
        this.b = taskCompletionSource;
        this.c = tv7Var;
    }

    @Override // z19
    public final void j(qf8 qf8Var) {
        d29.a(qf8Var.a, null, this.b);
    }

    @Override // z19
    public final void zze() {
        this.c.r();
    }
}
