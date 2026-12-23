package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import java.util.Collections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class mr9 {
    public static final y03 n = new y03("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final z98 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final ag8 f;
    public final String g;
    public final long h;
    public final long i;
    public sa0 j;
    public String k;
    public String l;
    public String m;

    public mr9(ag8 ag8Var, String str) {
        ke2 ke2Var = ke2.v;
        z98 z98Var = new z98();
        z98Var.a = ke2Var;
        this.a = z98Var;
        this.b = Collections.synchronizedList(new ArrayList());
        this.c = Collections.synchronizedList(new ArrayList());
        this.d = Collections.synchronizedList(new ArrayList());
        this.e = Collections.synchronizedMap(new HashMap());
        this.f = ag8Var;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(sa0 sa0Var) {
        if (sa0Var == null) {
            b(2);
            return;
        }
        vy8.e("Must be called from the main thread.");
        CastDevice castDevice = sa0Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = sa0Var;
        String str = this.l;
        String str2 = CastSdkAdapter.sessionDeviceId(castDevice);
        if (str == null) {
            this.l = str2;
            this.m = castDevice.getModelName();
            sa0Var.e();
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        qf7 qf7Var = (qf7) map.get(valueOf);
        if (qf7Var != null) {
            qf7Var.d.incrementAndGet();
            qf7Var.b = System.currentTimeMillis();
        } else {
            qf7 qf7Var2 = new qf7(new sm(i));
            qf7Var2.c = this.h;
            map.put(valueOf, qf7Var2);
        }
    }
}
