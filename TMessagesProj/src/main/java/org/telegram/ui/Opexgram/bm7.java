package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class bm7 extends o87 implements IInterface {
    public static final y03 i = new y03("MediaRouterProxy", null);
    public final eh3 b;
    public final ra0 c;
    public final HashMap d;
    public final kn7 e;
    public final boolean f;

    public bm7(Context context, eh3 eh3Var, ra0 ra0Var, wt1 wt1Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = eh3Var;
        this.c = ra0Var;
        int i2 = Build.VERSION.SDK_INT;
        y03 y03Var = i;
        if (i2 <= 32) {
            this.e = null;
            this.f = false;
            Log.i(y03Var.a, y03Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        y03Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new kn7(ra0Var);
        Intent intent = new Intent(context, (Class<?>) nl3.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            ef9.a(eb9.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        wt1Var.j(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new by5(this, ra0Var, (byte) 16));
    }

    @Override
    public boolean b(int code, Parcel data, Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean c(int code, Parcel data, Parcel reply) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean e(Parcel data, int code) {
        throw new AbstractMethodError();
    }

    @Override
    public void f(com.google.android.gms.common.api.Status status, qq1 result) {
        throw new AbstractMethodError();
    }

    @Override
    public void n(com.google.android.gms.common.api.Status status, pk2 result) {
        throw new AbstractMethodError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o87
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        ai7 ai7Var = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        eh3 eh3Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) wp7.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    ai7Var = queryLocalInterface instanceof ai7 ? (ai7) queryLocalInterface : new ai7(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                }
                wp7.b(parcel);
                wg3 b = wg3.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new ej7(ai7Var));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundle3 = (Bundle) wp7.a(parcel, Bundle.CREATOR);
                int readInt = parcel.readInt();
                wp7.b(parcel);
                wg3 b2 = wg3.b(bundle3);
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        s(b2, readInt);
                    } else {
                        new ya5(Looper.getMainLooper(), (byte) 3).post(new fn2((Object) this, (Object) b2, readInt, (byte) 5));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle4 = (Bundle) wp7.a(parcel, Bundle.CREATOR);
                wp7.b(parcel);
                wg3 b3 = wg3.b(bundle4);
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        t(b3);
                    } else {
                        new ya5(Looper.getMainLooper(), (byte) 3).post(new z42(this, b3, (byte) 16));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                Bundle bundle5 = (Bundle) wp7.a(parcel, Bundle.CREATOR);
                int readInt2 = parcel.readInt();
                wp7.b(parcel);
                wg3 b4 = wg3.b(bundle5);
                if (b4 != null) {
                    eh3Var.getClass();
                    eh3.b();
                    a82 c = eh3.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) == 0 && c.p) {
                            i3 = 1;
                        } else {
                            hh3 hh3Var = c.u;
                            boolean restrictProvider = hh3Var != null && hh3Var.c && c.f();
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                ch3 ch3Var = (ch3) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && ch3Var.d()) || (restrictProvider && !ch3Var.d() && ch3Var.c() != c.r) || !ch3Var.h(b4)) {
                                    continue;
                                }
                                i3 = 1;
                                break;
                            }
                        }
                    }
                }
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 5:
                String readString = parcel.readString();
                wp7.b(parcel);
                y03 y03Var = i;
                y03Var.b("select route with routeId = %s", readString);
                eh3Var.getClass();
                eh3.b();
                ArrayList arrayList2 = eh3.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    ch3 ch3Var2 = (ch3) arrayList2.get(i5++);
                    if (ch3Var2.c.equals(readString)) {
                        y03Var.b("media route is found and selected", new Object[0]);
                        eh3.b();
                        eh3.c().i(ch3Var2, 3);
                        break;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                eh3Var.getClass();
                eh3.b();
                ch3 ch3Var3 = eh3.c().v;
                if (ch3Var3 == null) {
                    le6.f("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                eh3.b();
                eh3.c().i(ch3Var3, 3);
                parcel2.writeNoException();
                return true;
            case 7:
                eh3Var.getClass();
                eh3.b();
                ch3 ch3Var4 = eh3.c().v;
                if (ch3Var4 == null) {
                    le6.f("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                boolean equals = eh3.f().c.equals(ch3Var4.c);
                parcel2.writeNoException();
                int i6 = wp7.a;
                parcel2.writeInt(equals ? 1 : 0);
                return true;
            case 8:
                String readString2 = parcel.readString();
                wp7.b(parcel);
                eh3Var.getClass();
                eh3.b();
                ArrayList arrayList3 = eh3.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (i7 < size3) {
                    ch3 ch3Var5 = (ch3) arrayList3.get(i7++);
                    if (ch3Var5.c.equals(readString2)) {
                        bundle = ch3Var5.s;
                        break;
                    }
                }
                parcel2.writeNoException();
                if (bundle == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, 1);
                return true;
            case 9:
                eh3Var.getClass();
                String str = eh3.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((Set) it.next()).iterator();
                    while (it2.hasNext()) {
                        eh3Var.h((xg3) it2.next());
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                eh3Var.getClass();
                eh3.b();
                ch3 ch3Var6 = eh3.c().w;
                if (ch3Var6 != null && eh3.f().c.equals(ch3Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = wp7.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                wp7.b(parcel);
                eh3Var.getClass();
                eh3.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    public final void r(oi3 oi3Var) {
        this.b.getClass();
        eh3.b();
        a82 c = eh3.c();
        c.D = oi3Var;
        di diVar = oi3Var != null ? new di(c, oi3Var) : null;
        di diVar2 = c.C;
        if (diVar2 != null) {
            diVar2.r();
        }
        c.C = diVar;
        if (diVar != null) {
            c.l();
        }
    }

    public final void s(wg3 wg3Var, int i2) {
        Set set = (Set) this.d.get(wg3Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.a(wg3Var, (xg3) it.next(), i2);
            }
        }
    }

    public final void t(wg3 wg3Var) {
        Set set = (Set) this.d.get(wg3Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.h((xg3) it.next());
            }
        }
    }
}
