package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class p87 implements IInterface {
    public final /* synthetic */ byte a;
    public final IBinder b;
    public final String c;

    public /* synthetic */ p87(IBinder iBinder, String str, byte b) {
        this.a = b;
        this.b = iBinder;
        this.c = str;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }

    private static void transact(IBinder binder, int code, Parcel data, Parcel reply, int flags) {
        try {
            binder.transact(code, data, reply, flags);
        } catch (RemoteException failure) {
            throw p87.<RuntimeException>throwUnchecked(failure);
        }
    }

    public final Parcel a() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        return obtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.a;
        return this.b;
    }

    public final void b(Parcel parcel, int i) {
        try {
            transact(this.b, i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public final Parcel c() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        return obtain;
    }

    public final void d(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            transact(this.b, i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public final Parcel e() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        return obtain;
    }

    public final void f(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            transact(this.b, i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public final Parcel n(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                transact(this.b, i, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    public final Parcel o(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                transact(this.b, i, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    public final Parcel p() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 3:
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(str);
                return obtain;
            case 4:
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(str);
                return obtain2;
            case 5:
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken(str);
                return obtain3;
            case 6:
                Parcel obtain4 = Parcel.obtain();
                obtain4.writeInterfaceToken(str);
                return obtain4;
            default:
                Parcel obtain5 = Parcel.obtain();
                obtain5.writeInterfaceToken(str);
                return obtain5;
        }
    }

    public final Parcel q(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                transact(this.b, i, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    public final Parcel r(Parcel parcel, int i) {
        Parcel reply = Parcel.obtain();
        try {
            try {
                transact(this.b, i, parcel, reply, 0);
                reply.readException();
                return reply;
            } catch (RuntimeException failure) {
                reply.recycle();
                throw failure;
            }
        } finally {
            parcel.recycle();
        }
    }

    public final void s(Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            transact(this.b, 3, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public final void t(Parcel parcel, int i) {
        Parcel reply = Parcel.obtain();
        try {
            transact(this.b, i, parcel, reply, 0);
            reply.readException();
        } finally {
            parcel.recycle();
            reply.recycle();
        }
    }

    public final void u(Parcel parcel, int i) {
        try {
            transact(this.b, i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public final Parcel v() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        return obtain;
    }

    public final Parcel w(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                transact(this.b, i, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }
}
