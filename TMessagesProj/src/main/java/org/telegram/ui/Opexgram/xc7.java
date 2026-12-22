package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

public final class xc7 implements pu4 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ qu4 c;

    public xc7(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, qu4 qu4Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = qu4Var;
    }

    @Override // pu4
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(vu7.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vy8.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.l);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        vy8.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.j(basePendingResult.j()));
    }
}
