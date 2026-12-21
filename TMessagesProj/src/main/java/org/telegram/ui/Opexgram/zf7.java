package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import androidx.car.app.navigation.model.Maneuver;

public abstract class zf7 extends o87 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf7(byte b) {
        super("com.google.android.gms.cast.internal.IBundleCallback", (byte) 4);
        this.b = b;
        switch (b) {
            case 1:
                super("com.google.android.gms.cast.internal.ICastDeviceControllerListener", (byte) 4);
                break;
            default:
                break;
        }
    }

    public abstract void A(df7 df7Var);

    public abstract void B(int i);

    public abstract void C(long j);

    public abstract void D(int i, long j);

    public void E() {
        mo7.H.b("Deprecated callback: \"onStatusReceived\"", new Object[0]);
    }

    public abstract void G(String str, String str2);

    @Override // o87
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Bundle bundle = (Bundle) wp7.a(parcel, Bundle.CREATOR);
                    wp7.b(parcel);
                    s(bundle);
                    break;
                }
                break;
            default:
                switch (i) {
                    case 1:
                        int readInt = parcel.readInt();
                        wp7.b(parcel);
                        B(readInt);
                        break;
                    case 2:
                        gi giVar = (gi) wp7.a(parcel, gi.CREATOR);
                        String readString = parcel.readString();
                        String readString2 = parcel.readString();
                        boolean z = parcel.readInt() != 0;
                        wp7.b(parcel);
                        r(giVar, readString, readString2, z);
                        break;
                    case 3:
                        int readInt2 = parcel.readInt();
                        wp7.b(parcel);
                        t(readInt2);
                        break;
                    case 4:
                        parcel.readString();
                        parcel.readDouble();
                        int i2 = wp7.a;
                        parcel.readInt();
                        wp7.b(parcel);
                        E();
                        break;
                    case 5:
                        String readString3 = parcel.readString();
                        String readString4 = parcel.readString();
                        wp7.b(parcel);
                        G(readString3, readString4);
                        break;
                    case 6:
                        String readString5 = parcel.readString();
                        byte[] createByteArray = parcel.createByteArray();
                        wp7.b(parcel);
                        y(readString5, createByteArray);
                        break;
                    case 7:
                        int readInt3 = parcel.readInt();
                        wp7.b(parcel);
                        v(readInt3);
                        break;
                    case 8:
                        int readInt4 = parcel.readInt();
                        wp7.b(parcel);
                        x(readInt4);
                        break;
                    case 9:
                        int readInt5 = parcel.readInt();
                        wp7.b(parcel);
                        u(readInt5);
                        break;
                    case 10:
                        parcel.readString();
                        long readLong = parcel.readLong();
                        int readInt6 = parcel.readInt();
                        wp7.b(parcel);
                        D(readInt6, readLong);
                        break;
                    case 11:
                        parcel.readString();
                        long readLong2 = parcel.readLong();
                        wp7.b(parcel);
                        C(readLong2);
                        break;
                    case 12:
                        re7 re7Var = (re7) wp7.a(parcel, re7.CREATOR);
                        wp7.b(parcel);
                        w(re7Var);
                        break;
                    case 13:
                        df7 df7Var = (df7) wp7.a(parcel, df7.CREATOR);
                        wp7.b(parcel);
                        A(df7Var);
                        break;
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        int readInt7 = parcel.readInt();
                        wp7.b(parcel);
                        z(readInt7);
                        break;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        int readInt8 = parcel.readInt();
                        wp7.b(parcel);
                        F(readInt8);
                        break;
                }
                break;
        }
        return true;
    }

    public abstract void r(gi giVar, String str, String str2, boolean z);

    public abstract void s(Bundle bundle);

    public abstract void t(int i);

    public abstract void u(int i);

    public abstract void v(int i);

    public abstract void w(re7 re7Var);

    public abstract void x(int i);

    public void y(String str, byte[] bArr) {
        mo7.H.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    public void F(int i) {
    }

    public void z(int i) {
    }
}
