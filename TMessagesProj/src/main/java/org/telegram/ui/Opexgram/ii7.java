package org.telegram.ui.Opexgram;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public abstract class ii7 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};

    public static void a(tx txVar, StringBuilder sb, int i, boolean z) {
        try {
        while (i > 1) {
            if (txVar.d() < 11) {
                throw u02.a();
            }
            int e = txVar.e(11);
            sb.append(f(e / 45));
            sb.append(f(e % 45));
            i -= 2;
        }
        if (i == 1) {
            if (txVar.d() < 6) {
                throw u02.a();
            }
            sb.append(f(txVar.e(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    /* JADX WARN: Removed duplicated region for block: B:131:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(tx txVar, StringBuilder sb, int i, ke0 ke0Var, ArrayList arrayList) {
        try {
        Charset forName;
        boolean z = false;
        byte b;
        if ((i << 3) > txVar.d()) {
            throw u02.a();
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) txVar.e(8);
        }
        if (ke0Var == null) {
            Charset charset = i96.b;
            boolean z2 = true;
            if (i <= 2 || !(((b = bArr[0]) == -2 && bArr[1] == -1) || (b == -1 && bArr[1] == -2))) {
                boolean z3 = charset != null;
                boolean z4 = i > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                boolean z5 = z3;
                boolean z6 = true;
                while (i6 < i && (z2 || z5 || z6)) {
                    Charset charset2 = charset;
                    byte b2 = bArr[i6];
                    boolean z7 = z2;
                    int i15 = b2 & 255;
                    if (z6) {
                        if (i7 <= 0) {
                            z = z6;
                            if ((b2 & 128) != 0) {
                                if ((b2 & 64) != 0) {
                                    int i16 = i7 + 1;
                                    if ((b2 & 32) == 0) {
                                        i9++;
                                    } else {
                                        i16 = i7 + 2;
                                        if ((b2 & 16) == 0) {
                                            i10++;
                                        } else {
                                            i7 += 3;
                                            if ((b2 & 8) == 0) {
                                                i11++;
                                            }
                                        }
                                    }
                                    i7 = i16;
                                }
                            }
                        } else if ((b2 & 128) != 0) {
                            i7--;
                            if (z7) {
                                if (i15 > 127 && i15 < 160) {
                                    z7 = false;
                                } else if (i15 > 159 && (i15 < 192 || i15 == 215 || i15 == 247)) {
                                    i12++;
                                }
                            }
                            if (z5) {
                                if (i8 > 0) {
                                    if (i15 >= 64 && i15 != 127 && i15 <= 252) {
                                        i8--;
                                    }
                                    z5 = false;
                                } else {
                                    if (i15 != 128 && i15 != 160 && i15 <= 239) {
                                        if (i15 <= 160 || i15 >= 224) {
                                            if (i15 > 127) {
                                                i8++;
                                                int i17 = i13 + 1;
                                                if (i17 > i4) {
                                                    i4 = i17;
                                                    i13 = i4;
                                                } else {
                                                    i13 = i17;
                                                }
                                            } else {
                                                i13 = 0;
                                            }
                                            i14 = 0;
                                        } else {
                                            i5++;
                                            int i18 = i14 + 1;
                                            if (i18 > i2) {
                                                i2 = i18;
                                                i14 = i2;
                                            } else {
                                                i14 = i18;
                                            }
                                            i13 = 0;
                                        }
                                    }
                                    z5 = false;
                                }
                            }
                            i6++;
                            charset = charset2;
                            z2 = z7;
                        }
                        z6 = false;
                        if (z7) {
                        }
                        if (z5) {
                        }
                        i6++;
                        charset = charset2;
                        z2 = z7;
                    } else {
                        z = z6;
                    }
                    z6 = z;
                    if (z7) {
                    }
                    if (z5) {
                    }
                    i6++;
                    charset = charset2;
                    z2 = z7;
                }
                Charset charset3 = charset;
                boolean z8 = z2;
                boolean z9 = z6;
                boolean z10 = (!z9 || i7 <= 0) ? z9 : false;
                boolean z11 = (!z5 || i8 <= 0) ? z5 : false;
                if (!z10 || (!z4 && i9 + i10 + i11 <= 0)) {
                    if (!z11 || (!i96.d && i2 < 3 && i4 < 3)) {
                        if (z8) {
                            if (!z11) {
                                forName = StandardCharsets.ISO_8859_1;
                            } else if ((i2 != 2 || i5 != 2) && i12 * 10 < i) {
                                forName = StandardCharsets.ISO_8859_1;
                            }
                        } else if (!z11) {
                            forName = z10 ? StandardCharsets.UTF_8 : i96.a;
                        }
                    }
                    forName = charset3;
                } else {
                    forName = StandardCharsets.UTF_8;
                }
            } else {
                forName = StandardCharsets.UTF_16;
            }
        } else {
            forName = Charset.forName(ke0Var.name());
        }
        sb.append(new String(bArr, forName));
        arrayList.add(bArr);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static void c(tx txVar, StringBuilder sb, int i) {
        try {
        if (i96.c == null) {
            throw u02.a();
        }
        if (i * 13 > txVar.d()) {
            throw u02.a();
        }
        byte[] bArr = new byte[i << 1];
        int i2 = 0;
        while (i > 0) {
            int e = txVar.e(13);
            int i3 = ((e / 96) << 8) | (e % 96);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) ((i4 >> 8) & 255);
            bArr[i2 + 1] = (byte) (i4 & 255);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, i96.c));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static void d(tx txVar, StringBuilder sb, int i) {
        try {
        if (i96.b == null) {
            throw u02.a();
        }
        if (i * 13 > txVar.d()) {
            throw u02.a();
        }
        byte[] bArr = new byte[i << 1];
        int i2 = 0;
        while (i > 0) {
            int e = txVar.e(13);
            int i3 = ((e / 192) << 8) | (e % 192);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, i96.b));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static void e(tx txVar, StringBuilder sb, int i) {
        try {
        while (i >= 3) {
            if (txVar.d() < 10) {
                throw u02.a();
            }
            int e = txVar.e(10);
            if (e >= 1000) {
                throw u02.a();
            }
            sb.append(f(e / 100));
            sb.append(f((e / 10) % 10));
            sb.append(f(e % 10));
            i -= 3;
        }
        if (i == 2) {
            if (txVar.d() < 7) {
                throw u02.a();
            }
            int e2 = txVar.e(7);
            if (e2 >= 100) {
                throw u02.a();
            }
            sb.append(f(e2 / 10));
            sb.append(f(e2 % 10));
            return;
        }
        if (i == 1) {
            if (txVar.d() < 4) {
                throw u02.a();
            }
            int e3 = txVar.e(4);
            if (e3 >= 10) {
                throw u02.a();
            }
            sb.append(f(e3));
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static char f(int i) {
        try {
        if (i < 45) {
            return a[i];
        }
        throw u02.a();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
