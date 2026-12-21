package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Collections;

public final class gw5 {
    public static final oj5 g = new oj5((byte) 10);
    public static final oj5 h = new oj5((byte) 11);
    public int d;
    public int e;
    public int f;
    public final fw5[] b = new fw5[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        fw5 fw5Var;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        fw5[] fw5VarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            fw5Var = fw5VarArr[i4];
        } else {
            fw5Var = new fw5();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        fw5Var.a = i5;
        fw5Var.b = i;
        fw5Var.c = f;
        arrayList.add(fw5Var);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 <= 2000) {
                return;
            }
            int i7 = i6 - 2000;
            fw5 fw5Var2 = (fw5) arrayList.get(0);
            int i8 = fw5Var2.b;
            if (i8 <= i7) {
                this.e -= i8;
                arrayList.remove(0);
                int i9 = this.f;
                if (i9 < 5) {
                    this.f = i9 + 1;
                    fw5VarArr[i9] = fw5Var2;
                }
            } else {
                fw5Var2.b = i8 - i7;
                this.e -= i7;
            }
        }
    }

    public final float b() {
        int i = this.c;
        ArrayList arrayList = this.a;
        if (i != 0) {
            Collections.sort(arrayList, h);
            this.c = 0;
        }
        float f = 0.5f * this.e;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            fw5 fw5Var = (fw5) arrayList.get(i3);
            i2 += fw5Var.b;
            if (i2 >= f) {
                return fw5Var.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((fw5) w80.i(1, arrayList)).c;
    }
}
