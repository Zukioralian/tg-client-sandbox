package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Level;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

public final class j49 implements q69 {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final jn8 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final m59 j;
    public final t09 k;
    public final f99 l;
    public final b39 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new n1((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public j49(int[] iArr, Object[] objArr, int i, int i2, jn8 jn8Var, boolean z, int[] iArr2, int i3, int i4, m59 m59Var, t09 t09Var, f99 f99Var, qu8 qu8Var, b39 b39Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = m59Var;
        this.k = t09Var;
        this.l = f99Var;
        this.e = jn8Var;
        this.m = b39Var;
    }

    public static long A(long j, Object obj) {
        return ((Long) ca9.l(obj, j)).longValue();
    }

    public static i99 B(Object obj) {
        hx8 hx8Var = (hx8) obj;
        i99 i99Var = hx8Var.zzb;
        if (i99Var != i99.f) {
            return i99Var;
        }
        i99 b = i99.b();
        hx8Var.zzb = b;
        return b;
    }

    public static Field k(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + name.length() + String.valueOf(str).length() + 40);
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            h12.h(w80.m(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x027d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static j49 l(l69 l69Var, m59 m59Var, t09 t09Var, f99 f99Var, qu8 qu8Var, b39 b39Var) {
        int i;
        int charAt;
        int charAt2;
        int charAt3;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        char charAt4;
        int i7;
        char charAt5;
        int i8;
        char charAt6;
        int i9;
        char charAt7;
        int i10;
        char charAt8;
        int i11;
        char charAt9;
        int i12;
        char charAt10;
        int i13;
        char charAt11;
        Object[] objArr;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Field k;
        char charAt12;
        int i24 = 0;
        int i25;
        int i26 = 0;
        Object obj;
        Field k2 = null;
        Object obj2;
        Field k3 = null;
        int i27;
        char charAt13;
        int i28;
        int i29;
        char charAt14;
        int i30;
        int i31;
        char charAt15;
        int i32;
        char charAt16;
        if (!(l69Var instanceof l69)) {
            be4.c();
            return null;
        }
        boolean z = (l69Var.d & 1) != 1;
        String str = l69Var.b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (str.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int charAt17 = str.charAt(i);
        if (charAt17 >= 55296) {
            int i35 = charAt17 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                charAt16 = str.charAt(i34);
                if (charAt16 < 55296) {
                    break;
                }
                i35 |= (charAt16 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            charAt17 = i35 | (charAt16 << i36);
            i34 = i32;
        }
        if (charAt17 == 0) {
            i5 = 0;
            charAt = 0;
            charAt2 = 0;
            i2 = 0;
            charAt3 = 0;
            iArr = n;
            i3 = 0;
            i4 = 0;
        } else {
            int i37 = i34 + 1;
            int charAt18 = str.charAt(i34);
            if (charAt18 >= 55296) {
                int i38 = charAt18 & 8191;
                int i39 = 13;
                while (true) {
                    i13 = i37 + 1;
                    charAt11 = str.charAt(i37);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i38 |= (charAt11 & 8191) << i39;
                    i39 += 13;
                    i37 = i13;
                }
                charAt18 = i38 | (charAt11 << i39);
                i37 = i13;
            }
            int i40 = i37 + 1;
            int charAt19 = str.charAt(i37);
            if (charAt19 >= 55296) {
                int i41 = charAt19 & 8191;
                int i42 = 13;
                while (true) {
                    i12 = i40 + 1;
                    charAt10 = str.charAt(i40);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i41 |= (charAt10 & 8191) << i42;
                    i42 += 13;
                    i40 = i12;
                }
                charAt19 = i41 | (charAt10 << i42);
                i40 = i12;
            }
            int i43 = i40 + 1;
            int charAt20 = str.charAt(i40);
            if (charAt20 >= 55296) {
                int i44 = charAt20 & 8191;
                int i45 = 13;
                while (true) {
                    i11 = i43 + 1;
                    charAt9 = str.charAt(i43);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i44 |= (charAt9 & 8191) << i45;
                    i45 += 13;
                    i43 = i11;
                }
                charAt20 = i44 | (charAt9 << i45);
                i43 = i11;
            }
            int i46 = i43 + 1;
            int charAt21 = str.charAt(i43);
            if (charAt21 >= 55296) {
                int i47 = charAt21 & 8191;
                int i48 = 13;
                while (true) {
                    i10 = i46 + 1;
                    charAt8 = str.charAt(i46);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i47 |= (charAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i10;
                }
                charAt21 = i47 | (charAt8 << i48);
                i46 = i10;
            }
            int i49 = i46 + 1;
            charAt = str.charAt(i46);
            if (charAt >= 55296) {
                int i50 = charAt & 8191;
                int i51 = 13;
                while (true) {
                    i9 = i49 + 1;
                    charAt7 = str.charAt(i49);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i50 |= (charAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i9;
                }
                charAt = i50 | (charAt7 << i51);
                i49 = i9;
            }
            int i52 = i49 + 1;
            charAt2 = str.charAt(i49);
            if (charAt2 >= 55296) {
                int i53 = charAt2 & 8191;
                int i54 = 13;
                while (true) {
                    i8 = i52 + 1;
                    charAt6 = str.charAt(i52);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i53 |= (charAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i8;
                }
                charAt2 = i53 | (charAt6 << i54);
                i52 = i8;
            }
            int i55 = i52 + 1;
            int charAt22 = str.charAt(i52);
            if (charAt22 >= 55296) {
                int i56 = charAt22 & 8191;
                int i57 = 13;
                while (true) {
                    i7 = i55 + 1;
                    charAt5 = str.charAt(i55);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i56 |= (charAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i7;
                }
                charAt22 = i56 | (charAt5 << i57);
                i55 = i7;
            }
            int i58 = i55 + 1;
            charAt3 = str.charAt(i55);
            if (charAt3 >= 55296) {
                int i59 = charAt3 & 8191;
                int i60 = i58;
                int i61 = 13;
                while (true) {
                    i6 = i60 + 1;
                    charAt4 = str.charAt(i60);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i59 |= (charAt4 & 8191) << i61;
                    i61 += 13;
                    i60 = i6;
                }
                charAt3 = i59 | (charAt4 << i61);
                i58 = i6;
            }
            int[] iArr2 = new int[charAt3 + charAt2 + charAt22];
            i2 = (charAt18 << 1) + charAt19;
            i3 = charAt20;
            i4 = charAt21;
            iArr = iArr2;
            i5 = charAt18;
            i34 = i58;
        }
        Object[] objArr2 = l69Var.c;
        Class<?> cls = l69Var.a.getClass();
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr3 = new Object[charAt << 1];
        int i62 = charAt2 + charAt3;
        int i63 = i62;
        int i64 = charAt3;
        int i65 = 0;
        int i66 = 0;
        while (i34 < length) {
            int i67 = i34 + 1;
            int charAt23 = str.charAt(i34);
            int i68 = i5;
            if (charAt23 >= 55296) {
                int i69 = charAt23 & 8191;
                int i70 = i67;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    charAt15 = str.charAt(i70);
                    objArr = objArr2;
                    if (charAt15 < 55296) {
                        break;
                    }
                    i69 |= (charAt15 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                    objArr2 = objArr;
                }
                charAt23 = i69 | (charAt15 << i71);
                i14 = i31;
            } else {
                objArr = objArr2;
                i14 = i67;
            }
            int i72 = i14 + 1;
            int charAt24 = str.charAt(i14);
            if (charAt24 >= 55296) {
                int i73 = charAt24 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i29 = i74 + 1;
                    charAt14 = str.charAt(i74);
                    i30 = i73;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i73 = i30 | ((charAt14 & 8191) << i75);
                    i75 += 13;
                    i74 = i29;
                }
                charAt24 = i30 | (charAt14 << i75);
                i15 = i29;
            } else {
                i15 = i72;
            }
            int i76 = length;
            int i77 = charAt24 & 255;
            int i78 = charAt23;
            if ((charAt24 & ConnectionsManager.RequestFlagDoNotWaitFloodWait) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int[] iArr4 = iArr3;
            Unsafe unsafe = o;
            if (i77 >= 51) {
                int i79 = i15 + 1;
                int charAt25 = str.charAt(i15);
                if (charAt25 >= 55296) {
                    int i80 = charAt25 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i27 = i81 + 1;
                        charAt13 = str.charAt(i81);
                        i28 = i80;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i80 = i28 | ((charAt13 & 8191) << i82);
                        i82 += 13;
                        i81 = i27;
                    }
                    charAt25 = i28 | (charAt13 << i82);
                    i25 = i27;
                } else {
                    i25 = i79;
                }
                int i83 = charAt25;
                int i84 = i77 - 51;
                int i85 = i25;
                if (i84 == 9 || i84 == 17) {
                    i26 = i2 + 1;
                    objArr3[((i66 / 3) << 1) + 1] = objArr[i2];
                } else {
                    if (i84 == 12 && !z) {
                        i26 = i2 + 1;
                        objArr3[((i66 / 3) << 1) + 1] = objArr[i2];
                    }
                    int i86 = i83 << 1;
                    obj = objArr[i86];
                    if (obj instanceof Field) {
                        k2 = k(cls, (String) obj);
                        objArr[i86] = k2;
                    } else {
                        k2 = (Field) obj;
                    }
                    i16 = i3;
                    i17 = i4;
                    i23 = (int) unsafe.objectFieldOffset(k2);
                    int i87 = i86 + 1;
                    obj2 = objArr[i87];
                    if (obj2 instanceof Field) {
                        k3 = k(cls, (String) obj2);
                        objArr[i87] = k3;
                    } else {
                        k3 = (Field) obj2;
                    }
                    i21 = (int) unsafe.objectFieldOffset(k3);
                    i19 = i85;
                    i22 = 0;
                }
                i2 = i26;
                int i862 = i83 << 1;
                obj = objArr[i862];
                if (obj instanceof Field) {
                }
                i16 = i3;
                i17 = i4;
                i23 = (int) unsafe.objectFieldOffset(k2);
                int i872 = i862 + 1;
                obj2 = objArr[i872];
                if (obj2 instanceof Field) {
                }
                i21 = (int) unsafe.objectFieldOffset(k3);
                i19 = i85;
                i22 = 0;
            } else {
                i16 = i3;
                i17 = i4;
                int i88 = i2 + 1;
                Field k4 = k(cls, (String) objArr[i2]);
                if (i77 == 9 || i77 == 17) {
                    objArr3[((i66 / 3) << 1) + 1] = k4.getType();
                } else {
                    if (i77 == 27 || i77 == 49) {
                        i24 = i2 + 2;
                        objArr3[((i66 / 3) << 1) + 1] = objArr[i88];
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        if (!z) {
                            i24 = i2 + 2;
                            objArr3[((i66 / 3) << 1) + 1] = objArr[i88];
                        }
                    } else if (i77 == 50) {
                        int i89 = i64 + 1;
                        iArr[i64] = i66;
                        int i90 = (i66 / 3) << 1;
                        int i91 = i2 + 2;
                        objArr3[i90] = objArr[i88];
                        if ((charAt24 & ConnectionsManager.RequestFlagListenAfterCancel) != 0) {
                            i88 = i2 + 3;
                            objArr3[i90 + 1] = objArr[i91];
                            i64 = i89;
                        } else {
                            i64 = i89;
                            i88 = i91;
                        }
                    }
                    i88 = i24;
                }
                int objectFieldOffset = (int) unsafe.objectFieldOffset(k4);
                if ((charAt24 & 4096) != 4096 || i77 > 17) {
                    i2 = i88;
                    i18 = 1048575;
                    i19 = i15;
                    i20 = 0;
                } else {
                    int i92 = i15 + 1;
                    int charAt26 = str.charAt(i15);
                    if (charAt26 >= 55296) {
                        int i93 = charAt26 & 8191;
                        int i94 = 13;
                        while (true) {
                            i19 = i92 + 1;
                            charAt12 = str.charAt(i92);
                            if (charAt12 < 55296) {
                                break;
                            }
                            i93 |= (charAt12 & 8191) << i94;
                            i94 += 13;
                            i92 = i19;
                        }
                        charAt26 = i93 | (charAt12 << i94);
                    } else {
                        i19 = i92;
                    }
                    int i95 = (charAt26 / 32) + (i68 << 1);
                    Object obj3 = objArr[i95];
                    if (obj3 instanceof Field) {
                        k = (Field) obj3;
                    } else {
                        k = k(cls, (String) obj3);
                        objArr[i95] = k;
                    }
                    i2 = i88;
                    i18 = (int) unsafe.objectFieldOffset(k);
                    i20 = charAt26 % 32;
                }
                if (i77 >= 18 && i77 <= 49) {
                    iArr[i63] = objectFieldOffset;
                    i63++;
                }
                i21 = i18;
                i22 = i20;
                i23 = objectFieldOffset;
            }
            int i96 = i66 + 1;
            iArr4[i66] = i78;
            int i97 = i66 + 2;
            String str2 = str;
            iArr4[i96] = ((charAt24 & t90.AUDIO_CONTENT_BUFFER_SIZE) != 0 ? 536870912 : 0) | ((charAt24 & FontInfo.NUMBER_OF_CHAR_CODES) != 0 ? 268435456 : 0) | (i77 << 20) | i23;
            i66 += 3;
            iArr4[i97] = (i22 << 20) | i21;
            str = str2;
            length = i76;
            i5 = i68;
            objArr2 = objArr;
            i34 = i19;
            iArr3 = iArr4;
            i3 = i16;
            i4 = i17;
        }
        return new j49(iArr3, objArr3, i3, i4, l69Var.a, z, iArr, charAt3, i62, m59Var, t09Var, f99Var, qu8Var, b39Var);
    }

    public static void n(int i, Object obj, vn5 vn5Var) {
        try {
        if (!(obj instanceof String)) {
            vn5Var.h(i, (ms8) obj);
            return;
        }
        String str = (String) obj;
        ft8 ft8Var = (ft8) vn5Var.b;
        ft8Var.c(i, 2);
        byte[] bArr = ft8Var.b;
        int i2 = ft8Var.d;
        try {
            int t = ft8.t(str.length() * 3);
            int t2 = ft8.t(str.length());
            if (t2 != t) {
                ft8Var.g(ka9.a(str));
                ft8Var.d = ka9.a.b(str, bArr, ft8Var.d, ft8Var.e());
                return;
            }
            int i3 = i2 + t2;
            ft8Var.d = i3;
            int b = ka9.a.b(str, bArr, i3, ft8Var.e());
            ft8Var.d = i2;
            ft8Var.g((b - i2) - t2);
            ft8Var.d = b;
        } catch (IndexOutOfBoundsException e) {
            throw new gt8(e);
        } catch (ta9 e2) {
            ft8Var.d = i2;
            ft8.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
            byte[] bytes = str.getBytes(ay8.a);
            try { if (false) OpexgramThrow.declare(gt8.class);
                ft8Var.g(bytes.length);
                ft8Var.k(bytes, 0, bytes.length);
            } catch (gt8 e3) {
                throw e3;
            } catch (IndexOutOfBoundsException e4) {
                throw new gt8(e4);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static int z(long j, Object obj) {
        return ((Integer) ca9.l(obj, j)).intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00e1, code lost:

        return false;
     */
    @Override // q69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Object obj) {
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            boolean z = true;
            if (i2 >= this.h) {
                return true;
            }
            int i4 = this.g[i2];
            int[] iArr = this.a;
            int i5 = iArr[i4];
            int y = y(i4);
            int i6 = iArr[i4 + 2];
            int i7 = i6 & 1048575;
            int i8 = 1 << (i6 >>> 20);
            if (i7 != i) {
                if (i7 != 1048575) {
                    i3 = o.getInt(obj, i7);
                }
                i = i7;
            }
            if ((268435456 & y) != 0) {
                if (!(i == 1048575 ? r(i4, obj) : (i3 & i8) != 0)) {
                    break;
                }
            }
            int i9 = (267386880 & y) >>> 20;
            if (i9 == 9 || i9 == 17) {
                if (i == 1048575) {
                    z = r(i4, obj);
                } else if ((i8 & i3) == 0) {
                    z = false;
                }
                if (z && !m(i4).a(ca9.l(obj, y & 1048575))) {
                    break;
                }
                i2++;
            } else {
                if (i9 != 27) {
                    if (i9 == 60 || i9 == 68) {
                        if (q(i5, i4, obj) && !m(i4).a(ca9.l(obj, y & 1048575))) {
                            break;
                        }
                    } else if (i9 != 49) {
                        if (i9 == 50) {
                            Object l = ca9.l(obj, y & 1048575);
                            this.m.getClass();
                            if (!((t29) l).isEmpty()) {
                                if (t(i4) == null) {
                                    throw new NoSuchMethodError();
                                }
                                be4.c();
                                return false;
                            }
                        } else {
                            continue;
                        }
                    }
                    i2++;
                }
                List list = (List) ca9.l(obj, y & 1048575);
                if (!list.isEmpty()) {
                    q69 m = m(i4);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!m.a(list.get(i10))) {
                            break loop0;
                        }
                    }
                } else {
                    continue;
                }
                i2++;
            }
        }

        return false;
}

    @Override // q69
    public final void b(Object obj) {
        int[] iArr;
        int i;
        int i2 = this.h;
        while (true) {
            iArr = this.g;
            i = this.i;
            if (i2 >= i) {
                break;
            }
            long y = y(iArr[i2]) & 1048575;
            Object l = ca9.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((t29) l).a = false;
                ca9.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((hx8) obj).zzb.e = false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:81:0x009f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // q69
    public final void c(Object obj, byte[] bArr, int i, int i2, hk7 hk7Var) {
        try {
        int i3;
        int i4;
        int i5 = 0;
        Object obj2 = null;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9;
        Object obj3;
        int i10;
        int i11;
        Object obj4 = null;
        int i12 = 0;
        int i13 = 0;
        int i14;
        j49 j49Var = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i15 = i2;
        hk7 hk7Var2 = hk7Var;
        if (!j49Var.f) {
            j(obj5, bArr, i, i15, 0, hk7Var);
            return;
        }
        int i16 = i;
        int i17 = -1;
        int i18 = 0;
        int i19 = 1048575;
        int i20 = 0;
        while (true) {
            Unsafe unsafe = o;
            if (i16 >= i15) {
                int i21 = i15;
                int i22 = i19;
                int i23 = i20;
                Object obj6 = obj5;
                if (i22 != 1048575) {
                    unsafe.putInt(obj6, i22, i23);
                }
                if (i16 != i21) {
                    throw new az8("Failed to parse the message.");
                }
                return;
            }
            int i24 = i16 + 1;
            int i25 = bArr2[i16];
            if (i25 < 0) {
                i24 = p89.d(i25, bArr2, i24, hk7Var2);
                i25 = hk7Var2.a;
            }
            int i26 = i24;
            int i27 = i25 >>> 3;
            int i28 = i25 & 7;
            int i29 = j49Var.d;
            int i30 = j49Var.c;
            if (i27 > i17) {
                i4 = (i27 < i30 || i27 > i29) ? -1 : j49Var.s(i27, i18 / 3);
                i3 = 0;
            } else if (i27 < i30 || i27 > i29) {
                i3 = 0;
                i4 = -1;
            } else {
                i3 = 0;
                i4 = j49Var.s(i27, 0);
            }
            int i31 = i4;
            if (i31 == -1) {
                i5 = i25;
                obj2 = obj5;
                i6 = i20;
                i7 = i26;
                i8 = i3;
            } else {
                int[] iArr = j49Var.a;
                int i32 = iArr[i31 + 1];
                int i33 = (i32 & 267386880) >>> 20;
                int i34 = i25;
                long j = i32 & 1048575;
                if (i33 <= 17) {
                    int i35 = iArr[i31 + 2];
                    int i36 = 1 << (i35 >>> 20);
                    int i37 = i35 & 1048575;
                    if (i37 != i19) {
                        int i38 = 1048575;
                        i9 = 1;
                        if (i19 != 1048575) {
                            unsafe.putInt(obj5, i19, i20);
                            i38 = 1048575;
                        }
                        if (i37 != i38) {
                            i20 = unsafe.getInt(obj5, i37);
                        }
                        i19 = i37;
                    } else {
                        i9 = 1;
                    }
                    switch (i33) {
                        case 0:
                            i10 = i27;
                            if (i28 != i9) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                ca9.c.m(obj5, j, Double.longBitsToDouble(p89.j(i26, bArr2)));
                                i20 |= i36;
                                obj5 = obj5;
                                i16 = i26 + 8;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 1:
                            i10 = i27;
                            if (i28 != 5) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                ca9.c.n(obj5, j, Float.intBitsToFloat(p89.a(i26, bArr2)));
                                i16 = i26 + 4;
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 2:
                        case 3:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i11 = p89.i(bArr2, i26, hk7Var2);
                                unsafe.putLong(obj5, j, hk7Var2.b);
                                i20 |= i36;
                                i16 = i11;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 4:
                        case 11:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                int h = p89.h(bArr2, i26, hk7Var2);
                                unsafe.putInt(obj5, j, hk7Var2.a);
                                i20 |= i36;
                                i16 = h;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 5:
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            i10 = i27;
                            if (i28 != i9) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                unsafe.putLong(obj5, j, p89.j(i26, bArr2));
                                i16 = i26 + 8;
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 6:
                        case 13:
                            i10 = i27;
                            if (i28 != 5) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                unsafe.putInt(obj5, j, p89.a(i26, bArr2));
                                i16 = i26 + 4;
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 7:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = p89.i(bArr2, i26, hk7Var2);
                                ca9.c.o(obj5, j, hk7Var2.b != 0);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 8:
                            i10 = i27;
                            if (i28 != 2) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = (i32 & 536870912) == 0 ? p89.k(bArr2, i26, hk7Var2) : p89.l(bArr2, i26, hk7Var2);
                                unsafe.putObject(obj5, j, hk7Var2.c);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 9:
                            i10 = i27;
                            if (i28 != 2) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = p89.g(j49Var.m(i31), bArr2, i26, i15, hk7Var2);
                                Object object = unsafe.getObject(obj5, j);
                                Object obj7 = hk7Var2.c;
                                if (object == null) {
                                    unsafe.putObject(obj5, j, obj7);
                                } else {
                                    unsafe.putObject(obj5, j, ay8.b(object, obj7));
                                }
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 10:
                            i10 = i27;
                            if (i28 != 2) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = p89.m(bArr2, i26, hk7Var2);
                                unsafe.putObject(obj5, j, hk7Var2.c);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 12:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = p89.h(bArr2, i26, hk7Var2);
                                unsafe.putInt(obj5, j, hk7Var2.a);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = p89.h(bArr2, i26, hk7Var2);
                                unsafe.putInt(obj5, j, x89.b(hk7Var2.a));
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 16:
                            if (i28 != 0) {
                                i10 = i27;
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i11 = p89.i(bArr2, i26, hk7Var2);
                                long j2 = hk7Var2.b;
                                i10 = i27;
                                unsafe.putLong(obj5, j, (j2 >>> i9) ^ (-(j2 & 1)));
                                i20 |= i36;
                                i16 = i11;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        default:
                            obj3 = obj5;
                            i10 = i27;
                            obj2 = obj3;
                            i6 = i20;
                            i7 = i26;
                            i8 = i31;
                            i27 = i10;
                            i5 = i34;
                            break;
                    }
                } else {
                    Object obj8 = obj5;
                    i10 = i27;
                    if (i33 != 27) {
                        i5 = i34;
                        if (i33 <= 49) {
                            i6 = i20;
                            i13 = i19;
                            i27 = i10;
                            i14 = j49Var.i(obj, bArr, i26, i2, i5, i27, i28, i31, i32, i33, j, hk7Var);
                            obj5 = obj;
                            i8 = i31;
                            if (i14 == i26) {
                                obj2 = obj5;
                                i7 = i14;
                            } else {
                                i15 = i2;
                                hk7Var2 = hk7Var;
                                i17 = i27;
                                i16 = i14;
                                i18 = i8;
                                i19 = i13;
                                i20 = i6;
                                bArr2 = bArr;
                            }
                        } else {
                            obj4 = obj;
                            i6 = i20;
                            i8 = i31;
                            i13 = i19;
                            i12 = i26;
                            i27 = i10;
                            if (i33 != 50) {
                                i14 = j49Var.h(obj4, bArr, i12, i2, i5, i27, i28, i32, i33, j, i8, hk7Var);
                                obj2 = obj4;
                                if (i14 == i12) {
                                    i7 = i14;
                                } else {
                                    j49Var = this;
                                    hk7Var2 = hk7Var;
                                    i17 = i27;
                                    i16 = i14;
                                    obj5 = obj2;
                                    i18 = i8;
                                    i19 = i13;
                                    i20 = i6;
                                    bArr2 = bArr;
                                    i15 = i2;
                                }
                            } else if (i28 == 2) {
                                j49Var.o(j, i8, obj4);
                                throw null;
                            }
                        }
                        i19 = i13;
                    } else if (i28 == 2) {
                        fz8 fz8Var = (fz8) unsafe.getObject(obj8, j);
                        if (!fz8Var.zza()) {
                            int size = fz8Var.size();
                            fz8Var = fz8Var.zza(size == 0 ? 10 : size << 1);
                            unsafe.putObject(obj8, j, fz8Var);
                        }
                        i16 = p89.e(j49Var.m(i31), i34, bArr2, i26, i15, fz8Var, hk7Var2);
                        obj5 = obj;
                        bArr2 = bArr;
                        i15 = i2;
                        hk7Var2 = hk7Var;
                        i18 = i31;
                        i17 = i10;
                    } else {
                        obj4 = obj;
                        i6 = i20;
                        i12 = i26;
                        i8 = i31;
                        i27 = i10;
                        i5 = i34;
                        i13 = i19;
                    }
                    obj2 = obj4;
                    i7 = i12;
                    i19 = i13;
                }
            }
            bArr2 = bArr;
            hk7Var2 = hk7Var;
            i16 = p89.c(i5, bArr, i7, i2, B(obj2), hk7Var);
            obj5 = obj2;
            i18 = i8;
            i20 = i6;
            j49Var = this;
            i15 = i2;
            i17 = i27;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // q69
    public final void d(Object obj, vn5 vn5Var) {
        int i;
        int i2;
        int i3;
        int i4;
        vn5Var.getClass();
        ft8 ft8Var = (ft8) vn5Var.b;
        boolean z = this.f;
        f99 f99Var = this.l;
        b39 b39Var = this.m;
        int[] iArr = this.a;
        int i5 = 1;
        int i6 = 1048575;
        if (z) {
            int length = iArr.length;
            for (int i7 = 0; i7 < length; i7 += 3) {
                int y = y(i7);
                int i8 = iArr[i7];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        if (r(i7, obj)) {
                            long doubleToRawLongBits = Double.doubleToRawLongBits(ca9.c.t(y & 1048575, obj));
                            ft8Var.c(i8, 1);
                            ft8Var.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(ca9.c.r(y & 1048575, obj));
                            ft8Var.c(i8, 5);
                            ft8Var.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = ca9.g(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = ca9.g(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = ca9.b(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = ca9.g(y & 1048575, obj);
                            ft8Var.c(i8, 1);
                            ft8Var.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = ca9.b(y & 1048575, obj);
                            ft8Var.c(i8, 5);
                            ft8Var.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = ca9.c.q(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, ca9.l(obj, y & 1048575), vn5Var);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            vn5Var.g(i8, ca9.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            vn5Var.h(i8, (ms8) ca9.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = ca9.b(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = ca9.b(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = ca9.b(y & 1048575, obj);
                            ft8Var.c(i8, 5);
                            ft8Var.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        if (r(i7, obj)) {
                            long g4 = ca9.g(y & 1048575, obj);
                            ft8Var.c(i8, 1);
                            ft8Var.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        if (r(i7, obj)) {
                            int b6 = ca9.b(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = ca9.g(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        if (r(i7, obj)) {
                            vn5Var.i(i8, ca9.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                        y69.g(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                        y69.n(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case 20:
                        y69.q(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case 21:
                        y69.s(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case 22:
                        y69.B(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case 23:
                        y69.w(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                        y69.G(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case Maneuver.TYPE_FORK_LEFT /* 25 */:
                        y69.J(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                        y69.e(i8, (List) ca9.l(obj, y & 1048575), vn5Var);
                        break;
                    case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                        y69.f(i8, (List) ca9.l(obj, y & 1048575), vn5Var, m(i7));
                        break;
                    case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                        y69.l(i8, (List) ca9.l(obj, y & 1048575), vn5Var);
                        break;
                    case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                        y69.E(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case 30:
                        y69.I(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case 31:
                        y69.H(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case 32:
                        y69.y(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                        y69.F(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                        y69.u(i8, (List) ca9.l(obj, y & 1048575), vn5Var, false);
                        break;
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                        y69.g(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_STRAIGHT /* 36 */:
                        y69.n(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                        y69.q(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                        y69.s(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_DESTINATION /* 39 */:
                        y69.B(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                        y69.w(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                        y69.G(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                        y69.J(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                        y69.E(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                        y69.I(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                        y69.H(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                        y69.y(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                        y69.F(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case 48:
                        y69.u(i8, (List) ca9.l(obj, y & 1048575), vn5Var, true);
                        break;
                    case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                        y69.m(i8, (List) ca9.l(obj, y & 1048575), vn5Var, m(i7));
                        break;
                    case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                        if (ca9.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            b39Var.getClass();
                            if (t == null) {
                                throw new NoSuchMethodError();
                            }
                            be4.c();
                            return;
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) ca9.l(obj, y & 1048575)).doubleValue());
                            ft8Var.c(i8, 1);
                            ft8Var.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) ca9.l(obj, y & 1048575)).floatValue());
                            ft8Var.c(i8, 5);
                            ft8Var.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            ft8Var.c(i8, 1);
                            ft8Var.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            ft8Var.c(i8, 5);
                            ft8Var.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) ca9.l(obj, y & 1048575)).booleanValue();
                            ft8Var.c(i8, 0);
                            ft8Var.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, ca9.l(obj, y & 1048575), vn5Var);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            vn5Var.g(i8, ca9.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            vn5Var.h(i8, (ms8) ca9.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            ft8Var.c(i8, 5);
                            ft8Var.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            ft8Var.c(i8, 1);
                            ft8Var.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            ft8Var.c(i8, 0);
                            ft8Var.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            vn5Var.i(i8, ca9.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            f99Var.getClass();
            ((hx8) obj).zzb.c(vn5Var);
            return;
        }
        int length2 = iArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (i9 < length2) {
            int y2 = y(i9);
            int i12 = iArr[i9];
            int i13 = i6;
            int i14 = (y2 & 267386880) >>> 20;
            int i15 = i5;
            Unsafe unsafe = o;
            if (i14 <= 17) {
                int i16 = iArr[i9 + 2];
                i = length2;
                int i17 = i16 & i13;
                if (i17 != i11) {
                    i10 = unsafe.getInt(obj, i17);
                    i11 = i17;
                }
                i2 = i15 << (i16 >>> 20);
            } else {
                i = length2;
                i2 = 0;
            }
            int i18 = i2;
            f99 f99Var2 = f99Var;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(ca9.c.t(j, obj));
                        i3 = 1;
                        ft8Var.c(i12, 1);
                        ft8Var.j(doubleToRawLongBits3);
                        i9 += 3;
                        f99Var = f99Var2;
                        i5 = i3;
                        i6 = i13;
                        length2 = i;
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(ca9.c.r(j, obj));
                        ft8Var.c(i12, 5);
                        ft8Var.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        ft8Var.c(i12, 0);
                        ft8Var.d(j2);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        ft8Var.c(i12, 0);
                        ft8Var.d(j3);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        ft8Var.c(i12, 0);
                        ft8Var.b(i19);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        ft8Var.c(i12, 1);
                        ft8Var.j(j4);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        ft8Var.c(i12, 5);
                        ft8Var.l(i20);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = ca9.c.q(j, obj);
                        ft8Var.c(i12, 0);
                        ft8Var.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), vn5Var);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 9:
                    if ((i10 & i18) != 0) {
                        vn5Var.g(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 10:
                    if ((i10 & i18) != 0) {
                        vn5Var.h(i12, (ms8) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        ft8Var.c(i12, 0);
                        ft8Var.g(i21);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        ft8Var.c(i12, 0);
                        ft8Var.b(i22);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        ft8Var.c(i12, 5);
                        ft8Var.l(i23);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        ft8Var.c(i12, 1);
                        ft8Var.j(j5);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        ft8Var.c(i12, 0);
                        ft8Var.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        ft8Var.c(i12, 0);
                        ft8Var.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    if ((i10 & i18) != 0) {
                        vn5Var.i(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    y69.g(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    y69.n(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 20:
                    y69.q(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 21:
                    y69.s(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 22:
                    y69.B(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 23:
                    y69.w(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    y69.G(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    y69.J(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    y69.e(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    y69.f(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, m(i9));
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                    y69.l(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    y69.E(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 30:
                    y69.I(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 31:
                    y69.H(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 32:
                    y69.y(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                    y69.F(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    y69.u(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                    boolean z8 = i15 != 0;
                    y69.g(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z8);
                    i4 = z8 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                    boolean z9 = i15 != 0;
                    y69.n(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z9);
                    i4 = z9 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                    boolean z10 = i15 != 0;
                    y69.q(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z10);
                    i4 = z10 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                    boolean z11 = i15 != 0;
                    y69.s(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z11);
                    i4 = z11 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_DESTINATION /* 39 */:
                    boolean z12 = i15 != 0;
                    y69.B(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z12);
                    i4 = z12 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                    boolean z13 = i15 != 0;
                    y69.w(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z13);
                    i4 = z13 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                    boolean z14 = i15 != 0;
                    y69.G(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z14);
                    i4 = z14 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    boolean z15 = i15 != 0;
                    y69.J(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z15);
                    i4 = z15 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    boolean z16 = i15 != 0;
                    y69.E(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z16);
                    i4 = z16 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                    boolean z17 = i15 != 0;
                    y69.I(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z17);
                    i4 = z17 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                    boolean z18 = i15 != 0;
                    y69.H(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z18);
                    i4 = z18 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                    boolean z19 = i15 != 0;
                    y69.y(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z19);
                    i4 = z19 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                    boolean z20 = i15 != 0;
                    y69.F(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, z20);
                    i4 = z20 ? 1 : 0;
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 48:
                    i4 = 1;
                    y69.u(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i3 = i4;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    y69.m(iArr[i9], (List) unsafe.getObject(obj, j), vn5Var, m(i9));
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        b39Var.getClass();
                        if (t2 == null) {
                            throw new NoSuchMethodError();
                        }
                        be4.c();
                        return;
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) ca9.l(obj, j)).doubleValue());
                        ft8Var.c(i12, 1);
                        ft8Var.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) ca9.l(obj, j)).floatValue());
                        ft8Var.c(i12, 5);
                        ft8Var.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        ft8Var.c(i12, 0);
                        ft8Var.d(A6);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        ft8Var.c(i12, 0);
                        ft8Var.d(A7);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        ft8Var.c(i12, 0);
                        ft8Var.b(z21);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        ft8Var.c(i12, 1);
                        ft8Var.j(A8);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        ft8Var.c(i12, 5);
                        ft8Var.l(z22);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) ca9.l(obj, j)).booleanValue();
                        ft8Var.c(i12, 0);
                        ft8Var.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), vn5Var);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 60:
                    if (q(i12, i9, obj)) {
                        vn5Var.g(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 61:
                    if (q(i12, i9, obj)) {
                        vn5Var.h(i12, (ms8) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        ft8Var.c(i12, 0);
                        ft8Var.g(z23);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        ft8Var.c(i12, 0);
                        ft8Var.b(z24);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        ft8Var.c(i12, 5);
                        ft8Var.l(z25);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        ft8Var.c(i12, i15);
                        ft8Var.j(A9);
                    }
                    i3 = 1;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        ft8Var.c(i12, 0);
                        ft8Var.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        ft8Var.c(i12, 0);
                        ft8Var.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 68:
                    if (q(i12, i9, obj)) {
                        vn5Var.i(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                default:
                    i3 = i15;
                    i9 += 3;
                    f99Var = f99Var2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
            }
        }
        f99Var.getClass();
        ((hx8) obj).zzb.c(vn5Var);
    }

    @Override // q69
    public final void e(hx8 hx8Var, hx8 hx8Var2) {
        hx8 hx8Var3;
        hx8Var2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                y69.h(this.l, hx8Var, hx8Var2);
                return;
            }
            int y = y(i);
            long j = y & 1048575;
            int i2 = iArr[i];
            switch ((y & 267386880) >>> 20) {
                case 0:
                    hx8Var3 = hx8Var;
                    if (!r(i, hx8Var2)) {
                        break;
                    } else {
                        es6 es6Var = ca9.c;
                        es6Var.m(hx8Var3, j, es6Var.t(j, hx8Var2));
                        u(hx8Var3, i);
                        continue;
                    }
                case 1:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        es6 es6Var2 = ca9.c;
                        es6Var2.n(hx8Var3, j, es6Var2.r(j, hx8Var2));
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.c.a.putLong(hx8Var3, j, ca9.g(j, hx8Var2));
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.c.a.putLong(hx8Var3, j, ca9.g(j, hx8Var2));
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.c(j, ca9.b(j, hx8Var2), hx8Var3);
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.c.a.putLong(hx8Var3, j, ca9.g(j, hx8Var2));
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.c(j, ca9.b(j, hx8Var2), hx8Var3);
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        es6 es6Var3 = ca9.c;
                        es6Var3.o(hx8Var3, j, es6Var3.q(j, hx8Var2));
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.d(j, hx8Var3, ca9.l(hx8Var2, j));
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    hx8Var3 = hx8Var;
                    p(hx8Var3, hx8Var2, i);
                    continue;
                case 10:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.d(j, hx8Var3, ca9.l(hx8Var2, j));
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.c(j, ca9.b(j, hx8Var2), hx8Var3);
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.c(j, ca9.b(j, hx8Var2), hx8Var3);
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.c(j, ca9.b(j, hx8Var2), hx8Var3);
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.c.a.putLong(hx8Var3, j, ca9.g(j, hx8Var2));
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    hx8Var3 = hx8Var;
                    if (r(i, hx8Var2)) {
                        ca9.c(j, ca9.b(j, hx8Var2), hx8Var3);
                        u(hx8Var3, i);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (r(i, hx8Var2)) {
                        hx8Var3 = hx8Var;
                        ca9.c.a.putLong(hx8Var3, j, ca9.g(j, hx8Var2));
                        u(hx8Var3, i);
                        break;
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    p(hx8Var, hx8Var2, i);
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
                    this.k.a(hx8Var, hx8Var2, j);
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    Class cls = y69.a;
                    Object l = ca9.l(hx8Var, j);
                    Object l2 = ca9.l(hx8Var2, j);
                    this.m.getClass();
                    ca9.d(j, hx8Var, b39.a(l, l2));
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
                    if (q(i2, i, hx8Var2)) {
                        ca9.d(j, hx8Var, ca9.l(hx8Var2, j));
                        ca9.c(iArr[i + 2] & 1048575, i2, hx8Var);
                        break;
                    }
                    break;
                case 60:
                    v(hx8Var, hx8Var2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i2, i, hx8Var2)) {
                        ca9.d(j, hx8Var, ca9.l(hx8Var2, j));
                        ca9.c(iArr[i + 2] & 1048575, i2, hx8Var);
                        break;
                    }
                    break;
                case 68:
                    v(hx8Var, hx8Var2, i);
                    break;
            }
            hx8Var3 = hx8Var;
            i += 3;
            hx8Var = hx8Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:

        if (y69.i(ca9.l(r12, r7), ca9.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:

        if (ca9.g(r7, r12) == ca9.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:

        if (ca9.b(r7, r12) == ca9.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:

        if (ca9.g(r7, r12) == ca9.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:

        if (ca9.b(r7, r12) == ca9.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:

        if (ca9.b(r7, r12) == ca9.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:

        if (ca9.b(r7, r12) == ca9.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:

        if (y69.i(ca9.l(r12, r7), ca9.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:

        if (y69.i(ca9.l(r12, r7), ca9.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:

        if (y69.i(ca9.l(r12, r7), ca9.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0130, code lost:

        if (r5.q(r7, r12) != r5.q(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0142, code lost:

        if (ca9.b(r7, r12) == ca9.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0156, code lost:

        if (ca9.g(r7, r12) == ca9.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0168, code lost:

        if (ca9.b(r7, r12) == ca9.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017b, code lost:

        if (ca9.g(r7, r12) == ca9.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018e, code lost:

        if (ca9.g(r7, r12) == ca9.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a9, code lost:

        if (java.lang.Float.floatToIntBits(r5.r(r7, r12)) != java.lang.Float.floatToIntBits(r5.r(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c6, code lost:

        if (java.lang.Double.doubleToLongBits(r5.t(r7, r12)) != java.lang.Double.doubleToLongBits(r5.t(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:

        if (y69.i(ca9.l(r12, r7), ca9.l(r13, r7)) != false) goto L105;
     */
    @Override // q69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(hx8 hx8Var, hx8 hx8Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int y = y(i);
                long j = y & 1048575;
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        if (x(hx8Var, hx8Var2, i)) {
                            es6 es6Var = ca9.c;
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (x(hx8Var, hx8Var2, i)) {
                            es6 es6Var2 = ca9.c;
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (x(hx8Var, hx8Var2, i)) {
                            es6 es6Var3 = ca9.c;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (x(hx8Var, hx8Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        if (x(hx8Var, hx8Var2, i)) {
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
                        z = y69.i(ca9.l(hx8Var, j), ca9.l(hx8Var2, j));
                        break;
                    case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                        z = y69.i(ca9.l(hx8Var, j), ca9.l(hx8Var2, j));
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
                        if (ca9.b(j2, hx8Var) == ca9.b(j2, hx8Var2)) {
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
                if (hx8Var.zzb.equals(hx8Var2.zzb)) {
                    return true;
                }
                break;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ee, code lost:

        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d6, code lost:

        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f1, code lost:

        r3 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01f0, code lost:

        r8 = 1231;
     */
    @Override // q69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g(hx8 hx8Var) {
        int i;
        int a;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int y = y(i4);
            int i5 = iArr[i4];
            long j = 1048575 & y;
            int i6 = 1237;
            int i7 = 37;
            switch ((y & 267386880) >>> 20) {
                case 0:
                    i = i3 * 53;
                    a = ay8.a(Double.doubleToLongBits(ca9.c.t(j, hx8Var)));
                    i3 = a + i;
                    break;
                case 1:
                    i = i3 * 53;
                    a = Float.floatToIntBits(ca9.c.r(j, hx8Var));
                    i3 = a + i;
                    break;
                case 2:
                    i = i3 * 53;
                    a = ay8.a(ca9.g(j, hx8Var));
                    i3 = a + i;
                    break;
                case 3:
                    i = i3 * 53;
                    a = ay8.a(ca9.g(j, hx8Var));
                    i3 = a + i;
                    break;
                case 4:
                    i = i3 * 53;
                    a = ca9.b(j, hx8Var);
                    i3 = a + i;
                    break;
                case 5:
                    i = i3 * 53;
                    a = ay8.a(ca9.g(j, hx8Var));
                    i3 = a + i;
                    break;
                case 6:
                    i = i3 * 53;
                    a = ca9.b(j, hx8Var);
                    i3 = a + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean q = ca9.c.q(j, hx8Var);
                    Charset charset = ay8.a;
                    break;
                case 8:
                    i = i3 * 53;
                    a = ((String) ca9.l(hx8Var, j)).hashCode();
                    i3 = a + i;
                    break;
                case 9:
                    Object l = ca9.l(hx8Var, j);
                    if (l != null) {
                        i7 = l.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    a = ca9.l(hx8Var, j).hashCode();
                    i3 = a + i;
                    break;
                case 11:
                    i = i3 * 53;
                    a = ca9.b(j, hx8Var);
                    i3 = a + i;
                    break;
                case 12:
                    i = i3 * 53;
                    a = ca9.b(j, hx8Var);
                    i3 = a + i;
                    break;
                case 13:
                    i = i3 * 53;
                    a = ca9.b(j, hx8Var);
                    i3 = a + i;
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    i = i3 * 53;
                    a = ay8.a(ca9.g(j, hx8Var));
                    i3 = a + i;
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    i = i3 * 53;
                    a = ca9.b(j, hx8Var);
                    i3 = a + i;
                    break;
                case 16:
                    i = i3 * 53;
                    a = ay8.a(ca9.g(j, hx8Var));
                    i3 = a + i;
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    Object l2 = ca9.l(hx8Var, j);
                    if (l2 != null) {
                        i7 = l2.hashCode();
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
                    a = ca9.l(hx8Var, j).hashCode();
                    i3 = a + i;
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    i = i3 * 53;
                    a = ca9.l(hx8Var, j).hashCode();
                    i3 = a + i;
                    break;
                case 51:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = ay8.a(Double.doubleToLongBits(((Double) ca9.l(hx8Var, j)).doubleValue()));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = Float.floatToIntBits(((Float) ca9.l(hx8Var, j)).floatValue());
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = ay8.a(A(j, hx8Var));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = ay8.a(A(j, hx8Var));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = z(j, hx8Var);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = ay8.a(A(j, hx8Var));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = z(j, hx8Var);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (q(i5, i4, hx8Var)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) ca9.l(hx8Var, j)).booleanValue();
                        Charset charset2 = ay8.a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = ((String) ca9.l(hx8Var, j)).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = ca9.l(hx8Var, j).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = ca9.l(hx8Var, j).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = z(j, hx8Var);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = z(j, hx8Var);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = z(j, hx8Var);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = ay8.a(A(j, hx8Var));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = z(j, hx8Var);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = ay8.a(A(j, hx8Var));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (q(i5, i4, hx8Var)) {
                        i = i3 * 53;
                        a = ca9.l(hx8Var, j).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.l.getClass();
        return hx8Var.zzb.hashCode() + (i3 * 53);
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, hk7 hk7Var) {
        try {
        int i9;
        int i10;
        int i11;
        Object object;
        long j2 = this.a[i8 + 2] & 1048575;
        Unsafe unsafe = o;
        switch (i7) {
            case 51:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(p89.j(i9, bArr))));
                i11 = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 52:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(p89.a(i10, bArr))));
                i11 = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                i11 = p89.i(bArr, i, hk7Var);
                unsafe.putObject(obj, j, Long.valueOf(hk7Var.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = p89.h(bArr, i, hk7Var);
                unsafe.putObject(obj, j, Integer.valueOf(hk7Var.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j, Long.valueOf(p89.j(i9, bArr)));
                i11 = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 57:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j, Integer.valueOf(p89.a(i10, bArr)));
                i11 = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = p89.i(bArr, i, hk7Var);
                unsafe.putObject(obj, j, Boolean.valueOf(hk7Var.b != 0));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = p89.h(bArr, i, hk7Var);
                int i12 = hk7Var.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!ka9.a.c(h, h + i12, bArr)) {
                            throw az8.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, ay8.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = p89.g(m(i8), bArr, i, i2, hk7Var);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                Object obj2 = hk7Var.c;
                if (object == null) {
                    unsafe.putObject(obj, j, obj2);
                } else {
                    unsafe.putObject(obj, j, ay8.b(object, obj2));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = p89.m(bArr, i, hk7Var);
                unsafe.putObject(obj, j, hk7Var.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = p89.h(bArr, i, hk7Var);
                int i13 = hk7Var.a;
                vc8 w = w(i8);
                if (w != null && !w.a(i13)) {
                    B(obj).a(i3, Long.valueOf(i13));
                    return h2;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i13));
                i11 = h2;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                i11 = p89.h(bArr, i, hk7Var);
                unsafe.putObject(obj, j, Integer.valueOf(x89.b(hk7Var.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = p89.i(bArr, i, hk7Var);
                long j3 = hk7Var.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = p89.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, hk7Var);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj3 = hk7Var.c;
                    if (object == null) {
                        unsafe.putObject(obj, j, obj3);
                    } else {
                        unsafe.putObject(obj, j, ay8.b(object, obj3));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
            default:
                return i;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, hk7 hk7Var) {
        try {
        int b;
        Unsafe unsafe = o;
        fz8 fz8Var = (fz8) unsafe.getObject(obj, j2);
        if (!fz8Var.zza()) {
            int size = fz8Var.size();
            fz8Var = fz8Var.zza(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, fz8Var);
        }
        fz8 fz8Var2 = fz8Var;
        switch (i7) {
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                if (i5 != 2) {
                    if (i5 == 1) {
                        p89.j(i, bArr);
                        throw null;
                    }
                    return i;
                }
                int h = p89.h(bArr, i, hk7Var);
                int i8 = hk7Var.a + h;
                if (h < i8) {
                    p89.j(h, bArr);
                    throw null;
                }
                if (h == i8) {
                    return h;
                }
                throw az8.a();
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
            case Maneuver.TYPE_STRAIGHT /* 36 */:
                if (i5 != 2) {
                    if (i5 == 5) {
                        p89.a(i, bArr);
                        throw null;
                    }
                    return i;
                }
                int h2 = p89.h(bArr, i, hk7Var);
                int i9 = hk7Var.a + h2;
                if (h2 < i9) {
                    p89.a(h2, bArr);
                    throw null;
                }
                if (h2 == i9) {
                    return h2;
                }
                throw az8.a();
            case 20:
            case 21:
            case Maneuver.TYPE_FERRY_BOAT /* 37 */:
            case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                if (i5 != 2) {
                    if (i5 == 0) {
                        p89.i(bArr, i, hk7Var);
                        throw null;
                    }
                    return i;
                }
                int h3 = p89.h(bArr, i, hk7Var);
                int i10 = hk7Var.a + h3;
                if (h3 < i10) {
                    p89.i(bArr, h3, hk7Var);
                    throw null;
                }
                if (h3 == i10) {
                    return h3;
                }
                throw az8.a();
            case 22:
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
            case Maneuver.TYPE_DESTINATION /* 39 */:
            case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                if (i5 != 2) {
                    if (i5 == 0) {
                        return p89.b(i3, bArr, i, i2, fz8Var2, hk7Var);
                    }
                    return i;
                }
                qx8 qx8Var = (qx8) fz8Var2;
                int h4 = p89.h(bArr, i, hk7Var);
                int i11 = hk7Var.a + h4;
                while (h4 < i11) {
                    h4 = p89.h(bArr, h4, hk7Var);
                    qx8Var.i(hk7Var.a);
                }
                if (h4 == i11) {
                    return h4;
                }
                throw az8.a();
            case 23:
            case 32:
            case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
            case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                if (i5 != 2) {
                    if (i5 == 1) {
                        p89.j(i, bArr);
                        throw null;
                    }
                    return i;
                }
                int h5 = p89.h(bArr, i, hk7Var);
                int i12 = hk7Var.a + h5;
                if (h5 < i12) {
                    p89.j(h5, bArr);
                    throw null;
                }
                if (h5 == i12) {
                    return h5;
                }
                throw az8.a();
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
            case 31:
            case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
            case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                if (i5 == 2) {
                    qx8 qx8Var2 = (qx8) fz8Var2;
                    int h6 = p89.h(bArr, i, hk7Var);
                    int i13 = hk7Var.a + h6;
                    while (h6 < i13) {
                        qx8Var2.i(p89.a(h6, bArr));
                        h6 += 4;
                    }
                    if (h6 == i13) {
                        return h6;
                    }
                    throw az8.a();
                }
                if (i5 == 5) {
                    qx8 qx8Var3 = (qx8) fz8Var2;
                    qx8Var3.i(p89.a(i, bArr));
                    int i14 = i + 4;
                    while (i14 < i2) {
                        int h7 = p89.h(bArr, i14, hk7Var);
                        if (i3 != hk7Var.a) {
                            return i14;
                        }
                        qx8Var3.i(p89.a(h7, bArr));
                        i14 = h7 + 4;
                    }
                    return i14;
                }
                return i;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
            case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                if (i5 != 2) {
                    if (i5 == 0) {
                        p89.i(bArr, i, hk7Var);
                        throw null;
                    }
                    return i;
                }
                int h8 = p89.h(bArr, i, hk7Var);
                int i15 = hk7Var.a + h8;
                if (h8 < i15) {
                    p89.i(bArr, h8, hk7Var);
                    throw null;
                }
                if (h8 == i15) {
                    return h8;
                }
                throw az8.a();
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int h9 = p89.h(bArr, i, hk7Var);
                        int i16 = hk7Var.a;
                        if (i16 < 0) {
                            throw az8.b();
                        }
                        if (i16 == 0) {
                            fz8Var2.add("");
                        } else {
                            fz8Var2.add(new String(bArr, h9, i16, ay8.a));
                            h9 += i16;
                        }
                        while (h9 < i2) {
                            int h10 = p89.h(bArr, h9, hk7Var);
                            if (i3 != hk7Var.a) {
                                return h9;
                            }
                            h9 = p89.h(bArr, h10, hk7Var);
                            int i17 = hk7Var.a;
                            if (i17 < 0) {
                                throw az8.b();
                            }
                            if (i17 == 0) {
                                fz8Var2.add("");
                            } else {
                                fz8Var2.add(new String(bArr, h9, i17, ay8.a));
                                h9 += i17;
                            }
                        }
                        return h9;
                    }
                    int h11 = p89.h(bArr, i, hk7Var);
                    int i18 = hk7Var.a;
                    if (i18 < 0) {
                        throw az8.b();
                    }
                    if (i18 == 0) {
                        fz8Var2.add("");
                    } else {
                        int i19 = h11 + i18;
                        if (!ka9.a.c(h11, i19, bArr)) {
                            throw az8.c();
                        }
                        fz8Var2.add(new String(bArr, h11, i18, ay8.a));
                        h11 = i19;
                    }
                    while (h11 < i2) {
                        int h12 = p89.h(bArr, h11, hk7Var);
                        if (i3 != hk7Var.a) {
                            return h11;
                        }
                        h11 = p89.h(bArr, h12, hk7Var);
                        int i20 = hk7Var.a;
                        if (i20 < 0) {
                            throw az8.b();
                        }
                        if (i20 == 0) {
                            fz8Var2.add("");
                        } else {
                            int i21 = h11 + i20;
                            if (!ka9.a.c(h11, i21, bArr)) {
                                throw az8.c();
                            }
                            fz8Var2.add(new String(bArr, h11, i20, ay8.a));
                            h11 = i21;
                        }
                    }
                    return h11;
                }
                return i;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                if (i5 == 2) {
                    return p89.e(m(i6), i3, bArr, i, i2, fz8Var2, hk7Var);
                }
                return i;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                if (i5 == 2) {
                    int h13 = p89.h(bArr, i, hk7Var);
                    int i22 = hk7Var.a;
                    if (i22 < 0) {
                        throw az8.b();
                    }
                    if (i22 > bArr.length - h13) {
                        throw az8.a();
                    }
                    if (i22 == 0) {
                        fz8Var2.add(ms8.c);
                    } else {
                        fz8Var2.add(ms8.j(h13, i22, bArr));
                        h13 += i22;
                    }
                    while (h13 < i2) {
                        int h14 = p89.h(bArr, h13, hk7Var);
                        if (i3 != hk7Var.a) {
                            return h13;
                        }
                        h13 = p89.h(bArr, h14, hk7Var);
                        int i23 = hk7Var.a;
                        if (i23 < 0) {
                            throw az8.b();
                        }
                        if (i23 > bArr.length - h13) {
                            throw az8.a();
                        }
                        if (i23 == 0) {
                            fz8Var2.add(ms8.c);
                        } else {
                            fz8Var2.add(ms8.j(h13, i23, bArr));
                            h13 += i23;
                        }
                    }
                    return h13;
                }
                return i;
            case 30:
            case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                if (i5 != 2) {
                    if (i5 == 0) {
                        b = p89.b(i3, bArr, i, i2, fz8Var2, hk7Var);
                    }
                    return i;
                }
                qx8 qx8Var4 = (qx8) fz8Var2;
                b = p89.h(bArr, i, hk7Var);
                int i24 = hk7Var.a + b;
                while (b < i24) {
                    b = p89.h(bArr, b, hk7Var);
                    qx8Var4.i(hk7Var.a);
                }
                if (b != i24) {
                    throw az8.a();
                }
                hx8 hx8Var = (hx8) obj;
                i99 i99Var = hx8Var.zzb;
                i99 i99Var2 = i99Var != i99.f ? i99Var : null;
                vc8 w = w(i6);
                Class cls = y69.a;
                if (w != null) {
                    boolean z = fz8Var2 instanceof RandomAccess;
                    f99 f99Var = this.l;
                    if (z) {
                        int size2 = fz8Var2.size();
                        int i25 = 0;
                        for (int i26 = 0; i26 < size2; i26++) {
                            Integer num = (Integer) fz8Var2.get(i26);
                            int intValue = num.intValue();
                            if (w.a(intValue)) {
                                if (i26 != i25) {
                                    fz8Var2.set(i25, num);
                                }
                                i25++;
                            } else {
                                if (i99Var2 == null) {
                                    f99Var.getClass();
                                    i99Var2 = i99.b();
                                }
                                f99Var.getClass();
                                i99Var2.a(i4 << 3, Long.valueOf(intValue));
                            }
                        }
                        if (i25 != size2) {
                            fz8Var2.subList(i25, size2).clear();
                        }
                    } else {
                        Iterator it = fz8Var2.iterator();
                        while (it.hasNext()) {
                            int intValue2 = ((Integer) it.next()).intValue();
                            if (!w.a(intValue2)) {
                                if (i99Var2 == null) {
                                    f99Var.getClass();
                                    i99Var2 = i99.b();
                                }
                                f99Var.getClass();
                                i99Var2.a(i4 << 3, Long.valueOf(intValue2));
                                it.remove();
                            }
                        }
                    }
                }
                if (i99Var2 != null) {
                    hx8Var.zzb = i99Var2;
                }
                return b;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
            case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                if (i5 == 2) {
                    qx8 qx8Var5 = (qx8) fz8Var2;
                    int h15 = p89.h(bArr, i, hk7Var);
                    int i27 = hk7Var.a + h15;
                    while (h15 < i27) {
                        h15 = p89.h(bArr, h15, hk7Var);
                        qx8Var5.i(x89.b(hk7Var.a));
                    }
                    if (h15 == i27) {
                        return h15;
                    }
                    throw az8.a();
                }
                if (i5 == 0) {
                    qx8 qx8Var6 = (qx8) fz8Var2;
                    int h16 = p89.h(bArr, i, hk7Var);
                    qx8Var6.i(x89.b(hk7Var.a));
                    while (h16 < i2) {
                        int h17 = p89.h(bArr, h16, hk7Var);
                        if (i3 != hk7Var.a) {
                            return h16;
                        }
                        h16 = p89.h(bArr, h17, hk7Var);
                        qx8Var6.i(x89.b(hk7Var.a));
                    }
                    return h16;
                }
                return i;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
            case 48:
                if (i5 != 2) {
                    if (i5 == 0) {
                        p89.i(bArr, i, hk7Var);
                        throw null;
                    }
                    return i;
                }
                int h18 = p89.h(bArr, i, hk7Var);
                int i28 = hk7Var.a + h18;
                if (h18 < i28) {
                    p89.i(bArr, h18, hk7Var);
                    throw null;
                }
                if (h18 == i28) {
                    return h18;
                }
                throw az8.a();
            case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                if (i5 == 3) {
                    q69 m = m(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int f = p89.f(m, bArr, i, i2, i29, hk7Var);
                    int i30 = i2;
                    int i31 = i29;
                    hk7 hk7Var2 = hk7Var;
                    fz8Var2.add(hk7Var2.c);
                    while (f < i30) {
                        int h19 = p89.h(bArr, f, hk7Var2);
                        if (i3 != hk7Var2.a) {
                            return f;
                        }
                        int i32 = i31;
                        int i33 = i30;
                        hk7 hk7Var3 = hk7Var2;
                        f = p89.f(m, bArr, h19, i33, i32, hk7Var3);
                        fz8Var2.add(hk7Var3.c);
                        i31 = i32;
                        i30 = i33;
                        hk7Var2 = hk7Var3;
                    }
                    return f;
                }
                return i;
            default:
                return i;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, hk7 hk7Var) {
        try {
        int i4 = 0;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        j49 j49Var = null;
        Object obj2 = null;
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        int i10 = 0;
        int i11;
        int[] iArr2;
        int i12;
        int i13;
        Unsafe unsafe2;
        byte[] bArr2;
        hk7 hk7Var2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18 = 0;
        int i19;
        int h;
        j49 j49Var2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        hk7 hk7Var3 = hk7Var;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = j49Var2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = p89.d(i28, bArr4, i27, hk7Var3);
                    i28 = hk7Var3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = j49Var2.d;
                int i34 = j49Var2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : j49Var2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = j49Var2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    j49Var = j49Var2;
                    obj2 = obj4;
                    i10 = i29;
                    i11 = i5;
                } else {
                    int i35 = iArr3[i7 + 1];
                    int i36 = (i35 & 267386880) >>> 20;
                    long j = i35 & 1048575;
                    if (i36 <= 17) {
                        int i37 = iArr3[i7 + 2];
                        int i38 = 1 << (i37 >>> 20);
                        int i39 = i37 & 1048575;
                        if (i39 != i25) {
                            iArr2 = iArr3;
                            if (i25 != 1048575) {
                                unsafe3.putInt(obj4, i25, i26);
                            }
                            i13 = i39;
                            i12 = unsafe3.getInt(obj4, i39);
                        } else {
                            iArr2 = iArr3;
                            i12 = i26;
                            i13 = i25;
                        }
                        switch (i36) {
                            case 0:
                                bArr2 = bArr;
                                i8 = i30;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 1) {
                                    int i40 = i14;
                                    obj2 = obj4;
                                    i10 = i40;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    ca9.c.m(obj4, j, Double.longBitsToDouble(p89.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i41 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i41;
                                    i20 = i2;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 1:
                                bArr2 = bArr;
                                i8 = i30;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 5) {
                                    int i402 = i14;
                                    obj2 = obj4;
                                    i10 = i402;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    ca9.c.n(obj4, j, Float.intBitsToFloat(p89.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i412 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i412;
                                    i20 = i2;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 2:
                            case 3:
                                i8 = i30;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 0) {
                                    int i4022 = i14;
                                    obj2 = obj4;
                                    i10 = i4022;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    int i42 = p89.i(bArr, i14, hk7Var2);
                                    unsafe2.putLong(obj4, j, hk7Var2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 4:
                            case 11:
                                i8 = i30;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 0) {
                                    int i40222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    int h2 = p89.h(bArr, i14, hk7Var2);
                                    unsafe2.putInt(obj4, j, hk7Var2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 5:
                            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                                bArr2 = bArr;
                                i8 = i30;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 1) {
                                    int i402222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    unsafe2.putLong(obj4, j, p89.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4122 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4122;
                                    i20 = i2;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i8 = i30;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 5) {
                                    int i4022222 = i14;
                                    obj2 = obj4;
                                    i10 = i4022222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    unsafe2.putInt(obj4, j, p89.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i41222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i41222;
                                    i20 = i2;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 7:
                                bArr2 = bArr;
                                i8 = i30;
                                i15 = i29;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 != 0) {
                                    i14 = i15;
                                    int i40222222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = p89.i(bArr2, i15, hk7Var2);
                                    ca9.c.o(obj4, j, hk7Var2.b != 0);
                                    int i412222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i412222;
                                    i20 = i2;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 8:
                                bArr2 = bArr;
                                i8 = i30;
                                i15 = i29;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 != 2) {
                                    i14 = i15;
                                    int i402222222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = (i35 & 536870912) == 0 ? p89.k(bArr2, i15, hk7Var2) : p89.l(bArr2, i15, hk7Var2);
                                    unsafe2.putObject(obj4, j, hk7Var2.c);
                                    int i4122222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4122222;
                                    i20 = i2;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 9:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 2) {
                                    i14 = i15;
                                    int i4022222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4022222222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = p89.g(j49Var2.m(i11), bArr3, i15, i16, hk7Var2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, hk7Var2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, ay8.b(unsafe2.getObject(obj4, j), hk7Var2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 10:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 2) {
                                    i14 = i15;
                                    int i40222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222222222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = p89.m(bArr3, i15, hk7Var2);
                                    unsafe2.putObject(obj4, j, hk7Var2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 12:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 0) {
                                    i14 = i15;
                                    int i402222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222222222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = p89.h(bArr3, i15, hk7Var2);
                                    int i46 = hk7Var2.a;
                                    vc8 w = j49Var2.w(i11);
                                    if (w == null || w.a(i46)) {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        hk7Var3 = hk7Var2;
                                        i23 = i11;
                                        i24 = i8;
                                        i22 = i31;
                                    } else {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        hk7Var3 = hk7Var2;
                                    }
                                }
                                break;
                            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                hk7Var2 = hk7Var;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 0) {
                                    i14 = i15;
                                    int i4022222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4022222222222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = p89.h(bArr3, i15, hk7Var2);
                                    unsafe2.putInt(obj4, j, x89.b(hk7Var2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 16:
                                i8 = i30;
                                i15 = i29;
                                if (i32 != 0) {
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i15;
                                    int i40222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222222222222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    int i47 = p89.i(bArr, i15, hk7Var);
                                    int i48 = i7;
                                    long j2 = hk7Var.b;
                                    hk7Var2 = hk7Var;
                                    obj4 = obj;
                                    i11 = i48;
                                    i16 = i2;
                                    unsafe3.putLong(obj4, j, (j2 >>> 1) ^ (-(j2 & 1)));
                                    int i49 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i49;
                                    i21 = i47;
                                    i20 = i16;
                                    hk7Var3 = hk7Var2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                                if (i32 != 3) {
                                    i8 = i30;
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i29;
                                    int i402222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222222222222;
                                    j49Var = j49Var2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = p89.f(j49Var2.m(i7), bArr, i29, i2, (i31 << 3) | 4, hk7Var);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, hk7Var.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, ay8.b(unsafe3.getObject(obj4, j), hk7Var.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    hk7Var3 = hk7Var;
                                    bArr4 = bArr;
                                    i25 = i13;
                                    i24 = i30;
                                    i22 = i31;
                                    i26 = i50;
                                    i20 = i2;
                                }
                            default:
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i8 = i30;
                                i14 = i29;
                                int i4022222222222222 = i14;
                                obj2 = obj4;
                                i10 = i4022222222222222;
                                j49Var = j49Var2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        hk7 hk7Var4 = hk7Var3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                fz8 fz8Var = (fz8) unsafe3.getObject(obj4, j);
                                if (!fz8Var.zza()) {
                                    int size = fz8Var.size();
                                    fz8Var = fz8Var.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, fz8Var);
                                }
                                obj4 = obj;
                                i20 = i2;
                                hk7Var3 = hk7Var;
                                i21 = p89.e(j49Var2.m(i11), i8, bArr, i29, i2, fz8Var, hk7Var4);
                                i23 = i11;
                                i24 = i8;
                                i22 = i31;
                                bArr4 = bArr;
                            } else {
                                obj3 = obj;
                                unsafe = unsafe3;
                                i17 = i29;
                                i18 = i26;
                                iArr = iArr3;
                                i19 = i31;
                                i4 = i25;
                                i5 = 0;
                                j49Var = j49Var2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            }
                        } else if (i36 <= 49) {
                            unsafe = unsafe3;
                            i18 = i26;
                            iArr = iArr3;
                            i4 = i25;
                            i5 = 0;
                            h = j49Var2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, hk7Var);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                j49Var = j49Var2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                hk7Var3 = hk7Var;
                                i21 = h;
                                i23 = i11;
                                i24 = i8;
                                i25 = i4;
                                i26 = i18;
                            }
                        } else {
                            obj3 = obj;
                            unsafe = unsafe3;
                            i18 = i26;
                            iArr = iArr3;
                            i4 = i25;
                            i17 = i29;
                            i19 = i31;
                            i5 = 0;
                            if (i36 == 50) {
                                if (i32 == 2) {
                                    j49Var2.o(j, i11, obj3);
                                    throw null;
                                }
                                j49Var = j49Var2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = j49Var2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, hk7Var);
                                j49Var = j49Var2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    hk7Var3 = hk7Var;
                                    i22 = i9;
                                    i21 = h;
                                    j49Var2 = j49Var;
                                    obj4 = obj2;
                                    i23 = i11;
                                    i24 = i8;
                                    i25 = i4;
                                    i26 = i18;
                                }
                            }
                        }
                        i26 = i18;
                    }
                }
                if (i8 != i3 || i3 == 0) {
                    bArr4 = bArr;
                    hk7Var3 = hk7Var;
                    i20 = i2;
                    i22 = i9;
                    j49Var2 = j49Var;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = p89.c(i8, bArr4, i10, i2, B(obj2), hk7Var);
                    obj4 = obj2;
                } else {
                    i20 = i2;
                    i21 = i10;
                    i24 = i8;
                }
            } else {
                i4 = i25;
                unsafe = unsafe3;
                iArr = iArr3;
                i5 = 0;
                j49Var = j49Var2;
                obj2 = obj4;
                break;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = j49Var.h; i52 < j49Var.i; i52++) {
            int i53 = j49Var.g[i52];
            int i54 = iArr[i53];
            Object l = ca9.l(obj2, j49Var.y(i53) & 1048575);
            if (l != null && j49Var.w(i53) != null) {
                j49Var.m.getClass();
                if (j49Var.t(i53) == null) {
                    throw new NoSuchMethodError();
                }
                be4.c();
                return i5;
            }
        }
        if (i3 == 0) {
            if (i21 != i20) {
                throw new az8("Failed to parse the message.");
            }
        } else if (i21 > i20 || i24 != i3) {
            throw new az8("Failed to parse the message.");
        }
        return i21;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final q69 m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        q69 q69Var = (q69) objArr[i2];
        if (q69Var != null) {
            return q69Var;
        }
        q69 a = y59.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, int i, Object obj) {
        t29 t29Var;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((t29) object).a) {
            t29 t29Var2 = t29.b;
            if (t29Var2.isEmpty()) {
                t29Var = new t29();
            } else {
                t29 t29Var3 = new t29(t29Var2);
                t29Var3.a = true;
                t29Var = t29Var3;
            }
            b39.a(t29Var, object);
            unsafe.putObject(obj, j, t29Var);
        }
        if (t != null) {
            throw new ClassCastException();
        }
        throw new NoSuchMethodError();
    }

    public final void p(hx8 hx8Var, hx8 hx8Var2, int i) {
        long y = y(i) & 1048575;
        if (r(i, hx8Var2)) {
            Object l = ca9.l(hx8Var, y);
            Object l2 = ca9.l(hx8Var2, y);
            if (l != null && l2 != null) {
                ca9.d(y, hx8Var, ay8.b(l, l2));
                u(hx8Var, i);
            } else if (l2 != null) {
                ca9.d(y, hx8Var, l2);
                u(hx8Var, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return ca9.b((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final boolean r(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return (ca9.b(j, obj) & (1 << (i2 >>> 20))) != 0;
        }
        int y = y(i);
        long j2 = 1048575 & y;
        switch ((y & 267386880) >>> 20) {
            case 0:
                if (ca9.c.t(j2, obj) != 0.0d) {
                }
                break;
            case 1:
                if (ca9.c.r(j2, obj) != 0.0f) {
                }
                break;
            case 2:
                if (ca9.g(j2, obj) != 0) {
                }
                break;
            case 3:
                if (ca9.g(j2, obj) != 0) {
                }
                break;
            case 4:
                if (ca9.b(j2, obj) != 0) {
                }
                break;
            case 5:
                if (ca9.g(j2, obj) != 0) {
                }
                break;
            case 6:
                if (ca9.b(j2, obj) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object l = ca9.l(obj, j2);
                if (!(l instanceof String)) {
                    if (!(l instanceof ms8)) {
                        eu4.f();
                        break;
                    } else if (!ms8.c.equals(l)) {
                    }
                } else if (!((String) l).isEmpty()) {
                }
                break;
            case 9:
                if (ca9.l(obj, j2) != null) {
                }
                break;
            case 10:
                if (!ms8.c.equals(ca9.l(obj, j2))) {
                }
                break;
            case 11:
                if (ca9.b(j2, obj) != 0) {
                }
                break;
            case 12:
                if (ca9.b(j2, obj) != 0) {
                }
                break;
            case 13:
                if (ca9.b(j2, obj) != 0) {
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                if (ca9.g(j2, obj) != 0) {
                }
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                if (ca9.b(j2, obj) != 0) {
                }
                break;
            case 16:
                if (ca9.g(j2, obj) != 0) {
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                if (ca9.l(obj, j2) != null) {
                }
                break;
            default:
                eu4.f();
                break;
        }
        return false;
    }

    public final int s(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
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

    public final Object t(int i) {
        return this.b[(i / 3) << 1];
    }

    public final void u(hx8 hx8Var, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        ca9.c(j, ca9.b(j, hx8Var) | (1 << (i2 >>> 20)), hx8Var);
    }

    public final void v(hx8 hx8Var, hx8 hx8Var2, int i) {
        int y = y(i);
        int[] fields = this.a;
        int i2 = fields[i];
        long j = y & 1048575;
        if (q(i2, i, hx8Var2)) {
            Object l = q(i2, i, hx8Var) ? ca9.l(hx8Var, j) : null;
            Object l2 = ca9.l(hx8Var2, j);
            if (l != null && l2 != null) {
                ca9.d(j, hx8Var, ay8.b(l, l2));
                ca9.c(fields[i + 2] & 1048575, i2, hx8Var);
            } else if (l2 != null) {
                ca9.d(j, hx8Var, l2);
                ca9.c(fields[i + 2] & 1048575, i2, hx8Var);
            }
        }
    }

    public final vc8 w(int i) {
        return (vc8) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(hx8 hx8Var, hx8 hx8Var2, int i) {
        return r(i, hx8Var) == r(i, hx8Var2);
    }

    public final int y(int i) {
        return this.a[i + 1];
    }

    @Override // q69
    public final Object zza() {
        this.j.getClass();
        return ((hx8) this.e).d(4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // q69
    public final int zzb(Object obj) {
        f99 f99Var;
        int i;
        int i2;
        int o2;
        int t;
        int f;
        int i3;
        int i4;
        int t2;
        int f2;
        int i5;
        int t3;
        int o3;
        int n2;
        int i6;
        f99 f99Var2 = this.l;
        b39 b39Var = this.m;
        int i7 = 267386880;
        int i8 = 1048575;
        int[] iArr = this.a;
        int i9 = 1;
        boolean z = this.f;
        Unsafe unsafe = o;
        if (z) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < iArr.length) {
                int y = y(i10);
                int i12 = (y & i7) >>> 20;
                int i13 = i7;
                int i14 = iArr[i10];
                int i15 = i8;
                int[] iArr2 = iArr;
                long j = y & i8;
                if (i12 >= sv8.b.a && i12 <= sv8.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = s47.s(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = s47.s(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = ca9.g(j, obj);
                            t3 = ft8.t(i14 << 3);
                            o3 = ft8.o(g);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = ft8.n(i14, ca9.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = ca9.b(j, obj);
                            t3 = ft8.t(i14 << 3);
                            o3 = ft8.p(b);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = ft8.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = ft8.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = s47.s(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = ca9.l(obj, j);
                            if (l instanceof ms8) {
                                n2 = ft8.i(i14, (ms8) l);
                                i11 += n2;
                                break;
                            } else {
                                t3 = ft8.t(i14 << 3);
                                o3 = ft8.f((String) l);
                                i11 += o3 + t3;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = y69.a(i14, ca9.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = ft8.i(i14, (ms8) ca9.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = ft8.s(i14, ca9.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = ca9.b(j, obj);
                            t3 = ft8.t(i14 << 3);
                            o3 = ft8.p(b2);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = s47.s(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        if (r(i10, obj)) {
                            i11 = s47.s(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        if (r(i10, obj)) {
                            n2 = ft8.u(i14, ca9.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = ft8.q(i14, ca9.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        if (r(i10, obj)) {
                            n2 = ft8.h(i14, (jn8) ca9.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                        n2 = y69.C(i14, (List) ca9.l(obj, j));
                        i11 += n2;
                        break;
                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                        n2 = y69.z(i14, (List) ca9.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) ca9.l(obj, j);
                        Class cls = y69.a;
                        if (list.size() != 0) {
                            n2 = s47.u(i14, list.size(), y69.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) ca9.l(obj, j);
                        Class cls2 = y69.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = s47.u(i14, size, y69.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) ca9.l(obj, j);
                        Class cls3 = y69.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = s47.u(i14, size2, y69.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = y69.C(i14, (List) ca9.l(obj, j));
                        i11 += n2;
                        break;
                    case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                        n2 = y69.z(i14, (List) ca9.l(obj, j));
                        i11 += n2;
                        break;
                    case Maneuver.TYPE_FORK_LEFT /* 25 */:
                        List list4 = (List) ca9.l(obj, j);
                        Class cls4 = y69.a;
                        int size3 = list4.size();
                        if (size3 != 0) {
                            n2 = (ft8.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                        n2 = y69.j(i14, (List) ca9.l(obj, j));
                        i11 += n2;
                        break;
                    case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                        n2 = y69.b(i14, (List) ca9.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                        n2 = y69.o(i14, (List) ca9.l(obj, j));
                        i11 += n2;
                        break;
                    case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                        List list5 = (List) ca9.l(obj, j);
                        Class cls5 = y69.a;
                        int size4 = list5.size();
                        if (size4 != 0) {
                            n2 = s47.u(i14, size4, y69.v(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list6 = (List) ca9.l(obj, j);
                        Class cls6 = y69.a;
                        int size5 = list6.size();
                        if (size5 != 0) {
                            n2 = s47.u(i14, size5, y69.r(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = y69.z(i14, (List) ca9.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = y69.C(i14, (List) ca9.l(obj, j));
                        i11 += n2;
                        break;
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                        List list7 = (List) ca9.l(obj, j);
                        Class cls7 = y69.a;
                        int size6 = list7.size();
                        if (size6 != 0) {
                            n2 = s47.u(i14, size6, y69.x(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                        List list8 = (List) ca9.l(obj, j);
                        Class cls8 = y69.a;
                        int size7 = list8.size();
                        if (size7 != 0) {
                            n2 = s47.u(i14, size7, y69.p(list8));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                        int D = y69.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = s47.t(D, ft8.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_STRAIGHT /* 36 */:
                        int A = y69.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = s47.t(A, ft8.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                        int c = y69.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = s47.t(c, ft8.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                        int k = y69.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = s47.t(k, ft8.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_DESTINATION /* 39 */:
                        int t4 = y69.t((List) unsafe.getObject(obj, j));
                        if (t4 > 0) {
                            i11 = s47.t(t4, ft8.m(i14), t4, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                        int D2 = y69.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = s47.t(D2, ft8.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                        int A2 = y69.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = s47.t(A2, ft8.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                        List list9 = (List) unsafe.getObject(obj, j);
                        Class cls9 = y69.a;
                        int size8 = list9.size();
                        if (size8 > 0) {
                            i11 = s47.t(size8, ft8.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                        int v = y69.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = s47.t(v, ft8.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                        int r = y69.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = s47.t(r, ft8.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                        int A3 = y69.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = s47.t(A3, ft8.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                        int D3 = y69.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = s47.t(D3, ft8.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                        int x = y69.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = s47.t(x, ft8.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = y69.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = s47.t(p, ft8.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                        List list10 = (List) ca9.l(obj, j);
                        q69 m = m(i10);
                        Class cls10 = y69.a;
                        int size9 = list10.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = ft8.h(i14, (jn8) list10.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                        Object l2 = ca9.l(obj, j);
                        Object t5 = t(i10);
                        b39Var.getClass();
                        b39.b(l2, t5);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = s47.s(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = s47.s(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t3 = ft8.t(i14 << 3);
                            o3 = ft8.o(A4);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = ft8.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t3 = ft8.t(i14 << 3);
                            o3 = ft8.p(z2);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = ft8.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = ft8.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = s47.s(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = ca9.l(obj, j);
                            if (l3 instanceof ms8) {
                                n2 = ft8.i(i14, (ms8) l3);
                                i11 += n2;
                                break;
                            } else {
                                t3 = ft8.t(i14 << 3);
                                o3 = ft8.f((String) l3);
                                i11 += o3 + t3;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = y69.a(i14, ca9.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = ft8.i(i14, (ms8) ca9.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = ft8.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t3 = ft8.t(i14 << 3);
                            o3 = ft8.p(z3);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = s47.s(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = s47.s(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = ft8.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = ft8.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = ft8.h(i14, (jn8) ca9.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                }
                i10 += 3;
                i7 = i13;
                i8 = i15;
                iArr = iArr2;
            }
            f99Var2.getClass();
            return ((hx8) obj).zzb.d() + i11;
        }
        int i18 = 1048575;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i19 < iArr.length) {
            int y2 = y(i19);
            int i22 = iArr[i19];
            int i23 = (y2 & 267386880) >>> 20;
            int i24 = i9;
            if (i23 <= 17) {
                int i25 = iArr[i19 + 2];
                int i26 = i25 & 1048575;
                i = i24 << (i25 >>> 20);
                f99Var = f99Var2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                f99Var = f99Var2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = s47.s(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = s47.s(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = ft8.o(unsafe.getLong(obj, j2)) + ft8.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = ft8.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = ft8.p(unsafe.getInt(obj, j2)) + ft8.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = ft8.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = ft8.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = s47.s(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof ms8) {
                            i3 = ft8.i(i22, (ms8) object);
                            i20 += i3;
                        } else {
                            t = ft8.t(i22 << 3);
                            f = ft8.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = y69.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = ft8.i(i22, (ms8) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = ft8.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = ft8.t(i22 << 3);
                        f = ft8.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = s47.s(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    if ((i & i21) != 0) {
                        i20 = s47.s(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    if ((i & i21) != 0) {
                        i3 = ft8.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = ft8.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    if ((i & i21) != 0) {
                        i3 = ft8.h(i22, (jn8) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    i3 = y69.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    i3 = y69.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = y69.a;
                    if (list11.size() != 0) {
                        i3 = s47.u(i22, list11.size(), y69.c(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = y69.a;
                    int size10 = list12.size();
                    if (size10 != 0) {
                        i3 = s47.u(i22, size10, y69.k(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = y69.a;
                    int size11 = list13.size();
                    if (size11 != 0) {
                        i3 = s47.u(i22, size11, y69.t(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = y69.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    i3 = y69.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls14 = y69.a;
                    int size12 = list14.size();
                    i20 += size12 == 0 ? 0 : (ft8.t(i22 << 3) + 1) * size12;
                    i2 = 1;
                    break;
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    i3 = y69.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    i3 = y69.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                    i3 = y69.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = y69.a;
                    int size13 = list15.size();
                    if (size13 != 0) {
                        i3 = s47.u(i22, size13, y69.v(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = y69.a;
                    int size14 = list16.size();
                    if (size14 != 0) {
                        i3 = s47.u(i22, size14, y69.r(list16));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = y69.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = y69.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                    List list17 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = y69.a;
                    int size15 = list17.size();
                    if (size15 != 0) {
                        i3 = s47.u(i22, size15, y69.x(list17));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    List list18 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = y69.a;
                    int size16 = list18.size();
                    if (size16 != 0) {
                        i3 = s47.u(i22, size16, y69.p(list18));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                    int D4 = y69.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = s47.t(D4, ft8.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                    int A5 = y69.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = s47.t(A5, ft8.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                    int c2 = y69.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = s47.t(c2, ft8.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                    int k2 = y69.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = s47.t(k2, ft8.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_DESTINATION /* 39 */:
                    int t6 = y69.t((List) unsafe.getObject(obj, j2));
                    if (t6 > 0) {
                        i20 = s47.t(t6, ft8.m(i22), t6, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                    int D5 = y69.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = s47.t(D5, ft8.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                    int A6 = y69.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = s47.t(A6, ft8.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    List list19 = (List) unsafe.getObject(obj, j2);
                    Class cls19 = y69.a;
                    int size17 = list19.size();
                    if (size17 > 0) {
                        i20 = s47.t(size17, ft8.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    int v2 = y69.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = s47.t(v2, ft8.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                    int r2 = y69.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = s47.t(r2, ft8.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                    int A7 = y69.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = s47.t(A7, ft8.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                    int D6 = y69.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = s47.t(D6, ft8.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                    int x2 = y69.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = s47.t(x2, ft8.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = y69.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = s47.t(p2, ft8.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    List list20 = (List) unsafe.getObject(obj, j2);
                    q69 m2 = m(i19);
                    Class cls20 = y69.a;
                    int size18 = list20.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += ft8.h(i22, (jn8) list20.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t7 = t(i19);
                    b39Var.getClass();
                    b39.b(object2, t7);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = s47.s(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = s47.s(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = ft8.o(A(j2, obj)) + ft8.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = ft8.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = ft8.t(i22 << 3);
                        f = ft8.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = ft8.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = ft8.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = s47.s(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof ms8) {
                            i5 = ft8.i(i22, (ms8) object3);
                            i20 += i5;
                        } else {
                            t2 = ft8.t(i22 << 3);
                            f2 = ft8.f((String) object3);
                            i5 = f2 + t2;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = y69.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = ft8.i(i22, (ms8) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = ft8.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t2 = ft8.t(i22 << 3);
                        f2 = ft8.p(z5);
                        i5 = f2 + t2;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = s47.s(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = s47.s(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = ft8.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = ft8.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = ft8.h(i22, (jn8) unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                default:
                    i2 = i24;
                    break;
            }
            i19 += 3;
            i9 = i2;
            f99Var2 = f99Var;
        }
        f99Var2.getClass();
        return ((hx8) obj).zzb.d() + i20;
    }
}
