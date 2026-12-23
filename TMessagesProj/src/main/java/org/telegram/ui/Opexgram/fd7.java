package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.json.JSONException;

public final class fd7 extends o87 {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public fd7(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    @Override
    public boolean b(int code, Parcel data, Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean e(Parcel data, int code) {
        throw new AbstractMethodError();
    }

    @Override
    public void f(Status status, qq1 value) {
        throw new AbstractMethodError();
    }

    @Override
    public void n(Status status, pk2 value) {
        throw new AbstractMethodError();
    }

    @Override // o87
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        BasePendingResult basePendingResult;
        String e;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Status status = (Status) nd7.a(parcel, Status.CREATOR);
                qv qvVar = (qv) nd7.a(parcel, qv.CREATOR);
                nd7.b(parcel);
                d29.a(status, qvVar, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    r();
                    x66 a = x66.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.r;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(x66.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    x82 a2 = uo8.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        kb7 kb7Var = a2.i;
                        Context context = a2.a;
                        boolean z = a2.h() == 3;
                        yd7.a.a("Revoking access", new Object[0]);
                        String e3 = x66.a(context).e("refreshToken");
                        yd7.b(context);
                        if (!z) {
                            wd7 wd7Var = new wd7(kb7Var, (byte) 1);
                            kb7Var.b.d(1, wd7Var);
                            basePendingResult = wd7Var;
                        } else if (e3 == null) {
                            w03 w03Var = kd7.c;
                            Status status2 = new Status(4, null, null, null);
                            vy8.a("Status code must not be SUCCESS", !status2.isSuccess());
                            basePendingResult = new zb7(status2);
                            basePendingResult.setResult(status2);
                        } else {
                            kd7 kd7Var = new kd7(e3);
                            new Thread(kd7Var).start();
                            basePendingResult = kd7Var.b;
                        }
                        ql7.a(basePendingResult, new dc9((byte) 24));
                    } else {
                        a2.g();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    r();
                    zd7.D(revocationBoundService).E();
                }
                return true;
        }
    }

    public final void r() {
        if (!f39.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(nv1.j(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd7(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
