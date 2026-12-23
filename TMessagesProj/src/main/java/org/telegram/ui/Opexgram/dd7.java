package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Objects;
import java.util.Map;

public final class dd7 implements com.google.android.gms.common.api.PendingResult.StatusListener {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ by5 b;

    public dd7(by5 by5Var, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(by5Var);
        this.b = by5Var;
    }

    @Override
    public final void onComplete(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
