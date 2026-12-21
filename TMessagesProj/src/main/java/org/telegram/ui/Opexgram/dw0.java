package org.telegram.ui.Opexgram;

public final /* synthetic */ class dw0 implements j42 {
    public final /* synthetic */ byte a;

    public /* synthetic */ dw0(byte b) {
        this.a = b;
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        ew0 ew0Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                r21 r21Var = (r21) obj2;
                str.getClass();
                r21Var.getClass();
                if (str.length() == 0) {
                    return r21Var.toString();
                }
                return str + ", " + r21Var;
            case 1:
                t21 t21Var = (t21) obj;
                r21 r21Var2 = (r21) obj2;
                t21Var.getClass();
                r21Var2.getClass();
                t21 minusKey = t21Var.minusKey(r21Var2.getKey());
                zo1 zo1Var = zo1.a;
                if (minusKey == zo1Var) {
                    return r21Var2;
                }
                su0 su0Var = su0.b;
                w21 w21Var = (w21) minusKey.get(su0Var);
                if (w21Var == null) {
                    ew0Var = new ew0(r21Var2, minusKey);
                } else {
                    t21 minusKey2 = minusKey.minusKey(su0Var);
                    if (minusKey2 == zo1Var) {
                        return new ew0(w21Var, r21Var2);
                    }
                    ew0Var = new ew0(w21Var, new ew0(r21Var2, minusKey2));
                }
                return ew0Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((t21) obj).plus((r21) obj2);
            case 4:
                return ((t21) obj).plus((r21) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                be4.c();
                return null;
            default:
                return (tf6) obj;
        }
    }
}
