package org.telegram.ui.Opexgram;
import android.graphics.Path;

import java.util.ArrayList;

public abstract class my8 {
    public static boolean a(at4[] at4VarArr, at4[] at4VarArr2) {
        int i;
        if (at4VarArr != null && at4VarArr2 != null && at4VarArr.length == at4VarArr2.length) {
            for (i = 0; i < at4VarArr.length; i++) {
                at4 at4Var = at4VarArr[i];
                char c = at4Var.a;
                at4 at4Var2 = at4VarArr2[i];
                i = (c == at4Var2.a && at4Var.b.length == at4Var2.b.length) ? i + 1 : 0;
            }
            return true;
        }
        return false;
    }

    public static float[] b(float[] fArr, int i) {
        if (i < 0) {
            eu4.f();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int min = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, min);
        return fArr2;
    }

    public static at4[] c(String str) {
        ArrayList<at4> nodes = new ArrayList<>();
        int start = 0;
        int end = 1;
        while (end < str.length()) {
            while (end < str.length()) {
                char ch = str.charAt(end);
                if (((ch - 'Z') * (ch - 'A') <= 0 || (ch - 'z') * (ch - 'a') <= 0) && ch != 'e' && ch != 'E') {
                    break;
                }
                end++;
            }
            String segment = str.substring(start, end).trim();
            if (!segment.isEmpty()) {
                char command = segment.charAt(0);
                float[] values;
                if (command == 'z' || command == 'Z') {
                    values = new float[0];
                } else {
                    try {
                        float[] buffer = new float[segment.length()];
                        int count = 0;
                        int pos = 1;
                        while (pos < segment.length()) {
                            int cursor = pos;
                            boolean exponent = false;
                            boolean dot = false;
                            boolean reuse = false;
                            while (cursor < segment.length()) {
                                char ch = segment.charAt(cursor);
                                if (ch == ' ' || ch == ',') {
                                    break;
                                }
                                if ((ch == '-' && cursor != pos && !exponent) || (ch == '.' && dot)) {
                                    reuse = true;
                                    break;
                                }
                                if (ch == '.') {
                                    dot = true;
                                }
                                exponent = ch == 'e' || ch == 'E';
                                cursor++;
                            }
                            if (pos < cursor) {
                                buffer[count++] = Float.parseFloat(segment.substring(pos, cursor));
                            }
                            pos = reuse ? cursor : cursor + 1;
                        }
                        values = b(buffer, count);
                    } catch (NumberFormatException e) {
                        le6.g(x93.j("error in parsing \"", segment, "\""), e);
                        return null;
                    }
                }
                nodes.add(new at4(command, values));
            }
            start = end++;
        }
        if (end - start == 1 && start < str.length()) {
            nodes.add(new at4(str.charAt(start), new float[0]));
        }
        return nodes.toArray(new at4[0]);
    }

    public static Path d(String str) {
        Path path = new Path();
        try {
            f(c(str), path);
            return path;
        } catch (RuntimeException e) {
            le6.g("Error in parsing ".concat(str), e);
            return null;
        }
    }

