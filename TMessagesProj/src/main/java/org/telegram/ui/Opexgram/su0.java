package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.webkit.WebView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListMap;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

public final class su0 implements s21, i57, pb5, wm6, s60, g44, xz1, ez3, z45, v41, Continuation, jr8, jy0 {
    public static final /* synthetic */ su0 b = new su0((byte) 1);
    public static final String[] c = new String[0];
    public static final su0 d = new su0((byte) 3);
    public static final /* synthetic */ su0 e = new su0((byte) 4);
    public static final su0 f = new su0((byte) 5);
    public static final su0 h = new su0((byte) 6);
    public static final su0 l = new su0((byte) 7);
    public static final su0 n = new su0((byte) 8);
    public static final su0 p = new su0((byte) 9);
    public static final su0 r = new su0((byte) 10);
    public static final su0 s = new su0((byte) 11);
    public static final su0 t = new su0((byte) 12);
    public static final /* synthetic */ su0 v = new su0((byte) 13);
    public static final /* synthetic */ su0 w = new su0((byte) 25);
    public final /* synthetic */ byte a;

    public su0() {
        this.a = (byte) 17;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static byte[] d(sj2 sj2Var, long j) {
        ArrayList<Parcelable> arrayList = new ArrayList<>(sj2Var.size());
        Iterator it = sj2Var.iterator();
        while (it.hasNext()) {
            m61 m61Var = (m61) it.next();
            Bundle a = m61Var.a();
            Bitmap bitmap = m61Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                wy8.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(m61.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(a);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static String e(zg2 zg2Var) {
        String str = zg2Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) zg2Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    @Override // g44
    public final Object J() {
        return new ConcurrentSkipListMap();
    }

    @Override // s60
    public final byte[] a(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        try {
        gx7 gx7Var = (gx7) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        pr2 pr2Var = new pr2(Long.MAX_VALUE, 0, false, null, null);
        rw8 rw8Var = gx7Var.B;
        nt1 nt1Var = null;
        nt1[] nt1VarArr = rw8Var == null ? null : rw8Var.b;
        if (nt1VarArr != null) {
            int length = nt1VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                nt1 nt1Var2 = nt1VarArr[i];
                if ("get_last_location_with_request".equals(nt1Var2.a)) {
                    nt1Var = nt1Var2;
                    break;
                }
                i++;
            }
            if (nt1Var != null && nt1Var.b() >= 1) {
                uc9 uc9Var = (uc9) gx7Var.k();
                vt7 vt7Var = new vt7(taskCompletionSource, (byte) 0);
                Parcel p2 = uc9Var.p();
                eq7.c(p2, pr2Var);
                eq7.d(p2, vt7Var);
                uc9Var.t(p2, 82);
                return;
            }
        }
        uc9 uc9Var2 = (uc9) gx7Var.k();
        Parcel p3 = uc9Var2.p();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                uc9Var2.b.transact(7, p3, obtain, 0);
                obtain.readException();
                p3.recycle();
                Location location = (Location) eq7.a(obtain, Location.CREATOR);
                obtain.recycle();
                taskCompletionSource.setResult(location);
            } catch (RuntimeException e2) {
                obtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            p3.recycle();
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // wm6
    public final Object apply(Object obj) {
        switch (this.a) {
            case 13:
                return (byte[]) obj;
            default:
                return ((oy8) obj).a();
        }
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        return new du5((Context) ir5Var.a(Context.class));
    }

    @Override // jr8
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // i57
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // z45
    public final Object get() {
        wv3 wv3Var = new wv3((byte) 24);
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            f67.j("Null flags");
            return null;
        }
        hashMap.put(o05.a, new wr(30000L, 86400000L, set));
        if (set == null) {
            f67.j("Null flags");
            return null;
        }
        hashMap.put(o05.c, new wr(1000L, 86400000L, set));
        if (set == null) {
            f67.j("Null flags");
            return null;
        }
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(hk5.b)));
        if (unmodifiableSet == null) {
            f67.j("Null flags");
            return null;
        }
        hashMap.put(o05.b, new wr(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() >= o05.values().length) {
            return new vr(wv3Var, hashMap);
        }
        le6.f("Not all priorities have been configured");
        return null;
    }

    @Override // i57
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // i57
    public final String[] o() {
        return c;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new wu0(intent);
        }
        return null;
    }

    public /* synthetic */ su0(byte b2) {
        this.a = b2;
    }
}
