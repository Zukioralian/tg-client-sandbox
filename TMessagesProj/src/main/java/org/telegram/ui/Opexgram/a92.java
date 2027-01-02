package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

public final class a92 {
    public static a92 b;
    public final Context a;

    public a92(Context context) {
        this.a = context.getApplicationContext();
    }

    public static a92 a(Context context) {
        a92 a92Var;
        vy8.h(context);
        synchronized (a92.class) {
            a92Var = b;
            if (a92Var == null) {
                cf9.a(context);
                a92Var = new a92(context);
                b = a92Var;
            }
        }
        return a92Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:

        r5 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean b(PackageInfo packageInfo, boolean z) {
        fh7 fh7Var = null;
        fh7 fh7Var2 = null;
        int i;
        if (packageInfo != null) {
            if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            try {
                fh7Var = z ? rc9.c : rc9.b;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] bArr = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        bArr = signatureArr[0].toByteArray();
                    }
                    if (bArr != null) {
                        vf7 vf7Var = pg7.l;
                        Object[] objArr = {bArr};
                        l49.a(1, objArr);
                        fh7Var2 = new fh7(1, objArr);
                    } else {
                        vf7 vf7Var2 = pg7.l;
                        fh7Var2 = fh7.r;
                    }
                } else {
                    if (i2 < 28) {
                        throw new IllegalStateException();
                    }
                    SigningInfo signingInfo = packageInfo.signingInfo;
                    if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                        vf7 vf7Var3 = pg7.l;
                        fh7Var2 = fh7.r;
                    } else {
                        vf7 vf7Var4 = pg7.l;
                        Object[] objArr2 = new Object[4];
                        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                        int length = signingCertificateHistory.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            byte[] byteArray = signingCertificateHistory[i3].toByteArray();
                            byteArray.getClass();
                            int length2 = objArr2.length;
                            int i5 = i4 + 1;
                            if (i5 < 0) {
                                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                            }
                            if (i5 <= length2) {
                                i = length2;
                            } else {
                                i = (length2 >> 1) + length2 + 1;
                                if (i < i5) {
                                    i = Integer.highestOneBit(i4) << 1;
                                }
                                if (i < 0) {
                                    i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                }
                            }
                            if (i > length2) {
                                objArr2 = Arrays.copyOf(objArr2, i);
                            }
                            objArr2[i4] = byteArray;
                            i3++;
                            i4 = i5;
                        }
                        fh7Var2 = i4 == 0 ? fh7.r : new fh7(i4, objArr2);
                    }
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z ? c(packageInfo, rc9.a) : c(packageInfo, rc9.a[0])) != null) {
                }
            }
            if (fh7Var2.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            pg7 y = fh7Var2.y();
            int size = y.size();
            int i6 = 0;
            while (i6 < size) {
                byte[] bArr2 = (byte[]) y.get(i6);
                vf7 listIterator = fh7Var.listIterator(0);
                do {
                    int i7 = i6 + 1;
                    if (listIterator.hasNext()) {
                    }
                } while (!Arrays.equals(bArr2, (byte[]) listIterator.next()));
                return true;
            }
        }
        return false;
    }

    public static qw8 c(PackageInfo packageInfo, qw8... qw8VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            w19 w19Var = new w19(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < qw8VarArr.length; i++) {
                if (qw8VarArr[i].equals(w19Var)) {
                    return qw8VarArr[i];
                }
            }
        }
        return null;
    }
}
