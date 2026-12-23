package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

public final class z56 extends BasePendingResult<com.google.android.gms.common.api.Result> {
    public final /* synthetic */ byte o;

    public /* synthetic */ z56(kb7 kb7Var, byte b) {
        super(kb7Var == null ? null : kb7Var.sdkClient());
        this.o = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final com.google.android.gms.common.api.Result createFailedResult(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new im7(status, (byte) 0);
        }
    }
}
