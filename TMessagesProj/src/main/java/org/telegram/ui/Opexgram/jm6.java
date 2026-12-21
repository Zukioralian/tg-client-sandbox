package org.telegram.ui.Opexgram;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

public class jm6 {
    public boolean A;
    public gb5 B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public HashMap H;
    public HashSet I;
    public int e;
    public int f;
    public int g;
    public int h;
    public gb5 m;
    public gb5 n;
    public gb5 o;
    public int p;
    public gb5 q;
    public gb5 r;
    public int s;
    public int t;
    public int u;
    public gb5 v;
    public im6 w;
    public boolean x;
    public gb5 y;
    public int z;
    public int a = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int b = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int c = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int d = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int j = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public boolean k = true;
    public boolean l = true;

    public jm6() {
        qj2 qj2Var = sj2.b;
        gb5 gb5Var = gb5.e;
        this.m = gb5Var;
        this.n = gb5Var;
        this.o = gb5Var;
        this.p = 0;
        this.q = gb5Var;
        this.r = gb5Var;
        this.s = 0;
        this.t = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.u = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.v = gb5Var;
        this.w = im6.d;
        this.x = false;
        this.y = gb5Var;
        this.z = 0;
        this.A = true;
        this.B = gb5Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static gb5 e(String[] strArr) {
        pj2 p = sj2.p();
        for (String str : strArr) {
            str.getClass();
            p.c(et6.U(str));
        }
        return p.f();
    }

    public void a(hm6 hm6Var) {
        this.H.put(hm6Var.a, hm6Var);
    }

    public km6 b() {
        return new km6(this);
    }

    public jm6 c() {
        this.H.clear();
        return this;
    }

    public final void d(km6 km6Var) {
        this.a = km6Var.a;
        this.b = km6Var.b;
        this.c = km6Var.c;
        this.d = km6Var.d;
        this.e = km6Var.e;
        this.f = km6Var.f;
        this.g = km6Var.g;
        this.h = km6Var.h;
        this.i = km6Var.i;
        this.j = km6Var.j;
        this.k = km6Var.k;
        this.l = km6Var.l;
        this.n = km6Var.n;
        this.m = km6Var.m;
        this.o = km6Var.o;
        this.p = km6Var.p;
        this.q = km6Var.q;
        this.s = km6Var.s;
        this.r = km6Var.r;
        this.t = km6Var.t;
        this.u = km6Var.u;
        this.v = km6Var.v;
        this.w = km6Var.w;
        this.x = km6Var.x;
        this.y = km6Var.y;
        this.z = km6Var.A;
        this.A = km6Var.B;
        this.B = km6Var.z;
        this.C = km6Var.C;
        this.D = km6Var.D;
        this.E = km6Var.E;
        this.F = km6Var.F;
        this.G = km6Var.G;
        this.I = new HashSet(km6Var.I);
        this.H = new HashMap(km6Var.H);
    }
}
