package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public final class e66 {
    public final rr1 a;
    public final k95 b = new k95((Object) this, (byte) 4);
    public final cc6 c = new cc6(new Handler(et6.z(), null));
    public Uri d;
    public j53 e;
    public gg f;
    public c66 g;
    public cc6 h;
    public di i;
    public boolean j;

    public e66(rr1 rr1Var) {
        this.a = rr1Var;
    }

    public static my2 a(yr4 yr4Var, long j, long j2) {
        ly2 ly2Var = new ly2(yr4Var.a, yr4Var.b, j);
        y56 y56Var = yr4Var.d;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        return new my2(ly2Var);
    }

    public final void b() {
        wy8.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        j53 j53Var = this.e;
        j53Var.getClass();
        hf2 hf2Var = (hf2) j53Var.b;
        wy8.p(hf2Var.k);
        String str = hf2Var.l;
        String valueOf = String.valueOf(hf2Var.c.b());
        uz7.a("_HLS_pathway", str);
        uz7.a("_HLS_throughput", valueOf);
        for (Object value : new TreeMap(lb5.f(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            Map.Entry entry = (Map.Entry) value;
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        yr4 yr4Var = new yr4(this.a.createDataSource(), new y81(build, 1, null, map, 0L, -1L, null, 0), 8, new kf9((byte) 22));
        di diVar = this.i;
        diVar.getClass();
        diVar.W(yr4Var, this.b, 0);
    }
}
