package org.telegram.ui.Opexgram;
import java.nio.ByteOrder;
import java.util.Collections;

public final class jy1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final pr1 k;
    public final tu3 l;

    public jy1(byte[] bArr, int i) {
        cb0 cb0Var = new cb0(bArr, bArr.length);
        cb0Var.l(i << 3);
        this.a = cb0Var.f(16);
        this.b = cb0Var.f(16);
        this.c = cb0Var.f(24);
        this.d = cb0Var.f(24);
        int f = cb0Var.f(20);
        this.e = f;
        this.f = d(f);
        this.g = cb0Var.f(3) + 1;
        int f2 = cb0Var.f(5) + 1;
        this.h = f2;
        this.i = a(f2);
        this.j = cb0Var.h(36);
        this.k = null;
        this.l = null;
    }

    public static int a(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 20) {
            return 5;
        }
        if (i != 24) {
            return i != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int d(int i) {
        switch (i) {
            case 8000:
                return 4;
            case t90.AUDIO_CONTENT_SAMPLING_RATE /* 16000 */:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.e;
    }

    public final t02 c(byte[] bArr, tu3 tu3Var) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        tu3 tu3Var2 = this.l;
        if (tu3Var2 != null) {
            tu3Var = tu3Var2.b(tu3Var);
        }
        s02 s02Var = new s02();
        s02Var.s = ev3.n("audio/flac");
        s02Var.t = i;
        s02Var.M = this.g;
        s02Var.O = this.e;
        String str = et6.a;
        s02Var.P = et6.F(this.h, ByteOrder.LITTLE_ENDIAN);
        s02Var.v = Collections.singletonList(bArr);
        s02Var.l = tu3Var;
        return new t02(s02Var);
    }

    public jy1(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, pr1 pr1Var, tu3 tu3Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = d(i5);
        this.g = i6;
        this.h = i7;
        this.i = a(i7);
        this.j = j;
        this.k = pr1Var;
        this.l = tu3Var;
    }
}
