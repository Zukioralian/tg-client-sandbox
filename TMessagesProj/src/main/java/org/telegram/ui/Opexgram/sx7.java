package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import org.telegram.tgnet.ConnectionsManager;

public final /* synthetic */ class sx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sx7(so9 so9Var) {
        this.a = (byte) 5;
        lf9 lf9Var = lf9.UNKNOWN_EVENT;
        this.b = so9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        double d = 75.0d;
        int i = 3;
        i2 i2Var = null;
        long j = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                List list = ((gy7) obj).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 1:
                x19 x19Var = (x19) obj;
                g69 g69Var = x19Var.g;
                if (g69Var != null) {
                    x19Var.a.a((ud9) x19Var.c.b(g69Var).a(), 223);
                }
                x19Var.e();
                return;
            case 2:
                ef9 ef9Var = (ef9) obj;
                HashSet hashSet = ef9Var.f;
                SharedPreferences sharedPreferences = ef9Var.b;
                HashSet hashSet2 = ef9Var.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = ef9Var.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    ef9.i.b("Upload the feature usage report.", new Object[0]);
                    bd9 l = ed9.l();
                    String str = ef9.j;
                    l.c();
                    ed9.n((ed9) l.b, str);
                    String str2 = ef9Var.c;
                    l.c();
                    ed9.m((ed9) l.b, str2);
                    ed9 ed9Var = (ed9) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    ic9 l2 = lc9.l();
                    l2.c();
                    lc9.n((lc9) l2.b, arrayList);
                    l2.c();
                    lc9.m((lc9) l2.b, ed9Var);
                    lc9 lc9Var = (lc9) l2.a();
                    sd9 m = ud9.m();
                    m.c();
                    ud9.s((ud9) m.b, lc9Var);
                    ef9Var.a.a((ud9) m.a(), 243);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((eb9) it.next()).a);
                            String j4 = yz4.j("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(j4)) {
                                j4 = yz4.j("feature_usage_timestamp_detected_feature_", num);
                            }
                            String j5 = yz4.j("feature_usage_timestamp_reported_feature_", num);
                            if (!TextUtils.equals(j4, j5)) {
                                long j6 = j;
                                long j7 = sharedPreferences.getLong(j4, j6);
                                edit.remove(j4);
                                if (j7 != j6) {
                                    edit.putLong(j5, j7);
                                }
                                j = j6;
                            }
                        }
                    }
                    ef9Var.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 3:
                vd9 vd9Var = (vd9) obj;
                HashMap hashMap = vd9Var.j;
                x29 x29Var = x29.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                yg7 yg7Var = (yg7) hashMap.get(x29Var);
                if (yg7Var != null) {
                    yg7 yg7Var2 = yg7Var;
                    ue7 ue7Var = yg7Var2.a;
                    if (ue7Var == null) {
                        yg7 yg7Var3 = yg7Var2;
                        ue7 ue7Var2 = new ue7(yg7Var3, yg7Var3.c);
                        yg7Var2.a = ue7Var2;
                        ue7Var = ue7Var2;
                    }
                    Iterator it2 = ue7Var.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) yg7Var.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new bf7(yg7Var, next, list2, null) : new i2(yg7Var, next, list2, (i2) null));
                        Collections.sort(arrayList2);
                        cz8 cz8Var = new cz8();
                        int size = arrayList2.size();
                        long j8 = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj3 = arrayList2.get(i2);
                            i2++;
                            j8 = ((Long) obj3).longValue() + j8;
                        }
                        cz8Var.c = Long.valueOf((j8 / arrayList2.size()) & Long.MAX_VALUE);
                        cz8Var.a = Long.valueOf(vd9.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        cz8Var.f = Long.valueOf(vd9.a(arrayList2, d) & Long.MAX_VALUE);
                        cz8Var.e = Long.valueOf(vd9.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        cz8Var.d = Long.valueOf(vd9.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        cz8Var.b = Long.valueOf(vd9.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        oz8 oz8Var = new oz8(cz8Var);
                        int size2 = arrayList2.size();
                        ag agVar = new ag();
                        agVar.c = m29.TYPE_THIN;
                        pw3 pw3Var = new pw3((byte) 24);
                        pw3Var.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        pw3Var.b = (wy7) next;
                        pw3Var.d = oz8Var;
                        agVar.f = new iz7(pw3Var);
                        vd9 vd9Var2 = vd9Var;
                        x29 x29Var2 = x29Var;
                        s47.a(1, new ka0(vd9Var2, new zk(agVar, 0), x29Var2, vd9Var.b(), (byte) 4));
                        x29Var = x29Var2;
                        vd9Var = vd9Var2;
                        d = 75.0d;
                    }
                    hashMap.remove(x29Var);
                    return;
                }
                return;
            case 4:
                ((lq9) obj).g(false);
                return;
            default:
                so9 so9Var = (so9) obj;
                lf9 lf9Var = lf9.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                HashMap hashMap2 = so9Var.j;
                vr9 vr9Var = (vr9) hashMap2.get(lf9Var);
                if (vr9Var != null) {
                    vr9 vr9Var2 = vr9Var;
                    p99 p99Var = vr9Var2.a;
                    if (p99Var == null) {
                        vr9 vr9Var3 = vr9Var2;
                        p99 p99Var2 = new p99(vr9Var3, vr9Var3.c);
                        vr9Var2.a = p99Var2;
                        p99Var = p99Var2;
                    }
                    Iterator it3 = p99Var.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) vr9Var.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new wk9(vr9Var, next2, list3, i2Var) : new i2(vr9Var, next2, list3, i2Var));
                        Collections.sort(arrayList3);
                        cz8 cz8Var2 = new cz8();
                        int size3 = arrayList3.size();
                        long j9 = 0;
                        int i3 = 0;
                        while (i3 < size3) {
                            Object obj5 = arrayList3.get(i3);
                            i3++;
                            j9 = ((Long) obj5).longValue() + j9;
                        }
                        cz8Var2.c = Long.valueOf((j9 / arrayList3.size()) & Long.MAX_VALUE);
                        cz8Var2.a = Long.valueOf(so9.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        cz8Var2.f = Long.valueOf(so9.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        cz8Var2.e = Long.valueOf(so9.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        cz8Var2.d = Long.valueOf(so9.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        cz8Var2.b = Long.valueOf(so9.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        yc9 yc9Var = new yc9(cz8Var2);
                        int size4 = arrayList3.size();
                        sk6 sk6Var = new sk6();
                        sk6Var.c = re9.TYPE_THIN;
                        pw3 pw3Var2 = new pw3((byte) 26);
                        pw3Var2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        pw3Var2.b = (b28) next2;
                        pw3Var2.d = yc9Var;
                        sk6Var.h = new l28(pw3Var2);
                        so9 so9Var2 = so9Var;
                        lf9 lf9Var2 = lf9Var;
                        s47.a(1, new ka0(so9Var2, new zk(sk6Var, 0), lf9Var2, so9Var.c(), (byte) 5));
                        lf9Var = lf9Var2;
                        so9Var = so9Var2;
                        i2Var = null;
                        i = 3;
                    }
                    hashMap2.remove(lf9Var);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ sx7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
