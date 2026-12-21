package org.telegram.ui.Opexgram;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

public final class wd7 extends wu {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd7(kb7 kb7Var, byte b) {
        super(pp.a, kb7Var);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, xu
    public final /* bridge */ /* synthetic */ void a(oe5 oe5Var) {
        a(oe5Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ oe5 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // wu
    public final void n(f82 f82Var) {
        switch (this.q) {
            case 0:
                qd7 qd7Var = (qd7) f82Var;
                ae7 ae7Var = (ae7) qd7Var.k();
                td7 td7Var = new td7(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = qd7Var.F;
                Parcel e = ae7Var.e();
                int i = nd7.a;
                e.writeStrongBinder(td7Var);
                nd7.c(e, googleSignInOptions);
                ae7Var.f(e, 102);
                break;
            default:
                qd7 qd7Var2 = (qd7) f82Var;
                ae7 ae7Var2 = (ae7) qd7Var2.k();
                td7 td7Var2 = new td7(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = qd7Var2.F;
                Parcel e2 = ae7Var2.e();
                int i2 = nd7.a;
                e2.writeStrongBinder(td7Var2);
                nd7.c(e2, googleSignInOptions2);
                ae7Var2.f(e2, 103);
                break;
        }
    }
}
