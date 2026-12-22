package org.telegram.ui.Opexgram;
import java.util.Map;

public final class ig2 extends gj5 {
    public final Map K;
    public bl1 L;

    public ig2(di diVar, jl1 jl1Var, gl1 gl1Var, Map map) {
        super(diVar, jl1Var, gl1Var);
        this.K = map;
    }

    @Override // gj5
    public final t02 j(t02 t02Var) {
        bl1 bl1Var;
        bl1 bl1Var2 = this.L;
        if (bl1Var2 == null) {
            bl1Var2 = t02Var.x;
        }
        if (bl1Var2 != null && (bl1Var = (bl1) this.K.get(bl1Var2.c)) != null) {
            bl1Var2 = bl1Var;
        }
        tu3 tu3Var = t02Var.m;
        tu3 tu3Var2 = null;
        if (tu3Var != null) {
            su3[] su3VarArr = tu3Var.a;
            int length = su3VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                su3 su3Var = su3VarArr[i2];
                if ((su3Var instanceof r05) && "com.apple.streaming.transportStreamTimestamp".equals(((r05) su3Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    su3[] su3VarArr2 = new su3[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            su3VarArr2[i < i2 ? i : i - 1] = su3VarArr[i];
                        }
                        i++;
                    }
                    tu3Var2 = new tu3(su3VarArr2);
                }
            }
            if (bl1Var2 == t02Var.x || tu3Var != t02Var.m) {
                s02 a = t02Var.a();
                a.w = bl1Var2;
                a.l = tu3Var;
                t02Var = new t02(a);
            }
            return super.j(t02Var);
        }
        tu3Var = tu3Var2;
        if (bl1Var2 == t02Var.x) {
        }
        s02 a2 = t02Var.a();
        a2.w = bl1Var2;
        a2.l = tu3Var;
        t02Var = new t02(a2);
        return super.j(t02Var);
    }
}
