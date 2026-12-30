package org.telegram.ui.Opexgram;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

public abstract class la7 extends o87 implements IInterface, o87.CommonTransactions {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la7(byte b) {
        super(b == 1
                ? "com.google.android.gms.signin.internal.ISignInCallbacks"
                : "com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", (byte) 1);
        this.b = b;
    }

    @Override // o87
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) rb7.a(parcel, Status.CREATOR);
                    aw3 aw3Var = (aw3) rb7.a(parcel, aw3.CREATOR);
                    rb7.d(parcel);
                    r(status, aw3Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) rb7.a(parcel, Status.CREATOR);
                    cw3 cw3Var = (cw3) rb7.a(parcel, cw3.CREATOR);
                    rb7.d(parcel);
                    t(status2, cw3Var);
                    break;
                } else {
                    if (i == 3) {
                        rb7.a(parcel, Status.CREATOR);
                        rb7.a(parcel, bw3.CREATOR);
                        rb7.d(parcel);
                        f67.c();
                    } else if (i == 4) {
                        rb7.a(parcel, Status.CREATOR);
                        rb7.d(parcel);
                        f67.c();
                    }
                    return false;
                }
            default:
                switch (i) {
                    case 3:
                        rb7.d(parcel);
                        break;
                    case 4:
                        rb7.d(parcel);
                        break;
                    case 6:
                        rb7.d(parcel);
                        break;
                    case 7:
                        rb7.d(parcel);
                        break;
                    case 8:
                        rc7 rc7Var = (rc7) rb7.a(parcel, rc7.CREATOR);
                        rb7.d(parcel);
                        s(rc7Var);
                        break;
                    case 9:
                        rb7.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }

    public void r(Status status, aw3 aw3Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void s(rc7 rc7Var);

    public void t(Status status, cw3 cw3Var) {
        throw new UnsupportedOperationException();
    }
}
