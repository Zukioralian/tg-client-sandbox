package org.telegram.ui.Opexgram;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class bp0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public final void a(zr zrVar, int i) {
        byte[] bArr;
        long j;
        cr crVar;
        String str;
        cr crVar2;
        int i2;
        va0 c;
        String str2;
        Integer num;
        sk6 sk6Var;
            final bp0 bp0Var = this;
            final zr zrVar2 = zrVar;
        byte[] bArr2 = zrVar2.b;
        ni5 ni5Var = (ni5) bp0Var.f;
        ln6 a = ((uu3) bp0Var.b).a(zrVar2.a);
        long j2 = 0;
        while (true) {
            if (!((Boolean) ni5Var.f(new xb6() { // from class: ks6
                @Override // xb6
                public final Object b() {
                    Boolean bool;
                    zr zrVar3 = zrVar2;
                    bp0 bp0Var2 = bp0Var;
                    switch (0) {
                        case 0:
                            ni5 ni5Var2 = (ni5) bp0Var2.c;
                            SQLiteDatabase a2 = ni5Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = ni5.b(a2, zrVar3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = ni5Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                a2.setTransactionSuccessful();
                                return bool;
                            } finally {
                                a2.endTransaction();
                            }
                        default:
                            ni5 ni5Var3 = (ni5) bp0Var2.c;
                            ni5Var3.getClass();
                            return (Iterable) ni5Var3.c(new a25(ni5Var3, zrVar3, (byte) 13));
                    }
                }
            })).booleanValue()) {
                ni5Var.f(new r10((Object) bp0Var, (Object) zrVar2, j2, (byte) 11));
                return;
            }
            Iterable iterable = (Iterable) ni5Var.f(new xb6() { // from class: ks6
                @Override // xb6
                public final Object b() {
                    Boolean bool;
                    zr zrVar3 = zrVar2;
                    bp0 bp0Var2 = bp0Var;
                    switch (1) {
                        case 0:
                            ni5 ni5Var2 = (ni5) bp0Var2.c;
                            SQLiteDatabase a2 = ni5Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = ni5.b(a2, zrVar3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = ni5Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                a2.setTransactionSuccessful();
                                return bool;
                            } finally {
                                a2.endTransaction();
                            }
                        default:
                            ni5 ni5Var3 = (ni5) bp0Var2.c;
                            ni5Var3.getClass();
                            return (Iterable) ni5Var3.c(new a25(ni5Var3, zrVar3, (byte) 13));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                yt8.a(zrVar2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                crVar2 = new cr(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((rr) it.next()).c);
                }
                if (bArr2 != null) {
                    final ni5 ni5Var2 = (ni5) bp0Var.i;
                    Objects.requireNonNull(ni5Var2);
                    ju0 ju0Var = (ju0) ni5Var.f(new xb6() { // from class: js6
                        @Override // xb6
                        public final Object b() {
                            SQLiteDatabase a2;
                            byte b3 = 0;
                            ni5 ni5Var3 = ni5Var2;
                            switch (b3) {
                                case 0:
                                    ni5Var3.getClass();
                                    int i3 = ju0.e;
                                    ir5 ir5Var = new ir5((byte) 8, false);
                                    ir5Var.c = null;
                                    ir5Var.d = new ArrayList();
                                    ir5Var.e = null;
                                    ir5Var.b = "";
                                    HashMap hashMap = new HashMap();
                                    a2 = ni5Var3.a();
                                    a2.beginTransaction();
                                    try {
                                        ju0 ju0Var2 = (ju0) ni5.h(a2.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new pi1((Object) ni5Var3, (Object) hashMap, (Object) ir5Var, (byte) 25));
                                        a2.setTransactionSuccessful();
                                        return ju0Var2;
                                    } finally {
                                    }
                                default:
                                    long f = ni5Var3.b.f() - ni5Var3.d.d;
                                    a2 = ni5Var3.a();
                                    a2.beginTransaction();
                                    try {
                                        String[] strArr = {String.valueOf(f)};
                                        Cursor rawQuery = a2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                                        while (rawQuery.moveToNext()) {
                                            try {
                                                ni5Var3.e(rawQuery.getInt(0), r03.MESSAGE_TOO_OLD, rawQuery.getString(1));
                                            } catch (Throwable th) {
                                                rawQuery.close();
                                                throw th;
                                            }
                                        }
                                        rawQuery.close();
                                        int delete = a2.delete("events", "timestamp_ms < ?", strArr);
                                        a2.setTransactionSuccessful();
                                        a2.endTransaction();
                                        return Integer.valueOf(delete);
                                    } finally {
                                    }
                            }
                        }
                    });
                    ag agVar = new ag();
                    agVar.f = new HashMap();
                    agVar.d = Long.valueOf(((pu0) bp0Var.g).f());
                    agVar.e = Long.valueOf(((pu0) bp0Var.h).f());
                    agVar.a = "GDT_CLIENT_METRICS";
                    lp1 lp1Var = new lp1("proto");
                    ju0Var.getClass();
                    x45 x45Var = q45.a;
                    x45Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            writeMetrics(x45Var, ju0Var, byteArrayOutputStream);
                        } catch (IOException unused) {
                        }
                    agVar.c = new hp1(lp1Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((wa0) a).a(agVar.d()));
                }
                wa0 wa0Var = (wa0) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    hr hrVar = (hr) obj;
                    String str3 = hrVar.a;
                    if (hashMap.containsKey(str3)) {
                        ((List) hashMap.get(str3)).add(hrVar);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(hrVar);
                        hashMap.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                    for (Object entryObject : hashMap.entrySet()) {
                        Map.Entry entry = (Map.Entry) entryObject;
                    hr hrVar2 = (hr) ((List) entry.getValue()).get(0);
                    d65 d65Var = d65.a;
                    long f = wa0Var.f.f();
                    long f2 = wa0Var.e.f();
                    er erVar = new er(new br(Integer.valueOf(hrVar2.b("sdk-version")), hrVar2.a("model"), hrVar2.a("hardware"), hrVar2.a("device"), hrVar2.a("product"), hrVar2.a("os-uild"), hrVar2.a("manufacturer"), hrVar2.a("fingerprint"), hrVar2.a("locale"), hrVar2.a("country"), hrVar2.a("mcc_mnc"), hrVar2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object hrObject : (List) entry.getValue()) {
                        hr hrVar3 = (hr) hrObject;
                        hp1 hp1Var = hrVar3.c;
                        byte[] bArr3 = bArr2;
                        lp1 lp1Var2 = hp1Var.a;
                        byte[] bArr4 = hp1Var.b;
                        long j3 = j2;
                        if (lp1Var2.equals(new lp1("proto"))) {
                            sk6Var = new sk6();
                            sk6Var.d = bArr4;
                        } else if (lp1Var2.equals(new lp1("json"))) {
                            String str4 = new String(bArr4, Charset.forName("UTF-8"));
                            sk6 sk6Var2 = new sk6();
                            sk6Var2.e = str4;
                            sk6Var = sk6Var2;
                        } else {
                            String c2 = yt8.c("CctTransportBackend");
                            if (Log.isLoggable(c2, 5)) {
                                Log.w(c2, "Received event of unsupported encoding " + lp1Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                            continue;
                        }
                        sk6Var.a = Long.valueOf(hrVar3.d);
                        sk6Var.c = Long.valueOf(hrVar3.e);
                        String str5 = (String) hrVar3.f.get("tz-offset");
                        sk6Var.f = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        sk6Var.h = new qr((tz3) tz3.a.get(hrVar3.b("net-type")), (sz3) sz3.a.get(hrVar3.b("mobile-subtype")));
                        Integer num2 = hrVar3.b;
                        if (num2 != null) {
                            sk6Var.b = num2;
                        }
                        String str6 = ((Long) sk6Var.a) == null ? " eventTimeMs" : "";
                        if (((Long) sk6Var.c) == null) {
                            str6 = str6.concat(" eventUptimeMs");
                        }
                        if (((Long) sk6Var.f) == null) {
                            str6 = str6.concat(" timezoneOffsetSeconds");
                        }
                        if (!str6.isEmpty()) {
                            le6.f("Missing required properties:".concat(str6));
                            return;
                        } else {
                            arrayList4.add(new nr(((Long) sk6Var.a).longValue(), (Integer) sk6Var.b, ((Long) sk6Var.c).longValue(), (byte[]) sk6Var.d, (String) sk6Var.e, ((Long) sk6Var.f).longValue(), (qr) sk6Var.h));
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                    }
                    arrayList3.add(new or(f, f2, erVar, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                dr drVar = new dr(arrayList3);
                URL url = wa0Var.d;
                boolean invalidUrl = false;
                if (bArr != null) {
                    try {
                        w60 a2 = w60.a(bArr);
                        str = a2.b;
                        if (str == null) {
                            str = null;
                        }
                        url = wa0.b(a2.a);
                    } catch (IllegalArgumentException unused3) {
                        crVar = new cr(3, -1L);
                        invalidUrl = true;
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (invalidUrl) {
                    crVar2 = crVar;
                } else {
                try {
                    byte b3 = 9;
                    di diVar = new di(url, drVar, str, b3);
                    d10 d10Var = new d10(wa0Var, (byte) 12);
                    int i4 = 5;
                    do {
                        c = request(d10Var, diVar);
                        URL url2 = (URL) c.c;
                        if (url2 != null) {
                            yt8.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            diVar = new di(url2, (dr) diVar.c, (String) diVar.d, b3);
                        } else {
                            diVar = null;
                        }
                        if (diVar == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = c.a;
                    if (i5 == 200) {
                        crVar2 = new cr(1, c.b);
                    } else {
                        crVar = (i5 >= 500 || i5 == 404) ? new cr(2, -1L) : i5 == 400 ? new cr(4, -1L) : new cr(3, -1L);
                        crVar2 = crVar;
                    }
                } catch (IOException e) {
                    yt8.b("CctTransportBackend", "Could not make request to the backend", e);
                    i2 = 2;
                    crVar2 = new cr(2, -1L);
                }
                }
            }
            i2 = 2;
            int i6 = crVar2.a;
            if (i6 == i2) {
                ni5Var.f(new tb(this, iterable, zrVar, j, (byte) 10));
                ((di) this.d).U(zrVar, i + 1, true);
                return;
            }
            j2 = j;
            ni5Var.f(new or6(bp0Var, iterable, (byte) 1));
            if (i6 == 1) {
                j2 = Math.max(j2, crVar2.b);
                if (bArr != null) {
                    ni5Var.f(new o76(bp0Var, (byte) 15));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str7 = ((rr) it2.next()).c.a;
                    if (hashMap2.containsKey(str7)) {
                        hashMap2.put(str7, Integer.valueOf(((Integer) hashMap2.get(str7)).intValue() + 1));
                    } else {
                        hashMap2.put(str7, 1);
                    }
                }
                ni5Var.f(new or6(bp0Var, hashMap2, (byte) 2));
            }
            bArr2 = bArr;
        }
    }

    private static void writeMetrics(x45 encoder, ju0 metrics, ByteArrayOutputStream output) throws IOException {
        encoder.b(metrics, output);
    }

    private static va0 request(d10 requester, di request) throws IOException {
        return requester.c(request);
    }
}
