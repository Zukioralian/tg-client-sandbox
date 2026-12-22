package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Bundle;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class zd3 {
    public static final zd3 g = new md3().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final ud3 b;
    public final td3 c;
    public final he3 d;
    public final pd3 e;
    public final vd3 f;

    public zd3(String str, pd3 pd3Var, ud3 ud3Var, td3 td3Var, he3 he3Var, vd3 vd3Var) {
        this.a = str;
        this.b = ud3Var;
        this.c = td3Var;
        this.d = he3Var;
        this.e = pd3Var;
        this.f = vd3Var;
    }

    public static zd3 a(int i2, Bundle bundle) {
        td3 td3Var;
        pd3 pd3Var;
        vd3 vd3Var;
        Map a;
        rd3 rd3Var;
        ld3 ld3Var;
        gb5 f;
        gb5 a2;
        ud3 ud3Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            td3Var = td3.f;
        } else {
            sd3 sd3Var = new sd3();
            String str = td3.g;
            td3 td3Var2 = td3.f;
            sd3Var.a = bundle2.getLong(str, td3Var2.a);
            sd3Var.b = bundle2.getLong(td3.h, td3Var2.b);
            sd3Var.c = bundle2.getLong(td3.i, td3Var2.c);
            sd3Var.d = bundle2.getFloat(td3.j, td3Var2.d);
            sd3Var.e = bundle2.getFloat(td3.k, td3Var2.e);
            td3Var = new td3(sd3Var);
        }
        td3 td3Var3 = td3Var;
        Bundle bundle3 = bundle.getBundle(j);
        he3 b = bundle3 == null ? he3.M : he3.b(i2, bundle3);
        Bundle bundle4 = bundle.getBundle(k);
        boolean z = false;
        if (bundle4 == null) {
            pd3Var = pd3.r;
        } else {
            nd3 nd3Var = new nd3();
            String str2 = od3.j;
            od3 od3Var = od3.i;
            long j2 = od3Var.a;
            long j3 = od3Var.d;
            long j4 = od3Var.b;
            long T = et6.T(bundle4.getLong(str2, j2));
            boolean z2 = true;
            wy8.g(T >= 0);
            nd3Var.a = T;
            long T2 = et6.T(bundle4.getLong(od3.k, od3Var.c));
            wy8.g(T2 == Long.MIN_VALUE || T2 >= 0);
            nd3Var.b = T2;
            nd3Var.c = bundle4.getBoolean(od3.l, od3Var.e);
            nd3Var.d = bundle4.getBoolean(od3.m, od3Var.f);
            nd3Var.e = bundle4.getBoolean(od3.n, od3Var.g);
            nd3Var.f = bundle4.getBoolean(od3.q, od3Var.h);
            long j5 = bundle4.getLong(od3.o, j4);
            if (j5 != j4) {
                wy8.g(j5 >= 0);
                nd3Var.a = j5;
            }
            long j6 = bundle4.getLong(od3.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z2 = false;
                }
                wy8.g(z2);
                nd3Var.b = j6;
            }
            pd3Var = new pd3(nd3Var);
        }
        pd3 pd3Var2 = pd3Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            vd3Var = vd3.d;
        } else {
            di diVar = new di((byte) 27, z);
            diVar.b = (Uri) bundle5.getParcelable(vd3.e);
            diVar.c = bundle5.getString(vd3.f);
            diVar.d = et6.o(bundle5.getBundle(vd3.g));
            vd3Var = new vd3(diVar);
        }
        vd3 vd3Var2 = vd3Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            ud3Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(ud3.k);
            if (bundle7 == null) {
                rd3Var = null;
            } else {
                String string2 = bundle7.getString(rd3.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(rd3.j);
                String str3 = rd3.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    a = lb5.h;
                } else {
                    HashMap hashMap = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str4 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str4);
                            if (string3 != null) {
                                hashMap.put(str4, string3);
                            }
                        }
                    }
                    a = wj2.a(hashMap);
                }
                boolean z3 = bundle7.getBoolean(rd3.l, false);
                boolean z4 = bundle7.getBoolean(rd3.m, false);
                boolean z5 = bundle7.getBoolean(rd3.n, false);
                String str5 = rd3.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                sj2 q = sj2.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(rd3.p);
                qd3 qd3Var = new qd3();
                qd3Var.a = fromString;
                qd3Var.b = uri;
                qd3Var.c = wj2.a(a);
                qd3Var.d = z3;
                qd3Var.f = z5;
                qd3Var.e = z4;
                qd3Var.g = sj2.q(q);
                qd3Var.h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                rd3Var = new rd3(qd3Var);
            }
            Bundle bundle10 = bundle6.getBundle(ud3.l);
            if (bundle10 == null) {
                ld3Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(ld3.b);
                uri2.getClass();
                dq0 dq0Var = new dq0(uri2, null);
                ld3Var = new ld3(dq0Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(ud3.m);
            if (parcelableArrayList == null) {
                qj2 qj2Var = sj2.b;
                f = gb5.e;
            } else {
                pj2 p = sj2.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new b96(bundle11.getInt(b96.d, 0), bundle11.getInt(b96.e, 0), bundle11.getInt(b96.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            gb5 gb5Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(ud3.o);
            if (parcelableArrayList2 == null) {
                qj2 qj2Var2 = sj2.b;
                a2 = gb5.e;
            } else {
                a2 = b50.a(new m50((byte) 11), parcelableArrayList2);
            }
            gb5 gb5Var2 = a2;
            long j7 = bundle6.getLong(ud3.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(ud3.i);
            uri3.getClass();
            ud3Var = new ud3(uri3, bundle6.getString(ud3.j), rd3Var, ld3Var, gb5Var, bundle6.getString(ud3.n), gb5Var2, j7);
        }
        return new zd3(string, pd3Var2, ud3Var, td3Var3, b, vd3Var2);
    }

    public final Bundle b(int i2, boolean z) {
        ud3 ud3Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        td3 td3Var = td3.f;
        td3 td3Var2 = this.c;
        if (!td3Var2.equals(td3Var)) {
            bundle.putBundle(i, td3Var2.b());
        }
        he3 he3Var = he3.M;
        he3 he3Var2 = this.d;
        if (!he3Var2.equals(he3Var)) {
            bundle.putBundle(j, he3Var2.c(i2));
        }
        od3 od3Var = od3.i;
        pd3 pd3Var = this.e;
        if (!pd3Var.equals(od3Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = pd3Var.a;
            if (j2 != od3Var.a) {
                bundle2.putLong(od3.j, j2);
            }
            long j3 = pd3Var.c;
            if (j3 != od3Var.c) {
                bundle2.putLong(od3.k, j3);
            }
            long j4 = pd3Var.b;
            if (j4 != od3Var.b) {
                bundle2.putLong(od3.o, j4);
            }
            long j5 = pd3Var.d;
            if (j5 != od3Var.d) {
                bundle2.putLong(od3.p, j5);
            }
            boolean z2 = pd3Var.e;
            if (z2 != od3Var.e) {
                bundle2.putBoolean(od3.l, z2);
            }
            boolean z3 = pd3Var.f;
            if (z3 != od3Var.f) {
                bundle2.putBoolean(od3.m, z3);
            }
            boolean z4 = pd3Var.g;
            if (z4 != od3Var.g) {
                bundle2.putBoolean(od3.n, z4);
            }
            boolean z5 = pd3Var.h;
            if (z5 != od3Var.h) {
                bundle2.putBoolean(od3.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        vd3 vd3Var = vd3.d;
        vd3 vd3Var2 = this.f;
        if (!vd3Var2.equals(vd3Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = vd3Var2.a;
            if (uri != null) {
                bundle3.putParcelable(vd3.e, uri);
            }
            String str2 = vd3Var2.b;
            if (str2 != null) {
                bundle3.putString(vd3.f, str2);
            }
            Bundle bundle4 = vd3Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(vd3.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (ud3Var = this.b) != null) {
            sj2 sj2Var = ud3Var.g;
            List list = ud3Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(ud3.i, ud3Var.a);
            String str3 = ud3Var.b;
            if (str3 != null) {
                bundle5.putString(ud3.j, str3);
            }
            rd3 rd3Var = ud3Var.c;
            if (rd3Var != null) {
                String str4 = ud3.k;
                sj2 sj2Var2 = rd3Var.g;
                wj2 wj2Var = rd3Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(rd3.i, rd3Var.a.toString());
                Uri uri2 = rd3Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(rd3.j, uri2);
                }
                if (!wj2Var.isEmpty()) {
                    String str5 = rd3.k;
                    Bundle bundle7 = new Bundle();
                    for (Object item : ((Map) wj2Var).entrySet()) {
                        Map.Entry entry = (Map.Entry) item;
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = rd3Var.d;
                if (z6) {
                    bundle6.putBoolean(rd3.l, z6);
                }
                boolean z7 = rd3Var.e;
                if (z7) {
                    bundle6.putBoolean(rd3.m, z7);
                }
                boolean z8 = rd3Var.f;
                if (z8) {
                    bundle6.putBoolean(rd3.n, z8);
                }
                if (!sj2Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(rd3.o, new ArrayList<>(sj2Var2));
                }
                byte[] bArr = rd3Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(rd3.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            ld3 ld3Var = ud3Var.d;
            if (ld3Var != null) {
                String str6 = ud3.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(ld3.b, ld3Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(ud3.m, b50.g(list, new m50((byte) 9)));
            }
            String str7 = ud3Var.f;
            if (str7 != null) {
                bundle5.putString(ud3.n, str7);
            }
            if (!sj2Var.isEmpty()) {
                bundle5.putParcelableArrayList(ud3.o, b50.g(sj2Var, new m50((byte) 10)));
            }
            long j6 = ud3Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(ud3.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd3)) {
            return false;
        }
        zd3 zd3Var = (zd3) obj;
        return Objects.equals(this.a, zd3Var.a) && this.e.equals(zd3Var.e) && Objects.equals(this.b, zd3Var.b) && this.c.equals(zd3Var.c) && Objects.equals(this.d, zd3Var.d) && Objects.equals(this.f, zd3Var.f);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        ud3 ud3Var = this.b;
        return this.f.hashCode() + ((this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((hashCode + (ud3Var != null ? ud3Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
