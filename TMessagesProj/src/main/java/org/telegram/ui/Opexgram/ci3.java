package org.telegram.ui.Opexgram;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public final class ci3 extends Binder implements sh2 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public ci3(di3 di3Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(di3Var);
    }

    public final void a(oh2 oh2Var) {
        di3 di3Var = (di3) this.a.get();
        if (di3Var == null || oh2Var == null) {
            return;
        }
        di3Var.f.register(oh2Var, new qj3("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (di3Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [oh2] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
        int i3;
        Bundle bundle;
        oh2 oh2Var = null;
        Bundle bundle2 = null;
        nx4 nx4Var = null;
        oh2 mh2Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof oh2)) {
                    mh2 mh2Var2 = new mh2();
                    mh2Var2.a = readStrongBinder;
                    oh2Var = mh2Var2;
                } else {
                    oh2Var = (oh2) queryLocalInterface;
                }
            }
            a(oh2Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof oh2)) {
                    mh2 mh2Var3 = new mh2();
                    mh2Var3.a = readStrongBinder2;
                    mh2Var = mh2Var3;
                } else {
                    mh2Var = (oh2) queryLocalInterface2;
                }
            }
            di3 di3Var = (di3) this.a.get();
            if (di3Var != null && mh2Var != null) {
                di3Var.f.unregister(mh2Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (di3Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            di3 di3Var2 = (di3) this.a.get();
            if (di3Var2 != null) {
                nx4Var = di3Var2.g;
                ie3 ie3Var = di3Var2.i;
                if (nx4Var != null) {
                    float f = nx4Var.d;
                    long j = nx4Var.l;
                    int i4 = nx4Var.a;
                    long j2 = nx4Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (ie3Var != null) {
                            Bundle bundle3 = ie3Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = nx4Var.c;
                        long j7 = nx4Var.e;
                        int i5 = nx4Var.f;
                        CharSequence charSequence = nx4Var.h;
                        List list = nx4Var.n;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        nx4Var = new nx4(nx4Var.a, j5, j6, nx4Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, nx4Var.p, nx4Var.r);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (nx4Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            nx4Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            di3 di3Var3 = (di3) this.a.get();
            i3 = di3Var3 != null ? di3Var3.j : -1;
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 45) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(0);
            return true;
        }
        if (i == 47) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            di3 di3Var4 = (di3) this.a.get();
            i3 = di3Var4 != null ? di3Var4.k : -1;
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i != 50) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        di3 di3Var5 = (di3) this.a.get();
        if (di3Var5 != null && (bundle = di3Var5.e) != null) {
            bundle2 = new Bundle(bundle);
        }
        parcel2.getClass();
        parcel2.writeNoException();
        if (bundle2 == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        bundle2.writeToParcel(parcel2, 1);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
