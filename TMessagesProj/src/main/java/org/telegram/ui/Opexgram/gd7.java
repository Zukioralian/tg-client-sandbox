package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class gd7 extends di2 {
    public final /* synthetic */ TaskCompletionSource b;

    public gd7(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // di2
    public final void r(Status status) {
        d29.a(status, null, this.b);
    }
}
