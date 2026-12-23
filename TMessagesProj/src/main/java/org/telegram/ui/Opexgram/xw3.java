package org.telegram.ui.Opexgram;

public final class xw3 {
    public final byte a;
    public final byte b;
    public final float c;

    /* JADX WARN: Multi-variable type inference failed */
    public xw3(int i, int i2, float f) {
        this.a = (byte) i;
        this.b = (byte) i2;
        this.c = f;
    }

    public static xw3 a(int i) {
        int i2 = (i >> 13) & 7;
        if (i2 == 0) {
            return null;
        }
        return new xw3(i2, (i >> 10) & 7, ((i & 511) * ((i & t90.AUDIO_CONTENT_BUFFER_SIZE) != 0 ? -1 : 1)) / 10.0f);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xw3)) {
            return false;
        }
        xw3 xw3Var = (xw3) obj;
        return this.a == xw3Var.a && this.b == xw3Var.b && Float.compare(this.c, xw3Var.c) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.c) + (((this.a * 31) + this.b) * 31);
    }

    public final String toString() {
        return "GainField{name=" + ((int) this.a) + ", originator=" + ((int) this.b) + ", gain=" + this.c + '}';
    }
}
