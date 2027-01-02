package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class oc7 extends la7 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oc7(wt1 wt1Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // la7
    public final void s(rc7 rc7Var) {
        throw new AbstractMethodError();
    }

    @Override // la7
    public final void r(Status status, aw3 aw3Var) {
        switch (this.c) {
            case 0:
                d29.b(status, aw3Var, this.d);
                break;
            default:
                super.r(status, aw3Var);
                break;
        }
    }

    @Override // la7
    public final void t(Status status, cw3 cw3Var) {
        switch (this.c) {
            case 1:
                d29.b(status, cw3Var, this.d);
                break;
            default:
                super.t(status, cw3Var);
                break;
        }
    }
}
