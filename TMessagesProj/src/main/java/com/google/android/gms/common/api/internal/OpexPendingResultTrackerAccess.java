package com.google.android.gms.common.api.internal;

import java.util.Set;

/** Access to the Play services base 18.8/18.9 tracker and its package-private callback. */
public final class OpexPendingResultTrackerAccess {
    private OpexPendingResultTrackerAccess() {
    }

    public static void track(zacu tracker, BasePendingResult pendingResult) {
        tracker.zaa(pendingResult);
    }

    public static Set<BasePendingResult> results(zacu tracker) {
        return tracker.zab;
    }
}
