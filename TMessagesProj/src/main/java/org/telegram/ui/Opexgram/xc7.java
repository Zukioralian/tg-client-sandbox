package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

public final class xc7 implements com.google.android.gms.common.api.PendingResult.StatusListener {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ qu4 c;

    public xc7(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, qu4 qu4Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = qu4Var;
    }

    @Override
    public final void onComplete(Status status) {
        if (!status.isSuccess()) {
            this.b.setException(vu7.a(status));
            return;
        }
        this.b.setResult(this.c.j(this.a.await(0L, TimeUnit.MILLISECONDS)));
    }
}
