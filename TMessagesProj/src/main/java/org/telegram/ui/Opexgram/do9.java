package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

public final class do9 implements py8, jy0, pb5, qu4, wm6, ow, g44, ua6, uw6, j35, v41, z44, cm7, OnSuccessListener, zo9 {
    public static do9 a;
    public static final do9 b = new do9();
    public static final do9 c = new do9();
    public static final /* synthetic */ do9 d = new do9();
    public static final /* synthetic */ do9 e = new do9();
    public static final do9 f = new do9();
    public static final do9 h = new do9();
    public static final do9 l = new do9();
    public static final do9 n = new do9();
    public static final do9 p = new do9();
    public static final do9 r = new do9();
    public static final do9 s = new do9();
    public static final /* synthetic */ do9 t = new do9();

    public static hx2 n(gb5 gb5Var) {
        qj2 listIterator = gb5Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((zd3) listIterator.next()).b == null) {
                return lo8.b(new UnsupportedOperationException());
            }
        }
        return lo8.c(gb5Var);
    }

    @Override // g44
    public final Object J() {
        return new ArrayDeque();
    }

    @Override // z44
    public final long a(ys1 ys1Var) {
        return -1L;
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        y03 y03Var = mo7.H;
        ((lg7) ((lr9) obj).k()).x();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // wm6
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        Object e2 = ir5Var.e(new p65(wq6.class, Executor.class));
        e2.getClass();
        return new sq1((Executor) e2);
    }

    @Override // cm7
    public final byte[] d(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // ua6
    public final wa6 e(t02 t02Var) {
        char c2;
        String str = t02Var.t;
        List list = t02Var.w;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    ny0 ny0Var = new ny0();
                    sr4 sr4Var = new sr4((byte[]) list.get(0));
                    int H = sr4Var.H();
                    int H2 = sr4Var.H();
                    Paint paint = new Paint();
                    ny0Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    ny0Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    ny0Var.c = new Canvas();
                    ny0Var.d = new wl1(719, 575, 0, 719, 0, 575);
                    ny0Var.e = new vl1(0, new int[]{0, -1, -16777216, -8421505}, ny0.h(), ny0.i());
                    ny0Var.f = new bm1(H, H2);
                    return ny0Var;
                case 1:
                    return new ir5((byte) 17);
                case 2:
                    return new w72((byte) 22);
                case 3:
                    return new by5((byte) 6);
                case 4:
                    return new yo6(list);
                case 5:
                    return new oy5(list);
                case 6:
                    return new lz6(list);
                case 7:
                    return new ka6();
                case '\b':
                    return new fo6();
            }
        }
        bq2.j(yz4.j("Unsupported MIME type: ", str));
        return null;
    }

    @Override // z44
    public final lm5 f() {
        return new ks(-9223372036854775807L);
    }

    @Override // ua6
    public final int g(t02 t02Var) {
        String str = t02Var.t;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        bq2.j(yz4.j("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // j35
    public final void h(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // uw6
    public final sw6 i(Class cls, w41 w41Var) {
        w41Var.getClass();
        return new o22(true);
    }

    @Override // qu4
    public final Object j(com.google.android.gms.common.api.Result oe5Var) {
        return Integer.valueOf(((gc8) oe5Var).b);
    }

    @Override // uw6
    public final /* synthetic */ sw6 l(pt0 pt0Var, w41 w41Var) {
        return rq5.a(this, pt0Var, w41Var);
    }

    public final void m(kp1 kp1Var) {
        kp1Var.a(i39.class, xh8.a);
        kp1Var.a(xa9.class, ct8.a);
        kp1Var.a(l39.class, ci8.a);
        kp1Var.a(y39.class, mi8.a);
        kp1Var.a(p39.class, ii8.a);
        kp1Var.a(u39.class, ri8.a);
        kp1Var.a(sy8.class, rd8.a);
        kp1Var.a(my8.class, ld8.a);
        kp1Var.a(f19.class, lg8.a);
        kp1Var.a(la9.class, gr8.a);
        kp1Var.a(jy8.class, fd8.a);
        kp1Var.a(dy8.class, zc8.a);
        kp1Var.a(k59.class, gl8.a);
        kp1Var.a(xc9.class, ye8.a);
        kp1Var.a(n09.class, lf8.a);
        kp1Var.a(xz8.class, se8.a);
        kp1Var.a(p59.class, ll8.a);
        kp1Var.a(aa9.class, sq8.a);
        kp1Var.a(ea9.class, yq8.a);
        kp1Var.a(n99.class, mq8.a);
        kp1Var.a(p49.class, ak8.a);
        kp1Var.a(vc9.class, a88.a);
        kp1Var.a(v49.class, gk8.a);
        kp1Var.a(u59.class, rl8.a);
        kp1Var.a(d79.class, vm8.a);
        kp1Var.a(u69.class, pm8.a);
        kp1Var.a(j69.class, im8.a);
        kp1Var.a(v79.class, tn8.a);
        kp1Var.a(x79.class, ao8.a);
        kp1Var.a(e89.class, mo8.a);
        kp1Var.a(a89.class, go8.a);
        kp1Var.a(l49.class, vj8.a);
        kp1Var.a(h89.class, ro8.a);
        kp1Var.a(k89.class, vo8.a);
        kp1Var.a(n89.class, zo8.a);
        kp1Var.a(s89.class, fp8.a);
        kp1Var.a(j99.class, eq8.a);
        kp1Var.a(h99.class, jq8.a);
        kp1Var.a(r79.class, zm8.a);
        kp1Var.a(f29.class, ph8.a);
        kp1Var.a(k79.class, hn8.a);
        kp1Var.a(g79.class, dn8.a);
        kp1Var.a(o79.class, mn8.a);
        kp1Var.a(ga9.class, cr8.a);
        kp1Var.a(hb9.class, vt8.a);
        kp1Var.a(pv8.class, q98.a);
        kp1Var.a(gv8.class, b98.a);
        kp1Var.a(cv8.class, u88.a);
        kp1Var.a(kv8.class, h98.a);
        kp1Var.a(wv8.class, ca8.a);
        kp1Var.a(uv8.class, v98.a);
        kp1Var.a(aw8.class, ia8.a);
        kp1Var.a(dw8.class, na8.a);
        kp1Var.a(xw8.class, ub8.a);
        kp1Var.a(fx8.class, zb8.a);
        kp1Var.a(ix8.class, dc8.a);
        kp1Var.a(t18.class, f78.a);
        kp1Var.a(a28.class, q78.a);
        kp1Var.a(w18.class, k78.a);
        kp1Var.a(o19.class, dh8.a);
        kp1Var.a(yy8.class, yd8.a);
        kp1Var.a(qv7.class, k28.a);
        kp1Var.a(lv7.class, r28.a);
        kp1Var.a(oz8.class, ie8.a);
        kp1Var.a(bw7.class, j38.a);
        kp1Var.a(wv7.class, p38.a);
        kp1Var.a(dy7.class, q48.a);
        kp1Var.a(vx7.class, w48.a);
        kp1Var.a(mw7.class, v38.a);
        kp1Var.a(hw7.class, c48.a);
        kp1Var.a(iz7.class, b58.a);
        kp1Var.a(wy7.class, f58.a);
        kp1Var.a(uz7.class, k58.a);
        kp1Var.a(oz7.class, o58.a);
        kp1Var.a(o18.class, x68.a);
        kp1Var.a(i18.class, c78.a);
        kp1Var.a(d08.class, t58.a);
        kp1Var.a(pv0.class, y58.a);
        kp1Var.a(o08.class, d68.a);
        kp1Var.a(k08.class, h68.a);
        kp1Var.a(ac9.class, es8.a);
        kp1Var.a(jb9.class, de8.a);
        kp1Var.a(sb9.class, nj8.a);
        kp1Var.a(qb9.class, ij8.a);
        kp1Var.a(lb9.class, gf8.a);
        kp1Var.a(xb9.class, xr8.a);
        kp1Var.a(vb9.class, ur8.a);
        kp1Var.a(ec9.class, ks8.a);
        kp1Var.a(ob9.class, rg8.a);
        kp1Var.a(mc9.class, eu8.a);
        kp1Var.a(jc9.class, ju8.a);
        kp1Var.a(gc9.class, bu8.a);
        kp1Var.a(ma9.class, os8.a);
        kp1Var.a(i19.class, xg8.a);
        kp1Var.a(k29.class, th8.a);
        kp1Var.a(xu8.class, g88.a);
        kp1Var.a(r09.class, eg8.a);
        kp1Var.a(b29.class, ih8.a);
        kp1Var.a(sz8.class, ne8.a);
        kp1Var.a(h49.class, cj8.a);
        kp1Var.a(c49.class, xi8.a);
        kp1Var.a(ev7.class, g28.a);
        kp1Var.a(ab9.class, it8.a);
        kp1Var.a(fb9.class, rt8.a);
        kp1Var.a(cb9.class, nt8.a);
        kp1Var.a(su8.class, t78.a);
        kp1Var.a(xx8.class, sc8.a);
        kp1Var.a(tx8.class, oc8.a);
        kp1Var.a(nx8.class, kc8.a);
        kp1Var.a(y49.class, mk8.a);
        kp1Var.a(g59.class, cl8.a);
        kp1Var.a(bk7.class, sk8.a);
        kp1Var.a(qx7.class, h48.a);
        kp1Var.a(jx7.class, l48.a);
        kp1Var.a(v89.class, kp8.a);
        kp1Var.a(g99.class, aq8.a);
        kp1Var.a(z89.class, pp8.a);
        kp1Var.a(d99.class, up8.a);
        kp1Var.a(b18.class, m68.a);
        kp1Var.a(v08.class, q68.a);
        kp1Var.a(ra9.class, xs8.a);
        kp1Var.a(oa9.class, ss8.a);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        k49.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // j35
    public final void r() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // ua6
    public final boolean supportsFormat(t02 t02Var) {
        String str = t02Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // ow
    public final long c(long j) {
        return j;
    }

    @Override // z44
    public final void k(long j) {
    }
}
