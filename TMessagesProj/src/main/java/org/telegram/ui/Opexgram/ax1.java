package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;

public final class ax1 implements q81, zs1 {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public static final zw1 e = new zw1();
    public boolean a;
    public final Object b;
    public Object c;
    public Object d;

    public ax1(rx rxVar, byte b) {
        switch (b) {
            case 2:
                int i = rxVar.b;
                if (i < 21 || (i & 3) != 1) {
                    ax1.<RuntimeException>throwUnchecked(u02.a());
                }
                this.b = rxVar;
                return;
            default:
                this.b = rxVar;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public static double A(yw1 yw1Var, yw1 yw1Var2) {
        double d = yw1Var.a - yw1Var2.a;
        double d2 = yw1Var.b - yw1Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(lv3[][][] lv3VarArr, int i, lv3 lv3Var) {
        lv3[] lv3VarArr2 = lv3VarArr[i + lv3Var.d][lv3Var.c];
        uv3 uv3Var = lv3Var.a;
        int ordinal = uv3Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal == 2) {
                c = 1;
            } else if (ordinal == 4) {
                c = 3;
            } else {
                if (ordinal != 6) {
                    h12.g(uv3Var, "Illegal mode ");
                    return;
                }
                c = 0;
            }
        }
        lv3 lv3Var2 = lv3VarArr2[c];
        if (lv3Var2 == null || lv3Var2.f > lv3Var.f) {
            lv3VarArr2[c] = lv3Var;
        }
    }

    public static boolean i(uv3 uv3Var, char c) {
        int ordinal = uv3Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                if ((c < '`' ? ip1.a[c] : -1) == -1) {
                    return false;
                }
            } else if (ordinal != 4) {
                if (ordinal == 6) {
                    return ip1.c(String.valueOf(c));
                }
                return false;
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static float j(int i, int[] iArr) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean o(int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i < 5) {
                int i3 = iArr[i];
                if (i3 == 0) {
                    break;
                }
                i2 += i3;
                i++;
            } else if (i2 >= 7) {
                float f = i2 / 7.0f;
                float f2 = f / 2.0f;
                if (Math.abs(f - iArr[0]) >= f2 || Math.abs(f - iArr[1]) >= f2 || Math.abs((f * 3.0f) - iArr[2]) >= 3.0f * f2 || Math.abs(f - iArr[3]) >= f2 || Math.abs(f - iArr[4]) >= f2) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    public static gu6 q(int i) {
        int E = yz4.E(i);
        return E != 0 ? E != 1 ? gu6.c(40) : gu6.c(26) : gu6.c(9);
    }

    public final void B(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new hq9(runnable, executor));
            } else {
                this.a = true;
                D(runnable, executor);
            }
        }
    }

