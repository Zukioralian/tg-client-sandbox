package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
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
    }

    @Override // qh3
    public final void b(int i) {
        kh2 kh2Var = (kh2) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            kh2Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override // qh3
    public final void c(int i, int i2, int i3) {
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
    }

    @Override // qh3
    public final void d(int i, cu2 cu2Var) {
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
    }

    @Override // qh3
    public final void g(int i, rr5 rr5Var) {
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // qh3
    public final void h(int i, gy4 gy4Var, vx4 vx4Var, boolean z, boolean z2) {
        Parcel obtain;
        int i2 = this.b;
        wy8.p(i2 != 0);
        int r3 = (z || !vx4Var.a(17)) ? 1 : 0;
        boolean z3 = z2 || !vx4Var.a(30);
        lh2 lh2Var = this.a;
        if (i2 < 2) {
            Bundle f = gy4Var.e(vx4Var, z, true).f(i2);
            kh2 kh2Var = (kh2) lh2Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                op8.a(obtain, f);
                obtain.writeInt(r3);
                kh2Var.a.transact(3007, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = gy4Var.e(vx4Var, z, z2).f(i2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(fy4.a, r3);
        bundle.putBoolean(fy4.b, z3);
        kh2 kh2Var2 = (kh2) lh2Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            op8.a(obtain, f2);
            op8.a(obtain, bundle);
            kh2Var2.a.transact(3013, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a.asBinder()});
    }

    @Override // qh3
    public final void i(int i, qr5 qr5Var, boolean z, boolean z2, int i2) {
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
