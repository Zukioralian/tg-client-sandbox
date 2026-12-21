package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.WeakHashMap;

public final class gf {
    public int a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;

    public gf(String str, String str2, String str3, int i, String str4) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.a = i;
        this.e = str4;
        str2 = TextUtils.isEmpty(str2) ? str3 : str2;
        String[] strArr = g43.a;
        StringBuilder sb = new StringBuilder();
        String e = g43.e(str);
        Locale locale = Locale.ROOT;
        sb.append(e.toLowerCase(locale));
        sb.append('|');
        sb.append(g43.e(str2).toLowerCase(locale));
        sb.append('|');
        sb.append(i);
        this.f = sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:

        if (r10 >= r3.b) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, sr4 sr4Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                hc5 hc5Var = (hc5) priorityQueue.peek();
                String str = et6.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            sr4 sr4Var2 = arrayDeque2.isEmpty() ? new sr4() : (sr4) arrayDeque2.pop();
            sr4Var2.K(sr4Var.a());
            System.arraycopy(sr4Var.a, sr4Var.b, sr4Var2.a, 0, sr4Var2.a());
            hc5 hc5Var2 = (hc5) this.f;
            if (hc5Var2 != null && j == hc5Var2.b) {
                hc5Var2.a.add(sr4Var2);
                return;
            }
            hc5 hc5Var3 = arrayDeque.isEmpty() ? new hc5() : (hc5) arrayDeque.pop();
            ArrayList arrayList = hc5Var3.a;
            wy8.g(j != -9223372036854775807L);
            wy8.p(arrayList.isEmpty());
            hc5Var3.b = j;
            arrayList.add(sr4Var2);
            priorityQueue.add(hc5Var3);
            this.f = hc5Var3;
            int i2 = this.a;
            if (i2 != -1) {
                c(i2);
                return;
            }
            return;
        }
        ((ic5) this.b).d(j, sr4Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((lj3) this.d) != null) {
                lj3 lj3Var = (lj3) this.f;
                if (lj3Var == null) {
                    lj3Var = new lj3();
                    this.f = lj3Var;
                }
                lj3Var.c = null;
                lj3Var.b = false;
                lj3Var.d = null;
                lj3Var.a = false;
                WeakHashMap weakHashMap = mw6.a;
                ColorStateList c = ew6.c(view);
                if (c != null) {
                    lj3Var.b = true;
                    lj3Var.c = c;
                }
                PorterDuff.Mode d = ew6.d(view);
                if (d != null) {
                    lj3Var.a = true;
                    lj3Var.d = d;
                }
                if (lj3Var.b || lj3Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = bg.b;
                    ce5.n(background, lj3Var, drawableState);
                    return;
                }
            }
            lj3 lj3Var2 = (lj3) this.e;
            if (lj3Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = bg.b;
                ce5.n(background, lj3Var2, drawableState2);
            } else {
                lj3 lj3Var3 = (lj3) this.d;
                if (lj3Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = bg.b;
                    ce5.n(background, lj3Var3, drawableState3);
                }
            }
        }
    }

    public final void c(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i) {
            hc5 hc5Var = (hc5) priorityQueue.poll();
            String str = et6.a;
            int i2 = 0;
            while (true) {
                arrayList = hc5Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ic5) this.b).d(hc5Var.b, (sr4) arrayList.get(i2));
                ((ArrayDeque) this.c).push((sr4) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            hc5 hc5Var2 = (hc5) this.f;
            if (hc5Var2 != null && hc5Var2.b == hc5Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(hc5Var);
        }
    }

    public final ColorStateList d() {
        lj3 lj3Var = (lj3) this.e;
        if (lj3Var != null) {
            return (ColorStateList) lj3Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        lj3 lj3Var = (lj3) this.e;
        if (lj3Var != null) {
            return (PorterDuff.Mode) lj3Var.d;
        }
        return null;
    }

    public final void f(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = w75.z;
        pw3 o = pw3.o(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) o.c;
        View view2 = (View) this.b;
        mw6.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) o.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                bg bgVar = (bg) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (bgVar) {
                    try {
                        i2 = bgVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    j(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                ew6.g(view, o.g(1));
            }
            if (typedArray.hasValue(2)) {
                ew6.h(view, zk1.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            o.t();
        }
    }

    public final void g() {
        this.a = -1;
        j(null);
        b();
    }

    public final void h(int i) {
        ColorStateList colorStateList;
        this.a = i;
        bg bgVar = (bg) this.c;
        if (bgVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (bgVar) {
                colorStateList = bgVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        j(colorStateList);
        b();
    }

    public final void i(Runnable runnable) {
        cc6 cc6Var = (cc6) this.b;
        if (cc6Var.a.getLooper().getThread().isAlive()) {
            cc6Var.e(runnable);
        }
    }

    public final void j(ColorStateList colorStateList) {
        if (colorStateList != null) {
            lj3 lj3Var = (lj3) this.d;
            if (lj3Var == null) {
                lj3Var = new lj3();
                this.d = lj3Var;
            }
            lj3Var.c = colorStateList;
            lj3Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void k(int i) {
        wy8.p(i >= 0);
        this.a = i;
        c(i);
    }

    public final void l(ColorStateList colorStateList) {
        lj3 lj3Var = (lj3) this.e;
        if (lj3Var == null) {
            lj3Var = new lj3();
            this.e = lj3Var;
        }
        lj3Var.c = colorStateList;
        lj3Var.b = true;
        b();
    }

    public final void m(PorterDuff.Mode mode) {
        lj3 lj3Var = (lj3) this.e;
        if (lj3Var == null) {
            lj3Var = new lj3();
            this.e = lj3Var;
        }
        lj3Var.d = mode;
        lj3Var.a = true;
        b();
    }

    public final void n(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        xr1 xr1Var = ((mr1) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        xr1Var.q1();
        xr1Var.l.h.b(40, intValue, 0).b();
        xr1Var.m.e(21, new u8(intValue, (byte) 3));
    }

    public gf(View view) {
        this.a = -1;
        this.b = view;
        this.c = bg.a();
    }

    public gf(ic5 ic5Var) {
        this.b = ic5Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public gf(Object obj, Looper looper, Looper looper2, ac6 ac6Var, mr1 mr1Var) {
        this.b = ac6Var.a(looper, null);
        this.c = ac6Var.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = mr1Var;
    }

    public gf(int[] iArr, cm6[] cm6VarArr, int[] iArr2, int[][][] iArr3, cm6 cm6Var) {
        this.b = iArr;
        this.c = cm6VarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = cm6Var;
        this.a = iArr.length;
    }
}
