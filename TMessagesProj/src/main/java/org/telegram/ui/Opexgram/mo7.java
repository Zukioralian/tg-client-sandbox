package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Handler;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.tgnet.ConnectionsManager;

public final class mo7 extends i82 {
    public static final y03 H = new y03("CastClient", null);
    public static final ve I = new ve("Cast.API_CXLESS", new bm2(13), kh7.a);
    public qj7 A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final ur9 E;
    public final List F;
    public byte G;
    public final fo7 l;
    public ya5 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public gi u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public mo7(Context context, na0 na0Var) {
        super(context, I, na0Var, h82.c);
        this.l = new fo7(this);
        this.s = new Object();
        this.t = new Object();
        this.F = Collections.synchronizedList(new ArrayList());
        this.E = na0Var.b;
        this.B = na0Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(mo7 mo7Var, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (mo7Var.C) {
            HashMap hashMap = mo7Var.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            mo7Var.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(vu7.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(mo7 mo7Var, int i) {
        synchronized (mo7Var.t) {
            TaskCompletionSource taskCompletionSource = mo7Var.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(vu7.a(new Status(i, null, null, null)));
            }
            mo7Var.q = null;
        }
    }

    public static Handler k(mo7 mo7Var) {
        ya5 ya5Var = mo7Var.m;
        if (ya5Var != null) {
            return ya5Var;
        }
        ya5 ya5Var2 = new ya5(mo7Var.g, (byte) 3);
        mo7Var.m = ya5Var2;
        return ya5Var2;
    }

    public final void h() {
        H.b("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.D) {
            this.D.clear();
        }
    }

    public final void i(int i) {
        synchronized (this.s) {
            TaskCompletionSource taskCompletionSource = this.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setException(vu7.a(new Status(i, null, null, null)));
            }
            this.p = null;
        }
    }

    public final void j() {
        CastDevice castDevice = this.B;
        if (castDevice.c(ConnectionsManager.RequestFlagListenAfterCancel) || !castDevice.c(4) || castDevice.c(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.e);
    }
}
