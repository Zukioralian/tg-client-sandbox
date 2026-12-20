package org.telegram.ui.Opexgram;

public final /* synthetic */ class b90 implements l42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b90(fy3 fy3Var, ey3 ey3Var) {
        this.a = (byte) 1;
        this.b = fy3Var;
    }

    @Override // l42
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((x0) obj4).invoke((Throwable) obj);
                break;
            case 1:
                fy3 fy3Var = (fy3) obj4;
                fy3.h.set(fy3Var, null);
                fy3Var.e(null);
                break;
            default:
                ((go5) obj4).b();
                break;
        }
        return kr6Var;
    }

    public /* synthetic */ b90(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
