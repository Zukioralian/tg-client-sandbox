package org.telegram.ui.Opexgram;
import android.net.Uri;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class cc1 implements at1 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final ni3 f = new ni3(new wa1((byte) 10));
    public static final ni3 h = new ni3(new wa1((byte) 11));
    public gb5 a;
    public do9 b = new do9();
    public boolean c;
    public boolean d;

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new b3());
                break;
            case 1:
                arrayList.add(new d3());
                break;
            case 2:
                arrayList.add(new f7(1));
                break;
            case 3:
                arrayList.add(new uc(1));
                break;
            case 4:
                xs1 r = f.r(0);
                if (r == null) {
                    arrayList.add(new gy1());
                    break;
                } else {
                    arrayList.add(r);
                    break;
                }
            case 5:
                arrayList.add(new pz1());
                break;
            case 6:
                arrayList.add(new f73(this.b, 0));
                break;
            case 7:
                arrayList.add(new ww3(1));
                break;
            case 8:
                do9 do9Var = this.b;
                int a = 512 | k32.a(3);
                qj2 qj2Var = sj2.b;
                arrayList.add(new k32(do9Var, a, null, gb5.e, null));
                arrayList.add(new fx3(this.b, 160));
                break;
            case 9:
                arrayList.add(new v44());
                break;
            case 10:
                arrayList.add(new k55());
                break;
            case 11:
                if (this.a == null) {
                    qj2 qj2Var2 = sj2.b;
                    this.a = gb5.e;
                }
                arrayList.add(new zn6(1, 0, this.b, new qg6(0L), new i8(0, this.a)));
                break;
            case 12:
                j37 j37Var = new j37();
                j37Var.c = (byte) 0;
                j37Var.d = -1L;
                j37Var.f = -1;
                j37Var.g = -1L;
                arrayList.add(j37Var);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                arrayList.add(new re2(this.c ? 1 : 0, (byte) 1));
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                xs1 r2 = h.r(new Object[0]);
                if (r2 != null) {
                    arrayList.add(r2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new ms(0, this.b));
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                arrayList.add(new ny((byte) 1));
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                arrayList.add(new ps((byte) 1));
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                arrayList.add(new ny((byte) 0));
                break;
            case 20:
                arrayList.add(new re2(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new ps((byte) 0));
                break;
        }
    }

    @Override // at1
    public final synchronized xs1[] b(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = kn8.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = kn8.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (xs1[]) arrayList.toArray(new xs1[0]);
    }
}
