package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public final class db7 implements mb7, l82 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final k82 d;
    public final wa7 e;
    public final qi f;
    public final HashMap i = new HashMap();
    public final ny0 j;
    public final qi k;
    public final bm2 l;
    public volatile bb7 m;
    public int n;
    public final ya7 o;
    public final lb7 p;

    public db7(Context context, ya7 ya7Var, ReentrantLock reentrantLock, Looper looper, k82 k82Var, qi qiVar, ny0 ny0Var, qi qiVar2, bm2 bm2Var, ArrayList arrayList, lb7 lb7Var) {
        this.c = context;
        this.a = reentrantLock;
        this.d = k82Var;
        this.f = qiVar;
        this.j = ny0Var;
        this.k = qiVar2;
        this.l = bm2Var;
        this.o = ya7Var;
        this.p = lb7Var;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((yc7) arrayList.get(i)).c = this;
        }
        this.e = new wa7(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new k95((Object) this, (byte) 9);
    }

    @Override // mb7
    public final void a() {
        this.m.a();
    }

    @Override // mb7
    public final wu b(wu wuVar) {
        wuVar.zak();
        return this.m.b(wuVar);
    }

    @Override // mb7
    public final boolean c(md7 md7Var) {
        return false;
    }

    @Override // mb7
    public final void d() {
        if (this.m.s()) {
            this.i.clear();
        }
    }

    @Override // mb7
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((oi) this.k.keySet()).iterator();
        while (it.hasNext()) {
            ve veVar = (ve) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) veVar.c).println(":");
            f82 f82Var = (f82) this.f.get(veVar.b);
            vy8.h(f82Var);
            f82Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // mb7
    public final boolean g() {
        return this.m instanceof pa7;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new k95((Object) this, (byte) 9);
            this.m.c();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override // l82
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.h(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override // l82
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.n(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override // mb7
    public final void f() {
    }
}
