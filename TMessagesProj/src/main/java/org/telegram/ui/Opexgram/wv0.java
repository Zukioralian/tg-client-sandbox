package org.telegram.ui.Opexgram;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Collections;
import java.io.IOException;
import java.lang.reflect.GenericDeclaration;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.SharedConfig;
import org.telegram.tgnet.ConnectionsManager;

public final class wv0 implements z45, y43, ma6 {
    public static final hf3 f = new hf3((byte) 4);
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public wv0() {
    }

    public wv0(byte b) {
        switch (b) {
            case 4:
                Paint paint = new Paint(1);
                this.b = paint;
                this.c = new Matrix();
                this.d = new RadialGradient[4];
                float[] fArr = fh4.a;
                a52 b2 = (Build.VERSION.SDK_INT < 33 || SharedConfig.getDevicePerformanceClass() == 0) ? null : a52.b();
                this.a = b2;
                if (b2 != null) {
                    paint.setShader(b2.a);
                    break;
                }
                break;
            case 5:
            default:
                this.a = new Bundle();
                break;
            case 6:
                this.c = new ArrayList();
                this.a = new ArrayList();
                this.b = new ArrayList();
                this.d = jk1.p;
                break;
        }
    }

    public static float c(float f2) {
        return f2 - ((float) Math.floor(f2));
    }

