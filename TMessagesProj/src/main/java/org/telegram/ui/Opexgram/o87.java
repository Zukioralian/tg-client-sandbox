package org.telegram.ui.Opexgram;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class o87 extends Binder implements IInterface {
    public final /* synthetic */ byte a;

    public o87(String str, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                attachInterface(this, str);
                break;
            case 3:
            case 5:
            case 7:
            case 10:
            case 11:
            default:
                attachInterface(this, str);
                break;
            case 4:
                attachInterface(this, str);
                break;
            case 6:
                attachInterface(this, str);
                break;
            case 8:
                attachInterface(this, str);
                break;
            case 9:
                attachInterface(this, str);
                break;
            case 12:
                attachInterface(this, str);
                break;
        }
    }

    public static void a(Parcel parcel) {
        int i = dq7.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail > 0) {
            throw new BadParcelableException(xu0.r(dataAvail, "Parcel data not fully consumed, unread size: ", new StringBuilder(String.valueOf(dataAvail).length() + 45)));
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.a;
        return this;
    }

    // R8 merged unrelated Binder hierarchies. Each transaction family has its own callbacks.
    interface CommonTransactions {
        boolean b(int i, Parcel parcel, Parcel parcel2);
    }

    interface AuthTransactions {
        boolean c(int i, Parcel parcel, Parcel parcel2);
    }

    public boolean d(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    interface LocationTransactions {
        boolean e(Parcel parcel, int i);
    }

    interface RecaptchaTransactions {
        void f(Status status, qq1 qq1Var);
        void n(Status status, pk2 pk2Var);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
        boolean z;
        df createFromParcel;
        boolean z2;
        boolean z3;
        boolean z4;
        switch (this.a) {
            case 0:
                if (i > 16777215) {
                    z = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z = false;
                }
                if (z) {
                    return true;
                }
                ja7 ja7Var = (ja7) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = e97.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    r97 createFromParcel3 = parcel.readInt() == 0 ? null : r97.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? df.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail > 0) {
                        throw new BadParcelableException(rq5.o(dataAvail, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel2.getClass();
                    if (!createFromParcel2.isSuccess() || createFromParcel3 == null) {
                        w03 w03Var = n87.l;
                        Log.w(w03Var.b, w03Var.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                    } else {
                        w03 w03Var2 = n87.l;
                        Log.i(w03Var2.b, w03Var2.b("Verification support info received.", new Object[0]));
                        w03Var2.a("result: " + createFromParcel3, new Object[0]);
                    }
                    d29.a(createFromParcel2, createFromParcel3, ja7Var.b);
                    return true;
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = e97.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    j97 createFromParcel5 = parcel.readInt() == 0 ? null : j97.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? df.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 > 0) {
                        throw new BadParcelableException(rq5.o(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel4.getClass();
                    f67.c();
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = e97.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    v97 createFromParcel7 = parcel.readInt() == 0 ? null : v97.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? df.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 > 0) {
                        throw new BadParcelableException(rq5.o(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    createFromParcel6.getClass();
                    f67.c();
                }
                return false;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return ((CommonTransactions) this).b(i, parcel, parcel2);
            case 2:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return ((AuthTransactions) this).c(i, parcel, parcel2);
            case 3:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                jr7 jr7Var = (jr7) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = qi7.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 > 0) {
                    throw new BadParcelableException(rq5.o(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                jr7Var.b.a(Integer.valueOf(readInt));
                return true;
            case 4:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 5:
                if (i > 16777215) {
                    z2 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z2 = false;
                }
                if (z2) {
                    return true;
                }
                or8 or8Var = (or8) this;
                switch (i) {
                    case 1:
                        or8Var.b.o((Status) xp7.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        f67.c();
                        break;
                    case 3:
                        parcel.readLong();
                        f67.c();
                        break;
                    case 4:
                        f67.c();
                        break;
                    case 5:
                        parcel.readLong();
                        f67.c();
                        break;
                    case 6:
                        f67.c();
                        break;
                    case 7:
                        f67.c();
                        break;
                    case 8:
                        f67.c();
                        break;
                    case 9:
                        f67.c();
                        break;
                }
                return false;
            case 6:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 7:
                if (i > 16777215) {
                    z3 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z3 = false;
                }
                if (z3) {
                    return true;
                }
                cm2 cm2Var = (cm2) this;
                TaskCompletionSource taskCompletionSource = cm2Var.c;
                byte b = cm2Var.b;
                switch (i) {
                    case 1:
                        Status status = (Status) dq7.a(parcel, Status.CREATOR);
                        nu4 nu4Var = (nu4) dq7.a(parcel, nu4.CREATOR);
                        a(parcel);
                        status.getClass();
                        switch (b) {
                            case 1:
                                d29.a(status, nu4Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        Status status2 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status2.getClass();
                        f67.c();
                        break;
                    case 3:
                        Status status3 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status3.getClass();
                        f67.c();
                        break;
                    case 4:
                        Status status4 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status4.getClass();
                        f67.c();
                        break;
                    case 5:
                        Status status5 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status5.getClass();
                        f67.c();
                        break;
                    case 6:
                        Status status6 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status6.getClass();
                        f67.c();
                        break;
                    case 7:
                        Status status7 = (Status) dq7.a(parcel, Status.CREATOR);
                        v31 v31Var = (v31) dq7.a(parcel, v31.CREATOR);
                        a(parcel);
                        status7.getClass();
                        switch (b) {
                            case 0:
                                d29.a(status7, v31Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        Status status8 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status8.getClass();
                        f67.c();
                        break;
                    case 9:
                        Status status9 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status9.getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        Status status10 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status10.getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        Status status11 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status11.getClass();
                        f67.c();
                        break;
                    case 12:
                        Status status12 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status12.getClass();
                        f67.c();
                        break;
                    case 13:
                        Status status13 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status13.getClass();
                        f67.c();
                        break;
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        Status status14 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status14.getClass();
                        f67.c();
                        break;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        Status status15 = (Status) dq7.a(parcel, Status.CREATOR);
                        a(parcel);
                        status15.getClass();
                        f67.c();
                        break;
                }
                return false;
            case 8:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return ((LocationTransactions) this).e(parcel, i);
            case 9:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 10:
            default:
                return super.onTransact(i, parcel, parcel2, i2);
            case 11:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                aj9 aj9Var = (aj9) this;
                if (i == 1) {
                    aj9Var.b.a(new eh9((Status) mq7.a(parcel, Status.CREATOR), (je7) mq7.a(parcel, je7.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    f67.c();
                } else if (i == 3) {
                    f67.c();
                } else if (i == 4) {
                    parcel.readInt();
                    f67.c();
                } else if (i == 6) {
                    f67.c();
                } else if (i == 8) {
                    f67.c();
                } else if (i == 10) {
                    parcel.readInt();
                    f67.c();
                } else if (i == 11) {
                    f67.c();
                } else if (i == 15) {
                    f67.c();
                } else if (i == 16) {
                    parcel.readString();
                    parcel.readInt();
                    f67.c();
                }
                return false;
            case 12:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return d(i, parcel, parcel2);
            case 13:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                if (i == 1) {
                    Status status16 = (Status) lq7.a(parcel, Status.CREATOR);
                    pk2 pk2Var = (pk2) lq7.a(parcel, pk2.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 > 0) {
                        throw new BadParcelableException(rq5.o(dataAvail5, "Parcel data not fully consumed, unread size: "));
                    }
                    ((RecaptchaTransactions) this).n(status16, pk2Var);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                Status status17 = (Status) lq7.a(parcel, Status.CREATOR);
                qq1 qq1Var = (qq1) lq7.a(parcel, qq1.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 > 0) {
                    throw new BadParcelableException(rq5.o(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
                ((RecaptchaTransactions) this).f(status17, qq1Var);
                return true;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                switch (i) {
                    case 1:
                        parcel.readInt();
                        return true;
                    case 2:
                        parcel.readInt();
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = nq7.a;
                        z4 = parcel.readInt() != 0;
                        q(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = nq7.a;
                        parcel.readInt();
                        return true;
                    case 7:
                        return true;
                    case 8:
                        return true;
                    case 9:
                        Status status18 = (Status) nq7.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        o(status18, z4);
                        return true;
                    case 10:
                        return true;
                    case 11:
                        return true;
                    case 12:
                        return true;
                    case 13:
                        return true;
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        Status status19 = (Status) nq7.a(parcel, Status.CREATOR);
                        dt4 dt4Var = (dt4) nq7.a(parcel, dt4.CREATOR);
                        p(status19, dt4Var);
                        return true;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        return true;
                    case 16:
                        return true;
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        return true;
                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                        parcel.readInt();
                        return true;
                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                        return true;
                }
        }
    }

    public void o(Status status, boolean z) {
    }

    public void p(Status status, dt4 dt4Var) {
    }

    public void q(int i, boolean z) {
    }

    public o87(byte b) {
        this.a = b;
        switch (b) {
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                attachInterface(this, "com.google.android.gms.wallet.internal.IWalletServiceCallbacks");
                break;
            default:
                attachInterface(this, "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseCallbacks");
                break;
        }
    }

    public /* synthetic */ o87(byte b, boolean z) {
        this.a = b;
    }
}
