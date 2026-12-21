package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public final /* synthetic */ class m50 implements f42 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m50(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:234:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06d6  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.text.Spannable, android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r30v2 */
    @Override // f42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        CharSequence charSequence;
        Bitmap bitmap;
        String str;
        float f;
        int i;
        String str2;
        float f2;
        int i2;
        String str3;
        int i3;
        int i4;
        int i5;
        gb5 f3;
        gb5 a;
        byte b = 18;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                return ((xs1) obj).getUnderlyingImplementation().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                CharSequence charSequence2 = bundle.getCharSequence(m61.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(m61.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(d71.a);
                            int i8 = bundle2.getInt(d71.b);
                            int i9 = bundle2.getInt(d71.c);
                            int i10 = bundle2.getInt(d71.d, -1);
                            Bundle bundle3 = bundle2.getBundle(d71.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(hi5.c);
                                string.getClass();
                                charSequence2.setSpan(new hi5(string, bundle3.getInt(hi5.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new he6(bundle3.getInt(he6.d), bundle3.getInt(he6.e), bundle3.getInt(he6.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new ng2(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(uz6.b);
                                string2.getClass();
                                charSequence2.setSpan(new uz6(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(m61.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(m61.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(m61.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(m61.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        str = m61.y;
                        if (bundle.containsKey(str)) {
                            String str4 = m61.z;
                            if (bundle.containsKey(str4)) {
                                f = bundle.getFloat(str);
                                i = bundle.getInt(str4);
                                String str5 = m61.A;
                                int i11 = bundle.containsKey(str5) ? bundle.getInt(str5) : Integer.MIN_VALUE;
                                String str6 = m61.B;
                                float f4 = bundle.containsKey(str6) ? bundle.getFloat(str6) : -3.4028235E38f;
                                String str7 = m61.C;
                                int i12 = bundle.containsKey(str7) ? bundle.getInt(str7) : Integer.MIN_VALUE;
                                str2 = m61.E;
                                if (bundle.containsKey(str2)) {
                                    String str8 = m61.D;
                                    if (bundle.containsKey(str8)) {
                                        f2 = bundle.getFloat(str2);
                                        i2 = bundle.getInt(str8);
                                        String str9 = m61.F;
                                        float f5 = !bundle.containsKey(str9) ? bundle.getFloat(str9) : -3.4028235E38f;
                                        String str10 = m61.G;
                                        float f6 = bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        str3 = m61.H;
                                        if (bundle.containsKey(str3)) {
                                            i3 = -16777216;
                                            b2 = 0;
                                        } else {
                                            i3 = bundle.getInt(str3);
                                        }
                                        int i13 = i3;
                                        int r30 = bundle.getBoolean(m61.I, false) ? 0 : b2;
                                        String str11 = m61.J;
                                        int i14 = bundle.containsKey(str11) ? bundle.getInt(str11) : Integer.MIN_VALUE;
                                        String str12 = m61.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = m61.L;
                                        return new m61(charSequence, alignment2, alignment4, bitmap, f, i, i11, f4, i12, i2, f2, f5, f6, r30, i13, i14, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str92 = m61.F;
                                if (!bundle.containsKey(str92)) {
                                }
                                String str102 = m61.G;
                                float f62 = bundle.containsKey(str102) ? bundle.getFloat(str102) : -3.4028235E38f;
                                str3 = m61.H;
                                if (bundle.containsKey(str3)) {
                                }
                                int i132 = i3;
                                if (bundle.getBoolean(m61.I, false)) {
                                }
                                String str112 = m61.J;
                                int i142 = bundle.containsKey(str112) ? bundle.getInt(str112) : Integer.MIN_VALUE;
                                String str122 = m61.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = m61.L;
                                return new m61(charSequence, alignment2, alignment4, bitmap, f, i, i11, f4, i12, i2, f2, f5, f62, r30, i132, i142, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str52 = m61.A;
                        if (bundle.containsKey(str52)) {
                        }
                        String str62 = m61.B;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = m61.C;
                        if (bundle.containsKey(str72)) {
                        }
                        str2 = m61.E;
                        if (bundle.containsKey(str2)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str922 = m61.F;
                        if (!bundle.containsKey(str922)) {
                        }
                        String str1022 = m61.G;
                        float f622 = bundle.containsKey(str1022) ? bundle.getFloat(str1022) : -3.4028235E38f;
                        str3 = m61.H;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1322 = i3;
                        if (bundle.getBoolean(m61.I, false)) {
                        }
                        String str1122 = m61.J;
                        int i1422 = bundle.containsKey(str1122) ? bundle.getInt(str1122) : Integer.MIN_VALUE;
                        String str1222 = m61.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = m61.L;
                        return new m61(charSequence, alignment2, alignment4, bitmap, f, i, i11, f4, i12, i2, f2, f5, f622, r30, i1322, i1422, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                str = m61.y;
                if (bundle.containsKey(str)) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str522 = m61.A;
                if (bundle.containsKey(str522)) {
                }
                String str622 = m61.B;
                if (bundle.containsKey(str622)) {
                }
                String str722 = m61.C;
                if (bundle.containsKey(str722)) {
                }
                str2 = m61.E;
                if (bundle.containsKey(str2)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str9222 = m61.F;
                if (!bundle.containsKey(str9222)) {
                }
                String str10222 = m61.G;
                float f6222 = bundle.containsKey(str10222) ? bundle.getFloat(str10222) : -3.4028235E38f;
                str3 = m61.H;
                if (bundle.containsKey(str3)) {
                }
                int i13222 = i3;
                if (bundle.getBoolean(m61.I, false)) {
                }
                String str11222 = m61.J;
                int i14222 = bundle.containsKey(str11222) ? bundle.getInt(str11222) : Integer.MIN_VALUE;
                String str12222 = m61.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = m61.L;
                return new m61(charSequence, alignment2, alignment4, bitmap, f, i, i11, f4, i12, i2, f2, f5, f6222, r30, i13222, i14222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((m61) obj).r);
            case 3:
                long j = ((p61) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return sj2.u(Integer.valueOf(((ht0) obj).a));
            case 5:
                cm6 cm6Var = (cm6) obj;
                cm6Var.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = cm6.e;
                gb5 gb5Var = cm6Var.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(gb5Var.d);
                qj2 listIterator = gb5Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((bm6) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new xa1((qu0) obj);
            case 7:
                cr2 cr2Var = (cr2) obj;
                return cr2Var.a + ": " + cr2Var.b;
            case 8:
                jg2 jg2Var = (jg2) obj;
                jg2Var.b();
                return sj2.q(ut8.b(jg2Var.U.b, new m50(b)));
            case 9:
                b96 b96Var = (b96) obj;
                b96Var.getClass();
                Bundle bundle5 = new Bundle();
                int i15 = b96Var.a;
                if (i15 != 0) {
                    bundle5.putInt(b96.d, i15);
                }
                int i16 = b96Var.b;
                if (i16 != 0) {
                    bundle5.putInt(b96.e, i16);
                }
                int i17 = b96Var.c;
                if (i17 != 0) {
                    bundle5.putInt(b96.f, i17);
                }
                return bundle5;
            case 10:
                yd3 yd3Var = (yd3) obj;
                yd3Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(yd3.h, yd3Var.a);
                String str15 = yd3Var.b;
                if (str15 != null) {
                    bundle6.putString(yd3.i, str15);
                }
                String str16 = yd3Var.c;
                if (str16 != null) {
                    bundle6.putString(yd3.j, str16);
                }
                int i18 = yd3Var.d;
                if (i18 != 0) {
                    bundle6.putInt(yd3.k, i18);
                }
                int i19 = yd3Var.e;
                if (i19 != 0) {
                    bundle6.putInt(yd3.l, i19);
                }
                String str17 = yd3Var.f;
                if (str17 != null) {
                    bundle6.putString(yd3.m, str17);
                }
                String str18 = yd3Var.g;
                if (str18 != null) {
                    bundle6.putString(yd3.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(yd3.h);
                uri.getClass();
                String string3 = bundle7.getString(yd3.i);
                String string4 = bundle7.getString(yd3.j);
                int i20 = bundle7.getInt(yd3.k, 0);
                int i21 = bundle7.getInt(yd3.l, 0);
                String string5 = bundle7.getString(yd3.m);
                String string6 = bundle7.getString(yd3.n);
                xd3 xd3Var = new xd3();
                xd3Var.a = uri;
                xd3Var.b = ev3.n(string3);
                xd3Var.c = string4;
                xd3Var.d = i20;
                xd3Var.e = i21;
                xd3Var.f = string5;
                xd3Var.g = string6;
                return new yd3(xd3Var);
            case 12:
                String str19 = (String) obj;
                zd0 zd0Var = ol3.g;
                zd0Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (zd0Var.b(str19.charAt(length))) {
                            length--;
                        } else {
                            b2 = 0;
                        }
                    }
                }
                if (b2 != 0 && !str19.isEmpty()) {
                    return str19;
                }
                StringBuilder sb = new StringBuilder(str19.length() + 16);
                sb.append('\"');
                while (r6 < str19.length()) {
                    char charAt = str19.charAt(r6);
                    if (charAt == '\r' || charAt == '\\' || charAt == '\"') {
                        sb.append('\\');
                    }
                    sb.append(charAt);
                    r6++;
                }
                sb.append('\"');
                return sb.toString();
            case 13:
                Collection collection = (Collection) obj;
                int i22 = ck2.d;
                if (collection instanceof ck2) {
                    return (ck2) collection;
                }
                boolean z = collection instanceof ck2;
                if (z) {
                    mb5 mb5Var = (mb5) ((ck2) collection);
                    bk2 bk2Var = mb5Var.h;
                    if (bk2Var == null) {
                        bk2Var = new bk2(mb5Var, b2);
                        mb5Var.h = bk2Var;
                    }
                    i4 = bk2Var.size();
                } else {
                    i4 = 11;
                }
                ak2 ak2Var = new ak2();
                ak2Var.b = false;
                i44 i44Var = new i44();
                i44Var.d(i4);
                ak2Var.a = i44Var;
                if (z) {
                    ck2 ck2Var = (ck2) collection;
                    i44 i44Var2 = ck2Var instanceof mb5 ? ((mb5) ck2Var).e : null;
                    if (i44Var2 != null) {
                        i44Var.a(Math.max(i44Var.c, i44Var2.c));
                        if (i44Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                wy8.j(i5, i44Var2.c);
                                Object obj3 = i44Var2.a[i5];
                                wy8.j(i5, i44Var2.c);
                                ak2Var.c(i44Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= i44Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        ek2 o = ck2Var.o();
                        i44 i44Var3 = ak2Var.a;
                        i44Var3.a(Math.max(i44Var3.c, o.size()));
                        for (h44 h44Var : ck2Var.o()) {
                            ak2Var.c(h44Var.a(), h44Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ak2Var.a(it.next());
                    }
                }
                Objects.requireNonNull(ak2Var.a);
                if (ak2Var.a.c == 0) {
                    return mb5.l;
                }
                ak2Var.b = true;
                return new mb5(ak2Var.a);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return Long.valueOf(((p61) obj).b);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return Long.valueOf(((p61) obj).c);
            case 16:
                return sj2.q(ut8.b(((re3) obj).r().b, new m50(b)));
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                Bundle bundle8 = (Bundle) obj;
                t02 t02Var = t02.Z;
                s02 s02Var = new s02();
                if (bundle8 != null) {
                    ClassLoader classLoader = b50.class.getClassLoader();
                    String str20 = et6.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(t02.a0);
                String str21 = t02Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                s02Var.a = string7;
                String string8 = bundle8.getString(t02.b0);
                String str22 = t02Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                s02Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(t02.F0);
                if (parcelableArrayList2 == null) {
                    qj2 qj2Var = sj2.b;
                    f3 = gb5.e;
                } else {
                    pj2 p = sj2.p();
                    for (int i23 = 0; i23 < parcelableArrayList2.size(); i23++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i23);
                        bundle9.getClass();
                        String string9 = bundle9.getString(cr2.c);
                        String string10 = bundle9.getString(cr2.d);
                        string10.getClass();
                        p.c(new cr2(string9, string10));
                    }
                    f3 = p.f();
                }
                s02Var.c = sj2.q(f3);
                String string11 = bundle8.getString(t02.c0);
                String str23 = t02Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                s02Var.d = string11;
                s02Var.e = bundle8.getInt(t02.d0, t02Var.e);
                s02Var.f = bundle8.getInt(t02.e0, t02Var.f);
                s02Var.g = bundle8.getFloat(t02.O0, t02Var.g);
                s02Var.h = bundle8.getInt(t02.G0, t02Var.h);
                s02Var.i = bundle8.getInt(t02.f0, t02Var.i);
                s02Var.j = bundle8.getInt(t02.g0, t02Var.j);
                String string12 = bundle8.getString(t02.h0);
                String str24 = t02Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                s02Var.k = string12;
                String string13 = bundle8.getString(t02.K0);
                String str25 = t02Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                s02Var.m = string13;
                String string14 = bundle8.getString(t02.i0);
                String str26 = t02Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                s02Var.r = ev3.n(string14);
                String string15 = bundle8.getString(t02.j0);
                String str27 = t02Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                s02Var.s = ev3.n(string15);
                s02Var.t = bundle8.getInt(t02.k0, t02Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(t02.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(t02.q0, t02Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        s02Var.v = arrayList2;
                        s02Var.w = (bl1) bundle8.getParcelable(t02.m0);
                        s02Var.x = bundle8.getLong(t02.n0, t02Var.y);
                        s02Var.z = bundle8.getInt(t02.o0, t02Var.A);
                        s02Var.A = bundle8.getInt(t02.p0, t02Var.B);
                        s02Var.B = bundle8.getInt(t02.N0, t02Var.C);
                        s02Var.C = bundle8.getInt(t02.I0, t02Var.D);
                        s02Var.D = bundle8.getInt(t02.J0, t02Var.E);
                        s02Var.a(f8);
                        s02Var.F = bundle8.getInt(t02.r0, t02Var.G);
                        s02Var.G = bundle8.getBoolean(t02.M0, t02Var.H);
                        s02Var.H = bundle8.getFloat(t02.s0, t02Var.I);
                        s02Var.I = bundle8.getByteArray(t02.t0);
                        s02Var.J = bundle8.getInt(t02.u0, t02Var.K);
                        s02Var.L = bundle8.getInt(t02.H0, t02Var.M);
                        Bundle bundle10 = bundle8.getBundle(t02.v0);
                        if (bundle10 != null) {
                            s02Var.K = new xv0(bundle10.getInt(xv0.i, -1), bundle10.getInt(xv0.j, -1), bundle10.getInt(xv0.k, -1), bundle10.getByteArray(xv0.l), bundle10.getInt(xv0.m, -1), bundle10.getInt(xv0.n, -1));
                        }
                        s02Var.M = bundle8.getInt(t02.w0, t02Var.N);
                        s02Var.N = bundle8.getInt(t02.L0, t02Var.O);
                        s02Var.O = bundle8.getInt(t02.x0, t02Var.P);
                        s02Var.P = bundle8.getInt(t02.y0, t02Var.Q);
                        s02Var.Q = bundle8.getInt(t02.z0, t02Var.R);
                        s02Var.R = bundle8.getInt(t02.A0, t02Var.S);
                        s02Var.S = bundle8.getInt(t02.B0, t02Var.T);
                        s02Var.U = bundle8.getInt(t02.D0, t02Var.V);
                        s02Var.V = bundle8.getInt(t02.E0, t02Var.W);
                        s02Var.W = bundle8.getInt(t02.C0, t02Var.X);
                        return new t02(s02Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return Integer.valueOf(((bm6) obj).c);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(hm6.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(bm6.f);
                if (parcelableArrayList3 == null) {
                    qj2 qj2Var2 = sj2.b;
                    a = gb5.e;
                } else {
                    a = b50.a(new m50((byte) 17), parcelableArrayList3);
                }
                bm6 bm6Var = new bm6(bundle12.getString(bm6.g, ""), (t02[]) a.toArray(new t02[0]));
                int[] intArray = bundle11.getIntArray(hm6.d);
                intArray.getClass();
                return new hm6(bm6Var, wr8.a(intArray));
            default:
                mm6 mm6Var = (mm6) obj;
                mm6Var.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(mm6.f, mm6Var.b.c());
                bundle13.putIntArray(mm6.g, mm6Var.d);
                bundle13.putBooleanArray(mm6.h, mm6Var.e);
                bundle13.putBoolean(mm6.i, mm6Var.c);
                return bundle13;
        }
    }
}
