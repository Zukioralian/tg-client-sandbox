package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class cf7 extends o87 {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cf7(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // o87
    public final void o(Status status, boolean z) {
        switch (this.b) {
            case 1:
                d29.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // o87
    public final void p(Status status, dt4 dt4Var) {
        switch (this.b) {
            case 0:
                int i = zq.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(vu7.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(dt4Var);
                    break;
                }
        }
    }

    @Override // o87
    public final void q(int i, boolean z) {
        switch (this.b) {
            case 1:
                d29.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