    public static at4[] e(at4[] at4VarArr) {
        at4[] at4VarArr2 = new at4[at4VarArr.length];
        for (int i = 0; i < at4VarArr.length; i++) {
            at4VarArr2[i] = new at4(at4VarArr[i]);
        }
        return at4VarArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void f(at4[] at4VarArr, Path path) {
        int i;
        float[] fArr;
        int i2;
        at4 at4Var;
        int i3;
        char c;
        float f;
        float f2;
        at4 at4Var2;
        boolean z;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7;
        float f8;
        float f9;
        float f10;
        at4[] at4VarArr2 = at4VarArr;
        Path path2 = path;
        float[] fArr2 = new float[6];
        int length = at4VarArr2.length;
        int i4 = 0;
        int i5 = 0;
        char c2 = 'm';
        while (i5 < length) {
            at4 at4Var3 = at4VarArr2[i5];
            char c3 = at4Var3.a;
            float[] fArr3 = at4Var3.b;
            float f11 = fArr2[i4];
            float f12 = fArr2[1];
            float f13 = fArr2[2];
            float f14 = fArr2[3];
            float f15 = fArr2[4];
            int i6 = i4;
            float f16 = fArr2[5];
            switch (c3) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case 'c':
                    i = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f15, f16);
                    f11 = f15;
                    f13 = f11;
                    f12 = f16;
                    f14 = f12;
                default:
                    i = 2;
                    break;
            }
            float f17 = f15;
            float f18 = f16;
            float f19 = f11;
            float f20 = f12;
            int i7 = i6;
            while (i7 < fArr3.length) {
                if (c3 == 'A') {
                    fArr = fArr3;
                    i2 = i7;
                    at4Var = at4Var3;
                    float f21 = f19;
                    float f22 = f20;
                    i3 = i5;
                    c = c3;
                    int i8 = i2 + 5;
                    int i9 = i2 + 6;
                    at4.a(path, f21, f22, fArr[i8], fArr[i9], fArr[i2], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3] != 0.0f, fArr[i2 + 4] != 0.0f);
                    f13 = fArr[i8];
                    f = fArr[i9];
                    f14 = f;
                    f2 = f13;
                } else if (c3 == 'C') {
                    fArr = fArr3;
                    i2 = i7;
                    i3 = i5;
                    at4Var = at4Var3;
                    c = c3;
                    int i10 = i2 + 2;
                    int i11 = i2 + 3;
                    int i12 = i2 + 4;
                    int i13 = i2 + 5;
                    path2.cubicTo(fArr[i2], fArr[i2 + 1], fArr[i10], fArr[i11], fArr[i12], fArr[i13]);
                    float f23 = fArr[i12];
                    float f24 = fArr[i13];
                    f13 = fArr[i10];
                    f14 = fArr[i11];
                    f = f24;
                    f2 = f23;
                } else if (c3 == 'H') {
                    fArr = fArr3;
                    i2 = i7;
                    at4Var = at4Var3;
                    c = c3;
                    f = f20;
                    i3 = i5;
                    path2.lineTo(fArr[i2], f);
                    f2 = fArr[i2];
                } else if (c3 == 'Q') {
                    fArr = fArr3;
                    i2 = i7;
                    i3 = i5;
                    at4Var = at4Var3;
                    c = c3;
                    int i14 = i2 + 1;
                    int i15 = i2 + 2;
                    int i16 = i2 + 3;
                    path2.quadTo(fArr[i2], fArr[i14], fArr[i15], fArr[i16]);
                    float f25 = fArr[i2];
                    float f26 = fArr[i14];
                    float f27 = fArr[i15];
                    float f28 = fArr[i16];
                    f13 = f25;
                    f14 = f26;
                    f2 = f27;
                    f = f28;
                } else if (c3 == 'V') {
                    fArr = fArr3;
                    i2 = i7;
                    i3 = i5;
                    at4Var = at4Var3;
                    f2 = f19;
                    c = c3;
                    path2.lineTo(f2, fArr[i2]);
                    f = fArr[i2];
                } else if (c3 != 'a') {
                    if (c3 == 'c') {
                        fArr = fArr3;
                        i2 = i7;
                        int i17 = i2 + 2;
                        int i18 = i2 + 3;
                        int i19 = i2 + 4;
                        int i20 = i2 + 5;
                        path2.rCubicTo(fArr[i2], fArr[i2 + 1], fArr[i17], fArr[i18], fArr[i19], fArr[i20]);
                        float f29 = fArr[i17] + f19;
                        float f30 = fArr[i18] + f20;
                        f19 += fArr[i19];
                        f20 += fArr[i20];
                        f13 = f29;
                        f14 = f30;
                    } else if (c3 != 'h') {
                        if (c3 != 'q') {
                            if (c3 != 'v') {
                                if (c3 == 'L') {
                                    fArr = fArr3;
                                    i2 = i7;
                                    int i21 = i2 + 1;
                                    path2.lineTo(fArr[i2], fArr[i21]);
                                    f2 = fArr[i2];
                                    f = fArr[i21];
                                } else if (c3 == 'M') {
                                    fArr = fArr3;
                                    i2 = i7;
                                    f2 = fArr[i2];
                                    f = fArr[i2 + 1];
                                    if (i2 > 0) {
                                        path2.lineTo(f2, f);
                                    } else {
                                        path2.moveTo(f2, f);
                                        f17 = f2;
                                        f18 = f;
                                    }
                                } else if (c3 != 'S') {
                                    if (c3 == 'T') {
                                        fArr = fArr3;
                                        i2 = i7;
                                        if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                            f19 = (f19 * 2.0f) - f13;
                                            f20 = (f20 * 2.0f) - f14;
                                        }
                                        int i22 = i2 + 1;
                                        path2.quadTo(f19, f20, fArr[i2], fArr[i22]);
                                        f2 = fArr[i2];
                                        f = fArr[i22];
                                        at4Var = at4Var3;
                                        f13 = f19;
                                        f14 = f20;
                                    } else if (c3 == 'l') {
                                        fArr = fArr3;
                                        i2 = i7;
                                        int i23 = i2 + 1;
                                        path2.rLineTo(fArr[i2], fArr[i23]);
                                        f19 += fArr[i2];
                                        f6 = fArr[i23];
                                    } else if (c3 == 'm') {
                                        fArr = fArr3;
                                        i2 = i7;
                                        float f31 = fArr[i2];
                                        f19 += f31;
                                        float f32 = fArr[i2 + 1];
                                        f20 += f32;
                                        if (i2 > 0) {
                                            path2.rLineTo(f31, f32);
                                        } else {
                                            path2.rMoveTo(f31, f32);
                                            at4Var = at4Var3;
                                            f2 = f19;
                                            f17 = f2;
                                            f = f20;
                                            f18 = f;
                                        }
                                    } else if (c3 == 's') {
                                        if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                            f7 = f20 - f14;
                                            f8 = f19 - f13;
                                        } else {
                                            f8 = 0.0f;
                                            f7 = 0.0f;
                                        }
                                        int i24 = i7;
                                        int i25 = i24 + 1;
                                        int i26 = i24 + 2;
                                        int i27 = i24 + 3;
                                        fArr = fArr3;
                                        i2 = i24;
                                        path2.rCubicTo(f8, f7, fArr3[i24], fArr3[i25], fArr3[i26], fArr3[i27]);
                                        f3 = fArr[i2] + f19;
                                        f4 = fArr[i25] + f20;
                                        f19 += fArr[i26];
                                        f5 = fArr[i27];
                                    } else if (c3 != 't') {
                                        fArr = fArr3;
                                        i2 = i7;
                                    } else {
                                        if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                            f9 = f19 - f13;
                                            f10 = f20 - f14;
                                        } else {
                                            f10 = 0.0f;
                                            f9 = 0.0f;
                                        }
                                        int i28 = i7 + 1;
                                        path2.rQuadTo(f9, f10, fArr3[i7], fArr3[i28]);
                                        float f33 = f9 + f19;
                                        float f34 = f10 + f20;
                                        float f35 = f19 + fArr3[i7];
                                        f20 += fArr3[i28];
                                        f14 = f34;
                                        fArr = fArr3;
                                        i2 = i7;
                                        at4Var = at4Var3;
                                        f2 = f35;
                                        f13 = f33;
                                        f = f20;
                                    }
                                    i3 = i5;
                                    c = c3;
                                } else {
                                    fArr = fArr3;
                                    i2 = i7;
                                    if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                        f19 = (f19 * 2.0f) - f13;
                                        f20 = (f20 * 2.0f) - f14;
                                    }
                                    float f36 = f19;
                                    float f37 = f20;
                                    int i29 = i2 + 1;
                                    int i30 = i2 + 2;
                                    int i31 = i2 + 3;
                                    path2.cubicTo(f36, f37, fArr[i2], fArr[i29], fArr[i30], fArr[i31]);
                                    f13 = fArr[i2];
                                    f14 = fArr[i29];
                                    f2 = fArr[i30];
                                    f = fArr[i31];
                                }
                                i3 = i5;
                                at4Var = at4Var3;
                                c = c3;
                            } else {
                                fArr = fArr3;
                                i2 = i7;
                                path2.rLineTo(0.0f, fArr[i2]);
                                f6 = fArr[i2];
                            }
                            f20 += f6;
                        } else {
                            fArr = fArr3;
                            i2 = i7;
                            int i32 = i2 + 1;
                            int i33 = i2 + 2;
                            int i34 = i2 + 3;
                            path2.rQuadTo(fArr[i2], fArr[i32], fArr[i33], fArr[i34]);
                            f3 = fArr[i2] + f19;
                            f4 = fArr[i32] + f20;
                            f19 += fArr[i33];
                            f5 = fArr[i34];
                        }
                        f20 += f5;
                        f13 = f3;
                        f14 = f4;
                    } else {
                        fArr = fArr3;
                        i2 = i7;
                        path2.rLineTo(fArr[i2], 0.0f);
                        f19 += fArr[i2];
                    }
                    at4Var = at4Var3;
                    f2 = f19;
                    f = f20;
                    i3 = i5;
                    c = c3;
                } else {
                    fArr = fArr3;
                    i2 = i7;
                    int i35 = i2 + 5;
                    float f38 = fArr[i35] + f19;
                    int i36 = i2 + 6;
                    float f39 = fArr[i36] + f20;
                    float f40 = fArr[i2];
                    float f41 = fArr[i2 + 1];
                    float f42 = fArr[i2 + 2];
                    if (fArr[i2 + 3] != 0.0f) {
                        at4Var2 = at4Var3;
                        z = true;
                    } else {
                        at4Var2 = at4Var3;
                        z = i6 != 0;
                    }
                    at4Var = at4Var2;
                    float f43 = f19;
                    c = c3;
                    float f44 = f20;
                    i3 = i5;
                    at4.a(path, f43, f44, f38, f39, f40, f41, f42, z, fArr[i2 + 4] != 0.0f);
                    f2 = f43 + fArr[i35];
                    f = f44 + fArr[i36];
                    f13 = f2;
                    f14 = f;
                }
                i7 = i2 + i;
                path2 = path;
                at4Var3 = at4Var;
                c3 = c;
                i5 = i3;
                f19 = f2;
                f20 = f;
                c2 = c3;
                fArr3 = fArr;
            }
            fArr2[i6] = f19;
            fArr2[1] = f20;
            fArr2[2] = f13;
            fArr2[3] = f14;
            fArr2[4] = f17;
            fArr2[5] = f18;
            c2 = at4Var3.a;
            i5++;
            at4VarArr2 = at4VarArr;
            path2 = path;
            i4 = i6;
        }
    }
}
