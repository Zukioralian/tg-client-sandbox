package org.telegram.ui.Opexgram;

public final class tf7 implements vg7 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public tf7(int i) {
        this.a = (byte) i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return vg7.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vg7)) {
            return false;
        }
        vg7 vg7Var = (vg7) obj;
        return this.a == vg7Var.zza() && mg7.a.equals(vg7Var.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (mg7.a.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + mg7.a + ')';
    }

    @Override // vg7
    public final int zza() {
        return this.a;
    }

    @Override // vg7
    public final mg7 zzb() {
        return mg7.a;
    }
}
