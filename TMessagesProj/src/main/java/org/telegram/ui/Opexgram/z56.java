package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

public final class z56 extends BasePendingResult {
    public final /* synthetic */ byte o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z56(kb7 kb7Var, byte b) {
        super(kb7Var);
        this.o = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ oe5 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new im7(status, (byte) 0);
        }
    }
}
