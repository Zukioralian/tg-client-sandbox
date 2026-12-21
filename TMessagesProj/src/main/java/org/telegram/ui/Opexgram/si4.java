package org.telegram.ui.Opexgram;

public final /* synthetic */ class si4 implements al4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ si4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
        this.d = f2;
    }

    @Override // al4
    public final void b(float f) {
        byte b = this.a;
        float f2 = this.d;
        float f3 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                ti4 ti4Var = (ti4) obj;
                ti4Var.a((1.0f - f) * f3, nv1.y(ti4Var.h, f2, f, f2));
                break;
            case 1:
                ti4 ti4Var2 = (ti4) obj;
                ti4Var2.a((1.0f - f) * f3, nv1.y(ti4Var2.h, f2, f, f2));
                break;
            default:
                vm4 vm4Var = (vm4) obj;
                vm4Var.z = (1.0f - f) * f3;
                vm4Var.y = nv1.y(vm4Var.x, f2, f, f2);
                break;
        }
    }
}
