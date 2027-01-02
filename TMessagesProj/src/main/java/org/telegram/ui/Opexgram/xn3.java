package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

public final class xn3 implements ik5 {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final w52 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final c04 j;
    public final qw2 k;
    public final rr6 l;
    public final y53 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new n1((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public xn3(int[] iArr, Object[] objArr, int i, int i2, w52 w52Var, int[] iArr2, int i3, int i4, c04 c04Var, qw2 qw2Var, rr6 rr6Var, ts1 ts1Var, y53 y53Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = yz4.z(w52Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = c04Var;
        this.k = qw2Var;
        this.l = rr6Var;
        this.e = w52Var;
        this.m = y53Var;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder m = yz4.m("Field ", str, " for ");
            m.append(cls.getName());
            m.append(" not found. Known fields are ");
            m.append(Arrays.toString(declaredFields));
            throw new RuntimeException(m.toString());
        }
    }

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof w52) {
            return ((w52) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xn3 w(i85 i85Var, c04 c04Var, qw2 qw2Var, rr6 rr6Var, ts1 ts1Var, y53 y53Var) {
        int i;
        int charAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char charAt2;
        int i9;
        char charAt3;
        int i10;
        char charAt4;
        int i11;
        char charAt5;
        int i12;
        char charAt6;
        int i13;
        char charAt7;
        int i14;
        char charAt8;
        int i15;
        char charAt9;
        int i16;
        int i17;
        int i18;
        int[] iArr2;
        int i19;
        int i20 = 0;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Field F;
        char charAt10;
        int i27 = 0;
        int i28;
        int i29 = 0;
        Object obj;
        Field F2 = null;
        Object obj2;
        Field F3 = null;
        int i30;
        char charAt11;
        int i31;
        int i32;
        char charAt12;
        int i33;
        char charAt13;
        int i34;
        char charAt14;
        if (!(i85Var instanceof i85)) {
            be4.c();
            return null;
        }
        String str = i85Var.b;
        int length = str.length();
        char c = 55296;
        if (str.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i = i35 + 1;
                if (str.charAt(i35) < 55296) {
                    break;
                }
                i35 = i;
            }
        } else {
            i = 1;
        }
        int i36 = i + 1;
        int charAt15 = str.charAt(i);
        if (charAt15 >= 55296) {
            int i37 = charAt15 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                charAt14 = str.charAt(i36);
                if (charAt14 < 55296) {
                    break;
                }
                i37 |= (charAt14 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            charAt15 = i37 | (charAt14 << i38);
            i36 = i34;
        }
        if (charAt15 == 0) {
            i3 = 0;
            i6 = 0;
            charAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = n;
            i4 = 0;
        } else {
            int i39 = i36 + 1;
            int charAt16 = str.charAt(i36);
            if (charAt16 >= 55296) {
                int i40 = charAt16 & 8191;
                int i41 = 13;
                while (true) {
                    i15 = i39 + 1;
                    charAt9 = str.charAt(i39);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i40 |= (charAt9 & 8191) << i41;
                    i41 += 13;
                    i39 = i15;
                }
                charAt16 = i40 | (charAt9 << i41);
                i39 = i15;
            }
            int i42 = i39 + 1;
            int charAt17 = str.charAt(i39);
            if (charAt17 >= 55296) {
                int i43 = charAt17 & 8191;
                int i44 = 13;
                while (true) {
                    i14 = i42 + 1;
                    charAt8 = str.charAt(i42);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i43 |= (charAt8 & 8191) << i44;
                    i44 += 13;
                    i42 = i14;
                }
                charAt17 = i43 | (charAt8 << i44);
                i42 = i14;
            }
            int i45 = i42 + 1;
            int charAt18 = str.charAt(i42);
            if (charAt18 >= 55296) {
                int i46 = charAt18 & 8191;
                int i47 = 13;
                while (true) {
                    i13 = i45 + 1;
                    charAt7 = str.charAt(i45);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i46 |= (charAt7 & 8191) << i47;
                    i47 += 13;
                    i45 = i13;
                }
                charAt18 = i46 | (charAt7 << i47);
                i45 = i13;
            }
            int i48 = i45 + 1;
            int charAt19 = str.charAt(i45);
            if (charAt19 >= 55296) {
                int i49 = charAt19 & 8191;
                int i50 = 13;
                while (true) {
                    i12 = i48 + 1;
                    charAt6 = str.charAt(i48);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i49 |= (charAt6 & 8191) << i50;
                    i50 += 13;
                    i48 = i12;
                }
                charAt19 = i49 | (charAt6 << i50);
                i48 = i12;
            }
            int i51 = i48 + 1;
            charAt = str.charAt(i48);
            if (charAt >= 55296) {
                int i52 = charAt & 8191;
                int i53 = 13;
                while (true) {
                    i11 = i51 + 1;
                    charAt5 = str.charAt(i51);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i52 |= (charAt5 & 8191) << i53;
                    i53 += 13;
                    i51 = i11;
                }
                charAt = i52 | (charAt5 << i53);
                i51 = i11;
            }
            int i54 = i51 + 1;
            int charAt20 = str.charAt(i51);
            if (charAt20 >= 55296) {
                int i55 = charAt20 & 8191;
                int i56 = 13;
                while (true) {
                    i10 = i54 + 1;
                    charAt4 = str.charAt(i54);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i55 |= (charAt4 & 8191) << i56;
                    i56 += 13;
                    i54 = i10;
                }
                charAt20 = i55 | (charAt4 << i56);
                i54 = i10;
            }
            int i57 = i54 + 1;
            int charAt21 = str.charAt(i54);
            if (charAt21 >= 55296) {
                int i58 = charAt21 & 8191;
                int i59 = 13;
                while (true) {
                    i9 = i57 + 1;
                    charAt3 = str.charAt(i57);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i58 |= (charAt3 & 8191) << i59;
                    i59 += 13;
                    i57 = i9;
                }
                charAt21 = i58 | (charAt3 << i59);
                i57 = i9;
            }
            int i60 = i57 + 1;
            int charAt22 = str.charAt(i57);
            if (charAt22 >= 55296) {
                int i61 = charAt22 & 8191;
                int i62 = 13;
                while (true) {
                    i8 = i60 + 1;
                    charAt2 = str.charAt(i60);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i61 |= (charAt2 & 8191) << i62;
                    i62 += 13;
                    i60 = i8;
                }
                charAt22 = i61 | (charAt2 << i62);
                i60 = i8;
            }
            int[] iArr3 = new int[charAt22 + charAt20 + charAt21];
            int i63 = (charAt16 << 1) + charAt17;
            int i64 = charAt20;
            i2 = charAt18;
            i3 = i64;
            i4 = charAt16;
            i36 = i60;
            iArr = iArr3;
            i5 = charAt19;
            i6 = i63;
            i7 = charAt22;
        }
        Object[] objArr = i85Var.c;
        Class<?> cls = i85Var.a.getClass();
        int[] iArr4 = new int[charAt * 3];
        Object[] objArr2 = new Object[charAt << 1];
        int i65 = i7 + i3;
        int i66 = i65;
        int i67 = i7;
        int i68 = 0;
        int i69 = 0;
        while (i36 < length) {
            int i70 = i36 + 1;
            int charAt23 = str.charAt(i36);
            if (charAt23 >= c) {
                int i71 = charAt23 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i33 = i72 + 1;
                    charAt13 = str.charAt(i72);
                    if (charAt13 < c) {
                        break;
                    }
                    i71 |= (charAt13 & 8191) << i73;
                    i73 += 13;
                    i72 = i33;
                }
                charAt23 = i71 | (charAt13 << i73);
                i16 = i33;
            } else {
                i16 = i70;
            }
            int i74 = i16 + 1;
            int charAt24 = str.charAt(i16);
            if (charAt24 >= c) {
                int i75 = charAt24 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i32 = i76 + 1;
                    charAt12 = str.charAt(i76);
                    i17 = length;
                    if (charAt12 < 55296) {
                        break;
                    }
                    i75 |= (charAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i32;
                    length = i17;
                }
                charAt24 = i75 | (charAt12 << i77);
                i18 = i32;
            } else {
                i17 = length;
                i18 = i74;
            }
            int i78 = charAt24 & 255;
            int i79 = charAt23;
            if ((charAt24 & ConnectionsManager.RequestFlagDoNotWaitFloodWait) != 0) {
                iArr[i68] = i69;
                i68++;
            }
            int i80 = i4;
            Unsafe unsafe = o;
            if (i78 >= 51) {
                int i81 = i18 + 1;
                int charAt25 = str.charAt(i18);
                if (charAt25 >= 55296) {
                    int i82 = charAt25 & 8191;
                    int i83 = i81;
                    int i84 = 13;
                    while (true) {
                        i30 = i83 + 1;
                        charAt11 = str.charAt(i83);
                        i31 = i82;
                        if (charAt11 < 55296) {
                            break;
                        }
                        i82 = i31 | ((charAt11 & 8191) << i84);
                        i84 += 13;
                        i83 = i30;
                    }
                    charAt25 = i31 | (charAt11 << i84);
                    i28 = i30;
                } else {
                    i28 = i81;
                }
                int i85 = charAt25;
                int i86 = i78 - 51;
                int i87 = i28;
                if (i86 == 9 || i86 == 17) {
                    i29 = i6 + 1;
                    objArr2[((i69 / 3) << 1) + 1] = objArr[i6];
                } else {
                    if (i86 == 12 && (yz4.c(i85Var.a(), 1) || (charAt24 & ConnectionsManager.RequestFlagListenAfterCancel) != 0)) {
                        i29 = i6 + 1;
                        objArr2[((i69 / 3) << 1) + 1] = objArr[i6];
                    }
                    int i88 = i85 << 1;
                    obj = objArr[i88];
                    if (obj instanceof Field) {
                        F2 = F(cls, (String) obj);
                        objArr[i88] = F2;
                    } else {
                        F2 = (Field) obj;
                    }
                    iArr2 = iArr4;
                    i19 = i65;
                    i26 = (int) unsafe.objectFieldOffset(F2);
                    int i89 = i88 + 1;
                    obj2 = objArr[i89];
                    if (obj2 instanceof Field) {
                        F3 = F(cls, (String) obj2);
                        objArr[i89] = F3;
                    } else {
                        F3 = (Field) obj2;
                    }
                    i22 = (int) unsafe.objectFieldOffset(F3);
                    i23 = i87;
                    i25 = 0;
                }
                i6 = i29;
                int i882 = i85 << 1;
                obj = objArr[i882];
                if (obj instanceof Field) {
                }
                iArr2 = iArr4;
                i19 = i65;
                i26 = (int) unsafe.objectFieldOffset(F2);
                int i892 = i882 + 1;
                obj2 = objArr[i892];
                if (obj2 instanceof Field) {
                }
                i22 = (int) unsafe.objectFieldOffset(F3);
                i23 = i87;
                i25 = 0;
            } else {
                iArr2 = iArr4;
                i19 = i65;
                int i90 = i6 + 1;
                Field F4 = F(cls, (String) objArr[i6]);
                if (i78 == 9 || i78 == 17) {
                    i20 = i90;
                    objArr2[((i69 / 3) << 1) + 1] = F4.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        i27 = i6 + 2;
                        objArr2[((i69 / 3) << 1) + 1] = objArr[i90];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        i20 = i90;
                        if (i85Var.a() == 1 || (charAt24 & ConnectionsManager.RequestFlagListenAfterCancel) != 0) {
                            i27 = i6 + 2;
                            objArr2[((i69 / 3) << 1) + 1] = objArr[i20];
                        }
                    } else if (i78 == 50) {
                        int i91 = i67 + 1;
                        iArr[i67] = i69;
                        int i92 = (i69 / 3) << 1;
                        i20 = i6 + 2;
                        objArr2[i92] = objArr[i90];
                        if ((charAt24 & ConnectionsManager.RequestFlagListenAfterCancel) != 0) {
                            i21 = i6 + 3;
                            objArr2[i92 + 1] = objArr[i20];
                            i67 = i91;
                            int objectFieldOffset = (int) unsafe.objectFieldOffset(F4);
                            if ((charAt24 & 4096) != 0 || i78 > 17) {
                                i22 = 1048575;
                                i23 = i18;
                                i24 = 0;
                            } else {
                                int i93 = i18 + 1;
                                int charAt26 = str.charAt(i18);
                                if (charAt26 >= 55296) {
                                    int i94 = charAt26 & 8191;
                                    int i95 = 13;
                                    while (true) {
                                        i23 = i93 + 1;
                                        charAt10 = str.charAt(i93);
                                        if (charAt10 < 55296) {
                                            break;
                                        }
                                        i94 |= (charAt10 & 8191) << i95;
                                        i95 += 13;
                                        i93 = i23;
                                    }
                                    charAt26 = i94 | (charAt10 << i95);
                                } else {
                                    i23 = i93;
                                }
                                int i96 = (charAt26 / 32) + (i80 << 1);
                                Object obj3 = objArr[i96];
                                if (obj3 instanceof Field) {
                                    F = (Field) obj3;
                                } else {
                                    F = F(cls, (String) obj3);
                                    objArr[i96] = F;
                                }
                                i22 = (int) unsafe.objectFieldOffset(F);
                                i24 = charAt26 % 32;
                            }
                            if (i78 >= 18 || i78 > 49) {
                                i6 = i21;
                            } else {
                                iArr[i66] = objectFieldOffset;
                                i6 = i21;
                                i66++;
                            }
                            i25 = i24;
                            i26 = objectFieldOffset;
                        } else {
                            i67 = i91;
                        }
                    } else {
                        i20 = i90;
                    }
                    i21 = i27;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(F4);
                    if ((charAt24 & 4096) != 0) {
                    }
                    i22 = 1048575;
                    i23 = i18;
                    i24 = 0;
                    if (i78 >= 18) {
                    }
                    i6 = i21;
                    i25 = i24;
                    i26 = objectFieldOffset2;
                }
                i21 = i20;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(F4);
                if ((charAt24 & 4096) != 0) {
                }
                i22 = 1048575;
                i23 = i18;
                i24 = 0;
                if (i78 >= 18) {
                }
                i6 = i21;
                i25 = i24;
                i26 = objectFieldOffset22;
            }
            int i97 = i69 + 1;
            iArr2[i69] = i79;
            int i98 = i69 + 2;
            String str2 = str;
            iArr2[i97] = ((charAt24 & t90.AUDIO_CONTENT_BUFFER_SIZE) != 0 ? 536870912 : 0) | ((charAt24 & FontInfo.NUMBER_OF_CHAR_CODES) != 0 ? 268435456 : 0) | ((charAt24 & ConnectionsManager.RequestFlagListenAfterCancel) != 0 ? Integer.MIN_VALUE : 0) | (i78 << 20) | i26;
            i69 += 3;
            iArr2[i98] = (i25 << 20) | i22;
            str = str2;
            i36 = i23;
            length = i17;
            i4 = i80;
            iArr4 = iArr2;
            i65 = i19;
            c = 55296;
        }
        return new xn3(iArr4, objArr2, i2, i5, i85Var.a, iArr, i7, i65, c04Var, qw2Var, rr6Var, ts1Var, y53Var);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) fs6.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) fs6.h(j, obj)).longValue();
    }

    public final int A(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final void B(Object obj, long j, fu fuVar, ik5 ik5Var, ss1 ss1Var) {
        try {
        int u;
        this.k.getClass();
        yl2 a = qw2.a(j, obj);
        hv0 hv0Var = (hv0) fuVar.d;
        int i = fuVar.a;
        if ((i & 7) != 3) {
            throw im2.b();
        }
        do {
            w52 a2 = ik5Var.a();
            fuVar.f(a2, ik5Var, ss1Var);
            ik5Var.c(a2);
            a.add(a2);
            if (hv0Var.c() || fuVar.c != 0) {
                return;
            } else {
                u = hv0Var.u();
            }
        } while (u == i);
        fuVar.c = u;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void C(Object obj, int i, fu fuVar, ik5 ik5Var, ss1 ss1Var) {
        try {
        int u;
        this.k.getClass();
        yl2 a = qw2.a(i & 1048575, obj);
        hv0 hv0Var = (hv0) fuVar.d;
        int i2 = fuVar.a;
        if ((i2 & 7) != 2) {
            throw im2.b();
        }
        do {
            w52 a2 = ik5Var.a();
            fuVar.g(a2, ik5Var, ss1Var);
            ik5Var.c(a2);
            a.add(a2);
            if (hv0Var.c() || fuVar.c != 0) {
                return;
            } else {
                u = hv0Var.u();
            }
        } while (u == i2);
        fuVar.c = u;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void D(int i, fu fuVar, Object obj) {
        hv0 hv0Var = (hv0) fuVar.d;
        if ((536870912 & i) != 0) {
            fuVar.C(2);
            fs6.o(i & 1048575, obj, hv0Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (!this.f) {
            fs6.o(i2, obj, fuVar.i());
        } else {
            fuVar.C(2);
            fs6.o(i2, obj, hv0Var.s());
        }
    }

    public final void E(int i, fu fuVar, Object obj) {
        boolean z = (536870912 & i) != 0;
        qw2 qw2Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            qw2Var.getClass();
            fuVar.w(qw2.a(i2, obj), true);
        } else {
            qw2Var.getClass();
            fuVar.w(qw2.a(i2, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        fs6.m(j, fs6.f(j, obj) | (1 << (i2 >>> 20)), obj);
    }

    public final void H(int i, int i2, Object obj) {
        fs6.m(this.a[i2 + 2] & 1048575, i, obj);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    @Override // ik5
    public final w52 a() {
        this.j.getClass();
        return this.e.i();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // ik5
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            h12.m(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                lk5.k(this.l, obj, obj2);
                return;
            }
            int J = J(i);
            long j = 1048575 & J;
            int i2 = iArr[i];
            switch (I(J)) {
                case 0:
                    if (n(i, obj2)) {
                        es6 es6Var = fs6.c;
                        obj3 = obj;
                        es6Var.f(obj3, j, es6Var.b(j, obj2));
                        G(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (n(i, obj2)) {
                        es6 es6Var2 = fs6.c;
                        es6Var2.g(obj, j, es6Var2.c(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        fs6.n(obj, j, fs6.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        fs6.n(obj, j, fs6.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        fs6.m(j, fs6.f(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        fs6.n(obj, j, fs6.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        fs6.m(j, fs6.f(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        es6 es6Var3 = fs6.c;
                        es6Var3.d(obj, j, es6Var3.a(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        fs6.o(j, obj, fs6.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i, obj2)) {
                        fs6.o(j, obj, fs6.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        fs6.m(j, fs6.f(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        fs6.m(j, fs6.f(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        fs6.m(j, fs6.f(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    if (n(i, obj2)) {
                        fs6.n(obj, j, fs6.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    if (n(i, obj2)) {
                        fs6.m(j, fs6.f(j, obj2), obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        fs6.n(obj, j, fs6.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                case 30:
                case 31:
                case 32:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                case Maneuver.TYPE_DESTINATION /* 39 */:
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                case 48:
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    this.k.getClass();
                    yl2 yl2Var = (yl2) fs6.h(j, obj);
                    yl2 yl2Var2 = (yl2) fs6.h(j, obj2);
                    int size = yl2Var.size();
                    int size2 = yl2Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((o2) yl2Var).a) {
                            yl2Var = ((v45) yl2Var).j(size2 + size);
                        }
                        yl2Var.addAll(yl2Var2);
                    }
                    if (size > 0) {
                        yl2Var2 = yl2Var;
                    }
                    fs6.o(j, obj, yl2Var2);
                    obj3 = obj;
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    Class cls = lk5.a;
                    Object h = fs6.h(j, obj);
                    Object h2 = fs6.h(j, obj2);
                    this.m.getClass();
                    fs6.o(j, obj, y53.a(h, h2));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (q(i2, i, obj2)) {
                        fs6.o(j, obj, fs6.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i2, i, obj2)) {
                        fs6.o(j, obj, fs6.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    @Override // ik5
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof w52) {
                w52 w52Var = (w52) obj;
                w52Var.k(ConnectionsManager.DEFAULT_DATACENTER_ID);
                w52Var.memoizedHashCode = 0;
                w52Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int J = J(i);
                long j = 1048575 & J;
                int I = I(J);
                Unsafe unsafe = o;
                if (I != 9) {
                    if (I != 60 && I != 68) {
                        switch (I) {
                            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                            case 30:
                            case 31:
                            case 32:
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                            case Maneuver.TYPE_STRAIGHT /* 36 */:
                            case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                            case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                            case Maneuver.TYPE_DESTINATION /* 39 */:
                            case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                            case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                            case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                            case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                            case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                            case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                            case 48:
                            case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                                this.k.getClass();
                                o2 o2Var = (o2) ((yl2) fs6.h(j, obj));
                                if (o2Var.a) {
                                    o2Var.a = false;
                                    break;
                                } else {
                                    break;
                                }
                            case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((x53) object).a = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).c(unsafe.getObject(obj, j));
                    }
                }
                if (n(i, obj)) {
                    m(i).c(unsafe.getObject(obj, j));
                }
            }
            this.l.getClass();
            qr6 qr6Var = ((w52) obj).unknownFields;
            if (qr6Var.e) {
                qr6Var.e = false;
            }
        }
    }

    @Override // ik5
    public final boolean d(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h) {
            int i7 = this.g[i6];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int J = J(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = o.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & J) == 0 || o(obj, i2, i, i3, i11)) {
                int I = I(J);
                if (I == 9 || I == 17) {
                    if (o(obj, i2, i, i3, i11) && !m(i2).d(fs6.h(J & 1048575, obj))) {
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (q(i8, i2, obj) && !m(i2).d(fs6.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        } else if (I != 49) {
                            if (I == 50) {
                                Object h = fs6.h(J & 1048575, obj);
                                this.m.getClass();
                                x53 x53Var = (x53) h;
                                if (x53Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((u77) ((w53) this.b[(i2 / 3) << 1]).a.c).a == x77.n) {
                                        ik5 ik5Var = null;
                                        for (Object obj2 : x53Var.values()) {
                                            if (ik5Var == null) {
                                                ik5Var = u45.c.a(obj2.getClass());
                                            }
                                            if (!ik5Var.d(obj2)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                continue;
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) fs6.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ik5 m = m(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (m.d(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:

        if (lk5.l(fs6.h(r7, r12), fs6.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:

        if (fs6.g(r7, r12) == fs6.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:

        if (fs6.f(r7, r12) == fs6.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:

        if (fs6.g(r7, r12) == fs6.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:

        if (fs6.f(r7, r12) == fs6.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:

        if (fs6.f(r7, r12) == fs6.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d9, code lost:

        if (fs6.f(r7, r12) == fs6.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ef, code lost:

        if (lk5.l(fs6.h(r7, r12), fs6.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0105, code lost:

        if (lk5.l(fs6.h(r7, r12), fs6.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011b, code lost:

        if (lk5.l(fs6.h(r7, r12), fs6.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012f, code lost:

        if (r5.a(r7, r12) == r5.a(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0141, code lost:

        if (fs6.f(r7, r12) == fs6.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0155, code lost:

        if (fs6.g(r7, r12) == fs6.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0167, code lost:

        if (fs6.f(r7, r12) == fs6.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017a, code lost:

        if (fs6.g(r7, r12) == fs6.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018d, code lost:

        if (fs6.g(r7, r12) == fs6.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a8, code lost:

        if (java.lang.Float.floatToIntBits(r5.c(r7, r12)) == java.lang.Float.floatToIntBits(r5.c(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c5, code lost:

        if (java.lang.Double.doubleToLongBits(r5.b(r7, r12)) != java.lang.Double.doubleToLongBits(r5.b(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:

        if (lk5.l(fs6.h(r7, r12), fs6.h(r7, r13)) != false) goto L105;
     */
    @Override // ik5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(w52 w52Var, w52 w52Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int J = J(i);
                long j = J & 1048575;
                switch (I(J)) {
                    case 0:
                        if (j(w52Var, w52Var2, i)) {
                            es6 es6Var = fs6.c;
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (j(w52Var, w52Var2, i)) {
                            es6 es6Var2 = fs6.c;
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (j(w52Var, w52Var2, i)) {
                            es6 es6Var3 = fs6.c;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        if (j(w52Var, w52Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                    case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    case 30:
                    case 31:
                    case 32:
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                    case Maneuver.TYPE_STRAIGHT /* 36 */:
                    case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                    case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                    case Maneuver.TYPE_DESTINATION /* 39 */:
                    case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                    case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                    case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                    case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                    case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                    case 48:
                    case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                        z = lk5.l(fs6.h(j, w52Var), fs6.h(j, w52Var2));
                        break;
                    case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                        z = lk5.l(fs6.h(j, w52Var), fs6.h(j, w52Var2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j2 = iArr[i + 2] & 1048575;
                        if (fs6.f(j2, w52Var) == fs6.f(j2, w52Var2)) {
                            break;
                        }
                        z = false;
                        break;
                }
                if (z) {
                    i += 3;
                } else {
                    break;
                }
            } else {
                this.l.getClass();
                if (w52Var.unknownFields.equals(w52Var2.unknownFields)) {
                    return true;
                }
                break;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ed, code lost:

        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d5, code lost:

        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f0, code lost:

        r3 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ef, code lost:

        r8 = 1231;
     */
    @Override // ik5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(w52 w52Var) {
        int i;
        int b;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int J = J(i4);
            int i5 = iArr[i4];
            long j = 1048575 & J;
            int i6 = 1237;
            int i7 = 37;
            switch (I(J)) {
                case 0:
                    i = i3 * 53;
                    b = zl2.b(Double.doubleToLongBits(fs6.c.b(j, w52Var)));
                    i3 = b + i;
                    break;
                case 1:
                    i = i3 * 53;
                    b = Float.floatToIntBits(fs6.c.c(j, w52Var));
                    i3 = b + i;
                    break;
                case 2:
                    i = i3 * 53;
                    b = zl2.b(fs6.g(j, w52Var));
                    i3 = b + i;
                    break;
                case 3:
                    i = i3 * 53;
                    b = zl2.b(fs6.g(j, w52Var));
                    i3 = b + i;
                    break;
                case 4:
                    i = i3 * 53;
                    b = fs6.f(j, w52Var);
                    i3 = b + i;
                    break;
                case 5:
                    i = i3 * 53;
                    b = zl2.b(fs6.g(j, w52Var));
                    i3 = b + i;
                    break;
                case 6:
                    i = i3 * 53;
                    b = fs6.f(j, w52Var);
                    i3 = b + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean a = fs6.c.a(j, w52Var);
                    Charset charset = zl2.a;
                    break;
                case 8:
                    i = i3 * 53;
                    b = ((String) fs6.h(j, w52Var)).hashCode();
                    i3 = b + i;
                    break;
                case 9:
                    Object h = fs6.h(j, w52Var);
                    if (h != null) {
                        i7 = h.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    b = fs6.h(j, w52Var).hashCode();
                    i3 = b + i;
                    break;
                case 11:
                    i = i3 * 53;
                    b = fs6.f(j, w52Var);
                    i3 = b + i;
                    break;
                case 12:
                    i = i3 * 53;
                    b = fs6.f(j, w52Var);
                    i3 = b + i;
                    break;
                case 13:
                    i = i3 * 53;
                    b = fs6.f(j, w52Var);
                    i3 = b + i;
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    i = i3 * 53;
                    b = zl2.b(fs6.g(j, w52Var));
                    i3 = b + i;
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    i = i3 * 53;
                    b = fs6.f(j, w52Var);
                    i3 = b + i;
                    break;
                case 16:
                    i = i3 * 53;
                    b = zl2.b(fs6.g(j, w52Var));
                    i3 = b + i;
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    Object h2 = fs6.h(j, w52Var);
                    if (h2 != null) {
                        i7 = h2.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                case 30:
                case 31:
                case 32:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                case Maneuver.TYPE_DESTINATION /* 39 */:
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                case 48:
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    i = i3 * 53;
                    b = fs6.h(j, w52Var).hashCode();
                    i3 = b + i;
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    i = i3 * 53;
                    b = fs6.h(j, w52Var).hashCode();
                    i3 = b + i;
                    break;
                case 51:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = zl2.b(Double.doubleToLongBits(((Double) fs6.h(j, w52Var)).doubleValue()));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = Float.floatToIntBits(((Float) fs6.h(j, w52Var)).floatValue());
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = zl2.b(z(j, w52Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = zl2.b(z(j, w52Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = y(j, w52Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = zl2.b(z(j, w52Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = y(j, w52Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (q(i5, i4, w52Var)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) fs6.h(j, w52Var)).booleanValue();
                        Charset charset2 = zl2.a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = ((String) fs6.h(j, w52Var)).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = fs6.h(j, w52Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = fs6.h(j, w52Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = y(j, w52Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = y(j, w52Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = y(j, w52Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = zl2.b(z(j, w52Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = y(j, w52Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = zl2.b(z(j, w52Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (q(i5, i4, w52Var)) {
                        i = i3 * 53;
                        b = fs6.h(j, w52Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.l.getClass();
        return w52Var.unknownFields.hashCode() + (i3 * 53);
    }

    // zd7.C(int, Object, ik5)
    private static void C(zd7 zd7Var, int i, Object obj, ik5 ik5Var) {
        jv0 jv0Var = (jv0) zd7Var.a;
        l2 l2Var = (l2) obj;
        jv0Var.A(i, 3);
        ik5Var.g(l2Var, jv0Var.a);
        jv0Var.A(i, 4);
    }

    @Override // ik5
    public final void g(Object obj, zd7 zd7Var) {
        int i;
        int i2;
        int i3;
        xn3 xn3Var = this;
        zd7Var.getClass();
        jv0 jv0Var = (jv0) zd7Var.a;
        int[] iArr = xn3Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int J = xn3Var.J(i6);
            int i8 = iArr[i6];
            int I = I(J);
            Unsafe unsafe = o;
            if (I <= 17) {
                int i9 = iArr[i6 + 2];
                i = 1;
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                int i11 = 1 << (i9 >>> 20);
                i2 = J;
                i3 = i11;
            } else {
                i = 1;
                i2 = J;
                i3 = 0;
            }
            long j = i2 & i4;
            switch (I) {
                case 0:
                    if (!xn3Var.o(obj, i6, i5, i7, i3)) {
                        break;
                    } else {
                        jv0Var.s(i8, Double.doubleToRawLongBits(fs6.c.b(j, obj)));
                        continue;
                    }
                case 1:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.q(i8, Float.floatToRawIntBits(fs6.c.c(j, obj)));
                        break;
                    }
                    break;
                case 2:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 5:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.n(i8, fs6.c.a(j, obj));
                        break;
                    }
                    break;
                case 8:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            jv0Var.y(i8, (String) object);
                            break;
                        } else {
                            jv0Var.o(i8, (t60) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.x(i8, (l2) unsafe.getObject(obj, j), xn3Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.o(i8, (t60) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.B(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 12:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 13:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        jv0Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        jv0Var.B(i8, (i12 << 1) ^ (i12 >> 31));
                        break;
                    }
                    break;
                case 16:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        jv0Var.D(i8, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    if (xn3Var.o(obj, i6, i5, i7, i3)) {
                        C(zd7Var, i8, unsafe.getObject(obj, j), xn3Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    lk5.n(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    lk5.r(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case 20:
                    lk5.t(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case 21:
                    lk5.z(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case 22:
                    lk5.s(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case 23:
                    lk5.q(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    lk5.p(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    lk5.m(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = lk5.a;
                    if (list != null) {
                        if (list.isEmpty()) {
                            break;
                        } else if (list instanceof xt2) {
                            xt2 xt2Var = (xt2) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object a = xt2Var.a();
                                if (a instanceof String) {
                                    jv0Var.y(i13, (String) a);
                                } else {
                                    jv0Var.o(i13, (t60) a);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                jv0Var.y(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    int i16 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    ik5 m = xn3Var.m(i6);
                    Class cls2 = lk5.a;
                    if (list2 != null) {
                        if (list2.isEmpty()) {
                            break;
                        } else {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                jv0Var.x(i16, (l2) list2.get(i17), m);
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                    int i18 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = lk5.a;
                    if (list3 != null) {
                        if (list3.isEmpty()) {
                            break;
                        } else {
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                jv0Var.o(i18, (t60) list3.get(i19));
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    lk5.y(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case 30:
                    lk5.o(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case 31:
                    lk5.u(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case 32:
                    lk5.v(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                    lk5.w(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    lk5.x(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, false);
                    continue;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                    lk5.n(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                    lk5.r(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                    lk5.t(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                    lk5.z(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_DESTINATION /* 39 */:
                    lk5.s(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                    lk5.q(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                    lk5.p(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    lk5.m(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    lk5.y(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                    lk5.o(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                    lk5.u(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                    lk5.v(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                    lk5.w(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, i != 0);
                    continue;
                case 48:
                    lk5.x(iArr[i6], (List) unsafe.getObject(obj, j), zd7Var, true);
                    continue;
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    int i20 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    ik5 m2 = xn3Var.m(i6);
                    Class cls4 = lk5.a;
                    if (list4 != null) {
                        if (list4.isEmpty()) {
                            break;
                        } else {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                C(zd7Var, i20, list4.get(i21), m2);
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = xn3Var.b[(i6 / 3) << 1];
                        xn3Var.m.getClass();
                        di diVar = ((w53) obj2).a;
                        for (Map.Entry entry : ((Map<?, ?>) ((x53) object2)).entrySet()) {
                            jv0Var.A(i8, 2);
                            jv0Var.C(w53.a(diVar, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            au1.b(jv0Var, (s77) diVar.b, i, key);
                            au1.b(jv0Var, (u77) diVar.c, 2, value);
                            i = 1;
                        }
                        break;
                    } else {
                        continue;
                    }
                case 51:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.s(i8, Double.doubleToRawLongBits(((Double) fs6.h(j, obj)).doubleValue()));
                        break;
                    } else {
                        continue;
                    }
                case 52:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.q(i8, Float.floatToRawIntBits(((Float) fs6.h(j, obj)).floatValue()));
                        break;
                    } else {
                        continue;
                    }
                case 53:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.D(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 54:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.D(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 55:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.u(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 56:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.s(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 57:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.q(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 58:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.n(i8, ((Boolean) fs6.h(j, obj)).booleanValue());
                        break;
                    } else {
                        continue;
                    }
                case 59:
                    if (xn3Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            jv0Var.y(i8, (String) object3);
                            break;
                        } else {
                            jv0Var.o(i8, (t60) object3);
                            break;
                        }
                    } else {
                        continue;
                    }
                case 60:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.x(i8, (l2) unsafe.getObject(obj, j), xn3Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case 61:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.o(i8, (t60) unsafe.getObject(obj, j));
                        break;
                    } else {
                        continue;
                    }
                case 62:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.B(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 63:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.u(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 64:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.q(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 65:
                    if (xn3Var.q(i8, i6, obj)) {
                        jv0Var.s(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 66:
                    if (xn3Var.q(i8, i6, obj)) {
                        int y = y(j, obj);
                        jv0Var.B(i8, (y << 1) ^ (y >> 31));
                        break;
                    } else {
                        continue;
                    }
                case 67:
                    if (xn3Var.q(i8, i6, obj)) {
                        long z = z(j, obj);
                        jv0Var.D(i8, (z << (i != 0 ? 1L : 0L)) ^ (z >> 63));
                        break;
                    } else {
                        continue;
                    }
                case 68:
                    if (xn3Var.q(i8, i6, obj)) {
                        C(zd7Var, i8, unsafe.getObject(obj, j), xn3Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
            }
            xn3Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        xn3Var.l.getClass();
        ((w52) obj).unknownFields.d(zd7Var);
    }

    @Override // ik5
    public final int h(w52 w52Var) {
        int i;
        int g;
        int g2;
        int g3;
        int i2;
        int g4;
        int i3;
        int g5;
        int g6;
        int f;
        int g7;
        int a;
        int g8;
        int a2;
        int c;
        int g9;
        int size;
        int i4;
        int g10;
        int g11;
        int size2;
        int g12;
        int i5;
        int g13;
        int g14;
        int i6;
        int g15;
        int i7;
        int f2;
        xn3 xn3Var = this;
        w52 w52Var2 = w52Var;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = xn3Var.a;
            if (i8 >= iArr.length) {
                xn3Var.l.getClass();
                return w52Var2.unknownFields.b() + i10;
            }
            int J = xn3Var.J(i8);
            int I = I(J);
            int i12 = iArr[i8];
            int i13 = iArr[i8 + 2];
            int i14 = i13 & 1048575;
            Unsafe unsafe = o;
            if (I <= 17) {
                if (i14 != i11) {
                    i9 = i14 == 1048575 ? 0 : unsafe.getInt(w52Var2, i14);
                    i11 = i14;
                }
                i = 1 << (i13 >>> 20);
            } else {
                i = 0;
            }
            long j = J & 1048575;
            if (I >= 0x23 /* bu1.b.a: DOUBLE_LIST_PACKED */) {
                byte b = 0x30 /* bu1.c.a: SINT64_LIST_PACKED */;
            }
            switch (I) {
                case 0:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        g = jv0.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        g2 = jv0.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    xn3Var = this;
                    w52Var2 = w52Var;
                    break;
                case 2:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        long j2 = unsafe.getLong(w52Var2, j);
                        g3 = jv0.g(i12);
                        i2 = jv0.i(j2);
                        i10 += i2 + g3;
                    }
                    xn3Var = this;
                    break;
                case 3:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        long j3 = unsafe.getLong(w52Var2, j);
                        g3 = jv0.g(i12);
                        i2 = jv0.i(j3);
                        i10 += i2 + g3;
                    }
                    xn3Var = this;
                    break;
                case 4:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        int i15 = unsafe.getInt(w52Var2, j);
                        g4 = jv0.g(i12);
                        i3 = jv0.i(i15);
                        i10 += i3 + g4;
                    }
                    xn3Var = this;
                    break;
                case 5:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        g5 = jv0.g(i12);
                        g6 = g5 + 8;
                        i10 += g6;
                    }
                    xn3Var = this;
                    w52Var2 = w52Var;
                    break;
                case 6:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        g2 = jv0.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    xn3Var = this;
                    w52Var2 = w52Var;
                    break;
                case 7:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        g6 = jv0.g(i12) + 1;
                        i10 += g6;
                    }
                    xn3Var = this;
                    w52Var2 = w52Var;
                    break;
                case 8:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        Object object = unsafe.getObject(w52Var2, j);
                        if (object instanceof t60) {
                            int g16 = jv0.g(i12);
                            int size3 = ((t60) object).size();
                            f = x93.e(size3, size3, g16, i10);
                        } else {
                            f = jv0.f((String) object) + jv0.g(i12) + i10;
                        }
                        i10 = f;
                    }
                    xn3Var = this;
                    break;
                case 9:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        Object object2 = unsafe.getObject(w52Var2, j);
                        ik5 m = xn3Var.m(i8);
                        Class cls = lk5.a;
                        g7 = jv0.g(i12);
                        a = ((l2) object2).a(m);
                        i10 = x93.e(a, a, g7, i10);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        t60 t60Var = (t60) unsafe.getObject(w52Var2, j);
                        int g17 = jv0.g(i12);
                        int size4 = t60Var.size();
                        i10 = x93.e(size4, size4, g17, i10);
                    }
                    xn3Var = this;
                    break;
                case 11:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        int i16 = unsafe.getInt(w52Var2, j);
                        g4 = jv0.g(i12);
                        i3 = jv0.h(i16);
                        i10 += i3 + g4;
                    }
                    xn3Var = this;
                    break;
                case 12:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        int i17 = unsafe.getInt(w52Var2, j);
                        g4 = jv0.g(i12);
                        i3 = jv0.i(i17);
                        i10 += i3 + g4;
                    }
                    xn3Var = this;
                    break;
                case 13:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        g2 = jv0.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    xn3Var = this;
                    w52Var2 = w52Var;
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        g5 = jv0.g(i12);
                        g6 = g5 + 8;
                        i10 += g6;
                    }
                    xn3Var = this;
                    w52Var2 = w52Var;
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        int i18 = unsafe.getInt(w52Var2, j);
                        g4 = jv0.g(i12);
                        i3 = jv0.h((i18 << 1) ^ (i18 >> 31));
                        i10 += i3 + g4;
                    }
                    xn3Var = this;
                    break;
                case 16:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        long j4 = unsafe.getLong(w52Var2, j);
                        g3 = jv0.g(i12);
                        i2 = jv0.i((j4 << 1) ^ (j4 >> 63));
                        i10 += i2 + g3;
                    }
                    xn3Var = this;
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    if (xn3Var.o(w52Var2, i8, i11, i9, i)) {
                        l2 l2Var = (l2) unsafe.getObject(w52Var2, j);
                        ik5 m2 = xn3Var.m(i8);
                        g8 = jv0.g(i12) << 1;
                        a2 = l2Var.a(m2);
                        c = a2 + g8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    c = lk5.c(i12, (List) unsafe.getObject(w52Var2, j));
                    i10 += c;
                    break;
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    c = lk5.b(i12, (List) unsafe.getObject(w52Var2, j));
                    i10 += c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(w52Var2, j);
                    Class cls2 = lk5.a;
                    if (list.size() != 0) {
                        g9 = (jv0.g(i12) * list.size()) + lk5.e(list);
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 21:
                    List list2 = (List) unsafe.getObject(w52Var2, j);
                    Class cls3 = lk5.a;
                    size = list2.size();
                    if (size != 0) {
                        i4 = lk5.i(list2);
                        g10 = jv0.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 22:
                    List list3 = (List) unsafe.getObject(w52Var2, j);
                    Class cls4 = lk5.a;
                    size = list3.size();
                    if (size != 0) {
                        i4 = lk5.d(list3);
                        g10 = jv0.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 23:
                    c = lk5.c(i12, (List) unsafe.getObject(w52Var2, j));
                    i10 += c;
                    break;
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    c = lk5.b(i12, (List) unsafe.getObject(w52Var2, j));
                    i10 += c;
                    break;
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    List list4 = (List) unsafe.getObject(w52Var2, j);
                    Class cls5 = lk5.a;
                    int size5 = list4.size();
                    i10 += size5 == 0 ? 0 : (jv0.g(i12) + 1) * size5;
                    break;
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    List list5 = (List) unsafe.getObject(w52Var2, j);
                    Class cls6 = lk5.a;
                    int size6 = list5.size();
                    if (size6 != 0) {
                        g9 = jv0.g(i12) * size6;
                        if (list5 instanceof xt2) {
                            xt2 xt2Var = (xt2) list5;
                            for (int i19 = 0; i19 < size6; i19++) {
                                Object a3 = xt2Var.a();
                                if (a3 instanceof t60) {
                                    int size7 = ((t60) a3).size();
                                    g9 = jv0.h(size7) + size7 + g9;
                                } else {
                                    g9 = jv0.f((String) a3) + g9;
                                }
                            }
                        } else {
                            for (int i20 = 0; i20 < size6; i20++) {
                                Object obj = list5.get(i20);
                                if (obj instanceof t60) {
                                    int size8 = ((t60) obj).size();
                                    g9 = jv0.h(size8) + size8 + g9;
                                } else {
                                    g9 = jv0.f((String) obj) + g9;
                                }
                            }
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    List list6 = (List) unsafe.getObject(w52Var2, j);
                    ik5 m3 = xn3Var.m(i8);
                    Class cls7 = lk5.a;
                    int size9 = list6.size();
                    if (size9 == 0) {
                        g11 = 0;
                    } else {
                        g11 = jv0.g(i12) * size9;
                        for (int i21 = 0; i21 < size9; i21++) {
                            int a4 = ((l2) list6.get(i21)).a(m3);
                            g11 += jv0.h(a4) + a4;
                        }
                    }
                    i10 += g11;
                    break;
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                    List list7 = (List) unsafe.getObject(w52Var2, j);
                    Class cls8 = lk5.a;
                    int size10 = list7.size();
                    if (size10 != 0) {
                        g9 = jv0.g(i12) * size10;
                        for (int i22 = 0; i22 < list7.size(); i22++) {
                            int size11 = ((t60) list7.get(i22)).size();
                            g9 += jv0.h(size11) + size11;
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    List list8 = (List) unsafe.getObject(w52Var2, j);
                    Class cls9 = lk5.a;
                    size = list8.size();
                    if (size != 0) {
                        i4 = lk5.h(list8);
                        g10 = jv0.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 30:
                    List list9 = (List) unsafe.getObject(w52Var2, j);
                    Class cls10 = lk5.a;
                    size = list9.size();
                    if (size != 0) {
                        i4 = lk5.a(list9);
                        g10 = jv0.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 31:
                    c = lk5.b(i12, (List) unsafe.getObject(w52Var2, j));
                    i10 += c;
                    break;
                case 32:
                    c = lk5.c(i12, (List) unsafe.getObject(w52Var2, j));
                    i10 += c;
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                    List list10 = (List) unsafe.getObject(w52Var2, j);
                    Class cls11 = lk5.a;
                    size = list10.size();
                    if (size != 0) {
                        i4 = lk5.f(list10);
                        g10 = jv0.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    List list11 = (List) unsafe.getObject(w52Var2, j);
                    Class cls12 = lk5.a;
                    size = list11.size();
                    if (size != 0) {
                        i4 = lk5.g(list11);
                        g10 = jv0.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                    List list12 = (List) unsafe.getObject(w52Var2, j);
                    Class cls13 = lk5.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                    List list13 = (List) unsafe.getObject(w52Var2, j);
                    Class cls14 = lk5.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                    size2 = lk5.e((List) unsafe.getObject(w52Var2, j));
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                    size2 = lk5.i((List) unsafe.getObject(w52Var2, j));
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_DESTINATION /* 39 */:
                    size2 = lk5.d((List) unsafe.getObject(w52Var2, j));
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                    List list14 = (List) unsafe.getObject(w52Var2, j);
                    Class cls15 = lk5.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                    List list15 = (List) unsafe.getObject(w52Var2, j);
                    Class cls16 = lk5.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    List list16 = (List) unsafe.getObject(w52Var2, j);
                    Class cls17 = lk5.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    size2 = lk5.h((List) unsafe.getObject(w52Var2, j));
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                    size2 = lk5.a((List) unsafe.getObject(w52Var2, j));
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                    List list17 = (List) unsafe.getObject(w52Var2, j);
                    Class cls18 = lk5.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                    List list18 = (List) unsafe.getObject(w52Var2, j);
                    Class cls19 = lk5.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                    size2 = lk5.f((List) unsafe.getObject(w52Var2, j));
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    size2 = lk5.g((List) unsafe.getObject(w52Var2, j));
                    if (size2 > 0) {
                        g12 = jv0.g(i12);
                        i10 = x93.e(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    List list19 = (List) unsafe.getObject(w52Var2, j);
                    ik5 m4 = xn3Var.m(i8);
                    Class cls20 = lk5.a;
                    int size12 = list19.size();
                    if (size12 == 0) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        for (int i23 = 0; i23 < size12; i23++) {
                            i5 += ((l2) list19.get(i23)).a(m4) + (jv0.g(i12) << 1);
                        }
                    }
                    i10 += i5;
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    Object object3 = unsafe.getObject(w52Var2, j);
                    Object obj2 = xn3Var.b[(i8 / 3) << 1];
                    xn3Var.m.getClass();
                    x53 x53Var = (x53) object3;
                    w53 w53Var = (w53) obj2;
                    if (!x53Var.isEmpty()) {
                        g9 = 0;
                        for (Map.Entry entry : ((Map<?, ?>) x53Var).entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            w53Var.getClass();
                            int g18 = jv0.g(i12);
                            int a5 = w53.a(w53Var.a, key, value);
                            g9 = x93.e(a5, a5, g18, g9);
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 51:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        g = jv0.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        g13 = jv0.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        long z = z(j, w52Var2);
                        g14 = jv0.g(i12);
                        i6 = jv0.i(z);
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        long z2 = z(j, w52Var2);
                        g14 = jv0.g(i12);
                        i6 = jv0.i(z2);
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        int y = y(j, w52Var2);
                        g15 = jv0.g(i12);
                        i7 = jv0.i(y);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        g = jv0.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        g13 = jv0.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        c = jv0.g(i12) + 1;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        Object object4 = unsafe.getObject(w52Var2, j);
                        if (object4 instanceof t60) {
                            int g19 = jv0.g(i12);
                            int size13 = ((t60) object4).size();
                            f2 = x93.e(size13, size13, g19, i10);
                        } else {
                            f2 = jv0.f((String) object4) + jv0.g(i12) + i10;
                        }
                        i10 = f2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        Object object5 = unsafe.getObject(w52Var2, j);
                        ik5 m5 = xn3Var.m(i8);
                        Class cls21 = lk5.a;
                        g7 = jv0.g(i12);
                        a = ((l2) object5).a(m5);
                        i10 = x93.e(a, a, g7, i10);
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        t60 t60Var2 = (t60) unsafe.getObject(w52Var2, j);
                        int g20 = jv0.g(i12);
                        int size14 = t60Var2.size();
                        i10 = x93.e(size14, size14, g20, i10);
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        int y2 = y(j, w52Var2);
                        g15 = jv0.g(i12);
                        i7 = jv0.h(y2);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        int y3 = y(j, w52Var2);
                        g15 = jv0.g(i12);
                        i7 = jv0.i(y3);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        g13 = jv0.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        g = jv0.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        int y4 = y(j, w52Var2);
                        g15 = jv0.g(i12);
                        i7 = jv0.h((y4 << 1) ^ (y4 >> 31));
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        long z3 = z(j, w52Var2);
                        g14 = jv0.g(i12);
                        i6 = jv0.i((z3 << 1) ^ (z3 >> 63));
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (xn3Var.q(i12, i8, w52Var2)) {
                        l2 l2Var2 = (l2) unsafe.getObject(w52Var2, j);
                        ik5 m6 = xn3Var.m(i8);
                        g8 = jv0.g(i12) << 1;
                        a2 = l2Var2.a(m6);
                        c = a2 + g8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
            }
            i8 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x082c A[Catch: all -> 0x0852, TryCatch #8 {all -> 0x0852, blocks: (B:57:0x0827, B:59:0x082c, B:60:0x0831, B:124:0x04f9, B:127:0x04fe, B:128:0x0516, B:129:0x052e, B:130:0x0546, B:131:0x055e, B:132:0x0576, B:133:0x058e, B:134:0x05a6, B:135:0x05be, B:136:0x05e6, B:137:0x0606, B:138:0x0626, B:139:0x0647, B:140:0x0668, B:141:0x068b, B:142:0x06ab, B:143:0x06c4, B:144:0x06ec, B:145:0x06fd, B:146:0x071f, B:147:0x0740, B:148:0x0761, B:149:0x0781, B:150:0x07a1, B:151:0x07c1, B:152:0x07e4, B:160:0x0806), top: B:56:0x0827 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0837 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x085a A[LOOP:3: B:73:0x0858->B:74:0x085a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0864  */
    @Override // ik5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Object obj, fu fuVar, ss1 ss1Var) {
        Throwable th = null;
        xn3 xn3Var = null;
        int[] iArr;
        int i;
        int i2;
        fu fuVar2 = null;
        ss1 ss1Var2 = null;
        int I = 0;
        Unsafe unsafe = null;
        qw2 qw2Var = null;
        xn3 xn3Var2 = this;
        Object obj2 = obj;
        fu fuVar3 = fuVar;
        ss1 ss1Var3 = ss1Var;
        ss1Var3.getClass();
        if (!p(obj2)) {
            h12.m(obj2, "Mutating immutable message: ");
            return;
        }
        rr6 rr6Var = xn3Var2.l;
        int[] iArr2 = xn3Var2.g;
        int i3 = xn3Var2.i;
        int i4 = xn3Var2.h;
        qr6 qr6Var = null;
        while (true) {
            try {
                int d = fuVar3.d();
                int A = xn3Var2.A(d);
                if (A >= 0) {
                    int J = xn3Var2.J(A);
                    try {
                        try { if (false) OpexgramThrow.declare(hm2.class);
                            I = I(J);
                            unsafe = o;
                            qw2Var = xn3Var2.k;
                        } catch (hm2 unused) {
                            xn3Var = xn3Var2;
                            iArr = iArr2;
                            i2 = i3;
                        }
                        switch (I) {
                            case 0:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x = x(J);
                                fuVar2.C(1);
                                try {
                                    try { if (false) OpexgramThrow.declare(hm2.class);
                                        fs6.c.f(obj, x, ((hv0) fuVar2.d).h());
                                        obj2 = obj;
                                        xn3Var.G(A, obj2);
                                    } catch (hm2 unused2) {
                                        obj2 = obj;
                                        try {
                                            rr6Var.getClass();
                                            if (qr6Var == null) {
                                            }
                                            if (!rr6.b(0, fuVar2, qr6Var)) {
                                            }
                                            fuVar3 = fuVar2;
                                            ss1Var3 = ss1Var2;
                                            iArr2 = iArr;
                                            i3 = i2;
                                            xn3Var2 = xn3Var;
                                        } catch (Throwable th$1) {
                                            th = th$1;
                                            i = i2;
                                            while (i4 < i) {
                                            }
                                            if (qr6Var != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj2 = obj;
                                        i = i2;
                                        while (i4 < i) {
                                        }
                                        if (qr6Var != null) {
                                        }
                                        throw th;
                                    }
                                } catch (hm2 unused3) {
                                    obj2 = obj;
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj2 = obj;
                                }
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                                break;
                            case 1:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x2 = x(J);
                                fuVar2.C(5);
                                fs6.c.g(obj2, x2, ((hv0) fuVar2.d).l());
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 2:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x3 = x(J);
                                fuVar2.C(0);
                                fs6.n(obj2, x3, ((hv0) fuVar2.d).n());
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 3:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x4 = x(J);
                                fuVar2.C(0);
                                fs6.n(obj2, x4, ((hv0) fuVar2.d).w());
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 4:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x5 = x(J);
                                fuVar2.C(0);
                                fs6.m(x5, ((hv0) fuVar2.d).m(), obj2);
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 5:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x6 = x(J);
                                fuVar2.C(1);
                                fs6.n(obj2, x6, ((hv0) fuVar2.d).k());
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 6:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x7 = x(J);
                                fuVar2.C(5);
                                fs6.m(x7, ((hv0) fuVar2.d).j(), obj2);
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 7:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x8 = x(J);
                                fuVar2.C(0);
                                fs6.c.d(obj2, x8, ((hv0) fuVar2.d).f());
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 8:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                xn3Var.D(J, fuVar2, obj2);
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 9:
                                xn3Var = xn3Var2;
                                iArr = iArr2;
                                i2 = i3;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                l2 l2Var = (l2) xn3Var.u(A, obj2);
                                ik5 m = xn3Var.m(A);
                                fuVar2.C(2);
                                fuVar2.g(l2Var, m, ss1Var2);
                                unsafe.putObject(obj2, xn3Var.J(A) & 1048575, l2Var);
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 10:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fs6.o(x(J), obj2, fuVar2.i());
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 11:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x9 = x(J);
                                fuVar2.C(0);
                                fs6.m(x9, ((hv0) fuVar2.d).v(), obj2);
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 12:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar2.C(0);
                                int i5 = ((hv0) fuVar2.d).i();
                                xn3Var.l(A);
                                fs6.m(x(J), i5, obj2);
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 13:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x10 = x(J);
                                fuVar2.C(5);
                                fs6.m(x10, ((hv0) fuVar2.d).o(), obj2);
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x11 = x(J);
                                fuVar2.C(1);
                                fs6.n(obj2, x11, ((hv0) fuVar2.d).p());
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x12 = x(J);
                                fuVar2.C(0);
                                fs6.m(x12, ((hv0) fuVar2.d).q(), obj2);
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 16:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x13 = x(J);
                                fuVar2.C(0);
                                fs6.n(obj2, x13, ((hv0) fuVar2.d).r());
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                                xn3Var = xn3Var2;
                                iArr = iArr2;
                                i2 = i3;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                l2 l2Var2 = (l2) xn3Var.u(A, obj2);
                                ik5 m2 = xn3Var.m(A);
                                fuVar2.C(3);
                                fuVar2.f(l2Var2, m2, ss1Var2);
                                unsafe.putObject(obj2, xn3Var.J(A) & 1048575, l2Var2);
                                xn3Var.G(A, obj2);
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x14 = x(J);
                                qw2Var.getClass();
                                fuVar2.k(qw2.a(x14, obj2));
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x15 = x(J);
                                qw2Var.getClass();
                                fuVar2.p(qw2.a(x15, obj2));
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 20:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x16 = x(J);
                                qw2Var.getClass();
                                fuVar2.r(qw2.a(x16, obj2));
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 21:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x17 = x(J);
                                qw2Var.getClass();
                                fuVar2.y(qw2.a(x17, obj2));
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 22:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x18 = x(J);
                                qw2Var.getClass();
                                fuVar2.q(qw2.a(x18, obj2));
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 23:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x19 = x(J);
                                qw2Var.getClass();
                                fuVar2.o(qw2.a(x19, obj2));
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x20 = x(J);
                                qw2Var.getClass();
                                fuVar2.n(qw2.a(x20, obj2));
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                long x21 = x(J);
                                qw2Var.getClass();
                                fuVar2.h(qw2.a(x21, obj2));
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                try { if (false) OpexgramThrow.declare(hm2.class);
                                    xn3Var.E(J, fuVar2, obj2);
                                } catch (hm2 unused4) {
                                    rr6Var.getClass();
                                    if (qr6Var == null) {
                                    }
                                    if (!rr6.b(0, fuVar2, qr6Var)) {
                                    }
                                    fuVar3 = fuVar2;
                                    ss1Var3 = ss1Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    xn3Var2 = xn3Var;
                                }
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                                break;
                            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                                iArr = iArr2;
                                i2 = i3;
                                try { if (false) OpexgramThrow.declare(hm2.class);
                                    xn3Var2.C(obj2, J, fuVar3, xn3Var2.m(A), ss1Var);
                                    fuVar2 = fuVar3;
                                    ss1Var2 = ss1Var;
                                    xn3Var = xn3Var2;
                                } catch (hm2 unused5) {
                                    fuVar2 = fuVar3;
                                    ss1Var2 = ss1Var;
                                    xn3Var = xn3Var2;
                                    rr6Var.getClass();
                                    if (qr6Var == null) {
                                        qr6Var = rr6.a(obj2);
                                    }
                                    if (!rr6.b(0, fuVar2, qr6Var)) {
                                        int i6 = i2;
                                        while (i4 < i6) {
                                            xn3Var.k(iArr[i4], obj2, qr6Var);
                                            i4++;
                                        }
                                        if (qr6Var == null) {
                                            return;
                                        }
                                        ((w52) obj2).unknownFields = qr6Var;
                                        return;
                                    }
                                    fuVar3 = fuVar2;
                                    ss1Var3 = ss1Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    xn3Var2 = xn3Var;
                                }
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x22 = x(J);
                                qw2Var.getClass();
                                fuVar3.j(qw2.a(x22, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x23 = x(J);
                                qw2Var.getClass();
                                fuVar3.x(qw2.a(x23, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 30:
                                iArr = iArr2;
                                i2 = i3;
                                long x24 = x(J);
                                qw2Var.getClass();
                                yl2 a = qw2.a(x24, obj2);
                                fuVar3.l(a);
                                xn3Var2.l(A);
                                lk5.j(obj2, d, a, qr6Var, rr6Var);
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 31:
                                iArr = iArr2;
                                i2 = i3;
                                long x25 = x(J);
                                qw2Var.getClass();
                                fuVar3.s(qw2.a(x25, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 32:
                                iArr = iArr2;
                                i2 = i3;
                                long x26 = x(J);
                                qw2Var.getClass();
                                fuVar3.t(qw2.a(x26, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x27 = x(J);
                                qw2Var.getClass();
                                fuVar3.u(qw2.a(x27, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x28 = x(J);
                                qw2Var.getClass();
                                fuVar3.v(qw2.a(x28, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x29 = x(J);
                                qw2Var.getClass();
                                fuVar3.k(qw2.a(x29, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_STRAIGHT /* 36 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x30 = x(J);
                                qw2Var.getClass();
                                fuVar3.p(qw2.a(x30, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x31 = x(J);
                                qw2Var.getClass();
                                fuVar3.r(qw2.a(x31, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x32 = x(J);
                                qw2Var.getClass();
                                fuVar3.y(qw2.a(x32, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_DESTINATION /* 39 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x33 = x(J);
                                qw2Var.getClass();
                                fuVar3.q(qw2.a(x33, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x34 = x(J);
                                qw2Var.getClass();
                                fuVar3.o(qw2.a(x34, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x35 = x(J);
                                qw2Var.getClass();
                                fuVar3.n(qw2.a(x35, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x36 = x(J);
                                qw2Var.getClass();
                                fuVar3.h(qw2.a(x36, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x37 = x(J);
                                qw2Var.getClass();
                                fuVar3.x(qw2.a(x37, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x38 = x(J);
                                qw2Var.getClass();
                                yl2 a2 = qw2.a(x38, obj2);
                                fuVar3.l(a2);
                                xn3Var2.l(A);
                                lk5.j(obj2, d, a2, qr6Var, rr6Var);
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x39 = x(J);
                                qw2Var.getClass();
                                fuVar3.s(qw2.a(x39, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x40 = x(J);
                                qw2Var.getClass();
                                fuVar3.t(qw2.a(x40, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x41 = x(J);
                                qw2Var.getClass();
                                fuVar3.u(qw2.a(x41, obj2));
                                ss1Var2 = ss1Var;
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 48:
                                iArr = iArr2;
                                i2 = i3;
                                try { if (false) OpexgramThrow.declare(hm2.class);
                                    long x42 = x(J);
                                    qw2Var.getClass();
                                    fuVar3.v(qw2.a(x42, obj2));
                                    ss1Var2 = ss1Var;
                                    xn3Var = xn3Var2;
                                    fuVar2 = fuVar3;
                                } catch (hm2 unused6) {
                                    ss1Var2 = ss1Var;
                                    xn3Var = xn3Var2;
                                    fuVar2 = fuVar3;
                                    rr6Var.getClass();
                                    if (qr6Var == null) {
                                    }
                                    if (!rr6.b(0, fuVar2, qr6Var)) {
                                    }
                                    fuVar3 = fuVar2;
                                    ss1Var3 = ss1Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    xn3Var2 = xn3Var;
                                }
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                                break;
                            case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                                iArr = iArr2;
                                i2 = i3;
                                obj2 = obj;
                                try { if (false) OpexgramThrow.declare(hm2.class);
                                    xn3Var2.B(obj2, x(J), fuVar, xn3Var2.m(A), ss1Var);
                                    fuVar3 = fuVar;
                                    ss1Var2 = ss1Var;
                                    xn3Var = xn3Var2;
                                    fuVar2 = fuVar3;
                                } catch (hm2 unused7) {
                                    ss1Var2 = ss1Var;
                                    xn3Var = xn3Var2;
                                    fuVar2 = fuVar;
                                    rr6Var.getClass();
                                    if (qr6Var == null) {
                                    }
                                    if (!rr6.b(0, fuVar2, qr6Var)) {
                                    }
                                    fuVar3 = fuVar2;
                                    ss1Var3 = ss1Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    xn3Var2 = xn3Var;
                                }
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                                break;
                            case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                                iArr = iArr2;
                                i2 = i3;
                                try { if (false) OpexgramThrow.declare(hm2.class);
                                    xn3Var2.r(obj2, A, xn3Var2.b[(A / 3) << 1], ss1Var3, fuVar3);
                                    obj2 = obj;
                                    fuVar2 = fuVar;
                                    ss1Var2 = ss1Var;
                                    xn3Var = xn3Var2;
                                } catch (hm2 unused8) {
                                    obj2 = obj;
                                    fuVar2 = fuVar;
                                    ss1Var2 = ss1Var;
                                    xn3Var = xn3Var2;
                                    rr6Var.getClass();
                                    if (qr6Var == null) {
                                    }
                                    if (!rr6.b(0, fuVar2, qr6Var)) {
                                    }
                                    fuVar3 = fuVar2;
                                    ss1Var3 = ss1Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    xn3Var2 = xn3Var;
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj2 = obj;
                                    xn3Var = xn3Var2;
                                    i = i2;
                                    while (i4 < i) {
                                    }
                                    if (qr6Var != null) {
                                    }
                                    throw th;
                                }
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                                break;
                            case 51:
                                iArr = iArr2;
                                i2 = i3;
                                long x43 = x(J);
                                fuVar3.C(1);
                                fs6.o(x43, obj2, Double.valueOf(((hv0) fuVar3.d).h()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 52:
                                iArr = iArr2;
                                i2 = i3;
                                long x44 = x(J);
                                fuVar3.C(5);
                                fs6.o(x44, obj2, Float.valueOf(((hv0) fuVar3.d).l()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 53:
                                iArr = iArr2;
                                i2 = i3;
                                long x45 = x(J);
                                fuVar3.C(0);
                                fs6.o(x45, obj2, Long.valueOf(((hv0) fuVar3.d).n()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 54:
                                iArr = iArr2;
                                i2 = i3;
                                long x46 = x(J);
                                fuVar3.C(0);
                                fs6.o(x46, obj2, Long.valueOf(((hv0) fuVar3.d).w()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 55:
                                iArr = iArr2;
                                i2 = i3;
                                long x47 = x(J);
                                fuVar3.C(0);
                                fs6.o(x47, obj2, Integer.valueOf(((hv0) fuVar3.d).m()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 56:
                                iArr = iArr2;
                                i2 = i3;
                                long x48 = x(J);
                                fuVar3.C(1);
                                fs6.o(x48, obj2, Long.valueOf(((hv0) fuVar3.d).k()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 57:
                                iArr = iArr2;
                                i2 = i3;
                                long x49 = x(J);
                                fuVar3.C(5);
                                fs6.o(x49, obj2, Integer.valueOf(((hv0) fuVar3.d).j()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 58:
                                iArr = iArr2;
                                i2 = i3;
                                long x50 = x(J);
                                fuVar3.C(0);
                                fs6.o(x50, obj2, Boolean.valueOf(((hv0) fuVar3.d).f()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 59:
                                iArr = iArr2;
                                i2 = i3;
                                xn3Var2.D(J, fuVar3, obj2);
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 60:
                                iArr = iArr2;
                                i2 = i3;
                                l2 l2Var3 = (l2) xn3Var2.v(d, A, obj2);
                                ik5 m3 = xn3Var2.m(A);
                                fuVar3.C(2);
                                fuVar3.g(l2Var3, m3, ss1Var3);
                                unsafe.putObject(obj2, xn3Var2.J(A) & 1048575, l2Var3);
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 61:
                                iArr = iArr2;
                                i2 = i3;
                                fs6.o(x(J), obj2, fuVar3.i());
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 62:
                                iArr = iArr2;
                                i2 = i3;
                                long x51 = x(J);
                                fuVar3.C(0);
                                fs6.o(x51, obj2, Integer.valueOf(((hv0) fuVar3.d).v()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 63:
                                iArr = iArr2;
                                i2 = i3;
                                fuVar3.C(0);
                                int i7 = ((hv0) fuVar3.d).i();
                                xn3Var2.l(A);
                                fs6.o(x(J), obj2, Integer.valueOf(i7));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 64:
                                iArr = iArr2;
                                i2 = i3;
                                long x52 = x(J);
                                fuVar3.C(5);
                                fs6.o(x52, obj2, Integer.valueOf(((hv0) fuVar3.d).o()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 65:
                                iArr = iArr2;
                                i2 = i3;
                                long x53 = x(J);
                                fuVar3.C(1);
                                fs6.o(x53, obj2, Long.valueOf(((hv0) fuVar3.d).p()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 66:
                                iArr = iArr2;
                                i2 = i3;
                                long x54 = x(J);
                                fuVar3.C(0);
                                fs6.o(x54, obj2, Integer.valueOf(((hv0) fuVar3.d).q()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 67:
                                iArr = iArr2;
                                i2 = i3;
                                long x55 = x(J);
                                fuVar3.C(0);
                                fs6.o(x55, obj2, Long.valueOf(((hv0) fuVar3.d).r()));
                                xn3Var2.H(d, A, obj2);
                                xn3Var = xn3Var2;
                                fuVar2 = fuVar3;
                                ss1Var2 = ss1Var3;
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                            case 68:
                                try {
                                    l2 l2Var4 = (l2) xn3Var2.v(d, A, obj2);
                                    ik5 m4 = xn3Var2.m(A);
                                    fuVar3.C(3);
                                    fuVar3.f(l2Var4, m4, ss1Var3);
                                    iArr = iArr2;
                                    i2 = i3;
                                    try {
                                        try {
                                            unsafe.putObject(obj2, xn3Var2.J(A) & 1048575, l2Var4);
                                            xn3Var2.H(d, A, obj2);
                                            xn3Var = xn3Var2;
                                            fuVar2 = fuVar3;
                                            ss1Var2 = ss1Var3;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            xn3Var = xn3Var2;
                                            i = i2;
                                            while (i4 < i) {
                                                xn3Var.k(iArr[i4], obj2, qr6Var);
                                                i4++;
                                            }
                                            if (qr6Var != null) {
                                                rr6Var.getClass();
                                                ((w52) obj2).unknownFields = qr6Var;
                                            }
                                            throw th;
                                        }
                                    } catch (hm2 unused9) {
                                        xn3Var = xn3Var2;
                                        fuVar2 = fuVar3;
                                        ss1Var2 = ss1Var3;
                                        rr6Var.getClass();
                                        if (qr6Var == null) {
                                        }
                                        if (!rr6.b(0, fuVar2, qr6Var)) {
                                        }
                                        fuVar3 = fuVar2;
                                        ss1Var3 = ss1Var2;
                                        iArr2 = iArr;
                                        i3 = i2;
                                        xn3Var2 = xn3Var;
                                    }
                                } catch (hm2 unused10) {
                                    iArr = iArr2;
                                    i2 = i3;
                                } catch (Throwable th6) {
                                    th = th6;
                                    iArr = iArr2;
                                    i2 = i3;
                                }
                                fuVar3 = fuVar2;
                                ss1Var3 = ss1Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                xn3Var2 = xn3Var;
                                break;
                            default:
                                if (qr6Var == null) {
                                    rr6Var.getClass();
                                    qr6Var = rr6.a(obj2);
                                }
                                rr6Var.getClass();
                                if (rr6.b(0, fuVar3, qr6Var)) {
                                    xn3Var = xn3Var2;
                                    iArr = iArr2;
                                    i2 = i3;
                                    fuVar2 = fuVar3;
                                    ss1Var2 = ss1Var3;
                                    fuVar3 = fuVar2;
                                    ss1Var3 = ss1Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    xn3Var2 = xn3Var;
                                } else {
                                    while (i4 < i3) {
                                        xn3Var2.k(iArr2[i4], obj2, qr6Var);
                                        i4++;
                                    }
                                    if (qr6Var == null) {
                                        return;
                                    }
                                }
                                break;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        xn3Var = xn3Var2;
                        iArr = iArr2;
                        i2 = i3;
                    }
                } else if (d == Integer.MAX_VALUE) {
                    while (i4 < i3) {
                        xn3Var2.k(iArr2[i4], obj2, qr6Var);
                        i4++;
                    }
                    if (qr6Var == null) {
                        return;
                    } else {
                        rr6Var.getClass();
                    }
                } else {
                    rr6Var.getClass();
                    if (qr6Var == null) {
                        qr6Var = rr6.a(obj2);
                    }
                    if (!rr6.b(0, fuVar3, qr6Var)) {
                        while (i4 < i3) {
                            xn3Var2.k(iArr2[i4], obj2, qr6Var);
                            i4++;
                        }
                        if (qr6Var == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                xn3Var = xn3Var2;
                iArr = iArr2;
                i = i3;
            }
        }
    }

    public final boolean j(w52 w52Var, w52 w52Var2, int i) {
        return n(i, w52Var) == n(i, w52Var2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (fs6.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        be4.c();
    }

    public final ik5 m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        ik5 ik5Var = (ik5) objArr[i2];
        if (ik5Var != null) {
            return ik5Var;
        }
        ik5 a = u45.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00ef A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int J = J(i);
            long j2 = 1048575 & J;
            switch (I(J)) {
                case 0:
                    return Double.doubleToRawLongBits(fs6.c.b(j2, obj)) != 0;
                case 1:
                    if (Float.floatToRawIntBits(fs6.c.c(j2, obj)) != 0) {
                    }
                    break;
                case 2:
                    if (fs6.g(j2, obj) != 0) {
                    }
                    break;
                case 3:
                    if (fs6.g(j2, obj) != 0) {
                    }
                    break;
                case 4:
                    if (fs6.f(j2, obj) != 0) {
                    }
                    break;
                case 5:
                    if (fs6.g(j2, obj) != 0) {
                    }
                    break;
                case 6:
                    if (fs6.f(j2, obj) != 0) {
                    }
                    break;
                case 7:
                    return fs6.c.a(j2, obj);
                case 8:
                    Object h = fs6.h(j2, obj);
                    if (h instanceof String) {
                        return !((String) h).isEmpty();
                    }
                    if (h instanceof t60) {
                        return !t60.c.equals(h);
                    }
                    eu4.f();
                    return false;
                case 9:
                    if (fs6.h(j2, obj) != null) {
                    }
                    break;
                case 10:
                    return !t60.c.equals(fs6.h(j2, obj));
                case 11:
                    if (fs6.f(j2, obj) != 0) {
                    }
                    break;
                case 12:
                    if (fs6.f(j2, obj) != 0) {
                    }
                    break;
                case 13:
                    if (fs6.f(j2, obj) != 0) {
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    if (fs6.g(j2, obj) != 0) {
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    if (fs6.f(j2, obj) != 0) {
                    }
                    break;
                case 16:
                    if (fs6.g(j2, obj) != 0) {
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    if (fs6.h(j2, obj) != null) {
                    }
                    break;
                default:
                    eu4.f();
                    return false;
            }
        } else {
            if ((fs6.f(j, obj) & (1 << (i2 >>> 20))) != 0) {
            }
        }

        return false;
}

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? n(i, obj) : (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return fs6.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:

        r9.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:

        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(Object obj, int i, Object obj2, ss1 ss1Var, fu fuVar) {
        try {
        long J = J(i) & 1048575;
        Object h = fs6.h(J, obj);
        y53 y53Var = this.m;
        if (h == null) {
            y53Var.getClass();
            h = x53.b.b();
            fs6.o(J, obj, h);
        } else {
            y53Var.getClass();
            if (!((x53) h).a) {
                Object b = x53.b.b();
                y53.a(b, h);
                fs6.o(J, obj, b);
                h = b;
            }
        }
        y53Var.getClass();
        x53 x53Var = (x53) h;
        di diVar = ((w53) obj2).a;
        fuVar.C(2);
        hv0 hv0Var = (hv0) fuVar.d;
        int e = hv0Var.e(hv0Var.v());
        zz4 zz4Var = (zz4) diVar.d;
        Object obj3 = "";
        Object obj4 = zz4Var;
        while (true) {
            try {
                int d = fuVar.d();
                if (d == Integer.MAX_VALUE || hv0Var.c()) {
                    break;
                }
                if (d == 1) {
                    obj3 = fuVar.m((s77) diVar.b, null, null);
                } else if (d != 2) {
                    try {
                        if (!fuVar.E()) {
                            throw new im2("Unable to parse map entry.");
                        }
                        continue;
                    } catch (hm2 unused) {
                        if (!fuVar.E()) {
                            throw new im2("Unable to parse map entry.");
                        }
                    }
                } else {
                    obj4 = fuVar.m((u77) diVar.c, zz4Var.getClass(), ss1Var);
                }
            } finally {
                hv0Var.d(e);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void s(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            ik5 m = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    w52 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                w52 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
        }
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            ik5 m = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    w52 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                w52 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        ik5 m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        w52 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }

    public final Object v(int i, int i2, Object obj) {
        ik5 m = m(i2);
        if (!q(i, i2, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        w52 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }
}
