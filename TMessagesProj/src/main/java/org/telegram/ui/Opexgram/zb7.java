package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

public final class zb7 extends BasePendingResult {
    public final Status o;

    public zb7(Status status) {
        super((com.google.android.gms.common.api.GoogleApiClient) null);
        this.o = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final Status createFailedResult(Status status) {
        return this.o;
    }
}
