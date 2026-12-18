package org.telegram.ui.Opexgram;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public abstract class ug4 {
    public static final int a = e("true");
    public static final int b = e("OTTO");
    public static final int c = e("ttcf");
    public static final int d = e("wOFF");
    public static final int e = e("wOF2");
    public static final int f = e("head");
    public static final int g = e("hhea");
    public static final int h = e("OS/2");
    public static final int i = e("name");
    public static final int j = e("cmap");
    public static final int k = e("fvar");
    public static final int l = e("MVAR");
    public static final int m = e("wght");
    public static final int[] n = {e("hasc"), e("hdsc"), e("hlgp")};
    public static final int o = e("xxxx");
    public static final String[] p = {"regular", "normal", "book", "roman", "standard"};

    public static int a(ByteBuffer byteBuffer, int i2, int i3) {
        int i4 = i3 + i2;
        int i5 = 0;
        int i6 = 0;
        while (i2 + 4 <= i4) {
            i6 += byteBuffer.getInt(i2);
            i2 += 4;
        }
        if (i2 < i4) {
            int i7 = 24;
            while (i2 < i4) {
                i5 |= (byteBuffer.get(i2) & 255) << i7;
                i2++;
                i7 -= 8;
            }
            return i6 + i5;
        }
        return i6;
    }

    public static boolean b(ByteBuffer byteBuffer, ls lsVar, int i2) {
        int i3 = lsVar.c;
        int i4 = lsVar.b;
        if (i3 >= 4) {
            int i5 = byteBuffer.getShort(i4 + 2) & 0xffff;
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = i4 + 4 + (i6 << 3);
                int i8 = i4 + i3;
                if (i7 + 8 > i8) {
                    break;
                }
                int i9 = byteBuffer.getShort(i7) & 0xffff;
                int i10 = byteBuffer.getShort(i7 + 2) & 0xffff;
                if (i9 == 0 || (i9 == 3 && (i10 == 1 || i10 == 10))) {
                    long j2 = i4 + (byteBuffer.getInt(i7 + 4) & 0xffffffffL);
                    if (4 + j2 <= i8) {
                        int i11 = (int) j2;
                        int i12 = byteBuffer.getShort(i11) & 0xffff;
                        if (i12 == 4 && i2 <= 0xffff && i11 + 14 <= i8) {
                            int i13 = (byteBuffer.getShort(i11 + 6) & 0xffff) / 2;
                            int i14 = i11 + 14;
                            int i15 = i14 + (i13 << 1) + 2;
                            int i16 = i15 + (i13 << 1);
                            int i17 = i16 + (i13 << 1);
                            if (i17 + (i13 << 1) <= i8) {
                                for (int i18 = 0; i18 < i13; i18++) {
                                    int i19 = i18 << 1;
                                    if ((byteBuffer.getShort(i14 + i19) & 0xffff) >= i2) {
                                        int i20 = byteBuffer.getShort(i15 + i19) & 0xffff;
                                        if (i20 <= i2) {
                                            short s = byteBuffer.getShort(i16 + i19);
                                            int i21 = i17 + i19;
                                            int i22 = byteBuffer.getShort(i21) & 0xffff;
                                            if (i22 == 0) {
                                                if (((i2 + s) & 0xffff) != 0) {
                                                    return true;
                                                }
                                            } else {
                                                int i23 = i21 + i22 + ((i2 - i20) << 1);
                                                if (i23 + 2 <= i8) {
                                                    int i24 = byteBuffer.getShort(i23) & 0xffff;
                                                    if (i24 != 0 && ((i24 + s) & 0xffff) != 0) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                        if (i12 == 12 && i11 + 16 <= i8) {
                            long j3 = byteBuffer.getInt(i11 + 12) & 0xffffffffL;
                            for (long j4 = 0; j4 < j3; j4++) {
                                long j5 = (i11 + 16) + (j4 * 12);
                                if (j5 + 12 > i8) {
                                    break;
                                }
                                int i25 = (int) j5;
                                long j6 = byteBuffer.getInt(i25) & 0xffffffffL;
                                long j7 = byteBuffer.getInt(i25 + 4) & 0xffffffffL;
                                long j8 = i2;
                                if (j8 >= j6 && j8 <= j7 && ((byteBuffer.getInt(i25 + 8) & 0xffffffffL) + j8) - j6 != 0) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String c(ByteBuffer byteBuffer, ls lsVar, int i2) {
        int i3 = lsVar.b;
        int i4 = byteBuffer.getShort(i3 + 2) & 0xffff;
        int i5 = (byteBuffer.getShort(i3 + 4) & 0xffff) + i3;
        String str = null;
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = i3 + 6 + (i7 * 12);
            if (i8 + 12 > lsVar.c + i3) {
                break;
            }
            if ((byteBuffer.getShort(i8 + 6) & 0xffff) == i2) {
                int i9 = byteBuffer.getShort(i8) & 0xffff;
                int i10 = byteBuffer.getShort(i8 + 2) & 0xffff;
                int i11 = byteBuffer.getShort(i8 + 4) & 0xffff;
                int i12 = 3;
                if (i9 == 3 && (i10 == 1 || i10 == 10)) {
                    if (i11 == 1033) {
                        i12 = 4;
                    }
                } else if (i9 == 0) {
                    i12 = 2;
                } else if (i9 == 1 && i10 == 0) {
                    i12 = 1;
                } else {
                    continue;
                }
                if (i12 > i6) {
                    int i13 = byteBuffer.getShort(i8 + 8) & 0xffff;
                    int i14 = (byteBuffer.getShort(i8 + 10) & 0xffff) + i5;
                    if (i13 != 0 && i14 + i13 <= byteBuffer.limit()) {
                        byte[] bArr = new byte[i13];
                        for (int i15 = 0; i15 < i13; i15++) {
                            bArr[i15] = byteBuffer.get(i14 + i15);
                        }
                        String trim = new String(bArr, i12 == 1 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_16BE).trim();
                        if (!trim.isEmpty()) {
                            str = trim;
                            i6 = i12;
                        }
                    }
                }
            }
        }
        return str;
    }

    public static gd2 d(byte[] bArr) throws tg4 {
        int i2;
        int i3;
        if (bArr.length < 12) {
            throw new tg4(1);
        }
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        int i4 = wrap.getInt(0);
        if (i4 == c) {
            throw new tg4(2);
        }
        if (i4 == d || i4 == e) {
            throw new tg4(3);
        }
        if (i4 != 65536 && i4 != a && i4 != b) {
            throw new tg4(1);
        }
        int i5 = wrap.getShort(4) & 0xffff;
        if ((i5 << 4) + 12 > bArr.length) {
            throw new tg4(1);
        }
        ls lsVar = null;
        ls lsVar2 = null;
        ls lsVar3 = null;
        ls lsVar4 = null;
        ls lsVar5 = null;
        ls lsVar6 = null;
        ls lsVar7 = null;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = (i6 << 4) + 12;
            long j2 = wrap.getInt((i6 << 4) + 20) & 0xffffffffL;
            long j3 = wrap.getInt((i6 << 4) + 24) & 0xffffffffL;
            if (j2 + j3 > bArr.length) {
                throw new tg4(1);
            }
            ls lsVar8 = new ls(i7, (int) j2, (int) j3);
            int i8 = wrap.getInt(i7);
            if (i8 == f) {
                lsVar3 = lsVar8;
            } else if (i8 == g) {
                lsVar4 = lsVar8;
            } else if (i8 == h) {
                lsVar7 = lsVar8;
            } else if (i8 == i) {
                lsVar2 = lsVar8;
            } else if (i8 == j) {
                lsVar5 = lsVar8;
            } else if (i8 == k) {
                lsVar6 = lsVar8;
            } else if (i8 == l) {
                lsVar = lsVar8;
            }
        }
        if (lsVar3 == null || lsVar3.c < 54 || lsVar4 == null || lsVar4.c < 36 || lsVar5 == null) {
            throw new tg4(1);
        }
        int i9 = lsVar3.b;
        int i10 = lsVar4.b;
        int i11 = wrap.getShort(i9 + 18) & 0xffff;
        if (i11 < 16 || i11 > 16384) {
            throw new tg4(1);
        }
        boolean z = b(wrap, lsVar5, 65) || b(wrap, lsVar5, 97);
        boolean z2 = b(wrap, lsVar5, 1046) || b(wrap, lsVar5, 1078);
        if (!z && !z2) {
            throw new tg4(5);
        }
        if (lsVar6 != null && lsVar6.c >= 16) {
            int i12 = lsVar6.b;
            int i13 = (wrap.getShort(i12 + 4) & 0xffff) + i12;
            int i14 = wrap.getShort(i12 + 8) & 0xffff;
            int i15 = wrap.getShort(i12 + 10) & 0xffff;
            for (int i16 = 0; i16 < i14 && i15 >= 20; i16++) {
                int i17 = (i16 * i15) + i13;
                if (i17 + 20 > i12 + lsVar6.c) {
                    break;
                }
                if (wrap.getInt(i17) == m) {
                    i3 = Math.round(wrap.getInt(i17 + 4) / 65536.0f);
                    i2 = Math.round(wrap.getInt(i17 + 12) / 65536.0f);
                    break;
                }
            }
        }
        i2 = 0;
        i3 = 0;
        if (i2 <= i3) {
            i2 = 400;
            int i18 = (lsVar7 == null || lsVar7.c < 6) ? 400 : wrap.getShort(lsVar7.b + 4) & 0xffff;
            if (i18 >= 1 && i18 <= 1000) {
                i2 = i18;
            }
            i3 = i2;
        }
        float f2 = i11;
        short round = (short) Math.round(0.928f * f2);
        short round2 = (short) Math.round((-0.244f) * f2);
        wrap.putShort(i10 + 4, round);
        wrap.putShort(i10 + 6, round2);
        wrap.putShort(i10 + 8, (short) 0);
        int i19 = i9 + 42;
        short max = (short) Math.max(wrap.getShort(i19), Math.round(1.056f * f2));
        int i20 = i9 + 38;
        short min = (short) Math.min(wrap.getShort(i20), Math.round(f2 * (-0.271f)));
        wrap.putShort(i20, min);
        wrap.putShort(i19, max);
        if (lsVar7 != null && lsVar7.c >= 78) {
            int i21 = lsVar7.b;
            int i22 = i21 + 62;
            wrap.putShort(i22, (short) (wrap.getShort(i22) | 128));
            wrap.putShort(i21 + 68, round);
            wrap.putShort(i21 + 70, round2);
            wrap.putShort(i21 + 72, (short) 0);
            wrap.putShort(i21 + 74, (short) Math.max((int) max, (int) round));
            wrap.putShort(i21 + 76, (short) Math.max(-min, -round2));
        }
        if (lsVar != null && lsVar.c >= 12) {
            int i23 = lsVar.b;
            int i24 = wrap.getShort(i23 + 6) & 0xffff;
            int i25 = wrap.getShort(i23 + 8) & 0xffff;
            for (int i26 = 0; i26 < i25 && i24 >= 4; i26++) {
                int i27 = i23 + 12 + (i26 * i24);
                if (i27 + 4 > i23 + lsVar.c) {
                    break;
                }
                int i28 = wrap.getInt(i27);
                for (int i29 : n) {
                    if (i28 == i29) {
                        wrap.putInt(i27, o);
                    }
                }
            }
        }
        int i30 = i9 + 8;
        wrap.putInt(i30, 0);
        f(wrap, lsVar3);
        f(wrap, lsVar4);
        if (lsVar7 != null) {
            f(wrap, lsVar7);
        }
        if (lsVar != null) {
            f(wrap, lsVar);
        }
        wrap.putInt(i30, (-1313820742) - a(wrap, 0, bArr.length));
        String str = null;
        if (lsVar2 != null && lsVar2.c >= 6) {
            String c2 = c(wrap, lsVar2, 16);
            if (c2 == null) {
                c2 = c(wrap, lsVar2, 1);
            }
            if (c2 != null) {
                String c3 = c(wrap, lsVar2, 17);
                if (c3 == null) {
                    c3 = c(wrap, lsVar2, 2);
                }
                if (c3 != null && !c3.isEmpty()) {
                    Locale locale = Locale.ROOT;
                    if (!c2.toLowerCase(locale).endsWith(c3.toLowerCase(locale))) {
                        String[] strArr = p;
                        int length = strArr.length;
                        int i31 = 0;
                        while (true) {
                            if (i31 < length) {
                                if (strArr[i31].equalsIgnoreCase(c3)) {
                                    break;
                                }
                                i31++;
                            } else {
                                c2 = c2 + " " + c3;
                                break;
                            }
                        }
                    }
                }
                str = c2;
            }
        }
        gd2 gd2Var = new gd2();
        gd2Var.d = str;
        gd2Var.a = i3;
        gd2Var.b = i2;
        gd2Var.c = z2;
        return gd2Var;
    }

    public static int e(String str) {
        return (str.charAt(0) << 24) | (str.charAt(1) << 16) | (str.charAt(2) << 8) | str.charAt(3);
    }

    public static void f(ByteBuffer byteBuffer, ls lsVar) {
        byteBuffer.putInt(lsVar.a + 4, a(byteBuffer, lsVar.b, lsVar.c));
    }
}
