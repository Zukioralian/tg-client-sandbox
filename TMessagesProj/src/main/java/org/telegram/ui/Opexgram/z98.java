package org.telegram.ui.Opexgram;

public final class z98 implements k98 {
    public volatile k98 a;
    public Object b;

    public final String toString() {
        Object obj = this.a;
        if (obj == kf9.f) {
            obj = x93.j("<supplier that returned ", String.valueOf(this.b), ">");
        }
        return x93.j("Suppliers.memoize(", String.valueOf(obj), ")");
    }

    @Override // k98
    public final Object zza() {
        k98 k98Var = this.a;
        kf9 kf9Var = kf9.f;
        if (k98Var != kf9Var) {
            synchronized (this) {
                if (this.a != kf9Var) {
                    Object zza = this.a.zza();
                    this.b = zza;
                    this.a = kf9Var;
                    return zza;
                }
            }
        }
        return this.b;
    }
}
