package org.telegram.ui.Opexgram;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.media.session.MediaController;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.a;
import android.util.Log;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;

public final class pr1 implements ag2, xr4, bz1, z45, qw, gw2, xx {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public pr1(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 10;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static bv0 p(bv0 bv0Var, List list) {
        bv0Var.getClass();
        Map map = bv0Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (Object key : map.keySet()) {
            String str = (String) key;
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new bv0(hashMap);
    }

    public final void A(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.A(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void B(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.B(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void C(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.C(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void D(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.D(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void E(int i, int[] iArr) {
        x52 x52Var = (x52) this.b;
        if (i == 0) {
            bq2.j("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            bq2.j("No data bytes provided");
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            y52 y52Var = (y52) w80.i(1, arrayList);
            for (int size = arrayList.size(); size <= i; size++) {
                y52Var = y52Var.g(new y52(x52Var, new int[]{1, x52Var.a[(size - 1) + (x52Var.g ? 1 : 0)]}));
                arrayList.add(y52Var);
            }
        }
        y52 y52Var2 = (y52) arrayList.get(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        if (length == 0) {
            eu4.f();
            return;
        }
        if (length > 1 && iArr2[0] == 0) {
            int i2 = 1;
            while (i2 < length && iArr2[i2] == 0) {
                i2++;
            }
            if (i2 == length) {
                iArr2 = new int[]{0};
            } else {
                int i3 = length - i2;
                int[] iArr3 = new int[i3];
                System.arraycopy(iArr2, i2, iArr3, 0, i3);
                iArr2 = iArr3;
            }
        }
        if (i < 0) {
            eu4.f();
            return;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2 + i];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr4[i4] = x52Var.c(iArr2[i4], 1);
        }
        y52 y52Var3 = new y52(x52Var, iArr4);
        if (!x52Var.equals(y52Var2.a)) {
            bq2.j("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (y52Var2.e()) {
            bq2.j("Divide by 0");
            return;
        }
        y52 y52Var4 = x52Var.c;
        int b = x52Var.b(y52Var2.c(y52Var2.d()));
        while (y52Var3.d() >= y52Var2.d() && !y52Var3.e()) {
            int d = y52Var3.d() - y52Var2.d();
            int c = x52Var.c(y52Var3.c(y52Var3.d()), b);
            y52 h = y52Var2.h(d, c);
            y52Var4 = y52Var4.a(x52Var.a(d, c));
            y52Var3 = y52Var3.a(h);
        }
        int[] iArr5 = new y52[]{y52Var4, y52Var3}[1].b;
        int length3 = i - iArr5.length;
        for (int i5 = 0; i5 < length3; i5++) {
            iArr[length + i5] = 0;
        }
        System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory F(String str) {
        Bundle bundle;
        PackageManager packageManager;
        Map map = (Map) this.c;
        if (map == null) {
            Context context = (Context) this.b;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), ConnectionsManager.RequestFlagNeedQuickAck);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                    if (bundle != null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap hashMap = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            Object obj = bundle.get(str2);
                            if ((obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String trim = str3.trim();
                                    if (!trim.isEmpty()) {
                                        hashMap.put(trim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = hashMap;
                    }
                    this.c = map;
                }
            }
            bundle = null;
            if (bundle != null) {
            }
            this.c = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public final File G() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((kx1) this.c).d() + ".json";
                    kx1 kx1Var = (kx1) this.c;
                    kx1Var.a();
                    File file = new File(kx1Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    kx1 kx1Var2 = (kx1) this.c;
                    kx1Var2.a();
                    File file2 = new File(kx1Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final synchronized Map H() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = Collections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final ga3 I() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new ia3(transportControls) : i >= 24 ? new ha3(transportControls) : new ga3(transportControls);
    }

    public final void J(tr trVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", trVar.a);
            jSONObject.put("Status", yz4.E(trVar.b));
            jSONObject.put("AuthToken", trVar.c);
            jSONObject.put("RefreshToken", trVar.d);
            jSONObject.put("TokenCreationEpochInSecs", trVar.f);
            jSONObject.put("ExpiresInSecs", trVar.e);
            jSONObject.put("FisError", trVar.g);
            kx1 kx1Var = (kx1) this.c;
            kx1Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", kx1Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(G())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean K(tj3 tj3Var, String str) {
        int i = tj3Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, tj3Var.a) == 0 : context.checkPermission(str, i, tj3Var.c) == 0;
    }

    public final void L(bv0 bv0Var) {
        for (Object item : new HashMap((HashMap) this.b).entrySet()) {
            Map.Entry entry = (Map.Entry) item;
            if (entry.getKey() != null) {
                be4.c();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!p(bv0Var, list).equals(p((bv0) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = bv0Var;
    }

    public final tr M() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(G());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, 16384);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = tr.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = yz4.F(5)[optInt];
        if (i2 == 0) {
            f67.j("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new tr(optString, i2, optString2, optString3, optLong2, optLong, optString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        h12.g(sb, "Missing required properties:");
        return null;
    }

    public final void N(rf3 rf3Var) {
        if (rf3Var == null) {
            bq2.j("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(rf3Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        rf3Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(rf3Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                ba3 ba3Var = new ba3(rf3Var);
                aVar.d.put(rf3Var, ba3Var);
                rf3Var.c = ba3Var;
                try {
                    aVar.e.a().l(ba3Var);
                    rf3Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                rf3Var.c = null;
                aVar.c.add(rf3Var);
            }
        }
    }

    public final void O(rf3 rf3Var) {
        if (rf3Var == null) {
            bq2.j("callback must not be null");
        } else {
            if (!((Set) this.c).remove(rf3Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(rf3Var);
            } finally {
                rf3Var.f(null);
            }
        }
    }

    @Override // qw
    public final pw a(ys1 ys1Var, long j) {
        long position = ys1Var.getPosition();
        int min = (int) Math.min(20000L, ys1Var.getLength() - position);
        sr4 sr4Var = (sr4) this.c;
        sr4Var.K(min);
        ys1Var.a(0, min, sr4Var.a);
        int i = -1;
        int i2 = -1;
        long j2 = -9223372036854775807L;
        while (sr4Var.a() >= 4) {
            if (fy1.b(sr4Var.b, sr4Var.a) != 442) {
                sr4Var.O(1);
            } else {
                sr4Var.O(4);
                long c = i55.c(sr4Var);
                if (c != -9223372036854775807L) {
                    long b = ((qg6) this.b).b(c);
                    if (b > j) {
                        return j2 == -9223372036854775807L ? new pw(-1, b, position) : new pw(0, -9223372036854775807L, position + i2);
                    }
                    j2 = b;
                    long j3 = 100000 + j2;
                    i2 = sr4Var.b;
                    if (j3 > j) {
                        return new pw(0, -9223372036854775807L, position + i2);
                    }
                }
                int i3 = sr4Var.c;
                if (sr4Var.a() >= 10) {
                    sr4Var.O(9);
                    int A = sr4Var.A() & 7;
                    if (sr4Var.a() >= A) {
                        sr4Var.O(A);
                        if (sr4Var.a() >= 4) {
                            if (fy1.b(sr4Var.b, sr4Var.a) == 443) {
                                sr4Var.O(4);
                                int H = sr4Var.H();
                                if (sr4Var.a() < H) {
                                    sr4Var.N(i3);
                                } else {
                                    sr4Var.O(H);
                                }
                            }
                            while (true) {
                                if (sr4Var.a() < 4) {
                                    break;
                                }
                                int b2 = fy1.b(sr4Var.b, sr4Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                sr4Var.O(4);
                                if (sr4Var.a() < 2) {
                                    sr4Var.N(i3);
                                    break;
                                }
                                sr4Var.N(Math.min(sr4Var.c, sr4Var.b + sr4Var.H()));
                            }
                        } else {
                            sr4Var.N(i3);
                        }
                    } else {
                        sr4Var.N(i3);
                    }
                } else {
                    sr4Var.N(i3);
                }
                i = sr4Var.b;
            }
        }
        return j2 != -9223372036854775807L ? new pw(-2, j2, position + i) : pw.d;
    }

    @Override // gw2
    public final boolean c() {
        return false;
    }

    @Override // gw2
    public final boolean d(float f) {
        return false;
    }

    @Override // gw2
    public final void f() {
        ((jc5) this.b).onForceApplyChanges((kc5) this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    @Override // bz1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cz1 cz1Var, j21 j21Var) {
        hz1 hz1Var;
        int i;
        Throwable th;
        pi5 pi5Var;
        pr1 pr1Var;
        bz1 bz1Var;
        kz1 kz1Var;
        int i2;
        mz1 mz1Var;
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        c31 c31Var = c31.a;
        switch (b) {
            case 5:
                if (j21Var instanceof hz1) {
                    hz1Var = (hz1) j21Var;
                    int i3 = hz1Var.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        hz1Var.b = i3 - Integer.MIN_VALUE;
                        Object obj = hz1Var.a;
                        i = hz1Var.b;
                        if (i != 0) {
                            a09.b(obj);
                            pi5 pi5Var2 = new pi5(cz1Var, hz1Var.getContext());
                            try {
                                f91 f91Var = (f91) this.b;
                                try {
                                    hz1Var.d = this;
                                    hz1Var.e = cz1Var;
                                    hz1Var.f = pi5Var2;
                                    hz1Var.b = 1;
                                    if (f91Var.invoke(pi5Var2, hz1Var) != c31Var) {
                                        pr1Var = this;
                                        pi5Var = pi5Var2;
                                    }
                                    return c31Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    pi5Var = pi5Var2;
                                    pi5Var.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    a09.b(obj);
                                    return kr6Var;
                                }
                                le6.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            pi5Var = hz1Var.f;
                            cz1Var = hz1Var.e;
                            pr1Var = hz1Var.d;
                            try {
                                a09.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                pi5Var.releaseIntercepted();
                                throw th;
                            }
                        }
                        pi5Var.releaseIntercepted();
                        bz1Var = (bz1) pr1Var.c;
                        hz1Var.d = null;
                        hz1Var.e = null;
                        hz1Var.f = null;
                        hz1Var.b = 2;
                        if (bz1Var.g(cz1Var, hz1Var) != c31Var) {
                            return kr6Var;
                        }
                        return c31Var;
                    }
                }
                hz1Var = new hz1(this, j21Var);
                Object obj2 = hz1Var.a;
                i = hz1Var.b;
                if (i != 0) {
                }
                pi5Var.releaseIntercepted();
                bz1Var = (bz1) pr1Var.c;
                hz1Var.d = null;
                hz1Var.e = null;
                hz1Var.f = null;
                hz1Var.b = 2;
                if (bz1Var.g(cz1Var, hz1Var) != c31Var) {
                }
                return c31Var;
            case 6:
                Object g = ((pr1) this.b).g(new jz1(new z95(), cz1Var, (h91) this.c), j21Var);
                return g == c31Var ? g : kr6Var;
            default:
                if (j21Var instanceof kz1) {
                    kz1Var = (kz1) j21Var;
                    int i4 = kz1Var.b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        kz1Var.b = i4 - Integer.MIN_VALUE;
                        Object obj3 = kz1Var.a;
                        i2 = kz1Var.b;
                        if (i2 != 0) {
                            a09.b(obj3);
                            pr1 pr1Var2 = (pr1) this.b;
                            mz1 mz1Var2 = new mz1((g91) this.c, cz1Var);
                            try {
                                kz1Var.d = mz1Var2;
                                kz1Var.b = 1;
                                return pr1Var2.g(mz1Var2, kz1Var) == c31Var ? c31Var : kr6Var;
                                } catch (p0 failure) {
                                if (failure.a != mz1Var2) {
                                    return kr6Var;
                                }
                                throw failure;
                            }
                        } else {
                            if (i2 != 1) {
                                le6.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mz1 mz1Var = kz1Var.d;
                            try {
                                a09.b(obj3);
                                return kr6Var;
                            } catch (p0 failure) {
                                if (failure.a != mz1Var) {
                                    return kr6Var;
                                }
                                throw failure;
                            }
                        }
                    }
                }
                kz1Var = new kz1(this, j21Var);
                Object obj32 = kz1Var.a;
                i2 = kz1Var.b;
                if (i2 != 0) {
                }
                if (e.a != mz1Var) {
                }
        }
    }

    @Override // z45
    public final Object get() {
        switch (this.a) {
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return new uu3((Context) ((nl2) this.b).a, (di) ((vg5) this.c).get());
            default:
                pu0 wv3Var = new wv3((byte) 24);
                pu0 dc9Var = new dc9((byte) 23);
                Object obj = ((j53) this.b).get();
                z45 z45Var = (z45) this.c;
                return new ni5(wv3Var, dc9Var, ir.f, (kk5) obj, z45Var);
        }
    }

    @Override // ag2
    public final xr4 h(wf2 wf2Var, sf2 sf2Var) {
        ((dc9) this.b).getClass();
        return new pr1((Object) new zf2(wf2Var, sf2Var), this.c, (byte) 3);
    }

    @Override // xx
    public final hx2 i(he3 he3Var) {
        hx2 i = ((i8) this.b).i(he3Var);
        if (i == null) {
            return null;
        }
        return z2.o(i, new g32(this, (byte) 2));
    }

    @Override // xr4
    public final Object j(Uri uri, w81 w81Var) {
        rw1 rw1Var = (rw1) ((xr4) this.b).j(uri, w81Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? rw1Var : (rw1) rw1Var.a(list);
    }

    @Override // xx
    public final hx2 l(byte[] bArr) {
        return z2.o(((i8) this.b).l(bArr), new g32(this, (byte) 2));
    }

    @Override // ag2
    public final xr4 m() {
        return new pr1((Object) ((dc9) this.b).m(), this.c, (byte) 3);
    }

    @Override // qw
    public final void n() {
        sr4 sr4Var = (sr4) this.c;
        byte[] bArr = et6.b;
        sr4Var.L(bArr.length, bArr);
    }

    public final void o(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(x93.k(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override // gw2
    public final void onItemsChanged(kw2 kw2Var) {
        ((jc5) this.b).onItemChanged((kc5) this.c);
    }

    public final void q(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.q(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void r(boolean z) {
        l22 l22Var = (l22) this.c;
        Context context = l22Var.t.b;
        m12 m12Var = l22Var.v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.r(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void s(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.s(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void t(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.t(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void u(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.u(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void v(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.v(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void w(boolean z) {
        l22 l22Var = (l22) this.c;
        Context context = l22Var.t.b;
        m12 m12Var = l22Var.v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.w(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void x(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.x(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void y(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.y(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void z(boolean z) {
        m12 m12Var = ((l22) this.c).v;
        if (m12Var != null) {
            m12Var.getParentFragmentManager().l.z(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                be4.c();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // gw2
    public final void e() {
    }

    @Override // gw2
    public final void b(boolean z) {
    }

    public /* synthetic */ pr1(byte b, boolean z) {
        this.a = b;
    }

    public /* synthetic */ pr1(Object obj, byte b) {
        this.a = b;
        this.b = null;
        this.c = obj;
    }

    public /* synthetic */ pr1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ pr1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ pr1(Object obj) {
        this.a = (byte) 21;
        this.c = obj;
        this.b = new ArrayList();
    }

    public pr1(x52 x52Var) {
        this.a = (byte) 24;
        this.b = x52Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new y52(x52Var, new int[]{1}));
    }

    public pr1(ExecutorService executorService) {
        this.a = (byte) 27;
        this.c = new qi(0);
        this.b = executorService;
    }

    public pr1(byte[] bArr) {
        this.a = (byte) 15;
        this.b = bArr;
    }

    public pr1(l22 l22Var) {
        this.a = (byte) 9;
        this.b = new CopyOnWriteArrayList();
        this.c = l22Var;
    }

    public pr1(qg6 qg6Var) {
        this.a = (byte) 23;
        this.b = qg6Var;
        this.c = new sr4();
    }

    public pr1(kx1 kx1Var) {
        this.a = (byte) 22;
        this.c = kx1Var;
    }

    public /* synthetic */ pr1(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = null;
    }

    public pr1(int i, int i2) {
        this.a = (byte) 10;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public pr1(Context context, MediaSessionCompat.Token mediaSessionCompat$Token) {
        this.a = (byte) 14;
        if (mediaSessionCompat$Token != null) {
            this.c = Collections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        bq2.j("sessionToken must not be null");
        throw null;
    }

    public pr1(int i, int i2, int i3) {
        this.a = (byte) 10;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public pr1(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new HashMap();
                break;
            default:
                this.b = new HashMap();
                this.c = bv0.b;
                break;
        }
    }
}
