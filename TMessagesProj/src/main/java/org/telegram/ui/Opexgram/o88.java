package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class o88 extends Binder implements IInterface {
    public final /* synthetic */ byte a;
    public final Object b;

    public o88(TaskCompletionSource taskCompletionSource, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = taskCompletionSource;
                attachInterface(this, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverResultCallback");
                break;
            default:
                this.b = taskCompletionSource;
                attachInterface(this, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppCallbacks");
                break;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.a;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:

        if (super.onTransact(r7, r8, r9, r10) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:

        if (super.onTransact(r7, r8, r9, r10) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fb, code lost:

        if (super.onTransact(r7, r8, r9, r10) != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:

        if (super.onTransact(r7, r8, r9, r10) != false) goto L7;
     */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
        switch (this.a) {
            case 0:
                if (i > 16777215) {
                    break;
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator<Status> creator = Status.CREATOR;
                int i3 = aq7.a;
                Status createFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                PendingIntent pendingIntent = (PendingIntent) (parcel.readInt() != 0 ? (Parcelable) PendingIntent.CREATOR.createFromParcel(parcel) : null);
                int dataAvail = parcel.dataAvail();
                if (dataAvail > 0) {
                    throw new BadParcelableException(rq5.o(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                d29.a(createFromParcel, pendingIntent, (TaskCompletionSource) this.b);
                return true;
            case 1:
                if (i > 16777215) {
                    break;
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator<Status> creator2 = Status.CREATOR;
                int i4 = yp7.a;
                Status createFromParcel2 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                String readString = parcel.readString();
                int dataAvail2 = parcel.dataAvail();
                if (dataAvail2 > 0) {
                    throw new BadParcelableException(xu0.r(dataAvail2, "Parcel data not fully consumed, unread size: ", new StringBuilder(String.valueOf(dataAvail2).length() + 45)));
                }
                d29.a(createFromParcel2, readString, (TaskCompletionSource) this.b);
                return true;
            case 2:
                if (i > 16777215) {
                    break;
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (i != 1) {
                    return false;
                }
                Parcelable.Creator<Status> creator3 = Status.CREATOR;
                int i5 = xq7.a;
                Status createFromParcel3 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                int dataAvail3 = parcel.dataAvail();
                if (dataAvail3 > 0) {
                    throw new BadParcelableException(rq5.o(dataAvail3, "Parcel data not fully consumed, unread size: "));
                }
                d29.a(createFromParcel3, null, (TaskCompletionSource) this.b);
                return true;
            default:
                if (i > 16777215) {
                    break;
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (i == 1) {
                    ((dj9) this.b).a((Status) cq7.a(parcel, Status.CREATOR));
                } else if (i == 2) {
                } else {
                    if (i != 4) {
                        return false;
                    }
                }
                return true;
        }

        return false;
}

    public o88(wt1 wt1Var, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 1;
        this.b = taskCompletionSource;
        attachInterface(this, "com.google.android.gms.cloudmessaging.internal.IRegisterCallback");
    }

    public o88(dj9 dj9Var) {
        this.a = (byte) 3;
        attachInterface(this, "com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearchCallbacks");
        this.b = dj9Var;
    }
}
