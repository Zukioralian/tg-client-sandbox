package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.IBinder;
import java.util.Arrays;

public final class h50 {
    public static final int b = u60.a;
    public final c50 a;

    public h50(byte[] bArr) {
        pj2 p = sj2.p();
        int length = bArr.length;
        int i = b;
        int g = et6.g(length, i);
        for (int i2 = 0; i2 < g; i2++) {
            Bundle bundle = new Bundle();
            int i3 = i2 * i;
            bundle.putByteArray("bytes", Arrays.copyOfRange(bArr, i3, Math.min(i3 + i, bArr.length)));
            p.c(bundle);
        }
        this.a = new c50(p.f());
    }

    public static byte[] a(Bundle bundle) {
        IBinder binder = bundle.getBinder(i50.g);
        if (binder != null) {
            try {
                sj2 a = c50.a(binder);
                if (a.isEmpty()) {
                    return et6.b;
                }
                byte[] byteArray = ((Bundle) is8.b(a)).getByteArray("bytes");
                if (byteArray != null) {
                    int size = a.size() - 1;
                    int i = b;
                    int i2 = size * i;
                    byte[] bArr = new byte[byteArray.length + i2];
                    System.arraycopy(byteArray, 0, bArr, i2, byteArray.length);
                    for (int i3 = 0; i3 < size; i3++) {
                        byte[] byteArray2 = ((Bundle) a.get(i3)).getByteArray("bytes");
                        if (byteArray2 != null && byteArray2.length == i) {
                            System.arraycopy(byteArray2, 0, bArr, i3 * i, i);
                        }
                    }
                    return bArr;
                }
            } catch (RuntimeException e) {
                ak7.g("BundleableByteArray", "Failed to read byte array from bundle list retriever", e);
                return null;
            }
        }
        return null;
    }
}
