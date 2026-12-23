package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;

public interface oe5 extends com.google.android.gms.common.api.Result {
    Status g();

    @Override
    default Status getStatus() {
        return g();
    }
}
