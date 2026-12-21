package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import java.util.Objects;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public final class rk3 extends Binder implements IInterface {
    public final WeakReference a;
    public final di b;
    public final CopyOnWriteArraySet c;
    public fb5 d;
    public lb5 e;
    public int f;
    public jj2 i;
    public jj2 j;
    public int k;
    public kg6 l;
    public qk3 m;
    public pk3 n;

    public rk3(wi3 wi3Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(wi3Var);
        this.b = new di(wi3Var);
        this.c = new CopyOnWriteArraySet();
        fb5 fb5Var = fb5.n;
        this.d = fb5Var;
        this.e = lb5.h;
        this.i = fb5Var;
        this.j = fb5Var;
        this.k = 0;
    }

    public static hx2 e(wi3 wi3Var, rh3 rh3Var, int i, ok3 ok3Var, m01 m01Var) {
        if (wi3Var.i()) {
            return hj2.b;
        }
        hx2 hx2Var = (hx2) ok3Var.e(wi3Var, rh3Var, i);
        gs5 gs5Var = new gs5();
        hx2Var.a(new g33((Object) wi3Var, (Object) gs5Var, (Object) m01Var, (Object) hx2Var, (byte) 13), uj1.a);
        return gs5Var;
    }

    public static void u(wi3 wi3Var, rh3 rh3Var, int i, rr5 rr5Var) {
        try {
            qh3 qh3Var = rh3Var.e;
            qh3Var.getClass();
            qh3Var.g(i, rr5Var);
            wi3Var.c.a(true, true);
        } catch (RemoteException e) {
            ak7.g("MediaSessionStub", "Failed to send result to controller " + rh3Var, e);
        }
    }

    public static hr2 v(m01 m01Var) {
        return new hr2(new hr2(m01Var, (byte) 18), (byte) 17);
    }

    public final bm6 A(bm6 bm6Var) {
        String str = (String) this.d.get(bm6Var);
        if (str == null) {
            str = bm6Var.b;
        }
        int i = 0;
        while (true) {
            int i2 = bm6Var.a;
            t02[] t02VarArr = bm6Var.d;
            if (i >= i2) {
                return new bm6(str, t02VarArr);
            }
            if (t02VarArr[i].n != null) {
                t02[] t02VarArr2 = new t02[i2];
                for (int i3 = 0; i3 < bm6Var.a; i3++) {
                    t02 t02Var = t02VarArr[i3];
                    String str2 = t02Var.n;
                    String str3 = str2 != null ? (String) this.e.get(str2) : null;
                    if (str3 != null) {
                        s02 a = t02Var.a();
                        a.m = str3;
                        t02VarArr2[i3] = new t02(a);
                    } else {
                        t02VarArr2[i3] = t02Var;
                    }
                }
                return new bm6(str, t02VarArr2);
            }
            i++;
        }
    }

    public final yx4 a(yx4 yx4Var) {
        Object obj;
        Object obj2 = yx4Var.a;
        if (obj2 == null) {
            obj2 = null;
            obj = null;
        } else {
            String str = (String) this.i.get(obj2);
            if (str != null) {
                obj2 = str;
            }
            obj = null;
        }
        int i = yx4Var.b;
        Object obj3 = obj;
        zd3 zd3Var = yx4Var.c;
        Object obj4 = yx4Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new yx4(obj2, i, zd3Var, obj3, yx4Var.e, yx4Var.f, yx4Var.g, yx4Var.h, yx4Var.i);
    }

    public final void b(lh2 lh2Var, int i, int i2, ok3 ok3Var) {
        c(lh2Var, i, new or1(this, i2, ok3Var));
    }

    public final void c(lh2 lh2Var, int i, nk3 nk3Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            wi3 wi3Var = (wi3) this.a.get();
            if (wi3Var != null && !wi3Var.i()) {
                p(new fy2((Object) this, (Object) lh2Var.asBinder(), (Object) nk3Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final void d(lh2 lh2Var, final int i, final lr5 lr5Var, final int i2, final ok3 ok3Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final wi3 wi3Var = (wi3) this.a.get();
            if (wi3Var != null && !wi3Var.i()) {
                final IBinder asBinder = lh2Var.asBinder();
                p(new Runnable() { // from class: ek3
                    @Override // java.lang.Runnable
                    public final void run() {
                        di diVar = rk3.this.b;
                        rh3 A = diVar.A(asBinder);
                        if (A == null || !diVar.K(A)) {
                            return;
                        }
                        lr5 lr5Var2 = lr5Var;
                        wi3 wi3Var2 = wi3Var;
                        int i3 = i;
                        if (lr5Var2 != null) {
                            if (!diVar.O(A, lr5Var2)) {
                                rk3.u(wi3Var2, A, i3, new rr5(-4));
                                return;
                            }
                        } else if (!diVar.N(A, i2)) {
                            rk3.u(wi3Var2, A, i3, new rr5(-4));
                            return;
                        }
                        ok3Var.e(wi3Var2, A, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(rh3 rh3Var, ky4 ky4Var, int i) {
        if (ky4Var.f0(17)) {
            di diVar = this.b;
            if (!diVar.M(rh3Var, 17) && diVar.M(rh3Var, 16)) {
                return ky4Var.e0() + i;
            }
        }
        return i;
    }

    public final void n(lh2 lh2Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        lr5 lr5Var;
        Bundle o = et6.o(bundle2);
        if (lh2Var == null || bundle == null || o == null) {
            return;
        }
        try {
            int i2 = bundle.getInt(lr5.h, 0);
            if (i2 != 0) {
                lr5Var = new lr5(i2);
            } else {
                String string = bundle.getString(lr5.i);
                string.getClass();
                Bundle o2 = et6.o(bundle.getBundle(lr5.j));
                if (o2 == null) {
                    o2 = Bundle.EMPTY;
                }
                lr5Var = new lr5(string, o2);
            }
            if (!gw0.i(lr5Var.b)) {
                d(lh2Var, i, lr5Var, 0, new fk3(new wb3(z, lr5Var, o), (byte) 1));
                return;
            }
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                wi3 wi3Var = (wi3) this.a.get();
                if (wi3Var != null && !wi3Var.i()) {
                    p(new fa((byte) 6, i, (Object) this, (Object) lh2Var.asBinder(), (Object) lr5Var, (Object) wi3Var, (Object) lh2Var));
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e) {
            ak7.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    public final void o(rh3 rh3Var, int i) {
        q(rh3Var, i, 1, v(new os2(this, rh3Var, (byte) 24)));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        lh2 lh2Var;
        Bundle bundle;
        boolean z;
        final byte b = 1;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        byte b2 = 21;
        byte b3 = 14;
        byte b4 = 7;
        byte b5 = 23;
        byte b6 = 26;
        final byte b7 = 2;
        byte b8 = 24;
        byte b9 = 20;
        switch (i) {
            case 3002:
                lh2 a = ja3.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, v(new lr1(readFloat, (byte) 2)));
                }
                return true;
            case 3003:
                lh2 a2 = ja3.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, v(new u8(readInt3, (byte) 8)));
                    return true;
                }
                return true;
            case 3004:
                lh2 a3 = ja3.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, v(new wb3((byte) 12)));
                    return true;
                }
                return true;
            case 3005:
                lh2 a4 = ja3.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, v(new wb3((byte) 16)));
                    return true;
                }
                return true;
            case 3006:
                lh2 a5 = ja3.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                r11 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, v(new nr1((byte) 4, r11)));
                    return true;
                }
                return true;
            case 3007:
                w(ja3.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) tp8.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                lh2 a6 = ja3.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new fk3(new os2(new pk0(bundle2, readLong, (byte) 4), new gk3((byte) 0), (byte) 22), b));
                    return true;
                }
                return true;
            case 3009:
                w(ja3.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) tp8.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                x(ja3.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                x(ja3.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                lh2 a7 = ja3.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new fk3(new os2(new ja((Object) readStrongBinder, readInt9, readLong2, (byte) 5), new gk3((byte) 0), (byte) 22), b));
                    return true;
                }
                return true;
            case 3013:
                lh2 a8 = ja3.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, v(new nr1((byte) 3, z2)));
                    return true;
                }
                return true;
            case 3014:
                lh2 a9 = ja3.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        rr5 a10 = rr5.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            wi3 wi3Var = (wi3) this.a.get();
                            if (wi3Var != null && !wi3Var.i()) {
                                p(new fy2((Object) this, (Object) a9.asBinder(), readInt11, (Object) a10, (byte) 4));
                            }
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                    }
                }
                return true;
            case 3015:
                lh2 a11 = ja3.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                wi3 wi3Var2 = (wi3) weakReference.get();
                if (a11 == null || bundle4 == null || wi3Var2 == null) {
                    q09.a(a11);
                } else {
                    try {
                        Context context = wi3Var2.f;
                        rz0 a12 = rz0.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            ak7.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            q09.a(a11);
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            qj3 qj3Var = new qj3(str, callingPid, callingUid);
                            boolean p = vg5.o(context).p(qj3Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            rh3 rh3Var = new rh3(qj3Var, i3, i4, p, new kk3(a11, i4), a12.e);
                            wi3 wi3Var3 = (wi3) weakReference.get();
                            if (wi3Var3 == null || wi3Var3.i()) {
                                q09.a(a11);
                            } else {
                                this.c.add(rh3Var);
                                et6.X(wi3Var3.l, new g33((Object) this, (Object) wi3Var3, (Object) rh3Var, (Object) a11, (byte) 12));
                            }
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                    }
                }
                return true;
            case 3016:
                lh2 a13 = ja3.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                n(a13, readInt12, (Bundle) tp8.a(parcel, creator), (Bundle) tp8.a(parcel, creator), false);
                return true;
            case 3017:
                lh2 a14 = ja3.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, v(new u8(readInt14, (byte) 7)));
                    return true;
                }
                return true;
            case 3018:
                lh2 a15 = ja3.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, v(new nr1((byte) 5, z3)));
                    return true;
                }
                return true;
            case 3019:
                lh2 a16 = ja3.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new hr2(new zj3(this, readInt17, (byte) 4), (byte) 17));
                    return true;
                }
                return true;
            case 3020:
                lh2 a17 = ja3.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new hr2(new wj3(this, readInt19, readInt20), (byte) 17));
                    return true;
                }
                return true;
            case 3021:
                lh2 a18 = ja3.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, v(new wb3((byte) 25)));
                    return true;
                }
                return true;
            case 3022:
                lh2 a19 = ja3.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, v(new iy(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                return true;
            case 3023:
                lh2 a20 = ja3.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, v(new m01() { // from class: ck3
                        @Override // m01
                        public final void accept(Object obj) {
                            ((ky4) obj).l0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                return true;
            case 3024:
                lh2 a21 = ja3.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new nk3(this) { // from class: ak3
                        public final /* synthetic */ rk3 b;

                        {
                            this.b = this;
                        }

                        public final void a(rh3 rh3Var2, int i5) {
                            byte b10 = b;
                            rk3 rk3Var = this.b;
                            switch (b10) {
                                case 0:
                                    rk3Var.q(rh3Var2, i5, 11, rk3.v(new wb3((byte) 28)));
                                    break;
                                case 1:
                                    rk3Var.o(rh3Var2, i5);
                                    break;
                                case 2:
                                    rk3Var.q(rh3Var2, i5, 3, rk3.v(new gk3((byte) 3)));
                                    break;
                                case 3:
                                    rk3Var.q(rh3Var2, i5, 12, rk3.v(new gk3((byte) 1)));
                                    break;
                                case 4:
                                    rk3Var.q(rh3Var2, i5, 1, rk3.v(new wb3((byte) 27)));
                                    break;
                                case 5:
                                    rk3Var.q(rh3Var2, i5, 9, rk3.v(new gk3((byte) 2)));
                                    break;
                                default:
                                    rk3Var.q(rh3Var2, i5, 7, rk3.v(new wb3((byte) 29)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3025:
                lh2 a22 = ja3.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    final byte b10 = 4;
                    c(a22, readInt30, new nk3(this) { // from class: ak3
                        public final /* synthetic */ rk3 b;

                        {
                            this.b = this;
                        }

                        public final void a(rh3 rh3Var2, int i5) {
                            byte b102 = b10;
                            rk3 rk3Var = this.b;
                            switch (b102) {
                                case 0:
                                    rk3Var.q(rh3Var2, i5, 11, rk3.v(new wb3((byte) 28)));
                                    break;
                                case 1:
                                    rk3Var.o(rh3Var2, i5);
                                    break;
                                case 2:
                                    rk3Var.q(rh3Var2, i5, 3, rk3.v(new gk3((byte) 3)));
                                    break;
                                case 3:
                                    rk3Var.q(rh3Var2, i5, 12, rk3.v(new gk3((byte) 1)));
                                    break;
                                case 4:
                                    rk3Var.q(rh3Var2, i5, 1, rk3.v(new wb3((byte) 27)));
                                    break;
                                case 5:
                                    rk3Var.q(rh3Var2, i5, 9, rk3.v(new gk3((byte) 2)));
                                    break;
                                default:
                                    rk3Var.q(rh3Var2, i5, 7, rk3.v(new wb3((byte) 29)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3026:
                lh2 a23 = ja3.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, v(new wb3(b5)));
                    return true;
                }
                return true;
            case 3027:
                lh2 a24 = ja3.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, v(new hr2(new jx4(bundle5.getFloat(jx4.e, 1.0f), bundle5.getFloat(jx4.f, 1.0f)), (byte) 16)));
                    } catch (RuntimeException e3) {
                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                    }
                }
                return true;
            case 3028:
                lh2 a25 = ja3.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, v(new lr1(readFloat2, (byte) 1)));
                    return true;
                }
                return true;
            case 3029:
                lh2 a26 = ja3.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new fk3(new os2(new ok3() { // from class: bk3
                        @Override // ok3
                        public final Object e(wi3 wi3Var4, rh3 rh3Var2, int i5) {
                            byte b11 = b7;
                            Bundle bundle7 = bundle6;
                            switch (b11) {
                                case 0:
                                    try {
                                        return wi3Var4.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return lo8.b(e4);
                                    }
                                case 1:
                                    try {
                                        return wi3Var4.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return lo8.b(e5);
                                    }
                                case 2:
                                    try {
                                        return wi3Var4.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return lo8.b(e6);
                                    }
                                default:
                                    try {
                                        he3 b12 = he3.b(rh3Var2.c, bundle7);
                                        wi3Var4.t();
                                        wi3Var4.t.c0(b12);
                                        return lo8.c(new rr5(0));
                                    } catch (RuntimeException e7) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return lo8.b(e7);
                                    }
                            }
                        }
                    }, new wb3((byte) 18), b5), b));
                    return true;
                }
                return true;
            case 3030:
                lh2 a27 = ja3.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    final byte b11 = r11 ? (byte) 1 : (byte) 0;
                    b(a27, readInt35, 20, new fk3(new os2(new ok3() { // from class: bk3
                        @Override // ok3
                        public final Object e(wi3 wi3Var4, rh3 rh3Var2, int i5) {
                            byte b112 = b11;
                            Bundle bundle72 = bundle7;
                            switch (b112) {
                                case 0:
                                    try {
                                        return wi3Var4.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return lo8.b(e4);
                                    }
                                case 1:
                                    try {
                                        return wi3Var4.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return lo8.b(e5);
                                    }
                                case 2:
                                    try {
                                        return wi3Var4.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return lo8.b(e6);
                                    }
                                default:
                                    try {
                                        he3 b12 = he3.b(rh3Var2.c, bundle72);
                                        wi3Var4.t();
                                        wi3Var4.t.c0(b12);
                                        return lo8.c(new rr5(0));
                                    } catch (RuntimeException e7) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return lo8.b(e7);
                                    }
                            }
                        }
                    }, new zj3(this, readInt36, (byte) 1), b5), b));
                    return true;
                }
                return true;
            case 3031:
                lh2 a28 = ja3.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new fk3(new os2(new ok3() { // from class: yj3
                        @Override // ok3
                        public final Object e(wi3 wi3Var4, rh3 rh3Var2, int i5) {
                            byte b12 = b7;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b12) {
                                case 0:
                                    try {
                                        sj2 a29 = c50.a(iBinder);
                                        pj2 p2 = sj2.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p2.c(zd3.a(rh3Var2.c, bundle8));
                                            i6++;
                                        }
                                        return wi3Var4.k(rh3Var2, p2.f());
                                    } catch (RuntimeException e4) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return lo8.b(e4);
                                    }
                                case 1:
                                    try {
                                        sj2 a30 = c50.a(iBinder);
                                        pj2 p3 = sj2.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p3.c(zd3.a(rh3Var2.c, bundle9));
                                            i6++;
                                        }
                                        return wi3Var4.k(rh3Var2, p3.f());
                                    } catch (RuntimeException e5) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return lo8.b(e5);
                                    }
                                default:
                                    try {
                                        sj2 a31 = c50.a(iBinder);
                                        pj2 p4 = sj2.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p4.c(zd3.a(rh3Var2.c, bundle10));
                                            i6++;
                                        }
                                        return wi3Var4.k(rh3Var2, p4.f());
                                    } catch (RuntimeException e6) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return lo8.b(e6);
                                    }
                            }
                        }
                    }, new wb3((byte) 17), b5), b));
                    return true;
                }
                return true;
            case 3032:
                lh2 a29 = ja3.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new fk3(new os2(new ok3() { // from class: yj3
                        @Override // ok3
                        public final Object e(wi3 wi3Var4, rh3 rh3Var2, int i5) {
                            byte b12 = b;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b12) {
                                case 0:
                                    try {
                                        sj2 a292 = c50.a(iBinder);
                                        pj2 p2 = sj2.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p2.c(zd3.a(rh3Var2.c, bundle8));
                                            i6++;
                                        }
                                        return wi3Var4.k(rh3Var2, p2.f());
                                    } catch (RuntimeException e4) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return lo8.b(e4);
                                    }
                                case 1:
                                    try {
                                        sj2 a30 = c50.a(iBinder);
                                        pj2 p3 = sj2.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p3.c(zd3.a(rh3Var2.c, bundle9));
                                            i6++;
                                        }
                                        return wi3Var4.k(rh3Var2, p3.f());
                                    } catch (RuntimeException e5) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return lo8.b(e5);
                                    }
                                default:
                                    try {
                                        sj2 a31 = c50.a(iBinder);
                                        pj2 p4 = sj2.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p4.c(zd3.a(rh3Var2.c, bundle10));
                                            i6++;
                                        }
                                        return wi3Var4.k(rh3Var2, p4.f());
                                    } catch (RuntimeException e6) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return lo8.b(e6);
                                    }
                            }
                        }
                    }, new zj3(this, readInt39, (byte) 3), b5), b));
                    return true;
                }
                return true;
            case 3033:
                lh2 a30 = ja3.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    final byte b12 = 3;
                    b(a30, readInt40, 19, new fk3(new ok3() { // from class: bk3
                        @Override // ok3
                        public final Object e(wi3 wi3Var4, rh3 rh3Var2, int i5) {
                            byte b112 = b12;
                            Bundle bundle72 = bundle8;
                            switch (b112) {
                                case 0:
                                    try {
                                        return wi3Var4.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return lo8.b(e4);
                                    }
                                case 1:
                                    try {
                                        return wi3Var4.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return lo8.b(e5);
                                    }
                                case 2:
                                    try {
                                        return wi3Var4.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return lo8.b(e6);
                                    }
                                default:
                                    try {
                                        he3 b122 = he3.b(rh3Var2.c, bundle72);
                                        wi3Var4.t();
                                        wi3Var4.t.c0(b122);
                                        return lo8.c(new rr5(0));
                                    } catch (RuntimeException e7) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return lo8.b(e7);
                                    }
                            }
                        }
                    }, b));
                    return true;
                }
                return true;
            case 3034:
                lh2 a31 = ja3.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new nk3(this) { // from class: ak3
                        public final /* synthetic */ rk3 b;

                        {
                            this.b = this;
                        }

                        public final void a(rh3 rh3Var2, int i5) {
                            byte b102 = b7;
                            rk3 rk3Var = this.b;
                            switch (b102) {
                                case 0:
                                    rk3Var.q(rh3Var2, i5, 11, rk3.v(new wb3((byte) 28)));
                                    break;
                                case 1:
                                    rk3Var.o(rh3Var2, i5);
                                    break;
                                case 2:
                                    rk3Var.q(rh3Var2, i5, 3, rk3.v(new gk3((byte) 3)));
                                    break;
                                case 3:
                                    rk3Var.q(rh3Var2, i5, 12, rk3.v(new gk3((byte) 1)));
                                    break;
                                case 4:
                                    rk3Var.q(rh3Var2, i5, 1, rk3.v(new wb3((byte) 27)));
                                    break;
                                case 5:
                                    rk3Var.q(rh3Var2, i5, 9, rk3.v(new gk3((byte) 2)));
                                    break;
                                default:
                                    rk3Var.q(rh3Var2, i5, 7, rk3.v(new wb3((byte) 29)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3035:
                lh2 a32 = ja3.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        wi3 wi3Var4 = (wi3) this.a.get();
                        if (wi3Var4 != null && !wi3Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            final byte b13 = r11 ? (byte) 1 : (byte) 0;
                            p(new Runnable(this) { // from class: xj3
                                public final /* synthetic */ rk3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b14 = b13;
                                    IBinder iBinder = asBinder;
                                    rk3 rk3Var = this.b;
                                    switch (b14) {
                                        case 0:
                                            di diVar = rk3Var.b;
                                            diVar.Z();
                                            rh3 A = diVar.A(iBinder);
                                            if (A != null) {
                                                diVar.S(A);
                                                break;
                                            }
                                            break;
                                        default:
                                            di diVar2 = rk3Var.b;
                                            rh3 A2 = diVar2.A(iBinder);
                                            if (A2 != null) {
                                                diVar2.w(A2);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        return true;
                    } finally {
                    }
                }
                return true;
            case 3036:
                lh2 a33 = ja3.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, v(new wb3((byte) 22)));
                    return true;
                }
                return true;
            case 3037:
                lh2 a34 = ja3.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new hr2(new zj3(this, readInt44, (byte) 0), (byte) 17));
                    return true;
                }
                return true;
            case 3038:
                lh2 a35 = ja3.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, v(new hp((byte) 1, readLong3)));
                    return true;
                }
                return true;
            case 3039:
                lh2 a36 = ja3.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new hr2(new ja((Object) this, readInt47, readLong4, (byte) 4), (byte) 17));
                    return true;
                }
                return true;
            case 3040:
                lh2 a37 = ja3.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    final byte b14 = r11 ? (byte) 1 : (byte) 0;
                    c(a37, readInt48, new nk3(this) { // from class: ak3
                        public final /* synthetic */ rk3 b;

                        {
                            this.b = this;
                        }

                        public final void a(rh3 rh3Var2, int i5) {
                            byte b102 = b14;
                            rk3 rk3Var = this.b;
                            switch (b102) {
                                case 0:
                                    rk3Var.q(rh3Var2, i5, 11, rk3.v(new wb3((byte) 28)));
                                    break;
                                case 1:
                                    rk3Var.o(rh3Var2, i5);
                                    break;
                                case 2:
                                    rk3Var.q(rh3Var2, i5, 3, rk3.v(new gk3((byte) 3)));
                                    break;
                                case 3:
                                    rk3Var.q(rh3Var2, i5, 12, rk3.v(new gk3((byte) 1)));
                                    break;
                                case 4:
                                    rk3Var.q(rh3Var2, i5, 1, rk3.v(new wb3((byte) 27)));
                                    break;
                                case 5:
                                    rk3Var.q(rh3Var2, i5, 9, rk3.v(new gk3((byte) 2)));
                                    break;
                                default:
                                    rk3Var.q(rh3Var2, i5, 7, rk3.v(new wb3((byte) 29)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3041:
                lh2 a38 = ja3.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    final byte b15 = 3;
                    c(a38, readInt49, new nk3(this) { // from class: ak3
                        public final /* synthetic */ rk3 b;

                        {
                            this.b = this;
                        }

                        public final void a(rh3 rh3Var2, int i5) {
                            byte b102 = b15;
                            rk3 rk3Var = this.b;
                            switch (b102) {
                                case 0:
                                    rk3Var.q(rh3Var2, i5, 11, rk3.v(new wb3((byte) 28)));
                                    break;
                                case 1:
                                    rk3Var.o(rh3Var2, i5);
                                    break;
                                case 2:
                                    rk3Var.q(rh3Var2, i5, 3, rk3.v(new gk3((byte) 3)));
                                    break;
                                case 3:
                                    rk3Var.q(rh3Var2, i5, 12, rk3.v(new gk3((byte) 1)));
                                    break;
                                case 4:
                                    rk3Var.q(rh3Var2, i5, 1, rk3.v(new wb3((byte) 27)));
                                    break;
                                case 5:
                                    rk3Var.q(rh3Var2, i5, 9, rk3.v(new gk3((byte) 2)));
                                    break;
                                default:
                                    rk3Var.q(rh3Var2, i5, 7, rk3.v(new wb3((byte) 29)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3042:
                lh2 a39 = ja3.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, v(new wb3((byte) 13)));
                    return true;
                }
                return true;
            case 3043:
                lh2 a40 = ja3.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, v(new wb3((byte) 10)));
                    return true;
                }
                return true;
            case 3044:
                lh2 a41 = ja3.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) tp8.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, v(new os2(this, surface, b2)));
                    return true;
                }
                return true;
            case 3045:
                lh2 a42 = ja3.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        wi3 wi3Var5 = (wi3) this.a.get();
                        if (wi3Var5 != null && !wi3Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            p(new Runnable(this) { // from class: xj3
                                public final /* synthetic */ rk3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b142 = b;
                                    IBinder iBinder = asBinder2;
                                    rk3 rk3Var = this.b;
                                    switch (b142) {
                                        case 0:
                                            di diVar = rk3Var.b;
                                            diVar.Z();
                                            rh3 A = diVar.A(iBinder);
                                            if (A != null) {
                                                diVar.S(A);
                                                break;
                                            }
                                            break;
                                        default:
                                            di diVar2 = rk3Var.b;
                                            rh3 A2 = diVar2.A(iBinder);
                                            if (A2 != null) {
                                                diVar2.w(A2);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        return true;
                    } finally {
                    }
                }
                return true;
            case 3046:
                lh2 a43 = ja3.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    final byte b16 = 6;
                    c(a43, readInt53, new nk3(this) { // from class: ak3
                        public final /* synthetic */ rk3 b;

                        {
                            this.b = this;
                        }

                        public final void a(rh3 rh3Var2, int i5) {
                            byte b102 = b16;
                            rk3 rk3Var = this.b;
                            switch (b102) {
                                case 0:
                                    rk3Var.q(rh3Var2, i5, 11, rk3.v(new wb3((byte) 28)));
                                    break;
                                case 1:
                                    rk3Var.o(rh3Var2, i5);
                                    break;
                                case 2:
                                    rk3Var.q(rh3Var2, i5, 3, rk3.v(new gk3((byte) 3)));
                                    break;
                                case 3:
                                    rk3Var.q(rh3Var2, i5, 12, rk3.v(new gk3((byte) 1)));
                                    break;
                                case 4:
                                    rk3Var.q(rh3Var2, i5, 1, rk3.v(new wb3((byte) 27)));
                                    break;
                                case 5:
                                    rk3Var.q(rh3Var2, i5, 9, rk3.v(new gk3((byte) 2)));
                                    break;
                                default:
                                    rk3Var.q(rh3Var2, i5, 7, rk3.v(new wb3((byte) 29)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3047:
                lh2 a44 = ja3.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    final byte b17 = 5;
                    c(a44, readInt54, new nk3(this) { // from class: ak3
                        public final /* synthetic */ rk3 b;

                        {
                            this.b = this;
                        }

                        public final void a(rh3 rh3Var2, int i5) {
                            byte b102 = b17;
                            rk3 rk3Var = this.b;
                            switch (b102) {
                                case 0:
                                    rk3Var.q(rh3Var2, i5, 11, rk3.v(new wb3((byte) 28)));
                                    break;
                                case 1:
                                    rk3Var.o(rh3Var2, i5);
                                    break;
                                case 2:
                                    rk3Var.q(rh3Var2, i5, 3, rk3.v(new gk3((byte) 3)));
                                    break;
                                case 3:
                                    rk3Var.q(rh3Var2, i5, 12, rk3.v(new gk3((byte) 1)));
                                    break;
                                case 4:
                                    rk3Var.q(rh3Var2, i5, 1, rk3.v(new wb3((byte) 27)));
                                    break;
                                case 5:
                                    rk3Var.q(rh3Var2, i5, 9, rk3.v(new gk3((byte) 2)));
                                    break;
                                default:
                                    rk3Var.q(rh3Var2, i5, 7, rk3.v(new wb3((byte) 29)));
                                    break;
                            }
                        }
                    });
                    return true;
                }
                return true;
            case 3048:
                lh2 a45 = ja3.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, v(new os2(this, km6.b(bundle9), b9)));
                    } catch (RuntimeException e4) {
                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                    }
                }
                return true;
            case 3049:
                lh2 a46 = ja3.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        ak7.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new fk3(new wb3((byte) 15, (Object) f85.a(bundle10), readString), b));
                        } catch (RuntimeException e5) {
                            ak7.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                        }
                    }
                }
                return true;
            case 3050:
                lh2 a47 = ja3.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new fk3(new gk3(f85.a(bundle11)), b));
                    } catch (RuntimeException e6) {
                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                    }
                }
                return true;
            case 3051:
                lh2 a48 = ja3.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, v(new iy(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                return true;
            case 3052:
                lh2 a49 = ja3.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, v(new u8(readInt62, (byte) 6)));
                    return true;
                }
                return true;
            case 3053:
                lh2 a50 = ja3.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, v(new u8(readInt64, (byte) 5)));
                    return true;
                }
                return true;
            case 3054:
                lh2 a51 = ja3.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z4 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, v(new m01() { // from class: dk3
                        @Override // m01
                        public final void accept(Object obj) {
                            ((ky4) obj).y(readInt66, z4);
                        }
                    }));
                    return true;
                }
                return true;
            case 3055:
                lh2 a52 = ja3.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new fk3(new os2(new ok3() { // from class: bk3
                        @Override // ok3
                        public final Object e(wi3 wi3Var42, rh3 rh3Var2, int i5) {
                            byte b112 = b;
                            Bundle bundle72 = bundle12;
                            switch (b112) {
                                case 0:
                                    try {
                                        return wi3Var42.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return lo8.b(e42);
                                    }
                                case 1:
                                    try {
                                        return wi3Var42.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return lo8.b(e52);
                                    }
                                case 2:
                                    try {
                                        return wi3Var42.k(rh3Var2, sj2.u(zd3.a(rh3Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return lo8.b(e62);
                                    }
                                default:
                                    try {
                                        he3 b122 = he3.b(rh3Var2.c, bundle72);
                                        wi3Var42.t();
                                        wi3Var42.t.c0(b122);
                                        return lo8.c(new rr5(0));
                                    } catch (RuntimeException e7) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return lo8.b(e7);
                                    }
                            }
                        }
                    }, new zj3(this, readInt68, (byte) 2), b5), b));
                    return true;
                }
                return true;
            case 3056:
                lh2 a53 = ja3.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    final byte b18 = r11 ? (byte) 1 : (byte) 0;
                    b(a53, readInt69, 20, new fk3(new os2(new ok3() { // from class: yj3
                        @Override // ok3
                        public final Object e(wi3 wi3Var42, rh3 rh3Var2, int i5) {
                            byte b122 = b18;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b122) {
                                case 0:
                                    try {
                                        sj2 a292 = c50.a(iBinder);
                                        pj2 p2 = sj2.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p2.c(zd3.a(rh3Var2.c, bundle82));
                                            i6++;
                                        }
                                        return wi3Var42.k(rh3Var2, p2.f());
                                    } catch (RuntimeException e42) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return lo8.b(e42);
                                    }
                                case 1:
                                    try {
                                        sj2 a302 = c50.a(iBinder);
                                        pj2 p3 = sj2.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p3.c(zd3.a(rh3Var2.c, bundle92));
                                            i6++;
                                        }
                                        return wi3Var42.k(rh3Var2, p3.f());
                                    } catch (RuntimeException e52) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return lo8.b(e52);
                                    }
                                default:
                                    try {
                                        sj2 a312 = c50.a(iBinder);
                                        pj2 p4 = sj2.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p4.c(zd3.a(rh3Var2.c, bundle102));
                                            i6++;
                                        }
                                        return wi3Var42.k(rh3Var2, p4.f());
                                    } catch (RuntimeException e62) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return lo8.b(e62);
                                    }
                            }
                        }
                    }, new wj3(this, readInt70, readInt71), b5), b));
                    return true;
                }
                return true;
            case 3057:
                lh2 a54 = ja3.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                boolean z5 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, v(new f60(b4, fm.a(bundle13), z5)));
                    } catch (RuntimeException e7) {
                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                    }
                }
                return true;
            case 3058:
                lh2 a55 = ja3.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, v(new wb3((byte) 9)));
                    return true;
                }
                return true;
            case 3059:
                lh2 a56 = ja3.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, v(new wb3(b9)));
                    return true;
                }
                return true;
            case 3060:
                lh2 a57 = ja3.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) tp8.a(parcel, creator2);
                Bundle bundle15 = (Bundle) tp8.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    lh2Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    lh2Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                n(lh2Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                lh2 a58 = ja3.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) tp8.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, v(new ym1(this, surface2, readInt77, readInt78)));
                    return true;
                }
                return true;
            case 3062:
                lh2 a59 = ja3.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, v(new wj3(this, readInt80, readInt81)));
                    return true;
                }
                return true;
            default:
                be3 be3Var = null;
                switch (i) {
                    case 4001:
                        lh2 a60 = ja3.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    be3Var = be3.a(bundle16);
                                } catch (RuntimeException e8) {
                                    ak7.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                }
                            }
                            d(a60, readInt82, null, 50000, new fk3(new wb3(be3Var, b2), r11 ? (byte) 1 : (byte) 0));
                        }
                        return true;
                    case 4002:
                        lh2 a61 = ja3.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                ak7.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new fk3(new wb3(readString2, b3), r11 ? (byte) 1 : (byte) 0));
                            return true;
                        }
                        return true;
                    case 4003:
                        lh2 a62 = ja3.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                ak7.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (readInt85 < 0) {
                                ak7.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (readInt86 < 1) {
                                ak7.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        be3Var = be3.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                    }
                                }
                                d(a62, readInt84, null, 50003, new fk3(new wb3(readString3, readInt85, readInt86, be3Var, (byte) 8), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4004:
                        lh2 a63 = ja3.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                ak7.f("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        be3Var = be3.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                    }
                                }
                                d(a63, readInt87, null, 50005, new fk3(new wb3(b6, be3Var, readString4), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4005:
                        lh2 a64 = ja3.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                ak7.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (readInt89 < 0) {
                                ak7.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (readInt90 < 1) {
                                ak7.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        be3Var = be3.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                    }
                                }
                                d(a64, readInt88, null, 50006, new fk3(new wb3(readString5, readInt89, readInt90, be3Var, (byte) 19), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4006:
                        lh2 a65 = ja3.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) tp8.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                ak7.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        be3Var = be3.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        ak7.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                    }
                                }
                                d(a65, readInt91, null, 50001, new fk3(new wb3(b8, be3Var, readString6), r11 ? (byte) 1 : (byte) 0));
                            }
                        }
                        return true;
                    case 4007:
                        lh2 a66 = ja3.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                ak7.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new fk3(new wb3(readString7, b4), r11 ? (byte) 1 : (byte) 0));
                            return true;
                        }
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
        }
    }

    public final void p(Runnable runnable) {
        wi3 wi3Var = (wi3) this.a.get();
        if (wi3Var != null) {
            et6.X(wi3Var.l, runnable);
        }
    }

    public final void q(final rh3 rh3Var, final int i, int i2, final ok3 ok3Var) {
        WeakReference weakReference = this.a;
        wi3 wi3Var = (wi3) weakReference.get();
        if (wi3Var != null) {
            wy8.p(Looper.myLooper() == wi3Var.l.getLooper());
        }
        final wi3 wi3Var2 = (wi3) weakReference.get();
        if (wi3Var2 == null || wi3Var2.i()) {
            return;
        }
        di diVar = this.b;
        if (diVar.K(rh3Var)) {
            if (!diVar.M(rh3Var, i2)) {
                u(wi3Var2, rh3Var, i, new rr5(-4));
                return;
            }
            do9 do9Var = wi3Var2.e;
            wi3Var2.q(rh3Var);
            do9Var.getClass();
            if (i2 != 27) {
                diVar.o(rh3Var, i2, new pz0() { // from class: ik3
                    @Override // pz0
                    public final hx2 run() {
                        return (hx2) ok3.this.e(wi3Var2, rh3Var, i);
                    }
                });
            } else {
                ok3Var.e(wi3Var2, rh3Var, i);
                diVar.o(rh3Var, i2, new hk3());
            }
        }
    }

    public final void r() {
        this.a.clear();
        di diVar = this.b;
        ((WeakReference) diVar.d).clear();
        sj2 z = diVar.z();
        int size = z.size();
        int i = 0;
        while (i < size) {
            Object obj = z.get(i);
            i++;
            rh3 rh3Var = (rh3) obj;
            diVar.S(rh3Var);
            qh3 qh3Var = rh3Var.e;
            if (qh3Var != null) {
                qh3Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            qh3 qh3Var2 = ((rh3) it.next()).e;
            if (qh3Var2 != null) {
                qh3Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void s(yx4 yx4Var, HashMap hashMap) {
        String str;
        Object obj = yx4Var.d;
        if (obj == null || hashMap.containsKey(obj) || (str = (String) this.j.get(obj)) == null) {
            return;
        }
        hashMap.put(obj, str);
    }

    public final void t(yx4 yx4Var, HashMap hashMap) {
        String str;
        Object obj = yx4Var.a;
        if (obj == null || hashMap.containsKey(obj) || (str = (String) this.i.get(obj)) == null) {
            return;
        }
        hashMap.put(obj, str);
    }

    public final void w(lh2 lh2Var, int i, Bundle bundle, boolean z) {
        if (lh2Var == null || bundle == null) {
            return;
        }
        b(lh2Var, i, 31, new fk3(new os2(new f60((byte) 6, bundle, z), new gk3((byte) 0), (byte) 22), (byte) 1));
    }

    public final void x(lh2 lh2Var, int i, IBinder iBinder, boolean z) {
        if (lh2Var == null || iBinder == null) {
            return;
        }
        b(lh2Var, i, 20, new fk3(new os2(new f60((byte) 8, iBinder, z), new gk3((byte) 0), (byte) 22), (byte) 1));
    }

    public final gy4 y(gy4 gy4Var) {
        qk3 qk3Var;
        km6 km6Var;
        boolean z;
        kg6 kg6Var = gy4Var.j;
        yx4 yx4Var = gy4Var.d;
        yx4 yx4Var2 = gy4Var.e;
        qr5 qr5Var = gy4Var.c;
        if (kg6Var.p()) {
            return gy4Var;
        }
        if (!Objects.equals(this.l, kg6Var) || (qk3Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            jg6 jg6Var = new jg6();
            for (int i = 0; i < kg6Var.o(); i++) {
                kg6Var.n(i, jg6Var);
                Object obj = jg6Var.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(jg6Var.a);
                    Object obj2 = jg6Var.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = et6.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            hg6 hg6Var = new hg6();
            for (int i3 = 0; i3 < kg6Var.h(); i3++) {
                kg6Var.f(i3, hg6Var, true);
                Object obj3 = hg6Var.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(hg6Var.b);
                    Object obj4 = hg6Var.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = et6.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = hg6Var.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(hg6Var.a);
                    Object obj6 = hg6Var.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = et6.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            t(qr5Var.a, hashMap);
            t(yx4Var, hashMap);
            t(yx4Var2, hashMap);
            s(qr5Var.a, hashMap2);
            s(yx4Var, hashMap2);
            s(yx4Var2, hashMap2);
            this.i = jj2.f(hashMap);
            this.j = jj2.f(hashMap2);
            this.l = kg6Var;
            qk3Var = new qk3(kg6Var, this.i, this.j);
            this.m = qk3Var;
        }
        qr5 qr5Var2 = new qr5(a(qr5Var.a), qr5Var.b, qr5Var.c, qr5Var.d, qr5Var.e, qr5Var.f, qr5Var.g, qr5Var.h, qr5Var.i, qr5Var.j);
        yx4 a = a(yx4Var);
        yx4 a2 = a(yx4Var2);
        hx4 hx4Var = gy4Var.a;
        int i6 = gy4Var.b;
        int i7 = gy4Var.f;
        jx4 jx4Var = gy4Var.g;
        int i8 = gy4Var.h;
        boolean z2 = gy4Var.i;
        int i9 = gy4Var.k;
        uv6 uv6Var = gy4Var.l;
        he3 he3Var = gy4Var.m;
        float f = gy4Var.n;
        float f2 = gy4Var.o;
        int i10 = gy4Var.p;
        fm fmVar = gy4Var.q;
        n61 n61Var = gy4Var.r;
        tf1 tf1Var = gy4Var.s;
        int i11 = gy4Var.t;
        boolean z3 = gy4Var.u;
        boolean z4 = gy4Var.v;
        int i12 = gy4Var.w;
        boolean z5 = gy4Var.x;
        boolean z6 = gy4Var.y;
        int i13 = gy4Var.z;
        int i14 = gy4Var.A;
        he3 he3Var2 = gy4Var.B;
        long j = gy4Var.C;
        long j2 = gy4Var.D;
        long j3 = gy4Var.E;
        nm6 nm6Var = gy4Var.F;
        km6 km6Var2 = gy4Var.G;
        if (qk3Var.p()) {
            km6Var = km6Var2;
        } else {
            km6Var = km6Var2;
            if (qr5Var2.a.b >= qk3Var.e.o()) {
                z = false;
                wy8.p(z);
                return new gy4(hx4Var, i6, qr5Var2, a, a2, i7, jx4Var, i8, z2, uv6Var, qk3Var, i9, he3Var, f, f2, fmVar, i10, n61Var, tf1Var, i11, z3, z4, i12, i13, i14, z5, z6, he3Var2, j, j2, j3, nm6Var, km6Var);
            }
        }
        z = true;
        wy8.p(z);
        return new gy4(hx4Var, i6, qr5Var2, a, a2, i7, jx4Var, i8, z2, uv6Var, qk3Var, i9, he3Var, f, f2, fmVar, i10, n61Var, tf1Var, i11, z3, z4, i12, i13, i14, z5, z6, he3Var2, j, j2, j3, nm6Var, km6Var);
    }

    public final gy4 z(gy4 gy4Var) {
        sj2 sj2Var = gy4Var.F.a;
        ij2 ij2Var = new ij2(4);
        gg ggVar = new gg(4);
        for (int i = 0; i < sj2Var.size(); i++) {
            bm6 bm6Var = ((mm6) sj2Var.get(i)).b;
            String str = bm6Var.b;
            String str2 = (String) this.d.get(bm6Var);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = et6.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            ij2Var.z(bm6Var, str2);
            ggVar.u(str, str2);
        }
        this.d = ij2Var.y();
        this.e = ggVar.c(false);
        pj2 p = sj2.p();
        for (int i3 = 0; i3 < sj2Var.size(); i3++) {
            mm6 mm6Var = (mm6) sj2Var.get(i3);
            p.c(new mm6(A(mm6Var.b), mm6Var.c, mm6Var.d, mm6Var.e));
        }
        gy4 a = gy4Var.a(new nm6(p.f()));
        km6 km6Var = a.G;
        if (km6Var.H.isEmpty()) {
            return a;
        }
        jm6 c = km6Var.a().c();
        tr6 it = km6Var.H.values().iterator();
        while (it.hasNext()) {
            hm6 hm6Var = (hm6) it.next();
            c.a(new hm6(A(hm6Var.a), hm6Var.b));
        }
        return a.d(c.b());
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
