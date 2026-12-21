package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import org.telegram.tgnet.ConnectionsManager;

public final class hr1 {
    public static final short E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final ac6 b;
    public db6 c;
    public final db6 d;
    public db6 e;
    public db6 f;
    public final qm g;
    public final m50 h;
    public Looper i;
    public final int j;
    public final fm k;
    public final boolean l;
    public final boolean m;
    public final mm5 n;
    public final wk5 o;
    public final short p;
    public final short q;
    public final short r;
    public final bd1 s;
    public final short t;
    public final short u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final boolean z;

    static {
        String str = et6.a;
        String c = qv7.c(Build.DEVICE);
        E = (c.contains("emulator") || c.contains("emu64a") || c.contains("emu64x") || c.contains("generic") || c.contains("vsoc")) ? (short) 30000 : (short) 10000;
        F = true;
    }

    public hr1(Context context, db6 db6Var, db6 db6Var2) {
        qm qmVar = new qm(context, (byte) 3);
        mp mpVar = new mp((byte) 3);
        qm qmVar2 = new qm(context, (byte) 4);
        m50 m50Var = new m50((byte) 6);
        context.getClass();
        this.a = context;
        this.c = db6Var;
        this.d = db6Var2;
        this.e = qmVar;
        this.f = mpVar;
        this.g = qmVar2;
        this.h = m50Var;
        this.i = et6.z();
        this.k = fm.i;
        this.l = true;
        this.m = true;
        this.n = mm5.f;
        this.p = (short) 5000;
        this.q = (short) 15000;
        this.r = (short) 3000;
        this.o = wk5.b;
        this.s = new bd1(et6.T(20L), et6.T(500L));
        this.b = qu0.a;
        this.t = (short) 500;
        this.u = (short) 2000;
        this.v = 600000;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        boolean z = F;
        this.w = z ? E : (short) 2147483647;
        this.x = z ? 60000 : i;
        this.y = 600000;
        this.z = true;
        this.B = "";
        this.j = -1000;
        new su0();
        this.C = true;
        this.D = true;
    }

    public final xr1 a() {
        wy8.p(!this.A);
        this.A = true;
        return new xr1(this);
    }

    public final void b(dd1 dd1Var) {
        wy8.p(!this.A);
        this.f = new hd1(dd1Var, (byte) 1);
    }

    public hr1(Context context) {
        this(context, new qm(context, (byte) 1), new qm(context, (byte) 2));
    }
}
