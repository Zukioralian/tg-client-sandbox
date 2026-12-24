package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.HashSet;
import java.util.Set;

public final class qd7 extends f82 {
    public final GoogleSignInOptions F;

    public qd7(Context context, Looper looper, ny0 ny0Var, GoogleSignInOptions googleSignInOptions, l82 l82Var, m82 m82Var) {
        super(91, ny0Var, l82Var, m82Var, context, looper);
        Set<Scope> set = (Set) ny0Var.b;
        HashSet<Scope> scopes = new HashSet<>();
        if (googleSignInOptions != null) {
            scopes.addAll(googleSignInOptions.getScopes());
        }
        scopes.addAll(set);
        if (scopes.contains(GoogleSignInOptions.zae) && scopes.contains(GoogleSignInOptions.zad)) {
            scopes.remove(GoogleSignInOptions.zad);
        }
        if (googleSignInOptions != null && googleSignInOptions.isIdTokenRequested() && (googleSignInOptions.getAccount() == null || !scopes.isEmpty())) {
            scopes.add(GoogleSignInOptions.zac);
        }
        GoogleSignInOptions.Builder builder = new GoogleSignInOptions.Builder();
        for (Scope scope : scopes) {
            builder.requestScopes(scope, new Scope[0]);
        }
        if (googleSignInOptions != null) {
            if (googleSignInOptions.isIdTokenRequested()) {
                builder.requestIdToken(googleSignInOptions.getServerClientId());
            }
            if (googleSignInOptions.isServerAuthCodeRequested()) {
                builder.requestServerAuthCode(googleSignInOptions.getServerClientId(), googleSignInOptions.isForceCodeForRefreshToken());
            }
            if (googleSignInOptions.getAccount() != null) {
                builder.setAccountName(googleSignInOptions.getAccount().name);
            }
        }
        builder.setLogSessionId(jd7.a());
        this.F = builder.build();
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof ae7 ? (ae7) queryLocalInterface : new ae7(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // uu
    public final int i() {
        return 12451000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // uu
    public final Intent m() {
        return yd7.a(this.h, this.F);
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