    public static Exception d(Task task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void i(int[] iArr, int i, int i2, int i3) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5) | (i4 & 31);
                i2++;
            }
            return;
        }
        if (i == -1) {
            while (i2 <= i3) {
                int i5 = iArr[i2];
                iArr[i2] = ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5) | ((i5 >> 10) & 31);
                i2++;
            }
        }
    }

    public static int j(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public static void r(wv0 wv0Var, xr9 xr9Var) {
        mr9 t;
        byte b = xr9Var.e;
        if (b == 2 && ((mr9) wv0Var.d) != null) {
            wv0Var.u();
        }
        if (b == 2) {
            t = new mr9((ag8) wv0Var.a, (String) wv0Var.c);
            wv0Var.d = t;
        } else {
            t = wv0Var.t();
            wv0Var.d = t;
        }
        vy8.h(t);
        xr9Var.d = t.h;
        t.b.add(xr9Var);
    }

    public final sq7 a() {
        vy8.i((String) this.e, "setActionToken is required before calling build().");
        new String((String) this.d);
        k("actionToken", (String) this.e);
        String str = (String) this.b;
        if ((str == null ? null : new String(str)) == null) {
            this.b = "AssistAction";
            k("name", "AssistAction");
        }
        String str2 = (String) this.c;
        if ((str2 != null ? new String(str2) : null) == null) {
            String valueOf = String.valueOf((String) this.e);
            String concat = valueOf.length() != 0 ? "https://developers.google.com/actions?invocation=".concat(valueOf) : new String("https://developers.google.com/actions?invocation=");
            this.c = concat;
            k("url", concat);
        }
        vy8.i((String) this.b, "setObject is required before calling build().");
        vy8.i((String) this.c, "setObject is required before calling build().");
        return new sq7("AssistAction", (String) this.b, (String) this.c, null, new al7(), (String) this.d, (Bundle) this.a);
    }

    @Override // y43
    public final int b(int i, int i2) {
        return i != 0 ? i != 1 ? i != 2 ? i != 4 ? (i == 5 || i == 6) ? fk7.a(i, i2) : kw3.g(i2, (int[]) this.d) : kw3.g(i2, (int[]) this.e) : kw3.g(i2, (int[]) this.c) : kw3.g(i2, (int[]) this.b) : kw3.g(i2, (int[]) this.a);
    }

    @Override // ma6
    public final int e(long j) {
        long[] jArr = (long[]) this.b;
        int b = et6.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    public final void f(Canvas canvas, RadialGradient radialGradient, float f2, float f3, float f4, float f5, float f6) {
        Paint paint = (Paint) this.b;
        Matrix matrix = (Matrix) this.c;
        if (f4 <= 0.0f || f5 <= 0.0f || f6 <= 0.004f) {
            return;
        }
        matrix.setScale(f4, f5);
        matrix.postTranslate(f2, f3);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha((int) (Math.min(1.0f, f6) * 255.0f));
        canvas.drawRect(f2 - f4, f3 - f5, f2 + f4, f3, paint);
    }

    public final boolean g() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        kx1 kx1Var = (kx1) this.b;
        kx1Var.a();
        Context context = kx1Var.a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (bundle = (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), ConnectionsManager.RequestFlagNeedQuickAck)).metaData) == null || !bundle.containsKey("firebase_messaging_installation_id_enabled")) {
                return false;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_installation_id_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    @Override // z45
    public final Object get() {
        return new qd1((Executor) ((z45) this.a).get(), (uu3) ((z45) this.b).get(), (di) ((pw3) this.c).get(), (ni5) ((z45) this.d).get(), (ni5) ((z45) this.e).get());
    }

    public final db6 h(int i) {
        try {
        db6 db6Var;
        HashMap hashMap = (HashMap) this.b;
        db6 db6Var2 = (db6) hashMap.get(Integer.valueOf(i));
        if (db6Var2 != null) {
            return db6Var2;
        }
        final ni3 ni3Var = (ni3) this.d;
        ni3Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        db6Var = new hd1(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(tk3.class), b);
                    } else {
                        if (i != 4) {
                            bq2.j(rq5.o(i, "Unrecognized contentType: "));
                            return null;
                        }
                        db6Var = new db6() { // from class: gd1
                            @Override // db6
                            public final Object get() {
                                byte b5 = b4;
                                ni3 ni3Var2 = ni3Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return id1.e((Class) obj, ni3Var2);
                                    case 1:
                                        return id1.e((Class) obj, ni3Var2);
                                    case 2:
                                        return id1.e((Class) obj, ni3Var2);
                                    default:
                                        return new j45(ni3Var2, (cc1) ((wv0) obj).a);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource.Factory.class.asSubclass(tk3.class);
                    db6Var = new db6() { // from class: gd1
                        @Override // db6
                        public final Object get() {
                            byte b5 = b3;
                            ni3 ni3Var2 = ni3Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return id1.e((Class) obj, ni3Var2);
                                case 1:
                                    return id1.e((Class) obj, ni3Var2);
                                case 2:
                                    return id1.e((Class) obj, ni3Var2);
                                default:
                                    return new j45(ni3Var2, (cc1) ((wv0) obj).a);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(tk3.class);
                db6Var = new db6() { // from class: gd1
                    @Override // db6
                    public final Object get() {
                        byte b5 = b2;
                        ni3 ni3Var2 = ni3Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return id1.e((Class) obj, ni3Var2);
                            case 1:
                                return id1.e((Class) obj, ni3Var2);
                            case 2:
                                return id1.e((Class) obj, ni3Var2);
                            default:
                                return new j45(ni3Var2, (cc1) ((wv0) obj).a);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource.Factory.class.asSubclass(tk3.class);
            db6Var = new db6() { // from class: gd1
                @Override // db6
                public final Object get() {
                    byte b5 = b;
                    ni3 ni3Var2 = ni3Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return id1.e((Class) obj, ni3Var2);
                        case 1:
                            return id1.e((Class) obj, ni3Var2);
                        case 2:
                            return id1.e((Class) obj, ni3Var2);
                        default:
                            return new j45(ni3Var2, (cc1) ((wv0) obj).a);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), db6Var);
        return db6Var;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void k(String str, String... strArr) {
        Bundle bundle = (Bundle) this.a;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            na9.a("String array is empty and is ignored by put method.");
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < Math.min(strArr2.length, 100); i2++) {
            String str2 = strArr2[i2];
            strArr2[i] = str2;
            if (strArr2[i2] == null) {
                StringBuilder sb = new StringBuilder(59);
                sb.append("String at ");
                sb.append(i2);
                sb.append(" is null and is ignored by put method.");
                na9.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    na9.a(sb2.toString());
                    String str3 = strArr2[i];
                    if (str3.length() > 20000) {
                        if (Character.isHighSurrogate(str3.charAt(19999)) && Character.isLowSurrogate(str3.charAt(20000))) {
                            i3 = 19999;
                        }
                        str3 = str3.substring(0, i3);
                    }
                    strArr2[i] = str3;
                }
                i++;
            }
        }
        if (i > 0) {
            Object[] objArr = (String[]) Arrays.copyOfRange(strArr2, 0, i);
            if (objArr.length >= 100) {
                na9.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    public final Task l() {
        Task forException;
        int i;
        boolean g = g();
        final byte b = 1;
        if (g && ((lk) this.e).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new w34("Firebase-Messaging-Network-Io"));
            final byte b2 = 0;
            return ((ox1) ((px1) this.c)).f().continueWithTask(newSingleThreadExecutor, new Continuation() { // from class: g82
                public final wv0 owner = wv0.this;

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    wv0 wv0Var = this.owner;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(wv0.d(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            kx1 kx1Var = (kx1) wv0Var.b;
                            kx1Var.a();
                            vx1 vx1Var = kx1Var.c;
                            String str3 = vx1Var.a;
                            kx1Var.a();
                            ua5 ua5Var = new ua5(lk.b(kx1Var), vx1Var.b, str3, str, str2);
                            wt1 wt1Var = (wt1) wv0Var.a;
                            rd6 b4 = sd6.b();
                            b4.c = new nt1[]{co7.a};
                            b4.a = new by5(wt1Var, ua5Var, (byte) 25);
                            b4.d = (char) 39001;
                            return wt1Var.e(0, b4.a()).continueWith(executorService, new tt1(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(wv0.d(task)) : ((ox1) ((px1) wv0Var.c)).e().continueWithTask(executorService, new tt1(wv0Var, ((lr) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation() { // from class: g82
                public final wv0 owner = wv0.this;

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    wv0 wv0Var = this.owner;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(wv0.d(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            kx1 kx1Var = (kx1) wv0Var.b;
                            kx1Var.a();
                            vx1 vx1Var = kx1Var.c;
                            String str3 = vx1Var.a;
                            kx1Var.a();
                            ua5 ua5Var = new ua5(lk.b(kx1Var), vx1Var.b, str3, str, str2);
                            wt1 wt1Var = (wt1) wv0Var.a;
                            rd6 b4 = sd6.b();
                            b4.c = new nt1[]{co7.a};
                            b4.a = new by5(wt1Var, ua5Var, (byte) 25);
                            b4.d = (char) 39001;
                            return wt1Var.e(0, b4.a()).continueWith(executorService, new tt1(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(wv0.d(task)) : ((ox1) ((px1) wv0Var.c)).e().continueWithTask(executorService, new tt1(wv0Var, ((lr) task.getResult()).a));
                    }
                }
            });
        }
        ag agVar = (ag) this.d;
        String b3 = lk.b((kx1) agVar.a);
        Bundle bundle = new Bundle();
        try { if (false) OpexgramThrow.declare(ExecutionException.class); if (false) OpexgramThrow.declare(InterruptedException.class);
            agVar.j(b3, bundle, g);
            lh5 lh5Var = (lh5) agVar.c;
            an7 an7Var = an7.c;
            w33 w33Var = lh5Var.c;
            if (w33Var.b() >= 12000000) {
                jq9 b4 = jq9.b(lh5Var.b);
                synchronized (b4) {
                    i = b4.a;
                    b4.a = i + 1;
                }
                forException = b4.c(new al9(i, 1, bundle, (byte) 1)).continueWith(an7Var, wv3.w);
            } else if (w33Var.a() != 0) {
                Task d = lh5Var.d(bundle);
                fj9 fj9Var = new fj9();
                fj9Var.a = lh5Var;
                fj9Var.b = bundle;
                forException = d.continueWithTask(an7Var, fj9Var);
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new p7(b), new h12(agVar));
    }

    @Override // ma6
    public final long m(int i) {
        return ((long[]) this.b)[i];
    }

    public final void n() {
        cc1 cc1Var = (cc1) this.a;
        synchronized (cc1Var) {
            cc1Var.d = true;
        }
    }

    public final boolean o(float[] fArr) {
        ir4[] ir4VarArr = (ir4[]) this.d;
        if (ir4VarArr != null && ir4VarArr.length > 0) {
            for (ir4 ir4Var : ir4VarArr) {
                ir4Var.getClass();
                float f2 = fArr[2];
                if (f2 < 0.95f && f2 > 0.05f) {
                    float f3 = fArr[0];
                    if (f3 < 10.0f || f3 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void p(Uri uri) {
        r88 r88Var;
        int i;
        Context context = (Context) this.a;
        if (uri == null) {
            q();
            return;
        }
        if (uri.equals((Uri) this.c)) {
            return;
        }
        q();
        this.c = uri;
        ui2 ui2Var = (ui2) this.b;
        int i2 = ui2Var.b;
        if (i2 == 0 || (i = ui2Var.c) == 0) {
            r88Var = new r88(context, 0, 0, this);
            this.d = r88Var;
        } else {
            r88Var = new r88(context, i2, i, this);
            this.d = r88Var;
        }
        Uri uri2 = (Uri) this.c;
        vy8.h(uri2);
        r88Var.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void q() {
        r88 r88Var = (r88) this.d;
        if (r88Var != null) {
            r88Var.cancel(true);
            this.d = null;
        }
        this.c = null;
    }

    @Override // ma6
    public final List s(long j) {
        do6 do6Var = (do6) this.a;
        Map map = (Map) this.c;
        HashMap hashMap = (HashMap) this.d;
        HashMap hashMap2 = (HashMap) this.e;
        ArrayList arrayList = new ArrayList();
        do6Var.g(j, do6Var.h, arrayList);
        TreeMap treeMap = new TreeMap();
        do6Var.i(j, false, do6Var.h, treeMap);
        do6Var.h(j, map, hashMap, do6Var.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            String str = (String) hashMap2.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                go6 go6Var = (go6) hashMap.get(pair.first);
                go6Var.getClass();
                arrayList2.add(new m61(null, null, null, decodeByteArray, go6Var.c, 0, go6Var.e, go6Var.b, 0, Integer.MIN_VALUE, -3.4028235E38f, go6Var.f, go6Var.g, false, -16777216, go6Var.j, 0.0f, 0));
            }
        }
        for (Object entryObject : treeMap.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            go6 go6Var2 = (go6) hashMap.get(entry.getKey());
            go6Var2.getClass();
            l61 l61Var = (l61) entry.getValue();
            CharSequence charSequence = l61Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (kf1 kf1Var : (kf1[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), kf1.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(kf1Var), spannableStringBuilder.getSpanEnd(kf1Var), (CharSequence) "");
            }
            for (int i2 = 0; i2 < spannableStringBuilder.length(); i2++) {
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i3 = i2 + 1;
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i6 = 0; i6 < spannableStringBuilder.length() - 1; i6++) {
                if (spannableStringBuilder.charAt(i6) == '\n') {
                    int i7 = i6 + 1;
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        spannableStringBuilder.delete(i7, i6 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
                if (spannableStringBuilder.charAt(i8) == ' ') {
                    int i9 = i8 + 1;
                    if (spannableStringBuilder.charAt(i9) == '\n') {
                        spannableStringBuilder.delete(i8, i9);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f2 = go6Var2.c;
            int i10 = go6Var2.d;
            l61Var.e = f2;
            l61Var.f = i10;
            l61Var.g = go6Var2.e;
            l61Var.h = go6Var2.b;
            l61Var.l = go6Var2.f;
            float f3 = go6Var2.i;
            int i11 = go6Var2.h;
            l61Var.k = f3;
            l61Var.j = i11;
            l61Var.p = go6Var2.j;
            arrayList2.add(l61Var.a());
        }
        return arrayList2;
    }

    public final mr9 t() {
        if (((mr9) this.d) == null) {
            mr9 mr9Var = new mr9((ag8) this.a, (String) this.c);
            this.d = mr9Var;
            mr9Var.b(1);
        }
        return (mr9) this.d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void u() {
        int i;
        sd9 sd9Var;
        int i2;
        long j;
        mr9 mr9Var = (mr9) this.d;
        if (mr9Var != null) {
            Map map = mr9Var.e;
            List<jj9> list = mr9Var.d;
            List<ff7> list2 = mr9Var.c;
            List<xr9> list3 = mr9Var.b;
            sa0 sa0Var = mr9Var.j;
            if (sa0Var != null) {
                sa0Var.l = null;
                mr9Var.j = null;
            }
            long j2 = mr9Var.i;
            sd9 m = ud9.m();
            m.c();
            ud9.t((ud9) m.b, j2);
            String str = mr9Var.l;
            if (str != null) {
                m.c();
                ud9.y((ud9) m.b, str);
            }
            String str2 = mr9Var.m;
            if (str2 != null) {
                m.c();
                ud9.u((ud9) m.b, str2);
            }
            bd9 l = ed9.l();
            String str3 = mr9.o;
            l.c();
            ed9.n((ed9) l.b, str3);
            String str4 = mr9Var.g;
            l.c();
            ed9.m((ed9) l.b, str4);
            ed9 ed9Var = (ed9) l.a();
            m.c();
            ud9.r((ud9) m.b, ed9Var);
            z98 z98Var = mr9Var.a;
            fe9 l2 = he9.l();
            Object zza = z98Var.zza();
            if (zza != null) {
                bg9 l3 = dg9.l();
                l3.c();
                dg9.m((dg9) l3.b, (String) zza);
                dg9 dg9Var = (dg9) l3.a();
                l2.c();
                he9.m((he9) l2.b, dg9Var);
            }
            String str5 = mr9Var.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    y03 y03Var = mr9.n;
                    Log.w(y03Var.a, y03Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                he9.n((he9) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (xr9 xr9Var : list3) {
                    xr9Var.getClass();
                    be9 l4 = de9.l();
                    byte b = xr9Var.e;
                    l4.c();
                    de9.p((de9) l4.b, b);
                    int i3 = (int) (xr9Var.b - xr9Var.d);
                    l4.c();
                    de9.m((de9) l4.b, i3);
                    Integer num = xr9Var.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        de9.n((de9) l4.b, intValue);
                    }
                    Boolean bool = xr9Var.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        de9.o((de9) l4.b, booleanValue);
                    }
                    arrayList.add((de9) l4.a());
                }
                l2.c();
                he9.o((he9) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (ff7 ff7Var : list2) {
                    ff7Var.getClass();
                    oe9 l5 = qe9.l();
                    int i5 = (int) (ff7Var.b - ff7Var.c);
                    l5.c();
                    qe9.m((qe9) l5.b, i5);
                    byte b2 = ff7Var.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    qe9.n((qe9) l5.b, i6);
                    arrayList2.add((qe9) l5.a());
                }
                i = 1;
                l2.c();
                he9.q((he9) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                sd9Var = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (jj9 jj9Var : list) {
                    String str6 = jj9Var.a;
                    xd9 l6 = zd9.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                break;
                            }
                            i2 = i;
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                break;
                            }
                            i2 = i;
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                break;
                            }
                            i2 = i;
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                break;
                            }
                            i2 = i;
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                break;
                            }
                            i2 = i;
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                break;
                            }
                            i2 = i;
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                break;
                            }
                            i2 = i;
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                break;
                            }
                            i2 = i;
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                break;
                            }
                            i2 = i;
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                break;
                            }
                            i2 = i;
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                break;
                            }
                            i2 = i;
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                break;
                            }
                            i2 = i;
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                break;
                            }
                            i2 = i;
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                break;
                            }
                            i2 = i;
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                break;
                            }
                            i2 = i;
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                break;
                            }
                            i2 = i;
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                break;
                            }
                            i2 = i;
                            break;
                        default:
                            i2 = i;
                            break;
                    }
                    l6.c();
                    zd9.q((zd9) l6.b, i2);
                    int i7 = (int) jj9Var.b;
                    l6.c();
                    zd9.m((zd9) l6.b, i7);
                    int i8 = jj9Var.c;
                    l6.c();
                    zd9.n((zd9) l6.b, i8);
                    int i9 = (int) (jj9Var.d - jj9Var.f);
                    l6.c();
                    zd9.o((zd9) l6.b, i9);
                    int i10 = (int) (jj9Var.e - jj9Var.f);
                    l6.c();
                    zd9.p((zd9) l6.b, i10);
                    arrayList3.add((zd9) l6.a());
                    m = m;
                    i4 = 2;
                }
                sd9Var = m;
                l2.c();
                he9.p((he9) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (Object value : map.values()) {
                    qf7 qf7Var = (qf7) value;
                    qf7Var.getClass();
                    je9 l7 = le9.l();
                    byte b3 = qf7Var.e;
                    l7.c();
                    le9.p((le9) l7.b, b3);
                    int i11 = qf7Var.d.get();
                    l7.c();
                    le9.m((le9) l7.b, i11);
                    int i12 = (int) (qf7Var.a - qf7Var.c);
                    l7.c();
                    le9.n((le9) l7.b, i12);
                    int i13 = (int) (qf7Var.b - qf7Var.c);
                    l7.c();
                    le9.o((le9) l7.b, i13);
                    arrayList4.add((le9) l7.a());
                }
                l2.c();
                he9.r((he9) l2.b, arrayList4);
            }
            he9 he9Var = (he9) l2.a();
            sd9Var.c();
            ud9.q((ud9) sd9Var.b, he9Var);
            mr9Var.f.a((ud9) sd9Var.a(), 233);
            this.d = null;
        }
    }

    @Override // ma6
    public final int v() {
        return ((long[]) this.b).length;
    }

    public wv0(Context context) {
        this(context, new ui2(-1, 0, 0));
    }

    public wv0(Context context, ui2 ui2Var) {
        this.a = context;
        this.b = ui2Var;
        q();
    }

    public wv0(double d, double d2) {
        this.a = kw3.d(d, Math.max(d2, 48.0d));
        this.b = kw3.d(d, 16.0d);
        this.c = kw3.d((60.0d + d) % 360.0d, 24.0d);
        this.d = kw3.d(d, 4.0d);
        this.e = kw3.d(d, 8.0d);
    }

    public wv0(do6 do6Var, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = do6Var;
        this.d = hashMap2;
        this.e = hashMap3;
        this.c = Collections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        do6Var.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.b = jArr;
    }
}
