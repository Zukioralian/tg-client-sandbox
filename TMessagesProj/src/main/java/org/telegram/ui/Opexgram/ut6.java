package org.telegram.ui.Opexgram;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

public final class ut6 extends vt6 {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    /* JADX WARN: Multi-variable type inference failed */
    public ut6(ut6 ut6Var, qi qiVar) {
        st6 st6Var;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = ut6Var.c;
        this.d = ut6Var.d;
        this.e = ut6Var.e;
        this.f = ut6Var.f;
        this.g = ut6Var.g;
        this.h = ut6Var.h;
        this.i = ut6Var.i;
        String str = ut6Var.k;
        this.k = str;
        if (str != null) {
            qiVar.put(str, this);
        }
        matrix.set(ut6Var.j);
        ArrayList arrayList = ut6Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ut6) {
                this.b.add(new ut6((ut6) obj, qiVar));
            } else {
                if (obj instanceof tt6) {
                    tt6 tt6Var = (tt6) obj;
                    tt6 tt6Var2 = new tt6(tt6Var);
                    tt6Var2.e = 0.0f;
                    tt6Var2.g = 1.0f;
                    tt6Var2.h = 1.0f;
                    tt6Var2.i = 0.0f;
                    tt6Var2.j = 1.0f;
                    tt6Var2.k = 0.0f;
                    tt6Var2.l = Paint.Cap.BUTT;
                    tt6Var2.m = Paint.Join.MITER;
                    tt6Var2.n = 4.0f;
                    tt6Var2.d = tt6Var.d;
                    tt6Var2.e = tt6Var.e;
                    tt6Var2.g = tt6Var.g;
                    tt6Var2.f = tt6Var.f;
                    tt6Var2.c = tt6Var.c;
                    tt6Var2.h = tt6Var.h;
                    tt6Var2.i = tt6Var.i;
                    tt6Var2.j = tt6Var.j;
                    tt6Var2.k = tt6Var.k;
                    tt6Var2.l = tt6Var.l;
                    tt6Var2.m = tt6Var.m;
                    tt6Var2.n = tt6Var.n;
                    st6Var = tt6Var2;
                } else {
                    if (!(obj instanceof st6)) {
                        le6.f("Unknown object in the tree!");
                        throw null;
                    }
                    st6Var = new st6((st6) obj);
                }
                this.b.add(st6Var);
                Object obj2 = st6Var.b;
                if (obj2 != null) {
                    qiVar.put(obj2, st6Var);
                }
            }
        }
    }

    @Override // vt6
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((vt6) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // vt6
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((vt6) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public ut6() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
