package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;

public final class gc8 implements oe5 {
    public final Status a;
    public final int b;

    public gc8(Status status, int i) {
        this.a = status;
        this.b = i;
    }

    @Override // oe5
    public final Status g() {
        return this.a;
    }
}
