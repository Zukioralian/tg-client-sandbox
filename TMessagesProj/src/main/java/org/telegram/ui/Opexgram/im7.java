package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;

public final class im7 implements oe5, com.google.android.gms.common.api.Result {
    public final /* synthetic */ byte a;
    public final Status b;

    public /* synthetic */ im7(Status status, byte b) {
        this.a = b;
        this.b = status;
    }

    @Override // oe5
    public final Status g() {
        byte b = this.a;
        return this.b;
    }

    @Override
    public Status getStatus() {
        return b;
    }
}
