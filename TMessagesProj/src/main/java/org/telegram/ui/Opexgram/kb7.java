package org.telegram.ui.Opexgram;

import com.google.android.gms.common.api.GoogleApiClient;

public final class kb7 extends n82 {
    public final i82 b;
    private GoogleApiClient sdkClient;

    public kb7(i82 i82Var) {
        this.b = i82Var;
    }

    final synchronized GoogleApiClient sdkClient() {
        if (this.sdkClient == null) {
            this.sdkClient = new GoogleApiClientBridge(this);
        }
        return this.sdkClient;
    }
}
