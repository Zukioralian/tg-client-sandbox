package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.Rating;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.telegram.messenger.FileLog;

public final class w72 implements sm3, ma6, g44, a51, vo, q44, c02, wa6, j35, bz1, t71, d90 {
    public static volatile w72 c;
    public static volatile w72 e;
    public final /* synthetic */ byte a;
    public Object b;
    public static final Object d = new Object();
    public static final wf8 f = new wf8((byte) 27);

    public w72(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ConcurrentHashMap();
                break;
            case 2:
                ck8 ck8Var = ck8.c;
                k95 k95Var = new k95((Object) new ei8[]{dc9.e, f}, (byte) 19);
                Charset charset = bd8.a;
                this.b = k95Var;
                break;
            case 16:
                this.b = new s32(5, 1.0f, false, (byte) 0);
                break;
            case 20:
                this.b = new Bundle();
                break;
            case 21:
                break;
            case 22:
                this.b = new sr4();
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    public static w72 P() {
        if (e == null) {
            synchronized (d) {
                if (e == null) {
                    e = new w72((byte) 1);
                }
            }
        }
        w72 w72Var = e;
        vy8.h(w72Var);
        return w72Var;
    }

    public static void T(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override // vo
    public final void A(Exception exc) {
        ak7.d("DecoderAudioRenderer", "Audio sink error", exc);
        po poVar = ((OpexgramFfmpegAudioRenderer) this.b).a;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new ko(poVar, exc, (byte) 1));
        }
    }

    @Override // vo
    public final void B() {
        ((OpexgramFfmpegAudioRenderer) this.b).z = true;
    }

