package org.telegram.ui.Opexgram;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public abstract class qw8 extends o87 implements IInterface {
    public final int b;

    public qw8(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 6);
        vy8.b(bArr.length == 25);
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] s(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            gk3.d(e);
            return null;
        }
    }

    @Override // o87
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            p44 p44Var = new p44(r());
            parcel2.writeNoException();
            zp7.b(parcel2, p44Var);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.b);
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qw8) {
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                qw8 qw8Var = (qw8) obj;
                if (qw8Var.b == this.b) {
                    return Arrays.equals(r(), (byte[]) p44.s(new p44(qw8Var.r())));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }

    public abstract byte[] r();
}
