package org.telegram.ui.Opexgram;
import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public final class qd7 extends f82 {
    public final GoogleSignInOptions F;

    public qd7(Context context, Looper looper, ny0 ny0Var, GoogleSignInOptions googleSignInOptions, l82 l82Var, m82 m82Var) {
        super(91, ny0Var, l82Var, m82Var, context, looper);
        bb1 bb1Var;
        Set<Scope> set = (Set) ny0Var.b;
        if (googleSignInOptions != null) {
            bb1Var = new bb1();
            bb1Var.d = new HashSet();
            bb1Var.h = new HashMap();
            bb1Var.d = new HashSet(googleSignInOptions.b);
            bb1Var.a = googleSignInOptions.e;
            bb1Var.b = googleSignInOptions.f;
            bb1Var.c = googleSignInOptions.d;
            bb1Var.e = googleSignInOptions.h;
            bb1Var.f = googleSignInOptions.c;
            bb1Var.g = googleSignInOptions.l;
            bb1Var.h = GoogleSignInOptions.c(googleSignInOptions.n);
            bb1Var.i = googleSignInOptions.p;
        } else {
            bb1Var = new bb1();
            bb1Var.d = new HashSet();
            bb1Var.h = new HashMap();
        }
        bb1Var.i = jd7.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = (HashSet) bb1Var.d;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = (HashSet) bb1Var.d;
        if (hashSet2.contains(GoogleSignInOptions.w)) {
            Scope scope2 = GoogleSignInOptions.v;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (bb1Var.c && (((Account) bb1Var.f) == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.t);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), (Account) bb1Var.f, bb1Var.c, bb1Var.a, bb1Var.b, (String) bb1Var.e, (String) bb1Var.g, (HashMap) bb1Var.h, (String) bb1Var.i);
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