    @Override // wa6
    public final void C(byte[] bArr, int i, int i2, va6 va6Var, m01 m01Var) {
        m61 a;
        sr4 sr4Var = (sr4) this.b;
        sr4Var.L(i2 + i, bArr);
        sr4Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (sr4Var.a() > 0) {
            wy8.f("Incomplete Mp4Webvtt Top Level box header found.", sr4Var.a() >= 8);
            int m = sr4Var.m() - 8;
            if (sr4Var.m() == 1987343459) {
                CharSequence charSequence = null;
                l61 l61Var = null;
                while (m > 0) {
                    wy8.f("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = sr4Var.m();
                    int m3 = sr4Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = sr4Var.a;
                    int i4 = sr4Var.b;
                    String str = et6.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    sr4Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        p57 p57Var = new p57();
                        q57.e(str2, p57Var);
                        l61Var = p57Var.a();
                    } else if (m3 == 1885436268) {
                        charSequence = q57.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (l61Var != null) {
                    l61Var.a = charSequence;
                    l61Var.b = null;
                    a = l61Var.a();
                } else {
                    Pattern pattern = q57.a;
                    p57 p57Var2 = new p57();
                    p57Var2.c = charSequence;
                    a = p57Var2.a().a();
                }
                arrayList.add(a);
            } else {
                sr4Var.O(m);
            }
        }
        m01Var.accept(new p61(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // t71
    public final boolean D() {
        return true;
    }

    @Override // t71
    public final long E() {
        return 0L;
    }

    @Override // wa6
    public final int F() {
        return 2;
    }

    @Override // vo
    public final void G() {
    }

    @Override // t71
    public final long H(long j) {
        return 1L;
    }

    @Override // t71
    public final long I(long j, long j2) {
        return 1L;
    }

    @Override // g44
    public final Object J() {
        Class cls = (Class) this.b;
        try {
            return bs6.a.a(cls);
        } catch (Exception e2) {
            throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e2);
        }
    }

    @Override // sm3
    public final boolean K(zl3 zl3Var) {
        Window.Callback callback;
        switch (this.a) {
            case 3:
                r5 r5Var = (r5) this.b;
                if (zl3Var != r5Var.c) {
                    em3 em3Var = ((fa6) zl3Var).A;
                    sm3 sm3Var = r5Var.e;
                    if (sm3Var != null) {
                        return sm3Var.K(zl3Var);
                    }
                }
                return false;
            default:
                xf xfVar = (xf) this.b;
                if (zl3Var != zl3Var.k() || !xfVar.K || (callback = xfVar.f.getCallback()) == null || xfVar.V) {
                    return true;
                }
                callback.onMenuOpened(108, zl3Var);
                return true;
        }
    }

    @Override // q44
    public final void L(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        dx1 dx1Var = (dx1) this.b;
        Handler handler = dx1Var.a;
        cn2 cn2Var = dx1Var.b;
        handler.removeCallbacks(cn2Var);
        TextView textView = dx1Var.h;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(cn2Var, 2000L);
    }

    public final void M(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (str == null) {
                bq2.j("category must not be null");
                return;
            }
            ArrayList arrayList2 = (ArrayList) this.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.b = arrayList2;
            }
            if (!arrayList2.contains(str)) {
                ((ArrayList) this.b).add(str);
            }
        }
    }

    public final wg3 N() {
        if (((ArrayList) this.b) == null) {
            return wg3.c;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", (ArrayList) this.b);
        return new wg3(bundle, (ArrayList) this.b);
    }

    public final int O(int i, int[] iArr) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        x52 x52Var = (x52) this.b;
        if (iArr.length == 0) {
            eu4.f();
            return 0;
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i4 = 1;
            while (i4 < length && iArr[i4] == 0) {
                i4++;
            }
            if (i4 == length) {
                iArr2 = new int[]{0};
            } else {
                int i5 = length - i4;
                int[] iArr4 = new int[i5];
                System.arraycopy(iArr, i4, iArr4, 0, i5);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i];
        int i6 = 0;
        boolean z = true;
        while (i6 < i) {
            int i7 = x52Var.a[(x52Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        x52 x52Var2 = x52.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = x52Var.c(i7, i2) ^ iArr2[i9];
                    }
                }
                i3 = i2;
            }
            iArr5[(i - 1) - i6] = i3;
            if (i3 != 0) {
                z = false;
            }
            i6++;
            z = z;
        }
        if (z) {
            return 0;
        }
        y52 y52Var = new y52(x52Var, iArr5);
        y52 a = x52Var.a(i, 1);
        y52 y52Var2 = x52Var.c;
        if (a.d() >= y52Var.d()) {
            a = y52Var;
            y52Var = a;
        }
        y52 y52Var3 = x52Var.d;
        y52 y52Var4 = a;
        y52 y52Var5 = y52Var;
        y52 y52Var6 = y52Var4;
        y52 y52Var7 = y52Var2;
        while ((y52Var6.d() << 1) >= i) {
            if (y52Var6.e()) {
                throw new y95("r_{i-1} was zero");
            }
            int b = x52Var.b(y52Var6.c(y52Var6.d()));
            y52 y52Var8 = y52Var2;
            while (y52Var5.d() >= y52Var6.d() && !y52Var5.e()) {
                int d2 = y52Var5.d() - y52Var6.d();
                int c2 = x52Var.c(y52Var5.c(y52Var5.d()), b);
                y52Var8 = y52Var8.a(x52Var.a(d2, c2));
                y52Var5 = y52Var5.a(y52Var6.h(d2, c2));
            }
            y52 a2 = y52Var8.g(y52Var3).a(y52Var7);
            if (y52Var5.d() >= y52Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + y52Var5 + ", rLast: " + y52Var6);
            }
            y52 y52Var9 = y52Var5;
            y52Var5 = y52Var6;
            y52Var6 = y52Var9;
            y52Var7 = y52Var3;
            y52Var3 = a2;
        }
        int c3 = y52Var3.c(0);
        if (c3 == 0) {
            throw new y95("sigmaTilde(0) was zero");
        }
        int b2 = x52Var.b(c3);
        y52[] y52VarArr = {y52Var3.f(b2), y52Var6.f(b2)};
        y52 y52Var10 = y52VarArr[0];
        y52 y52Var11 = y52VarArr[1];
        int d3 = y52Var10.d();
        if (d3 == 1) {
            iArr3 = new int[]{y52Var10.c(1)};
        } else {
            int[] iArr6 = new int[d3];
            int i10 = 0;
            for (int i11 = 1; i11 < x52Var.e && i10 < d3; i11++) {
                if (y52Var10.b(i11) == 0) {
                    iArr6[i10] = x52Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d3) {
                throw new y95("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = x52Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c4 = x52Var.c(iArr3[i14], b3);
                    i13 = x52Var.c(i13, (c4 & 1) == 0 ? c4 | 1 : c4 & (-2));
                }
            }
            int c5 = x52Var.c(y52Var11.b(b3), x52Var.b(i13));
            iArr7[i12] = c5;
            if (x52Var.g) {
                iArr7[i12] = x52Var.c(c5, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                eu4.f();
                return 0;
            }
            int i17 = length4 - x52Var.b[i16];
            if (i17 < 0) {
                throw new y95("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    public final StringBuilder Q() {
        v0 v0Var = (v0) this.b;
        if (!(v0Var instanceof pr4)) {
            return null;
        }
        StringBuilder sb = ((pr4) v0Var).b.b;
        if (sb.length() != 0) {
            return sb;
        }
        return null;
    }

    public final Set R() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.b)) {
            unmodifiableSet = Collections.unmodifiableSet((HashSet) this.b);
        }
        return unmodifiableSet;
    }

    public final Bitmap S(int i, int i2) {
        Bitmap[] bitmapArr = (Bitmap[]) this.b;
        Bitmap bitmap = null;
        for (int i3 = 0; i3 < bitmapArr.length; i3++) {
            Bitmap bitmap2 = bitmapArr[i3];
            if (bitmap2 != null) {
                if (bitmap2.isRecycled()) {
                    bitmapArr[i3] = null;
                } else if (bitmap == null && bitmap2.getWidth() == i && bitmap2.getHeight() == i2) {
                    bitmapArr[i3] = null;
                    bitmap = bitmap2;
                } else if (bitmap2.getWidth() != i || bitmap2.getHeight() != i2) {
                    bitmapArr[i3] = null;
                    bitmap2.recycle();
                }
            }
        }
        if (bitmap != null) {
            return bitmap;
        }
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        } catch (Throwable th) {
            FileLog.e(th);
            return null;
        }
    }

    public final void U(String str, Bitmap bitmap) {
        Integer num = (Integer) ie3.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            bq2.j(x93.j("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public final void V(long j, String str) {
        Integer num = (Integer) ie3.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.b).putLong(str, j);
        } else {
            bq2.j(x93.j("The ", str, " key cannot be used to put a long"));
        }
    }

    public final void W(String str, h85 h85Var) {
        Rating rating;
        float f2 = h85Var.b;
        Integer num = (Integer) ie3.c.get(str);
        if (num != null && num.intValue() != 3) {
            bq2.j(x93.j("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = h85Var.c;
        if (rating2 == null) {
            boolean b = h85Var.b();
            int i = h85Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f2 == 1.0f);
                        h85Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f2 == 1.0f);
                        h85Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, h85Var.a());
                        h85Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !h85Var.b()) {
                            f2 = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f2);
                        h85Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            h85Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void X(String str, String str2) {
        Integer num = (Integer) ie3.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            bq2.j(x93.j("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void Y(CharSequence charSequence, String str) {
        Integer num = (Integer) ie3.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        } else {
            bq2.j(x93.j("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    public final void Z(Bitmap bitmap) {
        Bitmap[] bitmapArr = (Bitmap[]) this.b;
        if (bitmap.isRecycled()) {
            return;
        }
        for (Bitmap bitmap2 : bitmapArr) {
            if (bitmap2 == bitmap) {
                return;
            }
        }
        for (int i = 0; i < bitmapArr.length; i++) {
            if (bitmapArr[i] == null) {
                bitmapArr[i] = bitmap;
                return;
            }
        }
        bitmap.recycle();
    }

    @Override // vo
    public final void a(int i) {
        po poVar = ((OpexgramFfmpegAudioRenderer) this.b).a;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new v8((Object) poVar, i, (byte) 4));
        }
    }

    public final void a0(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // t71
    public final long b(long j) {
        return 0L;
    }

    public final void b0(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        if ((serviceConnection instanceof df9) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    @Override // sm3
    public final void c(zl3 zl3Var, boolean z) {
        wf wfVar;
        int i = 0;
        switch (this.a) {
            case 3:
                if (zl3Var instanceof fa6) {
                    ((fa6) zl3Var).z.k().c(false);
                }
                sm3 sm3Var = ((r5) this.b).e;
                if (sm3Var != null) {
                    sm3Var.c(zl3Var, z);
                    break;
                }
                break;
            default:
                xf xfVar = (xf) this.b;
                zl3 k = zl3Var.k();
                boolean z2 = k != zl3Var;
                if (z2) {
                    zl3Var = k;
                }
                wf[] wfVarArr = xfVar.Q;
                int length = wfVarArr != null ? wfVarArr.length : 0;
                while (true) {
                    if (i >= length) {
                        wfVar = null;
                    } else {
                        wfVar = wfVarArr[i];
                        if (wfVar == null || wfVar.h != zl3Var) {
                            i++;
                        }
                    }
                }
                if (wfVar != null) {
                    if (!z2) {
                        xfVar.j(wfVar, z);
                        break;
                    } else {
                        xfVar.g(wfVar.a, wfVar, k);
                        xfVar.j(wfVar, true);
                        break;
                    }
                }
                break;
        }
    }

    public final void c0(xf4 xf4Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((q47) this.b).c) {
        }
        throw new d74(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), xf4Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c02
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                w1.g((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override // vo
    public final void d(boolean z) {
        po poVar = ((OpexgramFfmpegAudioRenderer) this.b).a;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new n((byte) 3, poVar, z));
        }
    }

    public final boolean d0(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((e87.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof df9) {
            return context.bindService(intent, serviceConnection, i);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean bindService = context.bindService(intent, serviceConnection, i);
            if (bindService) {
                return bindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }

    @Override // ma6
    public final int e(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // vo
    public final void f(long j) {
        OpexgramFfmpegAudioRenderer ffmpegAudioRenderer = (OpexgramFfmpegAudioRenderer) this.b;
        byte b = 1;
        ffmpegAudioRenderer.K = true;
        po poVar = ffmpegAudioRenderer.a;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new kj(poVar, j, b));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // bz1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cz1 cz1Var, j21 j21Var) {
        Throwable th = null;
        c1 c1Var;
        int i;
        pi5 pi5Var;
        if (j21Var instanceof c1) {
            c1Var = (c1) j21Var;
            int i2 = c1Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1Var.d = i2 - Integer.MIN_VALUE;
                Object obj = c1Var.b;
                i = c1Var.d;
                kr6 kr6Var = kr6.a;
                if (i != 0) {
                    a09.b(obj);
                    pi5 pi5Var2 = new pi5(cz1Var, c1Var.getContext());
                    try {
                        c1Var.a = pi5Var2;
                        c1Var.d = 1;
                        try {
                            Object invoke = ((j42) this.b).invoke(pi5Var2, c1Var);
                            c31 c31Var = c31.a;
                            if (invoke != c31Var) {
                                invoke = kr6Var;
                            }
                            if (invoke == c31Var) {
                                return c31Var;
                            }
                            pi5Var = pi5Var2;
                        } catch (Throwable caught) {
                            th = caught;
                            pi5Var = pi5Var2;
                            pi5Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable caught) {
                        th = caught;
                    }
                } else {
                    if (i != 1) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    pi5Var = c1Var.a;
                    try {
                        a09.b(obj);
                    } catch (Throwable caught) {
                        th = caught;
                        pi5Var.releaseIntercepted();
                        throw th;
                    }
                }
                pi5Var.releaseIntercepted();
                return kr6Var;
            }
        }
        c1Var = new c1(this, j21Var);
        Object obj2 = c1Var.b;
        i = c1Var.d;
        kr6 kr6Var2 = kr6.a;
        if (i != 0) {
        }
        pi5Var.releaseIntercepted();
        return kr6Var2;
    }

    @Override // j35
    public final void h(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override // vo
    public final void j(dc9 dc9Var) {
        po poVar = ((OpexgramFfmpegAudioRenderer) this.b).a;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new no(poVar, dc9Var, (byte) 0));
        }
    }

    @Override // vo
    public final void l() {
        ((OpexgramFfmpegAudioRenderer) this.b).J = true;
    }

    @Override // ma6
    public final long m(int i) {
        wy8.g(i == 0);
        return 0L;
    }

    @Override // t71
    public final long n(long j, long j2) {
        return 0L;
    }

    @Override // t71
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // d90
    public final void onCancel() {
        ((nx5) this.b).a();
    }

    @Override // a51
    public final void onError(Object obj) {
        u31 u31Var = (u31) obj;
        u31Var.getClass();
        c90 c90Var = (c90) this.b;
        if (c90Var.r() instanceof r14) {
            c90Var.resumeWith(new me5(u31Var));
        }
    }

    @Override // a51
    public final void onResult(Object obj) {
        b41 b41Var = (b41) obj;
        b41Var.getClass();
        c90 c90Var = (c90) this.b;
        if (c90Var.r() instanceof r14) {
            c90Var.resumeWith(b41Var);
        }
    }

    @Override // t71
    public final c85 p(long j) {
        return (c85) this.b;
    }

    @Override // vo
    public final void q() {
    }

    @Override // j35
    public final void r() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // wa6
    public final void reset() {
    }

    @Override // ma6
    public final List s(long j) {
        return j >= 0 ? (List) this.b : Collections.EMPTY_LIST;
    }

    @Override // wa6
    public final /* synthetic */ ma6 t(int i, int i2, byte[] bArr) {
        pj2 builder = sj2.p();
        C(bArr, 0, i2, va6.c, new o76(builder, (byte) 4));
        return new q61(builder.f());
    }

    @Override // vo
    public final void u(int i, long j, long j2) {
        po poVar = ((OpexgramFfmpegAudioRenderer) this.b).a;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new mo((Object) poVar, i, j, j2, (byte) 0));
        }
    }

    @Override // ma6
    public final int v() {
        return 1;
    }

    @Override // vo
    public final void w(dc9 dc9Var) {
        po poVar = ((OpexgramFfmpegAudioRenderer) this.b).a;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new no(poVar, dc9Var, (byte) 1));
        }
    }

    @Override // t71
    public final long x(long j, long j2) {
        return 0L;
    }

    @Override // c02
    public final Cursor y(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e2) {
            Log.w("FontsProvider", "Unable to query the content provider", e2);
            return null;
        }
    }

    @Override // vo
    public final void z() {
        ((OpexgramFfmpegAudioRenderer) this.b).onRendererCapabilitiesChanged();
    }

    @Override // t71
    public final long i(long j, long j2) {
        return j2;
    }

    public /* synthetic */ w72(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public w72(TextView textView) {
        this.a = (byte) 13;
        this.b = new io1(textView);
    }

    public w72(Context context, Uri uri) {
        this.a = (byte) 15;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public w72(int i) {
        this.a = (byte) 23;
        this.b = new Bitmap[i];
    }
}
