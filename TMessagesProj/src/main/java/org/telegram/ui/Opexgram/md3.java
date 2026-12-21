package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Collections;
import java.util.List;

public final class md3 {
    public String a;
    public Uri b;
    public final nd3 c = new nd3();
    public final qd3 d = new qd3();
    public final List e = Collections.EMPTY_LIST;
    public final sj2 f;
    public final long g;
    public final sd3 h;
    public vd3 i;

    public md3() {
        qj2 qj2Var = sj2.b;
        this.f = gb5.e;
        this.h = new sd3();
        this.i = vd3.d;
        this.g = -9223372036854775807L;
    }

    public final zd3 a() {
        ud3 ud3Var;
        qd3 qd3Var = this.d;
        wy8.p(qd3Var.b == null || qd3Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            ud3Var = new ud3(uri, null, qd3Var.a != null ? new rd3(qd3Var) : null, null, this.e, null, this.f, this.g);
        } else {
            ud3Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        nd3 nd3Var = this.c;
        nd3Var.getClass();
        pd3 pd3Var = new pd3(nd3Var);
        sd3 sd3Var = this.h;
        sd3Var.getClass();
        return new zd3(str2, pd3Var, ud3Var, new td3(sd3Var), he3.M, this.i);
    }
}