    public final void C() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            hq9 hq9Var = (hq9) ((ArrayDeque) this.c).remove();
            D(hq9Var.b, hq9Var.a);
        }
    }

    public final void D(Runnable runnable, Executor executor) {
        try {
            executor.execute(new z42(this, runnable, (byte) 22));
        } catch (RejectedExecutionException unused) {
            C();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(gu6 gu6Var, lv3[][][] lv3VarArr, int i, lv3 lv3Var) {
        int i2;
        int i3;
        char charAt;
        uv3 uv3Var;
        char charAt2;
        uv3 uv3Var2;
        char charAt3;
        uv3 uv3Var3;
        int i4;
        String str = (String) this.b;
        om1 om1Var = (om1) this.c;
        CharsetEncoder[] charsetEncoderArr = om1Var.a;
        int length = charsetEncoderArr.length;
        int i5 = om1Var.b;
        i2 = length;
        i3 = 0;
        if (i5 >= 0) {
            if (charsetEncoderArr[i5].canEncode(String.valueOf(str.charAt(i)))) {
                length = i5 + 1;
                i2 = length;
                for (i3 = i5; i3 < i2; i3++) {
                    if (charsetEncoderArr[i3].canEncode(String.valueOf(str.charAt(i)))) {
                        a(lv3VarArr, i, new lv3(this, uv3.h, i, i3, 1, lv3Var, gu6Var));
                    }
                }
                charAt = str.charAt(i);
                uv3Var = uv3.n;
                if (i(uv3Var, charAt)) {
                    a(lv3VarArr, i, new lv3(this, uv3Var, i, 0, 1, lv3Var, gu6Var));
                }
                int length2 = str.length();
                charAt2 = str.charAt(i);
                uv3Var2 = uv3.e;
                int i6 = 2;
                if (i(uv3Var2, charAt2)) {
                    int i7 = i + 1;
                    a(lv3VarArr, i, new lv3(this, uv3Var2, i, 0, (i7 >= length2 || !i(uv3Var2, str.charAt(i7))) ? 1 : 2, lv3Var, gu6Var));
                }
                charAt3 = str.charAt(i);
                uv3Var3 = uv3.d;
                if (i(uv3Var3, charAt3)) {
                    return;
                }
                int i8 = i + 1;
                if (i8 >= length2 || !i(uv3Var3, str.charAt(i8))) {
                    i4 = 1;
                } else {
                    int i9 = i + 2;
                    if (i9 < length2 && i(uv3Var3, str.charAt(i9))) {
                        i6 = 3;
                    }
                    i4 = i6;
                }
                a(lv3VarArr, i, new lv3(this, uv3Var3, i, 0, i4, lv3Var, gu6Var));
                return;
            }
        }
        i5 = 0;
        i2 = length;
        while (i3 < i2) {
        }
        charAt = str.charAt(i);
        uv3Var = uv3.n;
        if (i(uv3Var, charAt)) {
        }
        int length22 = str.length();
        charAt2 = str.charAt(i);
        uv3Var2 = uv3.e;
        int i62 = 2;
        if (i(uv3Var2, charAt2)) {
        }
        charAt3 = str.charAt(i);
        uv3Var3 = uv3.d;
        if (i(uv3Var3, charAt3)) {
        }
    }

    public final void c(r47 r47Var, Throwable th) {
        try {
            r47Var.handleCallbackError((q47) this.b, th);
        } catch (Throwable unused) {
        }
    }

    @Override // q81
    public final s81 createDataSource() {
        oc1 oc1Var = new oc1((String) this.d, 8000, 8000, this.a, (pr1) this.b);
        um6 um6Var = (um6) this.c;
        if (um6Var != null) {
            oc1Var.addTransferListener(um6Var);
        }
        return oc1Var;
    }

    public final void d(t47 t47Var) {
        ArrayList arrayList = (ArrayList) p();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r47 r47Var = (r47) obj;
            try {
                r47Var.onError((q47) this.b, t47Var);
            } catch (Throwable th) {
                c(r47Var, th);
            }
        }
    }

    public final void e(t47 t47Var, w47 w47Var) {
        ArrayList arrayList = (ArrayList) p();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r47 r47Var = (r47) obj;
            try {
                r47Var.onSendError((q47) this.b, t47Var, w47Var);
            } catch (Throwable th) {
                c(r47Var, th);
            }
        }
    }

    @Override // zs1
    public final void endTracks() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((zs1) this.b).endTracks();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((xa6) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public final void f(z47 z47Var) {
        ArrayList arrayList = (ArrayList) p();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r47 r47Var = (r47) obj;
            try {
                r47Var.onStateChanged((q47) this.b, z47Var);
            } catch (Throwable th) {
                c(r47Var, th);
            }
        }
    }

    public final void g(uf6 uf6Var, a57 a57Var) {
        ArrayList arrayList = (ArrayList) p();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r47 r47Var = (r47) obj;
            try {
                r47Var.onThreadCreated((q47) this.b, uf6Var, a57Var);
            } catch (Throwable th) {
                c(r47Var, th);
            }
        }
    }

    public final void h(t47 t47Var) {
        ArrayList arrayList = (ArrayList) p();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r47 r47Var = (r47) obj;
            try {
                r47Var.onUnexpectedError((q47) this.b, t47Var);
            } catch (Throwable th) {
                c(r47Var, th);
            }
        }
    }

    public final int k(int i, int i2, int i3) {
        boolean z = this.a;
        rx rxVar = (rx) this.b;
        int i4 = i3 << 1;
        return (z ? rxVar.b(i2, i) : rxVar.b(i, i2)) ? i4 | 1 : i4;
    }

    public final di l(gu6 gu6Var) {
        int i;
        String str = (String) this.b;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((om1) this.c).a;
        lv3[][][] lv3VarArr = (lv3[][][]) Array.newInstance((Class<?>) lv3.class, length + 1, charsetEncoderArr.length, 4);
        b(gu6Var, lv3VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    lv3 lv3Var = lv3VarArr[i2][i3][i4];
                    if (lv3Var != null && i2 < length) {
                        b(gu6Var, lv3VarArr, i2, lv3Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                lv3 lv3Var2 = lv3VarArr[length][i8][i9];
                if (lv3Var2 != null && (i = lv3Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new di(this, gu6Var, lv3VarArr[length][i5][i7]);
        }
        ax1.<RuntimeException>throwUnchecked(new wo(x93.j("Internal error: failed to encode \"", str, "\"")));
        return null;
    }

    public final id3 m(UUID uuid, dr1 dr1Var) {
        String str = dr1Var.b;
        if (this.a || TextUtils.isEmpty(str)) {
            str = (String) this.c;
        }
        if (TextUtils.isEmpty(str)) {
            Map map = Collections.EMPTY_MAP;
            Uri uri = Uri.EMPTY;
            wy8.l(uri, "The uri must be set.");
            ax1.<RuntimeException>throwUnchecked(new jd3(new y81(uri, 1, null, map, 0L, -1L, null, 0), uri, lb5.h, 0L, new IllegalStateException("No license URL")));
        return null;
        }
        HashMap hashMap = new HashMap();
        UUID uuid2 = u60.f;
        hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : u60.d.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.d)) {
            hashMap.putAll((HashMap) this.d);
        }
        return vk8.a(((ax1) this.b).createDataSource(), str, dr1Var.a, hashMap);
    }

    public final id3 n(er1 er1Var) {
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), er1Var.a, "\"}".getBytes(charset)};
        long j = 0;
        for (int i = 0; i < 3; i++) {
            j += bArr[i].length;
        }
        int i2 = (int) j;
        wy8.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i2));
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        s81 createDataSource = ((ax1) this.b).createDataSource();
        String str = er1Var.b;
        String ol3Var = ol3.i.toString();
        String valueOf = String.valueOf(i2);
        uz7.a("Content-Length", valueOf);
        return vk8.a(createDataSource, str, bArr2, lb5.f(2, new Object[]{"Content-Type", ol3Var, "Content-Length", valueOf}, null));
    }

    public final List p() {
        synchronized (((ArrayList) this.c)) {
            if (!this.a) {
                return (ArrayList) this.d;
            }
            ArrayList arrayList = new ArrayList(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add((r47) obj);
            }
            this.d = arrayList;
            this.a = false;
            return arrayList;
        }
    }

    public final boolean r(int i, int i2, int[] iArr) {
        float f;
        char c;
        float f2;
        char c2;
        boolean z;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = (ArrayList) this.c;
        boolean z2 = false;
        char c3 = 2;
        char c4 = 3;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int j = (int) j(i2, iArr);
        int i7 = iArr[2];
        rx rxVar = (rx) this.b;
        int i8 = rxVar.b;
        int i9 = rxVar.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i10 = i;
        while (true) {
            f = Float.NaN;
            if (i10 < 0) {
                c = 2;
                break;
            }
            if (rxVar.b(j, i10)) {
                iArr2[2] = iArr2[2] + 1;
                i10--;
            } else {
                while (i10 >= 0 && !rxVar.b(j, i10)) {
                    c = c3;
                    int i11 = iArr2[1];
                    if (i11 > i7) {
                        break;
                    }
                    iArr2[1] = i11 + 1;
                    i10--;
                    c3 = c;
                }
                c = c3;
                if (i10 >= 0 && iArr2[1] <= i7) {
                    while (i10 >= 0 && rxVar.b(j, i10)) {
                        int i12 = iArr2[0];
                        if (i12 > i7) {
                            break;
                        }
                        iArr2[0] = i12 + 1;
                        i10--;
                    }
                    if (iArr2[0] <= i7) {
                        int i13 = i + 1;
                        while (i13 < i8 && rxVar.b(j, i13)) {
                            iArr2[c] = iArr2[c] + 1;
                            i13++;
                        }
                        if (i13 != i8) {
                            while (i13 < i8 && !rxVar.b(j, i13)) {
                                int i14 = iArr2[3];
                                if (i14 >= i7) {
                                    break;
                                }
                                iArr2[3] = i14 + 1;
                                i13++;
                            }
                            if (i13 != i8 && iArr2[3] < i7) {
                                while (i13 < i8 && rxVar.b(j, i13)) {
                                    int i15 = iArr2[4];
                                    if (i15 >= i7) {
                                        break;
                                    }
                                    iArr2[4] = i15 + 1;
                                    i13++;
                                }
                                int i16 = iArr2[4];
                                if (i16 < i7 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i16) - i6) * 5 < (i6 << 1) && o(iArr2)) {
                                    f2 = j(i13, iArr2);
                                }
                            }
                        }
                    }
                }
            }
        }
        f2 = Float.NaN;
        if (!Float.isNaN(f2)) {
            int i17 = (int) f2;
            int i18 = iArr[c];
            Arrays.fill(iArr2, 0);
            int i19 = j;
            while (true) {
                if (i19 < 0) {
                    c2 = 3;
                    break;
                }
                if (rxVar.b(i19, i17)) {
                    iArr2[c] = iArr2[c] + 1;
                    i19--;
                } else {
                    while (i19 >= 0 && !rxVar.b(i19, i17)) {
                        c2 = c4;
                        int i20 = iArr2[1];
                        if (i20 > i18) {
                            break;
                        }
                        iArr2[1] = i20 + 1;
                        i19--;
                        c4 = c2;
                    }
                    c2 = c4;
                    if (i19 >= 0 && iArr2[1] <= i18) {
                        while (i19 >= 0 && rxVar.b(i19, i17)) {
                            int i21 = iArr2[0];
                            if (i21 > i18) {
                                break;
                            }
                            iArr2[0] = i21 + 1;
                            i19--;
                        }
                        if (iArr2[0] <= i18) {
                            int i22 = j + 1;
                            while (i22 < i9 && rxVar.b(i22, i17)) {
                                iArr2[c] = iArr2[c] + 1;
                                i22++;
                            }
                            if (i22 != i9) {
                                while (i22 < i9 && !rxVar.b(i22, i17)) {
                                    int i23 = iArr2[c2];
                                    if (i23 >= i18) {
                                        break;
                                    }
                                    iArr2[c2] = i23 + 1;
                                    i22++;
                                }
                                if (i22 != i9 && iArr2[c2] < i18) {
                                    while (i22 < i9 && rxVar.b(i22, i17)) {
                                        int i24 = iArr2[4];
                                        if (i24 >= i18) {
                                            break;
                                        }
                                        iArr2[4] = i24 + 1;
                                        i22++;
                                    }
                                    int i25 = iArr2[4];
                                    if (i25 < i18 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[c2]) + i25) - i6) * 5 < i6 && o(iArr2)) {
                                        f = j(i22, iArr2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (!Float.isNaN(f)) {
                int i26 = (int) f;
                Arrays.fill(iArr2, 0);
                int i27 = 0;
                while (i17 >= i27 && i26 >= i27 && rxVar.b(i26 - i27, i17 - i27)) {
                    iArr2[c] = iArr2[c] + 1;
                    i27++;
                }
                if (iArr2[c] != 0) {
                    while (i17 >= i27 && i26 >= i27 && !rxVar.b(i26 - i27, i17 - i27)) {
                        iArr2[1] = iArr2[1] + 1;
                        i27++;
                    }
                    if (iArr2[1] != 0) {
                        while (i17 >= i27 && i26 >= i27 && rxVar.b(i26 - i27, i17 - i27)) {
                            iArr2[0] = iArr2[0] + 1;
                            i27++;
                        }
                        if (iArr2[0] != 0) {
                            int i28 = rxVar.b;
                            int i29 = 1;
                            while (true) {
                                int i30 = i17 + i29;
                                z = z2;
                                if (i30 >= i28 || (i5 = i26 + i29) >= i9 || !rxVar.b(i5, i30)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i29++;
                                z2 = z;
                            }
                            while (true) {
                                int i31 = i17 + i29;
                                if (i31 >= i28 || (i4 = i26 + i29) >= i9 || rxVar.b(i4, i31)) {
                                    break;
                                }
                                iArr2[c2] = iArr2[c2] + 1;
                                i29++;
                            }
                            if (iArr2[c2] == 0) {
                                return z;
                            }
                            while (true) {
                                int i32 = i17 + i29;
                                if (i32 >= i28 || (i3 = i26 + i29) >= i9 || !rxVar.b(i3, i32)) {
                                    break;
                                }
                                iArr2[4] = iArr2[4] + 1;
                                i29++;
                            }
                            if (iArr2[4] == 0) {
                                return z;
                            }
                            int i33 = z ? 1 : 0;
                            int i34 = i33;
                            while (i33 < 5) {
                                int i35 = iArr2[i33];
                                if (i35 == 0) {
                                    return z;
                                }
                                i34 += i35;
                                i33++;
                            }
                            if (i34 < 7) {
                                return z;
                            }
                            float f3 = i34 / 7.0f;
                            float f4 = f3 / 1.333f;
                            if (Math.abs(f3 - iArr2[z ? 1 : 0]) >= f4 || Math.abs(f3 - iArr2[1]) >= f4 || Math.abs((f3 * 3.0f) - iArr2[c]) >= 3.0f * f4 || Math.abs(f3 - iArr2[c2]) >= f4 || Math.abs(f3 - iArr2[4]) >= f4) {
                                return z;
                            }
                            float f5 = i6 / 7.0f;
                            for (int i36 = z ? 1 : 0; i36 < arrayList.size(); i36++) {
                                yw1 yw1Var = (yw1) arrayList.get(i36);
                                float f6 = yw1Var.c;
                                float f7 = yw1Var.a;
                                float f8 = yw1Var.b;
                                if (Math.abs(f2 - f8) <= f5 && Math.abs(f - f7) <= f5) {
                                    float abs = Math.abs(f5 - f6);
                                    if (abs <= 1.0f || abs <= f6) {
                                        int i37 = yw1Var.d;
                                        int i38 = i37 + 1;
                                        float f9 = i37;
                                        float f10 = i38;
                                        arrayList.set(i36, new yw1(((f7 * f9) + f) / f10, yz4.C(f9, f8, f2, f10), yz4.C(f9, yw1Var.c, f5, f10), i38));
                                        return true;
                                    }
                                }
                            }
                            arrayList.add(new yw1(f, f2, f5, 1));
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean s() {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int size2 = arrayList.size();
        float f = 0.0f;
        int i = 0;
        int i2 = 0;
        float f2 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            yw1 yw1Var = (yw1) obj;
            if (yw1Var.d >= 2) {
                i++;
                f2 += yw1Var.c;
            }
        }
        if (i >= 3) {
            float f3 = f2 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f += Math.abs(((yw1) obj2).c - f3);
            }
            if (f <= f2 * 0.05f) {
                return true;
            }
        }
        return false;
    }

    @Override // zs1
    public final void seekMap(lm5 lm5Var) {
        ((zs1) this.b).seekMap(lm5Var);
    }

    public final synchronized void t() {
        if (this.a) {
            return;
        }
        Boolean v = v();
        this.c = v;
        if (v == null) {
            ((cq1) ((la6) this.b)).a(new cn1((byte) 26));
        }
        this.a = true;
    }

    @Override // zs1
    public final fm6 track(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        zs1 zs1Var = (zs1) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return zs1Var.track(i, i2);
        }
        xa6 xa6Var = (xa6) sparseArray.get(i);
        if (xa6Var != null) {
            return xa6Var;
        }
        xa6 xa6Var2 = new xa6(zs1Var.track(i, i2), (ua6) this.c);
        sparseArray.put(i, xa6Var2);
        return xa6Var2;
    }

    public final synchronized boolean u() {
        Boolean bool;
        t();
        bool = (Boolean) this.c;
        return bool != null ? bool.booleanValue() : ((FirebaseMessaging) this.d).isAutoInitEnabled();
    }

    public final Boolean v() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context context = FirebaseApp.getInstance().getApplicationContext();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), ConnectionsManager.RequestFlagNeedQuickAck)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final w02 w() {
        w02 w02Var = (w02) this.d;
        if (w02Var != null) {
            return w02Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = k(i3, 8, i2);
        }
        int k = k(8, 7, k(8, 8, k(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            k = k(8, i4, k);
        }
        int i5 = ((rx) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = k(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = k(i8, 8, i);
        }
        w02 a = w02.a(k, i);
        if (a == null) {
            a = w02.a(k ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        ax1.<RuntimeException>throwUnchecked(u02.a());
        return null;
    }

    public final gu6 x() {
        gu6 gu6Var = (gu6) this.c;
        if (gu6Var != null) {
            return gu6Var;
        }
        int i = ((rx) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return gu6.c(i2);
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = k(i7, i6, i5);
            }
        }
        gu6 b = gu6.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = k(i8, i9, i4);
            }
        }
        gu6 b2 = gu6.b(i4);
        if (b2 == null || (b2.a << 2) + 17 != i) {
            ax1.<RuntimeException>throwUnchecked(u02.a());
        }
        this.c = b2;
        return b2;
    }

    public final void y() {
        if (((w02) this.d) != null) {
            int i = yz4.F(8)[((w02) this.d).b];
            rx rxVar = (rx) this.b;
            int i2 = rxVar.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (xu0.a(i, i3, i4)) {
                        rxVar.a(i4, i3);
                    }
                }
            }
        }
    }

    public final void z() {
        if (this.a) {
            ((cc6) this.d).e(new p((Object) this, (byte) 24));
            this.a = false;
        }
    }

    public ax1(zs1 zs1Var, ua6 ua6Var) {
        this.b = zs1Var;
        this.c = ua6Var;
        this.d = new SparseArray();
    }

    public ax1(q47 q47Var) {
        this.c = new ArrayList();
        this.a = true;
        this.b = q47Var;
    }

    public ax1(Context context, Looper looper, Looper looper2, sr1 sr1Var, ac6 ac6Var) {
        this.b = context.getApplicationContext();
        this.d = ac6Var.a(looper, null);
        this.c = new gm(this, ac6Var.a(looper2, null), sr1Var);
    }

    public ax1(String str, boolean z, ax1 ax1Var) {
        wy8.g((z && TextUtils.isEmpty(str)) ? false : true);
        this.b = ax1Var;
        this.c = str;
        this.a = z;
        this.d = new HashMap();
    }

    public ax1(byte b) {
        switch (b) {
            case 9:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                break;
            default:
                this.b = new pr1((byte) 12);
                break;
        }
    }

    public ax1(String str, Charset charset, boolean z, xp1 xp1Var) {
        this.b = str;
        this.a = z;
        this.c = new om1(str, charset);
        this.d = xp1Var;
    }

    public ax1(FirebaseMessaging firebaseMessaging, la6 la6Var) {
        this.d = firebaseMessaging;
        this.b = la6Var;
    }
}
