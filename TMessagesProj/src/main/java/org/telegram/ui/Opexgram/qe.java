package org.telegram.ui.Opexgram;
import android.animation.TypeEvaluator;

public final class qe implements TypeEvaluator {
    public at4[] a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        at4[] at4VarArr = (at4[]) obj;
        at4[] at4VarArr2 = (at4[]) obj2;
        if (!my8.a(at4VarArr, at4VarArr2)) {
            bq2.j("Can't interpolate between two incompatible pathData");
            return null;
        }
        if (!my8.a(this.a, at4VarArr)) {
            this.a = my8.e(at4VarArr);
        }
        int i = 0;
        while (true) {
            int length = at4VarArr.length;
            at4[] at4VarArr3 = this.a;
            if (i >= length) {
                return at4VarArr3;
            }
            at4 at4Var = at4VarArr3[i];
            at4 at4Var2 = at4VarArr[i];
            at4 at4Var3 = at4VarArr2[i];
            at4Var.getClass();
            at4Var.a = at4Var2.a;
            int i2 = 0;
            while (true) {
                float[] fArr = at4Var2.b;
                if (i2 < fArr.length) {
                    at4Var.b[i2] = (at4Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                    i2++;
                } else {
                    break;
                }
            }
            i++;
        }
    }
}
