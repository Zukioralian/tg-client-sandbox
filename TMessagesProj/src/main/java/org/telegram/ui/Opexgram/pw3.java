package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.Collections;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import org.xmlpull.v1.XmlPullParserException;

public class pw3 implements hm5, z45, ma6, OnCompleteListener, pb5 {
    public static pw3 e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public pw3(String str, byte b) {
        this.a = b;
        byte b2 = 20;
        boolean z = false;
        switch (b) {
            case 1:
                s02 s02Var = new s02();
                s02Var.r = ev3.n("video/mp2t");
                s02Var.s = ev3.n(str);
                this.b = new t02(s02Var);
                break;
            case 16:
                by5 by5Var = new by5((byte) 15, z);
                this.c = by5Var;
                this.d = by5Var;
                this.b = str;
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                pw3 pw3Var = new pw3((byte) 18);
                this.c = pw3Var;
                this.d = pw3Var;
                this.b = str;
                break;
            case 23:
                pw3 pw3Var2 = new pw3(b2);
                this.c = pw3Var2;
                this.d = pw3Var2;
                this.b = str;
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                pw3 pw3Var3 = new pw3((byte) 22);
                this.c = pw3Var3;
                this.d = pw3Var3;
                this.b = str;
                break;
            default:
                pr1 pr1Var = new pr1(b2, z);
                this.c = pr1Var;
                this.d = pr1Var;
                this.b = str;
                break;
        }
    }

