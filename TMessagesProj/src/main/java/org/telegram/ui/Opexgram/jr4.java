package org.telegram.ui.Opexgram;
import android.graphics.Color;
import java.util.Arrays;

public final class jr4 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public jr4(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int i2 = cw0.i(4.5f, -1, i);
        int i3 = cw0.i(3.0f, -1, i);
        if (i2 != -1 && i3 != -1) {
            this.h = cw0.o(-1, i2);
            this.g = cw0.o(-1, i3);
            this.f = true;
            return;
        }
        int i4 = cw0.i(4.5f, -16777216, i);
        int i5 = cw0.i(3.0f, -16777216, i);
        if (i4 == -1 || i5 == -1) {
            this.h = i2 != -1 ? cw0.o(-1, i2) : cw0.o(-16777216, i4);
            this.g = i3 != -1 ? cw0.o(-1, i3) : cw0.o(-16777216, i5);
            this.f = true;
        } else {
            this.h = cw0.o(-16777216, i4);
            this.g = cw0.o(-16777216, i5);
            this.f = true;
        }
    }

    public final float[] b() {
        float[] fArr = this.i;
        if (fArr == null) {
            fArr = new float[3];
            this.i = fArr;
        }
        cw0.c(this.a, fArr, this.b, this.c);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jr4.class == obj.getClass()) {
            jr4 jr4Var = (jr4) obj;
            if (this.e == jr4Var.e && this.d == jr4Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(jr4.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
