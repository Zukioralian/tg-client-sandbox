package org.telegram.ui.Opexgram;
import android.os.IInterface;
import android.os.Parcel;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.gms.common.api.Status;

public final class td7 extends o87 implements IInterface {
    public final /* synthetic */ byte b;
    public final /* synthetic */ wd7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td7(wd7 wd7Var, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = wd7Var;
    }

    @Override
    public boolean b(int i, Parcel request, Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean e(Parcel request, int i) {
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
        wd7 wd7Var = this.c;
        byte b = this.b;
        switch (i) {
            case EnergyProfile.EVCONNECTOR_TYPE_OTHER /* 101 */:
                nd7.a(parcel, com.google.android.gms.auth.api.signin.GoogleSignInAccount.CREATOR);
                nd7.a(parcel, Status.CREATOR);
                nd7.b(parcel);
                f67.c();
                return false;
            case 102:
                Status status = (Status) nd7.a(parcel, Status.CREATOR);
                nd7.b(parcel);
                switch (b) {
                    case 0:
                        wd7Var.a(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            case 103:
                Status status2 = (Status) nd7.a(parcel, Status.CREATOR);
                nd7.b(parcel);
                switch (b) {
                    case 1:
                        wd7Var.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
