package org.telegram.ui.Opexgram;

public final class qg7 implements yh7 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public qg7(int i) {
        this.a = (byte) (i);
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return yh7.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh7)) {
            return false;
        }
        yh7 yh7Var = (yh7) obj;
        return this.a == yh7Var.zza() && sh7.a.equals(yh7Var.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (sh7.a.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + sh7.a + ')';
    }

    @Override // yh7
    public final int zza() {
        return this.a;
    }

    @Override // yh7
    public final sh7 zzb() {
        return sh7.a;
    }
}
