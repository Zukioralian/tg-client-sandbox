package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;

public abstract class vu7 {
    public static we a(Status status) {
        return status.hasResolution() ? new yd5(status) : new we(status);
    }
}
