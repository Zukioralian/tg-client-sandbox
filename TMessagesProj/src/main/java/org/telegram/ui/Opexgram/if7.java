package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;

public final class if7 extends o87 {
    public final /* synthetic */ byte b;
    public final Object c;

    public if7(s80 s80Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.b = 0;
        this.c = s80Var;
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
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                s80 s80Var = (s80) obj;
                if (i == 1) {
                    p44 p44Var = new p44(s80Var);
                    parcel2.writeNoException();
                    wp7.d(parcel2, p44Var);
                    break;
                } else if (i == 2) {
                    int readInt = parcel.readInt();
                    wp7.b(parcel);
                    s80Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    return false;
                }
            case 1:
                jr5 jr5Var = (jr5) obj;
                switch (i) {
                    case 1:
                        p44 p44Var2 = new p44(jr5Var);
                        parcel2.writeNoException();
                        wp7.d(parcel2, p44Var2);
                        break;
                    case 2:
                        Bundle bundle = (Bundle) wp7.a(parcel, Bundle.CREATOR);
                        wp7.b(parcel);
                        ((sa0) jr5Var).i(bundle);
                        parcel2.writeNoException();
                        break;
                    case 3:
                        Bundle bundle2 = (Bundle) wp7.a(parcel, Bundle.CREATOR);
                        wp7.b(parcel);
                        ((sa0) jr5Var).i(bundle2);
                        parcel2.writeNoException();
                        break;
                    case 4:
                        int i2 = wp7.a;
                        int i3 = parcel.readInt() != 0 ? 1 : 0;
                        wp7.b(parcel);
                        sa0 sa0Var = (sa0) jr5Var;
                        vh7 vh7Var = sa0Var.e;
                        if (vh7Var != null) {
                            try {
                                jh7 jh7Var = (jh7) vh7Var;
                                Parcel p = jh7Var.p();
                                p.writeInt(i3);
                                p.writeInt(0);
                                CastSdkAdapter.call(jh7Var, p, 6);
                            } catch (RemoteException e) {
                                sa0.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", vh7.class.getSimpleName());
                            }
                            sa0Var.d(0);
                        }
                        parcel2.writeNoException();
                        break;
                    case 5:
                        sa0 sa0Var2 = (sa0) jr5Var;
                        vy8.e("Must be called from the main thread.");
                        sb5 sb5Var = sa0Var2.j;
                        long g = sb5Var == null ? 0L : sb5Var.g() - sa0Var2.j.a();
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        break;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        break;
                    case 7:
                        Bundle bundle3 = (Bundle) wp7.a(parcel, Bundle.CREATOR);
                        wp7.b(parcel);
                        ((sa0) jr5Var).k = CastDevice.getFromBundle(bundle3);
                        parcel2.writeNoException();
                        break;
                    case 8:
                        Bundle bundle4 = (Bundle) wp7.a(parcel, Bundle.CREATOR);
                        wp7.b(parcel);
                        ((sa0) jr5Var).k = CastDevice.getFromBundle(bundle4);
                        parcel2.writeNoException();
                        break;
                    case 9:
                        Bundle bundle5 = (Bundle) wp7.a(parcel, Bundle.CREATOR);
                        wp7.b(parcel);
                        sa0 sa0Var3 = (sa0) jr5Var;
                        CastDevice b3 = CastDevice.getFromBundle(bundle5);
                        if (b3 != null) {
                            String str = b3.getFriendlyName();
                            if (!b3.equals(sa0Var3.k)) {
                                boolean nameChanged = !TextUtils.isEmpty(str) && ((castDevice2 = sa0Var3.k) == null || !TextUtils.equals(castDevice2.getFriendlyName(), str));
                                sa0Var3.k = b3;
                                sa0.m.b("update to device (%s) with name %s", b3, nameChanged ? "changed" : "unchanged");
                                if (nameChanged && (castDevice = sa0Var3.k) != null) {
                                    lq9 lq9Var = sa0Var3.h;
                                    if (lq9Var != null) {
                                        y03 y03Var = lq9.v;
                                        Log.i(y03Var.a, y03Var.d("update Cast device to %s", castDevice));
                                        lq9Var.o = castDevice;
                                        lq9Var.b();
                                    }
                                    Iterator it = new HashSet(sa0Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((ur9) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        break;
                    default:
                        return false;
                }
                return true;
            case 2:
                tg7 tg7Var = (tg7) obj;
                ra0 ra0Var = tg7Var.d;
                if (i == 1) {
                    String readString = parcel.readString();
                    wp7.b(parcel);
                    xh2 f = new sa0(tg7Var.a, tg7Var.b, readString, tg7Var.d, tg7Var.e, new lq9(tg7Var.a, ra0Var, tg7Var.e)).f();
                    parcel2.writeNoException();
                    wp7.d(parcel2, f);
                    break;
                } else if (i == 2) {
                    boolean z = ra0Var.e;
                    parcel2.writeNoException();
                    int i4 = wp7.a;
                    parcel2.writeInt(z ? 1 : 0);
                    break;
                } else if (i == 3) {
                    String str2 = tg7Var.b;
                    parcel2.writeNoException();
                    parcel2.writeString(str2);
                    break;
                } else if (i == 4) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    return false;
                }
            case 3:
                if (i == 1) {
                    long readLong = parcel.readLong();
                    long readLong2 = parcel.readLong();
                    wp7.b(parcel);
                    r88.a((r88) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    return false;
                }
            default:
                sa0 sa0Var4 = (sa0) obj;
                if (i == 1) {
                    String readString2 = parcel.readString();
                    String readString3 = parcel.readString();
                    wp7.b(parcel);
                    mo7 mo7Var = sa0Var4.i;
                    if (mo7Var != null && mo7Var.G == 2) {
                        rd6 b4 = sd6.b();
                        b4.a = new ul7(mo7Var, readString2, readString3, b2);
                        b4.d = (char) 8407;
                        mo7Var.e(1, b4.a()).addOnCompleteListener(new j95((Object) this, (byte) 19));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 2) {
                    String readString4 = parcel.readString();
                    rt2 rt2Var = (rt2) wp7.a(parcel, rt2.CREATOR);
                    wp7.b(parcel);
                    mo7 mo7Var2 = sa0Var4.i;
                    if (mo7Var2 != null && mo7Var2.G == 2) {
                        rd6 b5 = sd6.b();
                        byte b6 = 15;
                        b5.a = new pw3(b6, mo7Var2, rt2Var, readString4);
                        b5.d = (char) 8406;
                        mo7Var2.e(1, b5.a()).addOnCompleteListener(new a76(this, b6));
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 3) {
                    String readString5 = parcel.readString();
                    wp7.b(parcel);
                    mo7 mo7Var3 = sa0Var4.i;
                    if (mo7Var3 != null && mo7Var3.G == 2) {
                        rd6 b7 = sd6.b();
                        b7.a = new by5(mo7Var3, readString5, (byte) 18);
                        b7.d = (char) 8409;
                        mo7Var3.e(1, b7.a());
                    }
                    parcel2.writeNoException();
                    break;
                } else if (i == 4) {
                    int readInt2 = parcel.readInt();
                    wp7.b(parcel);
                    sa0.g(sa0Var4, readInt2);
                    parcel2.writeNoException();
                    break;
                } else if (i == 5) {
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    break;
                } else {
                    return false;
                }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if7(sa0 sa0Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.b = 4;
        this.c = sa0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if7(jr5 jr5Var) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.b = 1;
        this.c = jr5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if7(tg7 tg7Var) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.b = 2;
        this.c = tg7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if7(r88 r88Var) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.b = 3;
        this.c = r88Var;
    }
}
