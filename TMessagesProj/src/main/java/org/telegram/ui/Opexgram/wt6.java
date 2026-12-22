package org.telegram.ui.Opexgram;

public abstract class wt6 extends vt6 {
    public at4[] a;
    public String b;
    public int c;

    public wt6(wt6 wt6Var) {
        this.a = null;
        this.c = 0;
        this.b = wt6Var.b;
        this.a = my8.e(wt6Var.a);
    }

    public at4[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(at4[] at4VarArr) {
        if (!my8.a(this.a, at4VarArr)) {
            this.a = my8.e(at4VarArr);
            return;
        }
        at4[] at4VarArr2 = this.a;
        for (int i = 0; i < at4VarArr.length; i++) {
            at4VarArr2[i].a = at4VarArr[i].a;
            int i2 = 0;
            while (true) {
                float[] fArr = at4VarArr[i].b;
                if (i2 < fArr.length) {
                    at4VarArr2[i].b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public wt6() {
        this.a = null;
        this.c = 0;
    }
}
