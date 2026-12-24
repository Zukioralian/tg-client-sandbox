package org.telegram.ui.Opexgram;

public final class op7 implements ur7 {
    public final short a;

    /* JADX WARN: Multi-variable type inference failed */
    public op7(int i) {
        this.a = (short) (i);
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return ur7.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur7)) {
            return false;
        }
        ur7 ur7Var = (ur7) obj;
        return this.a == ur7Var.zza() && or7.a.equals(ur7Var.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (or7.a.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + or7.a + ')';
    }

    @Override // ur7
    public final int zza() {
        return this.a;
    }

    @Override // ur7
    public final or7 zzb() {
        return or7.a;
    }
}
