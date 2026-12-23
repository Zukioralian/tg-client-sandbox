package com.google.android.gms.common.api.internal;

import java.util.Set;

/** Access to the SDK tracker whose concrete consumption callback is package-private. */
public final class OpexPendingResultTrackerAccess {
    private OpexPendingResultTrackerAccess() {
    }

    public static void track(zadc tracker, BasePendingResult pendingResult) {
        tracker.zaa(pendingResult);
    }

    public static Set<BasePendingResult> results(zadc tracker) {
        return tracker.zab;
    }
}
