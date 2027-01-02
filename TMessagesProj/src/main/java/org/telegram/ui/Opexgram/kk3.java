package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Objects;

public final class kk3 implements qh3 {
    public final lh2 a;
    public final int b;

    public kk3(lh2 lh2Var, int i) {
        this.a = lh2Var;
        this.b = i;
    }

    @Override // qh3
    public final void a(int i, lr5 lr5Var) {
        try {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = lr5Var.a();
        kh2 kh2Var = (kh2) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            op8.a(obtain, a);
            op8.a(obtain, bundle);
            kh2Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // qh3
    public final void b(int i) {
        try {
        kh2 kh2Var = (kh2) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            kh2Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // qh3
    public final void c(int i, int i2, int i3) {
        try {
        kh2 kh2Var = (kh2) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            kh2Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // qh3
    public final void d(int i, cu2 cu2Var) {
        try {
        Bundle bundle = new Bundle();
        bundle.putInt(cu2.d, cu2Var.a);
        bundle.putLong(cu2.e, cu2Var.b);
        bundle.putBundle(cu2.g, cu2Var.c.a());
        bundle.putInt(cu2.f, 4);
        kh2 kh2Var = (kh2) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            op8.a(obtain, bundle);
            kh2Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // qh3
    public final void e() {
        q09.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != kk3.class) {
            return false;
        }
        return Objects.equals(this.a.asBinder(), ((kk3) obj).a.asBinder());
    }

    @Override // qh3
    public final void f(int i, vx4 vx4Var) {
        try {
        Bundle b = vx4Var.b();
        kh2 kh2Var = (kh2) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            op8.a(obtain, b);
            kh2Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // qh3
    public final void g(int i, rr5 rr5Var) {
        try {
        Bundle bundle = new Bundle();
        bundle.putInt(rr5.e, rr5Var.a);
        bundle.putBundle(rr5.f, rr5Var.b);
        bundle.putLong(rr5.g, rr5Var.c);
        nr5 nr5Var = rr5Var.d;
        if (nr5Var != null) {
            bundle.putBundle(rr5.h, nr5Var.a());
        }
        kh2 kh2Var = (kh2) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            op8.a(obtain, bundle);
            kh2Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // qh3
    public final void h(int i, gy4 gy4Var, vx4 vx4Var, boolean z, boolean z2) throws RemoteException {
        int version = this.b;
        wy8.p(version != 0);
        boolean omitTimeline = z || !vx4Var.a(17);
        boolean omitTracks = z2 || !vx4Var.a(30);
        lh2 remote = this.a;
        if (version < 2) {
            Bundle update = gy4Var.e(vx4Var, z, true).f(version);
            kh2 binder = (kh2) remote;
            Parcel parcel = Parcel.obtain();
            try {
                parcel.writeInterfaceToken("androidx.media3.session.IMediaController");
                parcel.writeInt(i);
                op8.a(parcel, update);
                parcel.writeInt(omitTimeline ? 1 : 0);
                binder.a.transact(3007, parcel, null, 1);
            } finally {
                parcel.recycle();
            }
            return;
        }
        Bundle update = gy4Var.e(vx4Var, z, z2).f(version);
        Bundle exclusions = new Bundle();
        exclusions.putBoolean(fy4.a, omitTimeline);
        exclusions.putBoolean(fy4.b, omitTracks);
        kh2 binder = (kh2) remote;
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeInterfaceToken("androidx.media3.session.IMediaController");
            parcel.writeInt(i);
            op8.a(parcel, update);
            op8.a(parcel, exclusions);
            binder.a.transact(3013, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a.asBinder()});
    }

    @Override // qh3
    public final void i(int i, qr5 qr5Var, boolean z, boolean z2, int i2) throws RemoteException {
        Bundle b = qr5Var.a(z, z2).b(i2);
        kh2 kh2Var = (kh2) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            op8.a(obtain, b);
            kh2Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
