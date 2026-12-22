package org.telegram.ui.Opexgram;
import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

public final class tx4 {
    public static final p7 q = new p7((byte) 2);
    public final Context a;
    public final rx4 b;
    public final SparseArray c;
    public final boolean d;
    public final se1 e;
    public final qu0 f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final wu6 i;
    public eh j = new eh();
    public cc6 k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public tx4(ox4 ox4Var) {
        this.a = ox4Var.a;
        rx4 rx4Var = ox4Var.c;
        rx4Var.getClass();
        this.b = rx4Var;
        this.c = new SparseArray();
        qj2 qj2Var = sj2.b;
        gb5 gb5Var = gb5.e;
        this.d = ox4Var.d;
        qu0 qu0Var = ox4Var.e;
        this.f = qu0Var;
        long j = ox4Var.g;
        this.h = j != -9223372036854775807L ? -j : -9223372036854775807L;
        wu6 wu6Var = ox4Var.h;
        this.i = wu6Var;
        this.e = new se1(ox4Var.b, wu6Var, qu0Var);
        this.g = new CopyOnWriteArraySet();
        new t02(new s02());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
