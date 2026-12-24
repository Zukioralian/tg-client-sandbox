package org.telegram.ui.Opexgram;

public final class fl implements t45 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public fl(int i) {
        this.a = (byte) (i);
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return t45.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t45)) {
            return false;
        }
        t45 t45Var = (t45) obj;
        return this.a == t45Var.tag() && s45.DEFAULT.equals(t45Var.intEncoding());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (s45.DEFAULT.hashCode() ^ 2041407134);
    }

    @Override // t45
    public final s45 intEncoding() {
        return s45.DEFAULT;
    }

    @Override // t45
    public final int tag() {
        return this.a;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + s45.DEFAULT + ')';
    }
}
