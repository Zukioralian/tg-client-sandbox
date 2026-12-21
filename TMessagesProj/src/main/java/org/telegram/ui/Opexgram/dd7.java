package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Objects;
import java.util.Map;

public final class dd7 implements pu4 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ by5 b;

    public dd7(by5 by5Var, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(by5Var);
        this.b = by5Var;
    }

    @Override // pu4
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
