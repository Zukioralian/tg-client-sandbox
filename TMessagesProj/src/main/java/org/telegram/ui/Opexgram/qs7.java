package org.telegram.ui.Opexgram;

public final class qs7 implements yt7 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public qs7(int i) {
        this.a = (byte) (i);
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return yt7.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt7)) {
            return false;
        }
        yt7 yt7Var = (yt7) obj;
        return this.a == yt7Var.zza() && st7.a.equals(yt7Var.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (st7.a.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + st7.a + ')';
    }

    @Override // yt7
    public final int zza() {
        return this.a;
    }

    @Override // yt7
    public final st7 zzb() {
        return st7.a;
    }
}
