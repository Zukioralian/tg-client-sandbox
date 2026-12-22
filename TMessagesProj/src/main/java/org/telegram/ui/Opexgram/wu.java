package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import android.os.Looper;

public abstract class wu extends BasePendingResult implements xu {
    public final ue o;
    public final ve p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu(ve veVar, kb7 kb7Var) {
        super(Looper.getMainLooper());
        vy8.i(kb7Var, "GoogleApiClient must not be null");
        vy8.i(veVar, "Api must not be null");
        this.o = veVar.b;
        this.p = veVar;
    }

    public abstract void n(f82 f82Var);

    public final void o(Status status) {
        vy8.a("Failed result must not be success", !status.isSuccess());
        setResult(createFailedResult(status));
    }
}
