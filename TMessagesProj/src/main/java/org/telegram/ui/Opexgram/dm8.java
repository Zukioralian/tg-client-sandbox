package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

public final class dm8 extends i53 {
    public boolean d = true;
    public final d79 e;
    public final cl7 f;
    public final vd9 g;
    public final t79 h;

    public dm8(zi2 zi2Var, cl7 cl7Var, vd9 vd9Var) {
        vy8.i(zi2Var, "ImageLabelerOptions can not be null");
        this.f = cl7Var;
        this.g = vd9Var;
        yp8 yp8Var = new yp8();
        yp8Var.a = Float.valueOf(zi2Var.a);
        this.e = new d79(yp8Var);
        this.h = new t79(ov3.c().b(), (byte) 1);
    }

    @Override // xv3
    public final synchronized void b() {
        this.f.zzb();
        vd9 vd9Var = this.g;
        ag agVar = new ag();
        agVar.c = m29.TYPE_THIN;
        by5 by5Var = new by5((byte) 26, false);
        by5Var.b = this.e;
        rl7 rl7Var = am7.f;
        Object[] objArr = {r29.NO_ERROR};
        j59.a(1, objArr);
        by5Var.c = new uo7(1, objArr);
        agVar.d = new u69(by5Var);
        s47.a(1, new ka0(vd9Var, new zk(agVar, 0), x29.ON_DEVICE_IMAGE_LABEL_LOAD, vd9Var.b(), (byte) 4));
    }

    @Override // xv3
    public final synchronized void c() {
        this.f.zzc();
        this.d = true;
        vd9 vd9Var = this.g;
        ag agVar = new ag();
        agVar.c = m29.TYPE_THIN;
        s47.a(1, new ka0(vd9Var, new zk(agVar, 0), x29.ON_DEVICE_IMAGE_LABEL_CLOSE, vd9Var.b(), (byte) 4));
    }

    @Override // i53
    public final Object e(kl2 kl2Var) {
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(kl2Var);
                f(r29.NO_ERROR, kl2Var, elapsedRealtime);
                this.d = false;
            } catch (pv3 e) {
                f(e.a == 14 ? r29.MODEL_NOT_DOWNLOADED : r29.UNKNOWN_ERROR, kl2Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void f(r29 r29Var, kl2 kl2Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        vd9 vd9Var = this.g;
        x29 x29Var = x29.ON_DEVICE_IMAGE_LABEL_DETECT;
        vd9Var.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        boolean z = false;
        if (vd9Var.c(x29Var, elapsedRealtime2)) {
            vd9Var.i.put(x29Var, Long.valueOf(elapsedRealtime2));
            ag agVar = new ag();
            agVar.c = m29.TYPE_THIN;
            nv8 nv8Var = new nv8();
            wv0 wv0Var = new wv0();
            wv0Var.a = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            wv0Var.b = r29Var;
            wv0Var.c = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            wv0Var.d = bool;
            wv0Var.e = bool;
            nv8Var.a = new f19(wv0Var);
            Bitmap bitmap = kl2Var.a;
            vy8.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            by5 by5Var = new by5((byte) 23, z);
            by5Var.b = e09.BITMAP;
            by5Var.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
            nv8Var.c = new n09(by5Var);
            nv8Var.b = this.e;
            agVar.e = new j69(nv8Var);
            s47.a(1, new ka0(vd9Var, new zk(agVar, 0), x29Var, vd9Var.b(), (byte) 4));
        }
        pw3 pw3Var = new pw3((byte) 25);
        pw3Var.d = this.e;
        pw3Var.b = r29Var;
        pw3Var.c = Boolean.valueOf(this.d);
        s47.a(1, new pd9(this.g, new wy7(pw3Var), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        t79 t79Var = this.h;
        short s = r29Var.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (t79Var) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (t79Var.b.get() == -1 || elapsedRealtime3 - t79Var.b.get() > 1800000) {
                t79Var.a.h(new xd6(0, Arrays.asList(new bv3(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ws0(t79Var, elapsedRealtime3, (byte) 8));
            }
        }
    }
}
