package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;

public final class m84 implements n84 {
    public final /* synthetic */ o84 a;
    public final /* synthetic */ n84 b;

    public m84(o84 o84Var, n84 n84Var) {
        this.a = o84Var;
        this.b = n84Var;
    }

    @Override // n84
    public final void onAsking(int i) {
        eh4 eh4Var = (eh4) this.a.d;
        if (eh4Var != null) {
            float clamp = Utilities.clamp(0.8f, 1.0f, 0.0f);
            eh4Var.g = clamp;
            d52 d52Var = eh4Var.f;
            if (d52Var != null) {
                d52Var.y = Utilities.clamp(clamp, 1.0f, 0.0f);
                d52Var.invalidateSelf();
            }
        }
        this.b.onAsking(i);
    }

    @Override // n84
    public final void onLoading(int i, int i2) {
        float f = i2 <= 0 ? 0.0f : (i * 0.6f) / i2;
        eh4 eh4Var = (eh4) this.a.d;
        if (eh4Var != null) {
            float clamp = Utilities.clamp(f, 1.0f, 0.0f);
            eh4Var.g = clamp;
            d52 d52Var = eh4Var.f;
            if (d52Var != null) {
                d52Var.y = Utilities.clamp(clamp, 1.0f, 0.0f);
                d52Var.invalidateSelf();
            }
        }
        this.b.onLoading(i, i2);
    }
}
