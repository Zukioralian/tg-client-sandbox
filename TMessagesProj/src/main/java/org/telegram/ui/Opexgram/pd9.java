package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

public final /* synthetic */ class pd9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pd9(so9 so9Var, b28 b28Var, long j) {
        lf9 lf9Var = lf9.UNKNOWN_EVENT;
        this.c = so9Var;
        this.d = b28Var;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                vd9 vd9Var = (vd9) obj2;
                wy7 wy7Var = (wy7) obj;
                HashMap hashMap = vd9Var.j;
                x29 x29Var = x29.AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION;
                if (!hashMap.containsKey(x29Var)) {
                    jx0 jx0Var = new jx0((byte) 2);
                    yg7 yg7Var = new yg7();
                    if (!jx0Var.isEmpty()) {
                        eu4.f();
                        throw null;
                    }
                    yg7Var.c = jx0Var;
                    hashMap.put(x29Var, yg7Var);
                }
                yg7 yg7Var2 = (yg7) hashMap.get(x29Var);
                Long valueOf = Long.valueOf(j);
                jx0 jx0Var2 = yg7Var2.c;
                Collection collection = (Collection) jx0Var2.get(wy7Var);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        gk3.d("New Collection violated the Collection spec");
                        return;
                    } else {
                        yg7Var2.d++;
                        jx0Var2.put(wy7Var, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    yg7Var2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (vd9Var.c(x29Var, elapsedRealtime)) {
                    vd9Var.i.put(x29Var, Long.valueOf(elapsedRealtime));
                    s47.a(1, new sx7(vd9Var, (byte) 3));
                    return;
                }
                return;
            default:
                so9 so9Var = (so9) obj2;
                lf9 lf9Var = lf9.AGGREGATED_ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE;
                b28 b28Var = (b28) obj;
                HashMap hashMap2 = so9Var.j;
                if (!hashMap2.containsKey(lf9Var)) {
                    jx0 jx0Var3 = new jx0((byte) 1);
                    vr9 vr9Var = new vr9();
                    if (!jx0Var3.isEmpty()) {
                        eu4.f();
                        throw null;
                    }
                    vr9Var.c = jx0Var3;
                    hashMap2.put(lf9Var, vr9Var);
                }
                vr9 vr9Var2 = (vr9) hashMap2.get(lf9Var);
                Long valueOf2 = Long.valueOf(j);
                jx0 jx0Var4 = vr9Var2.c;
                Collection collection2 = (Collection) jx0Var4.get(b28Var);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        gk3.d("New Collection violated the Collection spec");
                        return;
                    }
                    jx0Var4.put(b28Var, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (so9Var.d(lf9Var, elapsedRealtime2)) {
                    so9Var.i.put(lf9Var, Long.valueOf(elapsedRealtime2));
                    s47.a(1, new sx7(so9Var));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ pd9(vd9 vd9Var, wy7 wy7Var, long j) {
        this.c = vd9Var;
        this.d = wy7Var;
        this.b = j;
    }
}
