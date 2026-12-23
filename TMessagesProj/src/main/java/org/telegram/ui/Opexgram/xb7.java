package org.telegram.ui.Opexgram;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.OpexPendingResultTrackerAccess;
import com.google.android.gms.common.api.internal.zacu;
import java.util.Set;

public final class xb7 {
    private final zacu a = new zacu();

    public final void a(BasePendingResult pendingResult) {
        OpexPendingResultTrackerAccess.track(this.a, pendingResult);
    }

    public final Set<BasePendingResult> b() {
        return OpexPendingResultTrackerAccess.results(this.a);
    }

    public final void c() {
        this.a.zab();
    }
}
