package org.telegram.ui.Opexgram;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import java.util.ArrayList;

public abstract class im1 {
    public static final dm1 m = new dm1("translationX", (byte) 1);
    public static final dm1 n = new dm1("translationY", (byte) 2);
    public static final dm1 o = new dm1("scaleX", (byte) 3);
    public static final dm1 p = new dm1("scaleY", (byte) 4);
    public static final dm1 q = new dm1("rotation", (byte) 5);
    public static final dm1 r = new dm1("rotationX", (byte) 6);
    public static final dm1 s = new dm1("rotationY", (byte) 7);
    public static final dm1 t = new dm1("alpha", (byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final ry1 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;

    public im1(Object obj, ry1 ry1Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = obj;
        this.e = ry1Var;
        if (ry1Var == q || ry1Var == r || ry1Var == s) {
            this.j = 0.1f;
            return;
        }
        if (ry1Var == t) {
            this.j = 0.00390625f;
        } else if (ry1Var == o || ry1Var == p) {
            this.j = 0.00390625f;
        } else {
            this.j = 1.0f;
        }
    }

    public final void a(gm1 gm1Var) {
        ArrayList arrayList = this.k;
        if (arrayList.contains(gm1Var)) {
            return;
        }
        arrayList.add(gm1Var);
    }

    public final void b(hm1 hm1Var) {
        if (this.f) {
            c37.b("Error: Update listeners must be added beforethe animation.");
            return;
        }
        ArrayList arrayList = this.l;
        if (arrayList.contains(hm1Var)) {
            return;
        }
        arrayList.add(hm1Var);
    }

    public final void c() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f) {
            d(true);
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList;
        int i = 0;
        this.f = false;
        ThreadLocal threadLocal = pe.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new pe());
        }
        pe peVar = (pe) threadLocal.get();
        peVar.a.remove(this);
        ArrayList arrayList2 = peVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            peVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((gm1) arrayList.get(i)).onAnimationEnd(this, z, this.b, this.a);
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void e(float f) {
        if (f > 0.0f) {
            this.j = f;
        } else {
            bq2.j("Minimum visible change must be positive.");
        }
    }

    public final void f(float f) {
        ArrayList arrayList;
        this.e.setValue(this.d, f);
        int i = 0;
        while (true) {
            arrayList = this.l;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((hm1) arrayList.get(i)).onAnimationUpdate(this, this.b, this.a);
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public im1(sy1 sy1Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = null;
        this.e = new em1(sy1Var);
        this.j = 1.0f;
    }
}
