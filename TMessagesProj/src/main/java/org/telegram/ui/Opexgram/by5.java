package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.lang.ref.ReferenceQueue;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;

public final class by5 implements hm5, b54, wa6, OnCompleteListener, wh7, pb5, rs7, oe7 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public by5(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = Collections.synchronizedMap(new WeakHashMap());
                this.c = Collections.synchronizedMap(new WeakHashMap());
                break;
            case 21:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                break;
            default:
                this.b = new sr4();
                this.c = new j57();
                break;
        }
    }

    private final void d(Object obj, Object obj2) {
        mo7 mo7Var = (mo7) this.b;
        String str = (String) this.c;
        lr9 lr9Var = (lr9) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        vy8.j("Not connected to device", mo7Var.G == 2);
        lg7 lg7Var = (lg7) lr9Var.k();
        Parcel p = lg7Var.p();
        p.writeString(str);
        lg7Var.u(p, 5);
        synchronized (mo7Var.t) {
            if (mo7Var.q != null) {
                taskCompletionSource.setException(vu7.a(new Status(2001)));
            } else {
                mo7Var.q = taskCompletionSource;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:

        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:

        if (")".equals(j57.b(r11, r6)) == false) goto L58;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // wa6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(byte[] bArr, int i, int i2, va6 va6Var, m01 m01Var) {
        l57 l57Var;
        String str;
        int r0 = 0;
        String sb;
        int i3;
        char c;
        by5 by5Var = this;
        sr4 sr4Var = (sr4) by5Var.b;
        sr4Var.L(i + i2, bArr);
        sr4Var.N(i);
        ArrayList arrayList = new ArrayList();
        try { if (false) OpexgramThrow.declare(wr4.class);
            s57.d(sr4Var);
            while (!TextUtils.isEmpty(sr4Var.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z = false;
                int i4 = -1;
                int i5 = 0;
                char c2 = 65535;
                while (true) {
                    int r9 = 1;
                    if (c2 == 65535) {
                        i5 = sr4Var.b;
                        String n = sr4Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        sr4Var.N(i5);
                        if (c2 == 0) {
                            lt8.b(new pw3(arrayList2), va6Var, m01Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(sr4Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    bq2.j("A style block was found after the first cue.");
                                    return;
                                }
                                sr4Var.n(StandardCharsets.UTF_8);
                                j57 j57Var = (j57) by5Var.c;
                                sr4 sr4Var2 = j57Var.a;
                                StringBuilder sb2 = j57Var.b;
                                sb2.setLength(0);
                                int i6 = sr4Var.b;
                                while (!TextUtils.isEmpty(sr4Var.n(StandardCharsets.UTF_8))) {
                                }
                                sr4Var2.L(sr4Var.b, sr4Var.a);
                                sr4Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    j57.c(sr4Var2);
                                    if (sr4Var2.a() >= 5 && "::cue".equals(sr4Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = sr4Var2.b;
                                        String b = j57.b(sr4Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                sr4Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = sr4Var2.b;
                                                int i9 = sr4Var2.c;
                                                boolean z2 = z;
                                                while (i8 < i9 && !z2) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) sr4Var2.a[i8]) == ')';
                                                    i8 = i10;
                                                }
                                                str = sr4Var2.y((i8 - 1) - sr4Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(j57.b(sr4Var2, sb2))) {
                                                k57 k57Var = new k57();
                                                k57Var.a = "";
                                                k57Var.b = "";
                                                k57Var.c = Collections.EMPTY_SET;
                                                k57Var.d = "";
                                                k57Var.e = str2;
                                                k57Var.g = z;
                                                k57Var.i = z;
                                                k57Var.j = i4;
                                                k57Var.k = i4;
                                                k57Var.l = i4;
                                                k57Var.m = i4;
                                                k57Var.n = i4;
                                                k57Var.p = i4;
                                                k57Var.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        Matcher matcher = j57.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            k57Var.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = et6.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        k57Var.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        k57Var.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        k57Var.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        wy8.g(length <= split.length);
                                                        k57Var.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z;
                                                String str5 = str2;
                                                int z4 = r9;
                                                while (!z3) {
                                                    int i11 = sr4Var2.b;
                                                    str5 = j57.b(sr4Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 != 0 : z;
                                                    if (!z5) {
                                                        sr4Var2.N(i11);
                                                        j57.c(sr4Var2);
                                                        String a = j57.a(sr4Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(j57.b(sr4Var2, sb2))) {
                                                            j57.c(sr4Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                    break;
                                                                } else {
                                                                    int i12 = sr4Var2.b;
                                                                    String b2 = j57.b(sr4Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                        break;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        sr4Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = sr4Var2.b;
                                                                String b3 = j57.b(sr4Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        sr4Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    k57Var.f = yv0.a(sb, true);
                                                                    k57Var.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        k57Var.h = yv0.a(sb, true);
                                                                        k57Var.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                k57Var.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                k57Var.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            k57Var.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                k57Var.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            k57Var.e = qv7.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    k57Var.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                Matcher matcher2 = j57.d.matcher(qv7.c(sb));
                                                                                if (matcher2.matches()) {
                                                                                    String group2 = matcher2.group(2);
                                                                                    group2.getClass();
                                                                                    switch (group2.hashCode()) {
                                                                                        case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                                                                                            if (group2.equals("%")) {
                                                                                                c = 0;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3240:
                                                                                            if (group2.equals("em")) {
                                                                                                c = 1;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3592:
                                                                                            if (group2.equals("px")) {
                                                                                                c = 2;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    c = 65535;
                                                                                    switch (c) {
                                                                                        case 0:
                                                                                            r0 = 1;
                                                                                            k57Var.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            k57Var.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            k57Var.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            le6.d();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    k57Var.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    ak7.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            k57Var.l = 1;
                                                                        }
                                                                        z4 = r0;
                                                                        z3 = z5;
                                                                        z = false;
                                                                    }
                                                                }
                                                                r0 = i3;
                                                                z4 = r0;
                                                                z3 = z5;
                                                                z = false;
                                                            }
                                                            r0 = 1;
                                                            z4 = r0;
                                                            z3 = z5;
                                                            z = false;
                                                        }
                                                    }
                                                    r0 = z4;
                                                    z4 = r0;
                                                    z3 = z5;
                                                    z = false;
                                                }
                                                boolean z7 = z4 != 0;
                                                if ("}".equals(str5)) {
                                                    arrayList3.add(k57Var);
                                                }
                                                r9 = z7 ? 1 : 0;
                                                z = false;
                                                i4 = -1;
                                                str2 = null;
                                            }
                                        }
                                    }
                                    str = str2;
                                    if (str == null) {
                                    }
                                }
                            } else if (c2 == 3) {
                                Pattern pattern = q57.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = sr4Var.n(charset);
                                if (n2 == null) {
                                    l57Var = null;
                                } else {
                                    Pattern pattern2 = q57.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        l57Var = q57.d(null, matcher3, sr4Var, arrayList);
                                    } else {
                                        l57Var = null;
                                        String n3 = sr4Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                l57Var = q57.d(n2.trim(), matcher4, sr4Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (l57Var != null) {
                                    arrayList2.add(l57Var);
                                }
                            }
                            by5Var = this;
                        }
                    }
                }
            }
        } catch (wr4 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // wa6
    public final int F() {
        return 1;
    }

    @Override // hm5
    public final void a(sr4 sr4Var) {
        zn6 zn6Var = (zn6) this.c;
        SparseArray sparseArray = zn6Var.h;
        cb0 cb0Var = (cb0) this.b;
        if (sr4Var.A() != 0 || (sr4Var.A() & ConnectionsManager.RequestFlagNeedQuickAck) == 0) {
            return;
        }
        sr4Var.O(6);
        int a = sr4Var.a() / 4;
        for (int i = 0; i < a; i++) {
            sr4Var.k(0, 4, cb0Var.b);
            cb0Var.l(0);
            int f = cb0Var.f(16);
            cb0Var.n(3);
            if (f == 0) {
                cb0Var.n(13);
            } else {
                int f2 = cb0Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new im5(new lm6(zn6Var, f2)));
                    zn6Var.n++;
                }
            }
        }
        if (zn6Var.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        try {
        tv7 tv7Var;
        long j;
        nt1 nt1Var;
        int i;
        boolean z = false;
        switch (this.a) {
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                zk zkVar = (zk) this.b;
                LocationRequest locationRequest = (LocationRequest) this.c;
                gx7 gx7Var = (gx7) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                gx7Var.getClass();
                kx2 c = zkVar.c();
                ix2 ix2Var = c.b;
                ix2Var.getClass();
                rw8 rw8Var = gx7Var.B;
                nt1[] nt1VarArr = rw8Var == null ? null : rw8Var.b;
                if (nt1VarArr != null) {
                    int length = nt1VarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            nt1Var = nt1VarArr[i2];
                            if (!"location_updates_with_callback".equals(nt1Var.a)) {
                                i2++;
                            } else {
                                break;
                            }
                        } else {
                            nt1Var = null;
                            break;
                        }
                    }
                    if (nt1Var != null && nt1Var.b() >= 1) {
                        z = true;
                    }
                }
                synchronized (gx7Var.G) {
                    tv7 tv7Var2 = (tv7) gx7Var.G.get(ix2Var);
                    if (tv7Var2 == null || z) {
                        tv7 tv7Var3 = new tv7(zkVar);
                        gx7Var.G.put(ix2Var, tv7Var3);
                        tv7Var = tv7Var3;
                    } else {
                        tv7Var2.s(c);
                        tv7Var = tv7Var2;
                        tv7Var2 = null;
                    }
                    int identityHashCode = System.identityHashCode(ix2Var.a);
                    String str = ix2Var.b;
                    StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                    sb.append(str);
                    sb.append("@");
                    sb.append(identityHashCode);
                    String sb2 = sb.toString();
                    if (z) {
                        uc9 uc9Var = (uc9) gx7Var.k();
                        nx7 nx7Var = new nx7(2, tv7Var2 == null ? null : tv7Var2, tv7Var, null, null, sb2);
                        pt7 pt7Var = new pt7(null, taskCompletionSource);
                        Parcel p = uc9Var.p();
                        eq7.c(p, nx7Var);
                        eq7.c(p, locationRequest);
                        eq7.d(p, pt7Var);
                        uc9Var.t(p, 88);
                    } else {
                        uc9 uc9Var2 = (uc9) gx7Var.k();
                        int i3 = locationRequest.getPriority();
                        long j2 = locationRequest.getIntervalMillis();
                        long minUpdateInterval = locationRequest.getMinUpdateIntervalMillis();
                        long maxUpdateDelay = locationRequest.getMaxUpdateDelayMillis();
                        long maxUpdateAge = locationRequest.getMaxUpdateAgeMillis();
                        if (minUpdateInterval == -1) {
                            minUpdateInterval = j2;
                        } else if (i3 != 105) {
                            minUpdateInterval = Math.min(minUpdateInterval, j2);
                        }
                        if (maxUpdateAge == -1) {
                            maxUpdateAge = j2;
                        }
                        LocationRequest.Builder requestBuilder = new LocationRequest.Builder(locationRequest)
                                .setMinUpdateIntervalMillis(minUpdateInterval)
                                .setMaxUpdateDelayMillis(Math.max(maxUpdateDelay, j2))
                                .setMaxUpdateAgeMillis(maxUpdateAge);
                        ly7 ly7Var = new ly7(1, new ay7(requestBuilder.build(), null, false, false, null, false, false, null, Long.MAX_VALUE), null, tv7Var, null, new ku7(taskCompletionSource, tv7Var), sb2);
                        Parcel p2 = uc9Var2.p();
                        eq7.c(p2, ly7Var);
                        uc9Var2.t(p2, 59);
                    }
                }
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                d(obj, obj2);
                return;
            default:
                wt1 wt1Var = (wt1) this.b;
                qw7 qw7Var = (qw7) obj;
                o88 o88Var = new o88(wt1Var, (TaskCompletionSource) obj2);
                Context context = wt1Var.a;
                try { if (false) OpexgramThrow.declare(PackageManager.NameNotFoundException.class);
                    i = e87.a(context).a(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                ua5 ua5Var = (ua5) this.c;
                ua5Var.f = i;
                v28 v28Var = (v28) qw7Var.k();
                df dfVar = new df(new wx0(-1, -1, 0, true), true);
                dfVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i7 = yp7.a;
                obtain.writeStrongBinder(o88Var);
                obtain.writeInt(1);
                ua5Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                dfVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    v28Var.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // oe7
    public final void c(Bitmap bitmap) {
        by5 by5Var = (by5) this.b;
        by5Var.c = bitmap;
        xe9 xe9Var = (xe9) this.c;
        xe9Var.l = by5Var;
        xe9Var.b();
    }

    public final String e(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final List f(CharSequence charSequence) {
        charSequence.getClass();
        ay5 ay5Var = new ay5((j95) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (ay5Var.hasNext()) {
            arrayList.add((String) ay5Var.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final synchronized void g(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    ak7.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    ak7.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.c = newWakeLock;
                    newWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public final int h(Context context, f82 f82Var) {
        vy8.h(context);
        vy8.h(f82Var);
        int i = 0;
        if (!f82Var.v()) {
            return 0;
        }
        int i2 = f82Var.i();
        int i3 = i(i2);
        if (i3 != -1) {
            return i3;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i4 = 0;
            while (true) {
                if (i4 >= sparseIntArray.size()) {
                    i = -1;
                    break;
                }
                int keyAt = sparseIntArray.keyAt(i4);
                if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                    break;
                }
                i4++;
            }
            if (i == -1) {
                i = ((k82) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int i(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void j(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry<?, ?> entry : ((Map<?, ?>) hashMap).entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).forceFailureUnlessReady(status);
            }
        }
        for (Map.Entry<?, ?> entry2 : ((Map<?, ?>) hashMap2).entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new we(status));
            }
        }
    }

    public final void k(ar8 ar8Var) {
        try {
            r(ar8Var, (ev8) this.b);
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void l(ar8 ar8Var, int i, long j) {
        try {
            uu8 uu8Var = (uu8) ((ev8) this.b).g();
            uu8Var.b();
            ev8.p((ev8) uu8Var.b, i);
            ev8 ev8Var = (ev8) uu8Var.a();
            this.b = ev8Var;
            if (j != 0) {
                uu8 uu8Var2 = (uu8) ev8Var.g();
                uu8Var2.b();
                ev8.r((ev8) uu8Var2.b, j);
                ev8Var = (ev8) uu8Var2.a();
            }
            r(ar8Var, ev8Var);
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void m(ar8 ar8Var, long j, boolean z) {
        try {
            oq8 oq8Var = (oq8) ar8Var.g();
            zw8 zw8Var = (zw8) ar8Var.o().g();
            zw8Var.b();
            zx8.n((zx8) zw8Var.b, z);
            oq8Var.b();
            ar8.r((ar8) oq8Var.b, (zx8) zw8Var.a());
            ar8 ar8Var2 = (ar8) oq8Var.a();
            ev8 ev8Var = (ev8) this.b;
            if (j != 0) {
                uu8 uu8Var = (uu8) ev8Var.g();
                uu8Var.b();
                ev8.r((ev8) uu8Var.b, j);
                ev8Var = (ev8) uu8Var.a();
            }
            r(ar8Var2, ev8Var);
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void n(ar8 ar8Var, int i, long j, boolean z) {
        try {
            uu8 uu8Var = (uu8) ((ev8) this.b).g();
            uu8Var.b();
            ev8.p((ev8) uu8Var.b, i);
            this.b = (ev8) uu8Var.a();
            oq8 oq8Var = (oq8) ar8Var.g();
            zw8 zw8Var = (zw8) ar8Var.o().g();
            zw8Var.b();
            zx8.n((zx8) zw8Var.b, z);
            oq8Var.b();
            ar8.r((ar8) oq8Var.b, (zx8) zw8Var.a());
            ar8 ar8Var2 = (ar8) oq8Var.a();
            ev8 ev8Var = (ev8) this.b;
            if (j != 0) {
                uu8 uu8Var2 = (uu8) ev8Var.g();
                uu8Var2.b();
                ev8.r((ev8) uu8Var2.b, j);
                ev8Var = (ev8) uu8Var2.a();
            }
            r(ar8Var2, ev8Var);
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void o(pt8 pt8Var) {
        try {
            fy8 t = oy8.t();
            t.c((ev8) this.b);
            t.b();
            oy8.p((oy8) t.b, pt8Var);
            ((k50) this.c).l((oy8) t.a());
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // b54
    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        hx6 hx6Var = (hx6) this.c;
        l77 i = mw6.i(view, l77Var);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = hx6Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            l77 b = mw6.b(hx6Var.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        ra0 ra0Var;
        switch (this.a) {
            case 7:
                t87 t87Var = (t87) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (t87Var.f) {
                    t87Var.e.remove(taskCompletionSource);
                }
                return;
            case 11:
                ((Map) ((by5) this.c).c).remove((TaskCompletionSource) this.b);
                return;
            default:
                bm7 bm7Var = (bm7) this.b;
                ra0 ra0Var2 = (ra0) this.c;
                eh3 eh3Var = bm7Var.b;
                y03 y03Var = bm7.i;
                if (task.isSuccessful()) {
                    Bundle bundle = (Bundle) task.getResult();
                    boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                    y03Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
                    if (z2) {
                        z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                        Log.i(y03Var.a, y03Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ra0Var2.t)));
                        boolean z3 = !z && ra0Var2.t;
                        if (eh3Var != null || (ra0Var = bm7Var.c) == null) {
                            return;
                        }
                        boolean z4 = ra0Var.r;
                        boolean z5 = ra0Var.p;
                        gh3 gh3Var = new gh3();
                        if (Build.VERSION.SDK_INT >= 30) {
                            gh3Var.b = z3;
                            gh3Var.d = z4;
                            gh3Var.c = z5;
                        }
                        eh3.i(new hh3(gh3Var));
                        Log.i(y03Var.a, y03Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(bm7Var.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                        if (z4) {
                            kn7 kn7Var = bm7Var.e;
                            vy8.h(kn7Var);
                            kl7 kl7Var = new kl7(kn7Var);
                            eh3.b();
                            eh3.c().f = kl7Var;
                            ef9.a(eb9.CAST_TRANSFER_TO_LOCAL_ENABLED);
                            return;
                        }
                        return;
                    }
                }
                z = true;
                Log.i(y03Var.a, y03Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ra0Var2.t)));
                if (z) {
                }
                if (eh3Var != null) {
                    return;
                } else {
                    return;
                }
        }
    }

    public final void p(uz8 uz8Var) {
        try {
            k50 k50Var = (k50) this.c;
            fy8 t = oy8.t();
            t.c((ev8) this.b);
            t.b();
            oy8.r((oy8) t.b, uz8Var);
            k50Var.l((oy8) t.a());
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void q(j09 j09Var) {
        if (j09Var == null) {
            return;
        }
        try {
            fy8 t = oy8.t();
            t.c((ev8) this.b);
            t.b();
            oy8.s((oy8) t.b, j09Var);
            ((k50) this.c).l((oy8) t.a());
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void r(ar8 ar8Var, ev8 ev8Var) {
        if (ar8Var == null) {
            return;
        }
        try {
            fy8 t = oy8.t();
            t.c(ev8Var);
            t.b();
            oy8.n((oy8) t.b, ar8Var);
            ((k50) this.c).l((oy8) t.a());
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // wa6
    public final void reset() {
    }

    public final void s(zr8 zr8Var, ev8 ev8Var) {
        try {
            fy8 t = oy8.t();
            t.c(ev8Var);
            t.b();
            oy8.o((oy8) t.b, zr8Var);
            ((k50) this.c).l((oy8) t.a());
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // wa6
    public final /* synthetic */ ma6 t(int i, int i2, byte[] bArr) {
        return rq5.d(this, bArr, i2);
    }

    @Override // wh7
    public final Object zzp() {
        uf7 uf7Var = (uf7) this.b;
        gf7 gf7Var = (gf7) this.c;
        gf7Var.getClass();
        Map a = uf7.e() && ((Boolean) uf7.c(new k01("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue() ? gf7Var.a() : gf7Var.e;
        if (a == null) {
            synchronized (gf7Var.d) {
                HashMap hashMap = gf7Var.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = gf7Var.a();
                    gf7Var.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(uf7Var.b);
    }

    public /* synthetic */ by5(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public /* synthetic */ by5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ by5(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public by5(by5 by5Var, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 11;
        this.b = taskCompletionSource;
        Objects.requireNonNull(by5Var);
        this.c = by5Var;
    }

    public by5(d47 d47Var) {
        this.a = (byte) 28;
        this.b = d47Var == null ? null : d47Var.b;
    }

    public by5(Context context) {
        this.a = (byte) 2;
        vy8.h(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(2131689565);
    }

    public by5(Context context, ev8 ev8Var) {
        this.a = (byte) 19;
        k50 k50Var = new k50((byte) 7);
        try {
            pn6.b(context);
            k50Var.c = pn6.a().c(w60.e).a("PLAY_BILLING_LIBRARY", new lp1("proto"), new su0((byte) 26));
        } catch (Throwable unused) {
            k50Var.b = true;
        }
        this.c = k50Var;
        this.b = ev8Var;
    }

    @Override // hm5
    public final void b(qg6 qg6Var, zs1 zs1Var, bo6 bo6Var) {
    }

    public by5(nv8 nv8Var) {
        this.a = (byte) 27;
        this.c = new i29();
        this.b = nv8Var;
        dc9.k();
    }

    public by5(k82 k82Var) {
        this.a = (byte) 10;
        this.b = new SparseIntArray();
        vy8.h(k82Var);
        this.c = k82Var;
    }

    public /* synthetic */ by5(byte b, boolean z) {
        this.a = b;
    }

    public by5(j95 j95Var) {
        this.a = (byte) 0;
        ae0 ae0Var = ae0.f;
        this.c = j95Var;
        this.b = ae0Var;
    }

    public by5(hx6 hx6Var) {
        this.a = (byte) 4;
        this.c = hx6Var;
        this.b = new Rect();
    }

    public by5(zn6 zn6Var) {
        this.a = (byte) 3;
        this.c = zn6Var;
        this.b = new cb0(new byte[4], 4);
    }
}
