package org.telegram.ui.Opexgram;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

public final class z82 implements oe5 {
    public final Status a;
    public final GoogleSignInAccount b;

    public z82(GoogleSignInAccount googleSignInAccount, Status status) {
        this.b = googleSignInAccount;
        this.a = status;
    }

    @Override // oe5
    public final Status g() {
        return this.a;
    }
}
