package org.telegram.ui.Opexgram;
import java.util.Locale;

public final class cs {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public cs(String str, int i, int i2, int i3, int i4) {
        this.a = (byte) (i);
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder r = rq5.r(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = et6.a;
        Locale locale = Locale.US;
        r.append(String.format(locale, "%02d", objArr));
        r.append(z ? "H" : "M");
        r.append(".");
        r.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return r.toString();
    }

    public static cs b(byte[] bArr) {
        try {
        try {
            cb0 cb0Var = new cb0(bArr, bArr.length);
            cb0Var.m();
            int f = cb0Var.f(7);
            if (f != 1) {
                ak7.f("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = cb0Var.f(3);
            int f3 = cb0Var.f(5);
            boolean e = cb0Var.e();
            int i = cb0Var.e() ? cb0Var.e() ? 12 : 10 : 8;
            cb0Var.n(13);
            String a = a(f2, f3, i, e);
            if (cb0Var.b() <= 0) {
                return new cs(i, a);
            }
            cb0Var.m();
            int f4 = cb0Var.f(4);
            if (f4 != 1) {
                ak7.e("Av1Config", "Unsupported obu_type: " + f4);
                return new cs(i, a);
            }
            if (cb0Var.e()) {
                ak7.e("Av1Config", "Unsupported obu_extension_flag");
                return new cs(i, a);
            }
            boolean e2 = cb0Var.e();
            cb0Var.m();
            if (e2 && cb0Var.f(8) > 127) {
                ak7.e("Av1Config", "Excessive obu_size");
                return new cs(i, a);
            }
            int f5 = cb0Var.f(3);
            cb0Var.m();
            if (cb0Var.e()) {
                ak7.e("Av1Config", "Unsupported reduced_still_picture_header");
                return new cs(i, a);
            }
            if (cb0Var.e()) {
                ak7.e("Av1Config", "Unsupported timing_info_present_flag");
                return new cs(i, a);
            }
            if (cb0Var.e()) {
                ak7.e("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new cs(i, a);
            }
            int f6 = cb0Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                cb0Var.n(12);
                if (cb0Var.f(5) > 7) {
                    cb0Var.m();
                }
            }
            int f7 = cb0Var.f(4);
            int f8 = cb0Var.f(4);
            cb0Var.n(f7 + 1);
            cb0Var.n(f8 + 1);
            if (cb0Var.e()) {
                cb0Var.n(7);
            }
            cb0Var.n(7);
            boolean e3 = cb0Var.e();
            if (e3) {
                cb0Var.n(2);
            }
            if ((cb0Var.e() ? 2 : cb0Var.f(1)) > 0 && !cb0Var.e()) {
                cb0Var.n(1);
            }
            if (e3) {
                cb0Var.n(3);
            }
            cb0Var.n(3);
            boolean e4 = cb0Var.e();
            if (f5 == 2 && e4) {
                cb0Var.m();
            }
            if (f5 != 1 && cb0Var.e()) {
                z = true;
            }
            if (!cb0Var.e()) {
                return new cs(i, a);
            }
            int f9 = cb0Var.f(8);
            int f10 = cb0Var.f(8);
            return new cs(a, i, xv0.f(f9), ((z || f9 != 1 || f10 != 13 || cb0Var.f(8) != 0) ? cb0Var.f(1) : 1) == 1 ? 1 : 2, xv0.g(f10));
        } catch (RuntimeException e5) {
            throw wr4.a("Error parsing AV1 config", e5);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public cs(int i, String str) {
        this(str, i, -1, -1, -1);
    }
}
