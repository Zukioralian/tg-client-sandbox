package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;

public final class t44 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public t44(s44 s44Var) {
        boolean z;
        boolean e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = s44Var.a;
        ByteBuffer byteBuffer = s44Var.b;
        boolean z2 = true;
        wy8.g(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        cb0 cb0Var = new cb0(bArr, remaining);
        this.g = cb0Var.f(3);
        cb0Var.m();
        boolean e2 = cb0Var.e();
        this.a = e2;
        if (e2) {
            cb0Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (cb0Var.e()) {
                cb0Var.n(64);
                if (cb0Var.e()) {
                    int i = 0;
                    while (!cb0Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        cb0Var.n(i);
                    }
                }
                boolean e3 = cb0Var.e();
                this.b = e3;
                if (e3) {
                    cb0Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.h = cb0Var.e();
            int f = cb0Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                cb0Var.n(12);
                if (i2 == 0) {
                    if (cb0Var.f(5) > 7) {
                        cb0Var.e();
                    }
                } else if (cb0Var.f(5) > 7) {
                    cb0Var.m();
                }
                if (this.b) {
                    cb0Var.m();
                }
                if (this.h && cb0Var.e()) {
                    if (i2 == 0) {
                        cb0Var.f(4);
                    } else {
                        cb0Var.n(4);
                    }
                }
            }
        }
        int f2 = cb0Var.f(4);
        int f3 = cb0Var.f(4);
        cb0Var.n(f2 + 1);
        cb0Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z = false;
        } else {
            z = cb0Var.e();
            this.c = z;
        }
        if (z) {
            cb0Var.n(4);
            cb0Var.n(3);
        }
        cb0Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            cb0Var.n(4);
            boolean e4 = cb0Var.e();
            if (e4) {
                cb0Var.n(2);
            }
            if (cb0Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = cb0Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (cb0Var.e()) {
                this.e = true;
            } else {
                this.e = cb0Var.e();
            }
            if (e4) {
                this.f = cb0Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        cb0Var.n(3);
        boolean e5 = (this.g == 2 && cb0Var.e()) ? cb0Var.e() : false;
        boolean e6 = this.g != 1 ? cb0Var.e() : false;
        if (cb0Var.e()) {
            b2 = (byte) cb0Var.f(8);
            b3 = (byte) cb0Var.f(8);
            b = (byte) cb0Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (e6) {
            cb0Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            cb0Var.m();
            int i3 = this.g;
            boolean subsampling;
            if (i3 == 0) {
                subsampling = true;
            } else if (i3 == 1) {
                subsampling = false;
                z2 = false;
            } else if (e5) {
                boolean e7 = cb0Var.e();
                z2 = e7 ? cb0Var.e() : false;
                subsampling = e7;
            } else {
                z2 = false;
                subsampling = true;
            }
            if (subsampling && z2) {
                cb0Var.f(2);
            }
        }
        cb0Var.m();
    }
}