    public static Object c(Task task) {
        try {
        try {
            return Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e2);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e3);
        } catch (TimeoutException e4) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e4);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static pw3 f(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        pw3 pw3Var = new pw3(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) pw3Var.c)) {
            ((ArrayDeque) pw3Var.c).clear();
            String string = ((SharedPreferences) pw3Var.b).getString("topic_operation_queue", "");
            if (TextUtils.isEmpty(string) || !string.contains(",")) {
                return pw3Var;
            }
            String[] split = string.split(",", -1);
            if (split.length == 0) {
                Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
            }
            for (String str : split) {
                if (!TextUtils.isEmpty(str)) {
                    ((ArrayDeque) pw3Var.c).add(str);
                }
            }
            return pw3Var;
        }
    }

    public static boolean n() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
    }

    public static pw3 o(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new pw3(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    @Override // hm5
    public final void a(sr4 sr4Var) {
        long d;
        ((qg6) this.c).getClass();
        String str = et6.a;
        qg6 qg6Var = (qg6) this.c;
        synchronized (qg6Var) {
            long j = qg6Var.c;
            d = j != -9223372036854775807L ? j + qg6Var.b : qg6Var.d();
        }
        long e2 = ((qg6) this.c).e();
        if (d == -9223372036854775807L || e2 == -9223372036854775807L) {
            return;
        }
        t02 t02Var = (t02) this.b;
        if (e2 != t02Var.y) {
            s02 a = t02Var.a();
            a.x = e2;
            t02 t02Var2 = new t02(a);
            this.b = t02Var2;
            ((fm6) this.d).format(t02Var2);
        }
        int a2 = sr4Var.a();
        ((fm6) this.d).sampleData(sr4Var, a2);
        ((fm6) this.d).sampleMetadata(d, 1, a2, 0, null);
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        mo7 mo7Var = (mo7) this.c;
        String str = (String) this.b;
        rt2 rt2Var = (rt2) this.d;
        lr9 lr9Var = (lr9) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        vy8.j("Not connected to device", mo7Var.G == 2);
        lg7 lg7Var = (lg7) lr9Var.k();
        Parcel p = lg7Var.p();
        p.writeString(str);
        wp7.c(p, rt2Var);
        lg7Var.u(p, 13);
        synchronized (mo7Var.s) {
            if (mo7Var.p != null) {
                mo7Var.i(2477);
            }
            mo7Var.p = taskCompletionSource;
        }
    }

    @Override // hm5
    public final void b(qg6 qg6Var, zs1 zs1Var, bo6 bo6Var) {
        this.c = qg6Var;
        bo6Var.a();
        bo6Var.b();
        fm6 track = zs1Var.track(bo6Var.d, 5);
        this.d = track;
        track.format((t02) this.b);
    }

    public final String d(int i, long j, String str, long j2) {
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.c;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int size = arrayList2.size();
            ArrayList arrayList3 = (ArrayList) this.b;
            if (i2 >= size) {
                sb.append((String) arrayList3.get(arrayList2.size()));
                return sb.toString();
            }
            sb.append((String) arrayList3.get(i2));
            if (((Integer) arrayList2.get(i2)).intValue() == 1) {
                sb.append(str);
            } else if (((Integer) arrayList2.get(i2)).intValue() == 2) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j)));
            } else if (((Integer) arrayList2.get(i2)).intValue() == 3) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Integer.valueOf(i)));
            } else if (((Integer) arrayList2.get(i2)).intValue() == 4) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j2)));
            }
            i2++;
        }
    }

    @Override // ma6
    public final int e(long j) {
        long[] jArr = (long[]) this.d;
        int b = et6.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    public final ColorStateList g(int i) {
        int resourceId;
        ColorStateList e2;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (e2 = fi.e((Context) this.b, resourceId)) == null) ? typedArray.getColorStateList(i) : e2;
    }

    @Override // z45
    public final Object get() {
        byte b = 24;
        switch (this.a) {
            case 3:
                return new di((Context) ((nl2) this.b).a, ((z45) this.c).get(), ((su0) this.d).get(), b);
            default:
                return new pn6(new wv3(b), new dc9((byte) 23), (qd1) ((wv0) this.b).get(), (bp0) ((sk6) this.c).get(), (ir5) ((ir5) this.d).get());
        }
    }

    public final Drawable h(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : ev7.a((Context) this.b, resourceId);
    }

    public final Drawable i(int i) {
        int resourceId;
        Drawable g;
        if (!((TypedArray) this.c).hasValue(i) || (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) == 0) {
            return null;
        }
        bg a = bg.a();
        Context context = (Context) this.b;
        synchronized (a) {
            g = a.a.g(context, resourceId, true);
        }
        return g;
    }

    public final Typeface j(int i, int i2, eh ehVar) {
        eh ehVar2;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.c).getResourceId(i, 0);
        if (resourceId != 0) {
            TypedValue typedValue = (TypedValue) this.d;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.d = typedValue;
            }
            Context context = (Context) this.b;
            ThreadLocal threadLocal = fe5.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String charSequence2 = charSequence.toString();
                if (!charSequence2.startsWith("res/")) {
                    ehVar.b();
                    return null;
                }
                int i3 = typedValue.assetCookie;
                y33 y33Var = lq6.b;
                Typeface typeface = (Typeface) y33Var.a(lq6.b(resources, resourceId, charSequence2, i3, i2));
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new w65(ehVar, typeface, (byte) 11));
                    return typeface;
                }
                try { if (false) OpexgramThrow.declare(XmlPullParserException.class); if (false) OpexgramThrow.declare(IOException.class);
                    if (!charSequence2.toLowerCase().endsWith(".xml")) {
                        ehVar2 = ehVar;
                        try { if (false) OpexgramThrow.declare(XmlPullParserException.class); if (false) OpexgramThrow.declare(IOException.class);
                            int i4 = typedValue.assetCookie;
                            Typeface d = lq6.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                y33Var.b(lq6.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new w65(ehVar2, d, (byte) 11));
                            } else {
                                ehVar2.b();
                            }
                            return d;
                        } catch (IOException e2) {
                            iOException = e2;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            ehVar2.b();
                            return null;
                        } catch (XmlPullParserException e3) {
                            xmlPullParserException = e3;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            ehVar2.b();
                            return null;
                        }
                    }
                    m02 a = eo8.a(resources.getXml(resourceId), resources);
                    if (a != null) {
                        try { if (false) OpexgramThrow.declare(XmlPullParserException.class); if (false) OpexgramThrow.declare(IOException.class);
                            return lq6.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, ehVar);
                        } catch (IOException e4) {
                            ehVar2 = ehVar;
                            iOException = e4;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            ehVar2.b();
                            return null;
                        } catch (XmlPullParserException e5) {
                            ehVar2 = ehVar;
                            xmlPullParserException = e5;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            ehVar2.b();
                            return null;
                        }
                    }
                    try { if (false) OpexgramThrow.declare(XmlPullParserException.class); if (false) OpexgramThrow.declare(IOException.class);
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        ehVar.b();
                        return null;
                    } catch (IOException e6) {
                        iOException = e6;
                        ehVar2 = ehVar;
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                        ehVar2.b();
                        return null;
                    } catch (XmlPullParserException e7) {
                        xmlPullParserException = e7;
                        ehVar2 = ehVar;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                        ehVar2.b();
                        return null;
                    }
                } catch (IOException e8) {
                    ehVar2 = ehVar;
                    iOException = e8;
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                    ehVar2.b();
                    return null;
                } catch (XmlPullParserException e9) {
                    ehVar2 = ehVar;
                    xmlPullParserException = e9;
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                    ehVar2.b();
                    return null;
                }
            }
        }
        return null;
    }

    public final void k(s54 s54Var) {
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            d69 d69Var = (d69) this.c;
            ie7 ie7Var = new ie7(s54Var);
            Parcel p = d69Var.p();
            fq7.c(p, ie7Var);
            d69Var.t(p, 9);
        } catch (RemoteException e2) {
            f67.k(e2);
        }
    }

    public final sw6 l(pt0 pt0Var, String str) {
        boolean isInstance;
        sw6 l;
        uw6 uw6Var = (uw6) this.c;
        vw6 vw6Var = (vw6) this.b;
        vw6Var.getClass();
        LinkedHashMap linkedHashMap = vw6Var.a;
        sw6 sw6Var = (sw6) linkedHashMap.get(str);
        Class cls = pt0Var.a;
        cls.getClass();
        Map map = pt0.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = jq6.d(num.intValue(), sw6Var);
        } else {
            if (cls.isPrimitive()) {
                cls = qs8.a(ga5.a(cls));
            }
            isInstance = cls.isInstance(sw6Var);
        }
        if (isInstance) {
            if (uw6Var instanceof zj5) {
                zj5 zj5Var = (zj5) uw6Var;
                sw6Var.getClass();
                iu2 iu2Var = zj5Var.d;
                if (iu2Var != null) {
                    wj5 wj5Var = zj5Var.e;
                    wj5Var.getClass();
                    kt8.a(sw6Var, wj5Var, iu2Var);
                }
            }
            sw6Var.getClass();
            return sw6Var;
        }
        yx3 yx3Var = new yx3((w41) this.d);
        yx3Var.a.put(ke2.d, str);
        try {
            l = uw6Var.l(pt0Var, yx3Var);
        } catch (Error unused) {
            l = uw6Var.l(pt0Var, u41.b);
        }
        l.getClass();
        sw6 sw6Var2 = (sw6) linkedHashMap.put(str, l);
        if (sw6Var2 != null) {
            sw6Var2.a();
        }
        return l;
    }

    @Override // ma6
    public final long m(int i) {
        long[] jArr = (long[]) this.d;
        wy8.g(i >= 0);
        wy8.g(i < jArr.length);
        return jArr[i];
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final /* synthetic */ void onComplete(Task task) {
        lh5 lh5Var = (lh5) this.c;
        String str = (String) this.b;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        nv5 nv5Var = lh5Var.a;
        synchronized (nv5Var) {
            nv5Var.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final String p() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    /* JADX WARN: Finally extract failed */
    public final void q(String str, String str2, String str3, String str4) {
        try {
        kx1 kx1Var = (kx1) this.c;
        if (str2 == null || str3 == null) {
            cn1.f("FIS auth token or FIS ID is empty");
            return;
        }
        kx1Var.a();
        vx1 vx1Var = kx1Var.c;
        String str5 = vx1Var.h;
        kx1Var.a();
        String str6 = vx1Var.a;
        if (str5 == null) {
            cn1.f("Project ID or API Key is missing");
            return;
        }
        URL url = new URL(x93.k(str, ":", str4, rq5.s("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
        if (n()) {
            StringBuilder s = rq5.s("Topic ", str4, " for: ", str, " with url: ");
            s.append(url);
            Log.d("FirebaseMessaging", s.toString());
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("x-goog-api-key", str6);
        httpURLConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
        httpURLConnection.setDoOutput(false);
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException unused) {
                }
                try {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                } catch (IOException unused2) {
                }
                httpURLConnection.disconnect();
                if (responseCode >= 200 && responseCode < 300) {
                    if (n()) {
                        Log.d("FirebaseMessaging", w80.l("Topic ", str4, " for: ", str, " succeeded."));
                        return;
                    }
                    return;
                }
                if (responseCode == 404 || responseCode == 403) {
                    if (n()) {
                        Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                    }
                    cn1.f(nv1.m("Topic ", str4, " failed: ", responseMessage));
                    return;
                }
                if (responseCode >= 500) {
                    cn1.f("INTERNAL_SERVER_ERROR");
                    return;
                }
                throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
            } catch (IOException e2) {
                throw new IOException("SERVICE_NOT_AVAILABLE", e2);
            }
        } catch (Throwable th) {
            try {
                InputStream inputStream2 = httpURLConnection.getInputStream();
                if (inputStream2 != null) {
                    inputStream2.close();
                }
            } catch (IOException unused3) {
            }
            try {
                InputStream errorStream2 = httpURLConnection.getErrorStream();
                if (errorStream2 != null) {
                    errorStream2.close();
                }
            } catch (IOException unused4) {
            }
            httpURLConnection.disconnect();
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void r(pe5 pe5Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(pe5.class);
            this.d = enumMap;
        }
        enumMap.put(pe5Var, serializable);
    }

    @Override // ma6
    public final List s(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                l57 l57Var = (l57) list.get(i);
                m61 m61Var = l57Var.a;
                if (m61Var.e == -3.4028235E38f) {
                    arrayList2.add(l57Var);
                } else {
                    arrayList.add(m61Var);
                }
            }
        }
        Collections.sort(arrayList2, new oj5((byte) 27));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            m61 m61Var2 = ((l57) arrayList2.get(i3)).a;
            arrayList.add(new m61(m61Var2.a, m61Var2.b, m61Var2.c, m61Var2.d, (-1) - i3, 1, m61Var2.g, m61Var2.h, m61Var2.i, m61Var2.n, m61Var2.o, m61Var2.j, m61Var2.k, m61Var2.l, m61Var2.m, m61Var2.p, m61Var2.q, m61Var2.r));
        }
        return arrayList;
    }

    public final void t() {
        ((TypedArray) this.c).recycle();
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                pr1 pr1Var = (pr1) this.c;
                while (true) {
                    pr1Var = (pr1) pr1Var.c;
                    if (pr1Var == null) {
                        sb.append('}');
                        return sb.toString();
                    }
                    Object obj = pr1Var.b;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    str = ", ";
                }
            case 2:
                return (String) this.b;
            case 16:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                by5 by5Var = (by5) this.c;
                while (true) {
                    by5Var = (by5) by5Var.c;
                    if (by5Var == null) {
                        sb2.append('}');
                        return sb2.toString();
                    }
                    Object obj2 = by5Var.b;
                    sb2.append(str);
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        String arrayString = Arrays.deepToString(new Object[]{obj2});
                        sb2.append(arrayString, 1, arrayString.length() - 1);
                    }
                    str = ", ";
                }
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                pw3 pw3Var = (pw3) ((pw3) this.c).d;
                while (pw3Var != null) {
                    Object obj3 = pw3Var.c;
                    sb3.append(str);
                    String str2 = (String) pw3Var.b;
                    if (str2 != null) {
                        sb3.append(str2);
                        sb3.append('=');
                    }
                    if (obj3 == null || !obj3.getClass().isArray()) {
                        sb3.append(obj3);
                    } else {
                        String arrayString = Arrays.deepToString(new Object[]{obj3});
                        sb3.append(arrayString, 1, arrayString.length() - 1);
                    }
                    pw3Var = (pw3) pw3Var.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            case 23:
                StringBuilder sb4 = new StringBuilder(32);
                sb4.append((String) this.b);
                sb4.append('{');
                pw3 pw3Var2 = (pw3) ((pw3) this.c).d;
                while (pw3Var2 != null) {
                    Object obj4 = pw3Var2.c;
                    sb4.append(str);
                    String str3 = (String) pw3Var2.b;
                    if (str3 != null) {
                        sb4.append(str3);
                        sb4.append('=');
                    }
                    if (obj4 == null || !obj4.getClass().isArray()) {
                        sb4.append(obj4);
                    } else {
                        String arrayString = Arrays.deepToString(new Object[]{obj4});
                        sb4.append(arrayString, 1, arrayString.length() - 1);
                    }
                    pw3Var2 = (pw3) pw3Var2.d;
                    str = ", ";
                }
                sb4.append('}');
                return sb4.toString();
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                StringBuilder sb5 = new StringBuilder(32);
                sb5.append((String) this.b);
                sb5.append('{');
                pw3 pw3Var3 = (pw3) ((pw3) this.c).d;
                while (pw3Var3 != null) {
                    Object obj5 = pw3Var3.c;
                    sb5.append(str);
                    String str4 = (String) pw3Var3.b;
                    if (str4 != null) {
                        sb5.append(str4);
                        sb5.append('=');
                    }
                    if (obj5 == null || !obj5.getClass().isArray()) {
                        sb5.append(obj5);
                    } else {
                        String arrayString = Arrays.deepToString(new Object[]{obj5});
                        sb5.append(arrayString, 1, arrayString.length() - 1);
                    }
                    pw3Var3 = (pw3) pw3Var3.d;
                    str = ", ";
                }
                sb5.append('}');
                return sb5.toString();
            default:
                return super.toString();
        }

        return super.toString();
        }

    public final boolean u(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new jm5(this, (byte) 15));
            }
        }
        return remove;
    }

    @Override // ma6
    public final int v() {
        return ((long[]) this.d).length;
    }

    public final void w(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void x(Object obj, String str) {
        pw3 pw3Var = new pw3((byte) 18);
        ((pw3) this.d).d = pw3Var;
        this.d = pw3Var;
        pw3Var.c = obj;
        pw3Var.b = str;
    }

    public /* synthetic */ pw3(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.c = obj;
        this.b = str;
        this.d = obj2;
    }

    public /* synthetic */ pw3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public pw3() {
        this.a = (byte) 21;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public pw3(c63 c63Var, d69 d69Var) {
        this.a = (byte) 13;
        this.c = d69Var;
        vy8.h(c63Var);
        this.b = c63Var;
    }

    public pw3(sb5 sb5Var) {
        this.a = (byte) 17;
        this.d = sb5Var;
        this.c = new AtomicLong((ua0.b.nextLong() & 65535) * 10000);
    }

    public pw3(vw6 vw6Var, uw6 uw6Var, w41 w41Var) {
        this.a = (byte) 10;
        vw6Var.getClass();
        uw6Var.getClass();
        w41Var.getClass();
        this.b = vw6Var;
        this.c = uw6Var;
        this.d = w41Var;
    }

    public pw3(ArrayList arrayList) {
        this.a = (byte) 11;
        this.b = Collections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            l57 l57Var = (l57) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = l57Var.b;
            jArr[i2 + 1] = l57Var.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public pw3(String str, qe5[] qe5VarArr) {
        this.a = (byte) 2;
        System.currentTimeMillis();
        this.b = str;
        this.c = qe5VarArr;
        this.d = null;
    }

    public pw3(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 4;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public pw3(Context context, TypedArray typedArray) {
        this.a = (byte) 5;
        this.b = context;
        this.c = typedArray;
    }

    public pw3(Context context, LocationManager locationManager) {
        this.a = (byte) 8;
        this.d = new va6(-9223372036854775807L, false);
        this.b = context;
        this.c = locationManager;
    }

    public pw3(kx1 kx1Var, FirebaseMessaging firebaseMessaging, px1 px1Var) {
        this.a = (byte) 6;
        this.b = px1Var;
        this.c = kx1Var;
        this.d = firebaseMessaging;
    }

    public /* synthetic */ pw3(byte b) {
        this.a = b;
    }
}
