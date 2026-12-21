package org.telegram.ui.Opexgram;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

public final class yo6 implements wa6 {
    public final sr4 a = new sr4();
    public final boolean b;
    public final int c;
    public final int d;
    public final String e;
    public final float f;
    public final int h;

    public yo6(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.c = 0;
            this.d = -1;
            this.e = "sans-serif";
            this.b = false;
            this.f = 0.85f;
            this.h = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.c = bArr[24];
        this.d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.e = "Serif".equals(new String(bArr, 43, bArr.length - 43, StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.h = i;
        boolean z = (bArr[0] & 32) != 0;
        this.b = z;
        if (z) {
            this.f = et6.h((((bArr[10] & 255) << 8) | (bArr[11] & 255)) / i, 0.0f, 0.95f);
        } else {
            this.f = 0.85f;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(((i & 255) << 24) | (i >>> 8)), i3, i4, i5 | 33);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            if ((i & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            } else {
                if (z || z2) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wa6
    public final void C(byte[] bArr, int i, int i2, va6 va6Var, m01 m01Var) {
        String y;
        int i3;
        int i4;
        sr4 sr4Var = this.a;
        sr4Var.L(i + i2, bArr);
        sr4Var.N(i);
        int i5 = 1;
        int i6 = 0;
        int i7 = 2;
        wy8.g(sr4Var.a() >= 2);
        int H = sr4Var.H();
        if (H == 0) {
            y = "";
        } else {
            int i8 = sr4Var.b;
            Charset J = sr4Var.J();
            int i9 = H - (sr4Var.b - i8);
            if (J == null) {
                J = StandardCharsets.UTF_8;
            }
            y = sr4Var.y(i9, J);
        }
        if (y.isEmpty()) {
            qj2 qj2Var = sj2.b;
            m01Var.accept(new p61(-9223372036854775807L, -9223372036854775807L, gb5.e));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y);
        b(spannableStringBuilder, this.c, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.d, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.e;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f = this.f;
        while (sr4Var.a() >= 8) {
            int i10 = sr4Var.b;
            int m = sr4Var.m();
            int m2 = sr4Var.m();
            if (m2 == 1937013100) {
                wy8.g(sr4Var.a() >= i7 ? i5 : i6);
                int H2 = sr4Var.H();
                int i11 = i6;
                while (i11 < H2) {
                    wy8.g(sr4Var.a() >= 12 ? i5 : i6);
                    int H3 = sr4Var.H();
                    int H4 = sr4Var.H();
                    sr4Var.O(i7);
                    int i12 = i11;
                    int A = sr4Var.A();
                    sr4Var.O(i5);
                    int m3 = sr4Var.m();
                    if (H4 > spannableStringBuilder.length()) {
                        StringBuilder r = rq5.r(H4, "Truncating styl end (", ") to cueText.length() (");
                        r.append(spannableStringBuilder.length());
                        r.append(").");
                        ak7.f("Tx3gParser", r.toString());
                        H4 = spannableStringBuilder.length();
                    }
                    if (H3 >= H4) {
                        ak7.f("Tx3gParser", "Ignoring styl with start (" + H3 + ") >= end (" + H4 + ").");
                        i4 = i12;
                    } else {
                        i4 = i12;
                        int i13 = H4;
                        b(spannableStringBuilder, A, this.c, H3, i13, 0);
                        a(spannableStringBuilder, m3, this.d, H3, i13, 0);
                    }
                    i11 = i4 + 1;
                    i5 = 1;
                    i6 = 0;
                    i7 = 2;
                }
                i3 = i7;
            } else if (m2 == 1952608120 && this.b) {
                i3 = 2;
                wy8.g(sr4Var.a() >= 2);
                f = et6.h(sr4Var.H() / this.h, 0.0f, 0.95f);
            } else {
                i3 = 2;
            }
            sr4Var.N(i10 + m);
            i7 = i3;
            i5 = 1;
            i6 = 0;
        }
        m01Var.accept(new p61(-9223372036854775807L, -9223372036854775807L, sj2.u(new m61(spannableStringBuilder, null, null, null, f, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0))));
    }

    @Override // wa6
    public final int F() {
        return 2;
    }

    @Override // wa6
    public final void reset() {
    }

    @Override // wa6
    public final /* synthetic */ ma6 t(int i, int i2, byte[] bArr) {
        return rq5.d(this, bArr, i2);
    }
}
