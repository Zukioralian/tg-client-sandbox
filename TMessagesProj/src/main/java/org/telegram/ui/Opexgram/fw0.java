package org.telegram.ui.Opexgram;
import android.os.Bundle;

public final class fw0 {
    public lr5 a;
    public oj2 f;
    public Object g;
    public final int c = 0;
    public final Bundle d = Bundle.EMPTY;
    public int b = -1;
    public final boolean e = true;

    public final gw0 a() {
        int i;
        wy8.o("Exactly one of sessionCommand and playerCommand should be set", (this.a == null) != (this.b == -1));
        if (this.f == null) {
            int i2 = this.b;
            if (i2 != 1) {
                if (i2 != 11 && i2 != 7) {
                    i = 6;
                    if (i2 != 6) {
                        if (i2 == 12 || i2 == 9 || i2 == 8) {
                            i = 3;
                        }
                    }
                }
                i = 2;
            } else {
                i = 1;
            }
            this.f = new oj2(1, new int[]{i});
        }
        return new gw0(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
