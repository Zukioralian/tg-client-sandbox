package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

public final class ci extends v09 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ci(byte b) {
        this.a = b;
    }

    public static jq1 c(sr4 sr4Var) {
        String v = sr4Var.v();
        v.getClass();
        String v2 = sr4Var.v();
        v2.getClass();
        return new jq1(v, v2, sr4Var.u(), sr4Var.u(), Arrays.copyOfRange(sr4Var.a, sr4Var.b, sr4Var.c));
    }

    @Override // v09
    public final tu3 b(vu3 vu3Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                cb0 cb0Var = new cb0(byteBuffer.array(), byteBuffer.limit());
                cb0Var.n(12);
                int d = (cb0Var.d() + cb0Var.f(12)) - 4;
                cb0Var.n(44);
                cb0Var.o(cb0Var.f(12));
                cb0Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (cb0Var.d() < d) {
                    cb0Var.n(48);
                    int f = cb0Var.f(8);
                    cb0Var.n(4);
                    int d2 = cb0Var.d() + cb0Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (cb0Var.d() < d2) {
                        int f2 = cb0Var.f(8);
                        int f3 = cb0Var.f(8);
                        int d3 = cb0Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = cb0Var.f(16);
                            cb0Var.n(8);
                            if (f4 == 3) {
                                while (cb0Var.d() < d3) {
                                    int f5 = cb0Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    cb0Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = cb0Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        cb0Var.o(cb0Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            cb0Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        cb0Var.l(d3 << 3);
                    }
                    cb0Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new bi(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new tu3(arrayList);
            default:
                return new tu3(c(new sr4(byteBuffer.array(), byteBuffer.limit())));
        }
    }
}
