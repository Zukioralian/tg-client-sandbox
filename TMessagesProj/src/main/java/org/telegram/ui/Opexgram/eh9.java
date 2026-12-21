package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;

public final class eh9 implements oe5 {
    public final Status a;
    public final je7 b;

    public eh9(Status status, je7 je7Var) {
        this.a = status;
        this.b = je7Var;
    }

    @Override // oe5
    public final Status g() {
        return this.a;
    }
}
