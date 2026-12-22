package org.telegram.ui.Opexgram;

public final class o29 implements w39 {
    public w39[] a;

    @Override // w39
    public final boolean zza(Class cls) {
        for (w39 w39Var : this.a) {
            if (w39Var.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // w39
    public final l69 zzb(Class cls) {
        for (w39 w39Var : this.a) {
            if (w39Var.zza(cls)) {
                return w39Var.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
