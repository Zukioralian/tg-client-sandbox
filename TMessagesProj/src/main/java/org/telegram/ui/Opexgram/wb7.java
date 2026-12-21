package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class wb7 extends sd6 {
    public final /* synthetic */ rd6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb7(rd6 rd6Var, nt1[] nt1VarArr, boolean z, int i) {
        super(nt1VarArr, z, i);
        this.d = rd6Var;
    }

    @Override // sd6
    public final void c(f82 f82Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(f82Var, taskCompletionSource);
    }
}
