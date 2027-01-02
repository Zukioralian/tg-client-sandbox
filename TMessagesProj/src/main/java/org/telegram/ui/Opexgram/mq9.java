package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class mq9 implements uq9 {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final in9 c;
    public final int[] d;
    public final int e;
    public final zp9 f;
    public final dr9 g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new n1((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public mq9(int[] iArr, Object[] objArr, in9 in9Var, int[] iArr2, int i2, zp9 zp9Var, dr9 dr9Var, oo9 oo9Var) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = zp9Var;
        this.g = dr9Var;
        this.c = in9Var;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof vo9) {
            return ((vo9) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mq9 j(tq9 tq9Var, zp9 zp9Var, dr9 dr9Var, oo9 oo9Var) {
        int i2;
        int charAt;
        int charAt2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        char charAt3;
        int i7;
        char charAt4;
        int i8;
        char charAt5;
        int i9;
        char charAt6;
        int i10;
        int i11;
        int i12;
        char charAt7;
        int i13;
        char charAt8;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int objectFieldOffset;
        String str;
        char c;
        int i19;
        int i20;
        Field p;
        int i21;
        char charAt9;
        int i22 = 0;
        int i23 = 0;
        int i24;
        int i25;
        int i26 = 0;
        Object obj;
        Field p2 = null;
        Object obj2;
        Field p3 = null;
        int i27;
        char charAt10;
        int i28;
        char charAt11;
        int i29;
        char charAt12;
        int i30;
        char charAt13;
        if (!(tq9Var instanceof tq9)) {
            be4.c();
            return null;
        }
        String str2 = tq9Var.b;
        int length = str2.length();
        char c2 = 55296;
        if (str2.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i2 = i31 + 1;
                if (str2.charAt(i31) < 55296) {
                    break;
                }
                i31 = i2;
            }
        } else {
            i2 = 1;
        }
        int i32 = i2 + 1;
        int charAt14 = str2.charAt(i2);
        if (charAt14 >= 55296) {
            int i33 = charAt14 & 8191;
            int i34 = 13;
            while (true) {
                i30 = i32 + 1;
                charAt13 = str2.charAt(i32);
                if (charAt13 < 55296) {
                    break;
                }
                i33 |= (charAt13 & 8191) << i34;
                i34 += 13;
                i32 = i30;
            }
            charAt14 = i33 | (charAt13 << i34);
            i32 = i30;
        }
        if (charAt14 == 0) {
            charAt = 0;
            charAt2 = 0;
            i3 = 0;
            i5 = 0;
            iArr = h;
            i4 = 0;
        } else {
            int i35 = i32 + 1;
            int charAt15 = str2.charAt(i32);
            if (charAt15 >= 55296) {
                int i36 = charAt15 & 8191;
                int i37 = 13;
                while (true) {
                    i13 = i35 + 1;
                    charAt8 = str2.charAt(i35);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i36 |= (charAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i13;
                }
                charAt15 = i36 | (charAt8 << i37);
                i35 = i13;
            }
            int i38 = i35 + 1;
            int charAt16 = str2.charAt(i35);
            if (charAt16 >= 55296) {
                int i39 = charAt16 & 8191;
                int i40 = 13;
                while (true) {
                    i12 = i38 + 1;
                    charAt7 = str2.charAt(i38);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i39 |= (charAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i12;
                }
                charAt16 = i39 | (charAt7 << i40);
                i38 = i12;
            }
            int i41 = i38 + 1;
            if (str2.charAt(i38) >= 55296) {
                while (true) {
                    i11 = i41 + 1;
                    if (str2.charAt(i41) < 55296) {
                        break;
                    }
                    i41 = i11;
                }
                i41 = i11;
            }
            int i42 = i41 + 1;
            if (str2.charAt(i41) >= 55296) {
                while (true) {
                    i10 = i42 + 1;
                    if (str2.charAt(i42) < 55296) {
                        break;
                    }
                    i42 = i10;
                }
                i42 = i10;
            }
            int i43 = i42 + 1;
            charAt = str2.charAt(i42);
            if (charAt >= 55296) {
                int i44 = charAt & 8191;
                int i45 = 13;
                while (true) {
                    i9 = i43 + 1;
                    charAt6 = str2.charAt(i43);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i44 |= (charAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i9;
                }
                charAt = i44 | (charAt6 << i45);
                i43 = i9;
            }
            int i46 = i43 + 1;
            charAt2 = str2.charAt(i43);
            if (charAt2 >= 55296) {
                int i47 = charAt2 & 8191;
                int i48 = 13;
                while (true) {
                    i8 = i46 + 1;
                    charAt5 = str2.charAt(i46);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i47 |= (charAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i8;
                }
                charAt2 = i47 | (charAt5 << i48);
                i46 = i8;
            }
            int i49 = i46 + 1;
            int charAt17 = str2.charAt(i46);
            if (charAt17 >= 55296) {
                int i50 = charAt17 & 8191;
                int i51 = 13;
                while (true) {
                    i7 = i49 + 1;
                    charAt4 = str2.charAt(i49);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i50 |= (charAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i7;
                }
                charAt17 = i50 | (charAt4 << i51);
                i49 = i7;
            }
            int i52 = i49 + 1;
            int charAt18 = str2.charAt(i49);
            if (charAt18 >= 55296) {
                int i53 = charAt18 & 8191;
                int i54 = 13;
                while (true) {
                    i6 = i52 + 1;
                    charAt3 = str2.charAt(i52);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i53 |= (charAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i6;
                }
                charAt18 = i53 | (charAt3 << i54);
                i52 = i6;
            }
            int i55 = charAt18 + charAt2 + charAt17;
            i3 = (charAt15 << 1) + charAt16;
            i4 = charAt15;
            i32 = i52;
            iArr = new int[i55];
            i5 = charAt18;
        }
        Object[] objArr = tq9Var.c;
        Class<?> cls = tq9Var.a.getClass();
        int i56 = charAt2 + i5;
        int i57 = charAt << 1;
        int[] iArr2 = new int[charAt * 3];
        Object[] objArr2 = new Object[i57];
        int i58 = i5;
        int i59 = 0;
        int i60 = 0;
        while (i32 < length) {
            int i61 = i32 + 1;
            int charAt19 = str2.charAt(i32);
            if (charAt19 >= c2) {
                int i62 = charAt19 & 8191;
                int i63 = i61;
                int i64 = 13;
                while (true) {
                    i29 = i63 + 1;
                    charAt12 = str2.charAt(i63);
                    if (charAt12 < c2) {
                        break;
                    }
                    i62 |= (charAt12 & 8191) << i64;
                    i64 += 13;
                    i63 = i29;
                }
                charAt19 = i62 | (charAt12 << i64);
                i14 = i29;
            } else {
                i14 = i61;
            }
            int i65 = i14 + 1;
            int charAt20 = str2.charAt(i14);
            if (charAt20 >= c2) {
                int i66 = charAt20 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i28 = i67 + 1;
                    charAt11 = str2.charAt(i67);
                    if (charAt11 < c2) {
                        break;
                    }
                    i66 |= (charAt11 & 8191) << i68;
                    i68 += 13;
                    i67 = i28;
                }
                charAt20 = i66 | (charAt11 << i68);
                i15 = i28;
            } else {
                i15 = i65;
            }
            if ((charAt20 & ConnectionsManager.RequestFlagDoNotWaitFloodWait) != 0) {
                iArr[i59] = i60;
                i59++;
            }
            int i69 = charAt20 & 255;
            int i70 = length;
            int i71 = charAt20 & ConnectionsManager.RequestFlagListenAfterCancel;
            Unsafe unsafe = i;
            Object[] objArr3 = objArr2;
            if (i69 >= 51) {
                int i72 = i15 + 1;
                int charAt21 = str2.charAt(i15);
                char c3 = 55296;
                if (charAt21 >= 55296) {
                    int i73 = charAt21 & 8191;
                    int i74 = i72;
                    int i75 = 13;
                    while (true) {
                        i27 = i74 + 1;
                        charAt10 = str2.charAt(i74);
                        if (charAt10 < c3) {
                            break;
                        }
                        i73 |= (charAt10 & 8191) << i75;
                        i75 += 13;
                        i74 = i27;
                        c3 = 55296;
                    }
                    charAt21 = i73 | (charAt10 << i75);
                    i24 = i27;
                } else {
                    i24 = i72;
                }
                int i76 = i24;
                int i77 = i69 - 51;
                i16 = charAt19;
                if (i77 == 9 || i77 == 17) {
                    i25 = 1;
                    i26 = i3 + 1;
                    objArr3[((i60 / 3) << 1) + 1] = objArr[i3];
                } else {
                    if (i77 == 12) {
                        i25 = 1;
                        if (tq9Var.a() == 1 || i71 != 0) {
                            i26 = i3 + 1;
                            objArr3[((i60 / 3) << 1) + 1] = objArr[i3];
                        } else {
                            i71 = 0;
                        }
                    } else {
                        i25 = 1;
                    }
                    int i78 = charAt21 << i25;
                    obj = objArr[i78];
                    if (obj instanceof Field) {
                        p2 = p(cls, (String) obj);
                        objArr[i78] = p2;
                    } else {
                        p2 = (Field) obj;
                    }
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(p2);
                    int i79 = i78 + 1;
                    obj2 = objArr[i79];
                    if (obj2 instanceof Field) {
                        p3 = p(cls, (String) obj2);
                        objArr[i79] = p3;
                    } else {
                        p3 = (Field) obj2;
                    }
                    i19 = (int) unsafe.objectFieldOffset(p3);
                    str = str2;
                    i32 = i76;
                    objectFieldOffset = objectFieldOffset2;
                    i20 = 0;
                    c = 55296;
                    i17 = i4;
                }
                i3 = i26;
                int i782 = charAt21 << i25;
                obj = objArr[i782];
                if (obj instanceof Field) {
                }
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(p2);
                int i792 = i782 + 1;
                obj2 = objArr[i792];
                if (obj2 instanceof Field) {
                }
                i19 = (int) unsafe.objectFieldOffset(p3);
                str = str2;
                i32 = i76;
                objectFieldOffset = objectFieldOffset22;
                i20 = 0;
                c = 55296;
                i17 = i4;
            } else {
                i16 = charAt19;
                int i80 = i3 + 1;
                Field p4 = p(cls, (String) objArr[i3]);
                if (i69 == 9 || i69 == 17) {
                    i17 = i4;
                    objArr3[((i60 / 3) << 1) + 1] = p4.getType();
                } else {
                    if (i69 == 27) {
                        i17 = i4;
                        i22 = 1;
                        i23 = i3 + 2;
                    } else if (i69 == 49) {
                        i23 = i3 + 2;
                        i17 = i4;
                        i22 = 1;
                    } else if (i69 == 12 || i69 == 30 || i69 == 44) {
                        i17 = i4;
                        if (tq9Var.a() == 1 || i71 != 0) {
                            i23 = i3 + 2;
                            objArr3[((i60 / 3) << 1) + 1] = objArr[i80];
                            i18 = i23;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                            if ((charAt20 & 4096) != 0 || i69 > 17) {
                                str = str2;
                                c = 55296;
                                i32 = i15;
                                i19 = 1048575;
                                i20 = 0;
                            } else {
                                i32 = i15 + 1;
                                int charAt22 = str2.charAt(i15);
                                if (charAt22 >= 55296) {
                                    int i81 = charAt22 & 8191;
                                    int i82 = 13;
                                    while (true) {
                                        i21 = i32 + 1;
                                        charAt9 = str2.charAt(i32);
                                        if (charAt9 < 55296) {
                                            break;
                                        }
                                        i81 |= (charAt9 & 8191) << i82;
                                        i82 += 13;
                                        i32 = i21;
                                    }
                                    charAt22 = i81 | (charAt9 << i82);
                                    i32 = i21;
                                }
                                int i83 = (charAt22 / 32) + (i17 << 1);
                                Object obj3 = objArr[i83];
                                str = str2;
                                if (obj3 instanceof Field) {
                                    p = (Field) obj3;
                                } else {
                                    p = p(cls, (String) obj3);
                                    objArr[i83] = p;
                                }
                                i20 = charAt22 % 32;
                                i19 = (int) unsafe.objectFieldOffset(p);
                                c = 55296;
                            }
                            if (i69 >= 18 && i69 <= 49) {
                                iArr[i56] = objectFieldOffset;
                                i56++;
                            }
                            i3 = i18;
                        } else {
                            i18 = i80;
                            i71 = 0;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                            if ((charAt20 & 4096) != 0) {
                            }
                            str = str2;
                            c = 55296;
                            i32 = i15;
                            i19 = 1048575;
                            i20 = 0;
                            if (i69 >= 18) {
                                iArr[i56] = objectFieldOffset;
                                i56++;
                            }
                            i3 = i18;
                        }
                    } else if (i69 == 50) {
                        int i84 = i3 + 2;
                        int i85 = i58 + 1;
                        iArr[i58] = i60;
                        int i86 = (i60 / 3) << 1;
                        objArr3[i86] = objArr[i80];
                        if (i71 != 0) {
                            i23 = i3 + 3;
                            objArr3[i86 + 1] = objArr[i84];
                            i58 = i85;
                            i17 = i4;
                            i18 = i23;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                            if ((charAt20 & 4096) != 0) {
                            }
                            str = str2;
                            c = 55296;
                            i32 = i15;
                            i19 = 1048575;
                            i20 = 0;
                            if (i69 >= 18) {
                            }
                            i3 = i18;
                        } else {
                            i58 = i85;
                            i71 = 0;
                            i17 = i4;
                            i18 = i84;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                            if ((charAt20 & 4096) != 0) {
                            }
                            str = str2;
                            c = 55296;
                            i32 = i15;
                            i19 = 1048575;
                            i20 = 0;
                            if (i69 >= 18) {
                            }
                            i3 = i18;
                        }
                    } else {
                        i17 = i4;
                    }
                    objArr3[((i60 / 3) << i22) + i22] = objArr[i80];
                    i18 = i23;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                    if ((charAt20 & 4096) != 0) {
                    }
                    str = str2;
                    c = 55296;
                    i32 = i15;
                    i19 = 1048575;
                    i20 = 0;
                    if (i69 >= 18) {
                    }
                    i3 = i18;
                }
                i18 = i80;
                objectFieldOffset = (int) unsafe.objectFieldOffset(p4);
                if ((charAt20 & 4096) != 0) {
                }
                str = str2;
                c = 55296;
                i32 = i15;
                i19 = 1048575;
                i20 = 0;
                if (i69 >= 18) {
                }
                i3 = i18;
            }
            int i87 = i60 + 1;
            iArr2[i60] = i16;
            int i88 = i60 + 2;
            iArr2[i87] = ((charAt20 & t90.AUDIO_CONTENT_BUFFER_SIZE) != 0 ? 536870912 : 0) | ((charAt20 & FontInfo.NUMBER_OF_CHAR_CODES) != 0 ? 268435456 : 0) | (i71 != 0 ? Integer.MIN_VALUE : 0) | (i69 << 20) | objectFieldOffset;
            i60 += 3;
            iArr2[i88] = (i20 << 20) | i19;
            c2 = c;
            length = i70;
            i4 = i17;
            str2 = str;
            objArr2 = objArr3;
        }
        return new mq9(iArr2, objArr2, tq9Var.a, iArr, i5, zp9Var, dr9Var, oo9Var);
    }

    public static int k(long j, Object obj) {
        return ((Integer) gr9.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) gr9.g(obj, j)).longValue();
    }

    public static Field p(Class cls, String str) {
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
            StringBuilder s = rq5.s("Field ", str, " for ", name, " not found. Known fields are ");
            s.append(arrays);
            throw new RuntimeException(s.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:

        continue;
     */
    @Override // defpackage.uq9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        if (!h(obj)) {
            return;
        }
        if (obj instanceof vo9) {
            vo9 vo9Var = (vo9) obj;
            vo9Var.f();
            vo9Var.zza = 0;
            vo9Var.d();
        }
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                this.g.getClass();
                cr9 cr9Var = ((vo9) obj).zzc;
                if (cr9Var.d) {
                    cr9Var.d = false;
                    return;
                }
                return;
            }
            int m = m(i2);
            int i3 = 1048575 & m;
            int l = l(m);
            long j = i3;
            Unsafe unsafe = i;
            if (l != 9) {
                if (l != 60 && l != 68) {
                    switch (l) {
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
                            this.f.a(j, obj);
                            break;
                        case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                            if (unsafe.getObject(obj, j) == null) {
                                break;
                            } else {
                                be4.c();
                                return;
                            }
                    }
                } else if (i(iArr[i2], i2, obj)) {
                    o(i2).a(unsafe.getObject(obj, j));
                }
                i2 += 3;
            }
            if (u(i2, obj)) {
                o(i2).a(unsafe.getObject(obj, j));
            }
            i2 += 3;
        }
    }

    @Override // defpackage.uq9
    public final boolean b(vo9 vo9Var, vo9 vo9Var2) {
        boolean e = false;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(vo9Var, vo9Var2, i2)) {
                            break;
                        } else {
                            es6 es6Var = gr9.c;
                            if (Double.doubleToLongBits(es6Var.k(vo9Var, j)) != Double.doubleToLongBits(es6Var.k(vo9Var2, j))) {
                                break;
                            } else {
                                i2 += 3;
                                continue;
                            }
                        }
                    case 1:
                        if (!t(vo9Var, vo9Var2, i2)) {
                            break;
                        } else {
                            es6 es6Var2 = gr9.c;
                            if (Float.floatToIntBits(es6Var2.p(vo9Var, j)) != Float.floatToIntBits(es6Var2.p(vo9Var2, j))) {
                                break;
                            } else {
                                i2 += 3;
                                continue;
                            }
                        }
                    case 2:
                        if (t(vo9Var, vo9Var2, i2) && gr9.f(vo9Var, j) == gr9.f(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 3:
                        if (t(vo9Var, vo9Var2, i2) && gr9.f(vo9Var, j) == gr9.f(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 4:
                        if (t(vo9Var, vo9Var2, i2) && gr9.e(vo9Var, j) == gr9.e(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 5:
                        if (t(vo9Var, vo9Var2, i2) && gr9.f(vo9Var, j) == gr9.f(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 6:
                        if (t(vo9Var, vo9Var2, i2) && gr9.e(vo9Var, j) == gr9.e(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 7:
                        if (!t(vo9Var, vo9Var2, i2)) {
                            break;
                        } else {
                            es6 es6Var3 = gr9.c;
                            if (es6Var3.x(vo9Var, j) != es6Var3.x(vo9Var2, j)) {
                                break;
                            } else {
                                i2 += 3;
                                continue;
                            }
                        }
                    case 8:
                        if (t(vo9Var, vo9Var2, i2) && vq9.e(gr9.g(vo9Var, j), gr9.g(vo9Var2, j))) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 9:
                        if (t(vo9Var, vo9Var2, i2) && vq9.e(gr9.g(vo9Var, j), gr9.g(vo9Var2, j))) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 10:
                        if (t(vo9Var, vo9Var2, i2) && vq9.e(gr9.g(vo9Var, j), gr9.g(vo9Var2, j))) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 11:
                        if (t(vo9Var, vo9Var2, i2) && gr9.e(vo9Var, j) == gr9.e(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 12:
                        if (t(vo9Var, vo9Var2, i2) && gr9.e(vo9Var, j) == gr9.e(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 13:
                        if (t(vo9Var, vo9Var2, i2) && gr9.e(vo9Var, j) == gr9.e(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        if (t(vo9Var, vo9Var2, i2) && gr9.f(vo9Var, j) == gr9.f(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        if (t(vo9Var, vo9Var2, i2) && gr9.e(vo9Var, j) == gr9.e(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case 16:
                        if (t(vo9Var, vo9Var2, i2) && gr9.f(vo9Var, j) == gr9.f(vo9Var2, j)) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        if (t(vo9Var, vo9Var2, i2) && vq9.e(gr9.g(vo9Var, j), gr9.g(vo9Var2, j))) {
                            i2 += 3;
                            continue;
                        }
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
                        e = vq9.e(gr9.g(vo9Var, j), gr9.g(vo9Var2, j));
                        break;
                    case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                        e = vq9.e(gr9.g(vo9Var, j), gr9.g(vo9Var2, j));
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
                        long j2 = iArr[i2 + 2] & 1048575;
                        if (gr9.e(vo9Var, j2) == gr9.e(vo9Var2, j2) && vq9.e(gr9.g(vo9Var, j), gr9.g(vo9Var2, j))) {
                            i2 += 3;
                            continue;
                        }
                        break;
                    default:
                        i2 += 3;
                }
                if (e) {
                    i2 += 3;
                } else {
                    break;
                }
            } else {
                this.g.getClass();
                if (vo9Var.zzc.equals(vo9Var2.zzc)) {
                    return true;
                }
                break;
            }
        }
        return false;
    }

    @Override // defpackage.uq9
    public final void c(Object obj, Object obj2) {
        Object obj3;
        if (!h(obj)) {
            bq2.j("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                vq9.o(this.g, obj, obj2);
                return;
            }
            int m = m(i2);
            int i3 = m & 1048575;
            int l = l(m);
            int i4 = iArr[i2];
            long j = i3;
            switch (l) {
                case 0:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        es6 es6Var = gr9.c;
                        es6Var.v(obj3, j, es6Var.k(obj2, j));
                        s(i2, obj3);
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 1:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        es6 es6Var2 = gr9.c;
                        es6Var2.w(obj3, j, es6Var2.p(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 2:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.c.a.putLong(obj3, j, gr9.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 3:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.c.a.putLong(obj3, j, gr9.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 4:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.h(obj3, j, gr9.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 5:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.c.a.putLong(obj3, j, gr9.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 6:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.h(obj3, j, gr9.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 7:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        es6 es6Var3 = gr9.c;
                        es6Var3.s(obj3, j, es6Var3.x(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 8:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.i(obj3, j, gr9.g(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 9:
                    obj3 = obj;
                    q(i2, obj3, obj2);
                    i2 += 3;
                    continue;
                    obj = obj3;
                case 10:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.i(obj3, j, gr9.g(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 11:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.h(obj3, j, gr9.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 12:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.h(obj3, j, gr9.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 13:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.h(obj3, j, gr9.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.c.a.putLong(obj3, j, gr9.f(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    obj3 = obj;
                    if (u(i2, obj2)) {
                        gr9.h(obj3, j, gr9.e(obj2, j));
                        s(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                case 16:
                    if (u(i2, obj2)) {
                        obj3 = obj;
                        gr9.c.a.putLong(obj3, j, gr9.f(obj2, j));
                        s(i2, obj3);
                        i2 += 3;
                        obj = obj3;
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    q(i2, obj, obj2);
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
                    this.f.b(j, obj, obj2);
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    Class cls = vq9.a;
                    Object g = gr9.g(obj, j);
                    Object g2 = gr9.g(obj2, j);
                    if (g != null) {
                        be4.c();
                        return;
                    } else {
                        g2.getClass();
                        be4.c();
                        return;
                    }
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (i(i4, i2, obj2)) {
                        gr9.i(obj, j, gr9.g(obj2, j));
                        gr9.h(obj, iArr[i2 + 2] & 1048575, i4);
                        break;
                    }
                    break;
                case 60:
                    r(i2, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (i(i4, i2, obj2)) {
                        gr9.i(obj, j, gr9.g(obj2, j));
                        gr9.h(obj, iArr[i2 + 2] & 1048575, i4);
                        break;
                    }
                    break;
                case 68:
                    r(i2, obj, obj2);
                    break;
            }
            obj3 = obj;
            i2 += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:258:0x05a3, code lost:

        if (r0.v(r1, r2, r3, r4, r5) != false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0655, code lost:

        r8 = defpackage.s47.w(r12 << 3, 8, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x05ab, code lost:

        if (r0.v(r1, r2, r3, r4, r5) != false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0698, code lost:

        r8 = defpackage.s47.w(r12 << 3, 4, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x064c, code lost:

        if (r0.v(r1, r2, r3, r4, r5) != false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0653, code lost:

        if (r0.v(r1, r2, r3, r4, r5) != false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0696, code lost:

        if (r0.v(r1, r2, r3, r4, r5) != false) goto L260;
     */
    @Override // defpackage.uq9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(vo9 vo9Var) {
        int i2;
        int i3;
        int i4;
        int p;
        int j;
        int o;
        int i5;
        int a;
        int o2;
        int a2;
        int o3;
        int h2;
        int o4;
        int size;
        int n;
        int o5;
        int o6;
        int size2;
        int o7;
        int o8;
        int i6;
        int p2;
        mq9 mq9Var = this;
        vo9 vo9Var2 = vo9Var;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = mq9Var.a;
            if (i9 >= iArr.length) {
                mq9Var.g.getClass();
                cr9 cr9Var = vo9Var2.zzc;
                int i12 = cr9Var.c;
                if (i12 == -1) {
                    cr9Var.c = 0;
                    i2 = 0;
                } else {
                    i2 = i12;
                }
                return i2 + i11;
            }
            int m = mq9Var.m(i9);
            int l = l(m);
            int i13 = iArr[i9];
            int i14 = iArr[i9 + 2];
            int i15 = i14 & i7;
            Unsafe unsafe = i;
            if (l <= 17) {
                if (i15 != i8) {
                    i10 = i15 == i7 ? 0 : unsafe.getInt(vo9Var2, i15);
                    i8 = i15;
                }
                i3 = 1 << (i14 >>> 20);
            } else {
                i3 = 0;
            }
            int i16 = m & i7;
            if (l >= ro9.b.a) {
                byte b = ro9.c.a;
            }
            long j2 = i16;
            switch (l) {
                case 0:
                    if (!mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = s47.w(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 1:
                    break;
                case 2:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = go9.p(unsafe.getLong(vo9Var2, j2));
                        i11 = s47.w(i4, p, i11);
                    }
                    mq9Var = this;
                    i9 += 3;
                    i7 = 1048575;
                case 3:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = go9.p(unsafe.getLong(vo9Var2, j2));
                        i11 = s47.w(i4, p, i11);
                    }
                    mq9Var = this;
                    i9 += 3;
                    i7 = 1048575;
                case 4:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = go9.m(unsafe.getInt(vo9Var2, j2));
                        i11 = s47.w(i4, p, i11);
                    }
                    mq9Var = this;
                    i9 += 3;
                    i7 = 1048575;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        i11 = s47.w(i13 << 3, 1, i11);
                    }
                    mq9Var = this;
                    vo9Var2 = vo9Var;
                    i9 += 3;
                    i7 = 1048575;
                case 8:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        Object object = unsafe.getObject(vo9Var2, j2);
                        if (object instanceof wn9) {
                            Logger logger = go9.e;
                            j = ((wn9) object).j();
                            o = go9.o(j);
                            i11 = s47.w(i4, o + j, i11);
                        } else {
                            p = go9.n((String) object);
                            i11 = s47.w(i4, p, i11);
                        }
                    }
                    mq9Var = this;
                    i9 += 3;
                    i7 = 1048575;
                case 9:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        Object object2 = unsafe.getObject(vo9Var2, j2);
                        uq9 o9 = mq9Var.o(i9);
                        Class cls = vq9.a;
                        i5 = i13 << 3;
                        Logger logger2 = go9.e;
                        a = ((in9) object2).a(o9);
                        o2 = go9.o(a);
                        i11 = s47.w(i5, o2 + a, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 10:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        wn9 wn9Var = (wn9) unsafe.getObject(vo9Var2, j2);
                        Logger logger3 = go9.e;
                        j = wn9Var.j();
                        o = go9.o(j);
                        i11 = s47.w(i4, o + j, i11);
                    }
                    mq9Var = this;
                    i9 += 3;
                    i7 = 1048575;
                case 11:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = go9.o(unsafe.getInt(vo9Var2, j2));
                        i11 = s47.w(i4, p, i11);
                    }
                    mq9Var = this;
                    i9 += 3;
                    i7 = 1048575;
                case 12:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        i4 = i13 << 3;
                        p = go9.m(unsafe.getInt(vo9Var2, j2));
                        i11 = s47.w(i4, p, i11);
                    }
                    mq9Var = this;
                    i9 += 3;
                    i7 = 1048575;
                case 13:
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        int i17 = unsafe.getInt(vo9Var2, j2);
                        i11 = s47.w((i17 << 1) ^ (i17 >> 31), go9.o(i13 << 3), i11);
                    }
                    mq9Var = this;
                    i9 += 3;
                    i7 = 1048575;
                case 16:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        long j3 = unsafe.getLong(vo9Var2, j2);
                        i11 += go9.p((j3 << 1) ^ (j3 >> 63)) + go9.o(i13 << 3);
                    }
                    mq9Var = this;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    if (mq9Var.v(vo9Var2, i9, i8, i10, i3)) {
                        in9 in9Var = (in9) unsafe.getObject(vo9Var2, j2);
                        uq9 o10 = mq9Var.o(i9);
                        Logger logger4 = go9.e;
                        a2 = in9Var.a(o10);
                        o3 = go9.o(i13 << 3);
                        i11 += (o3 << 1) + a2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    h2 = vq9.h(i13, (List) unsafe.getObject(vo9Var2, j2));
                    i11 += h2;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    h2 = vq9.g(i13, (List) unsafe.getObject(vo9Var2, j2));
                    i11 += h2;
                    i9 += 3;
                    i7 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls2 = vq9.a;
                    if (list.size() != 0) {
                        o4 = (go9.o(i13 << 3) * list.size()) + vq9.j(list);
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls3 = vq9.a;
                    size = list2.size();
                    if (size != 0) {
                        n = vq9.n(list2);
                        o5 = go9.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 22:
                    List list3 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls4 = vq9.a;
                    size = list3.size();
                    if (size != 0) {
                        n = vq9.i(list3);
                        o5 = go9.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 23:
                    h2 = vq9.h(i13, (List) unsafe.getObject(vo9Var2, j2));
                    i11 += h2;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    h2 = vq9.g(i13, (List) unsafe.getObject(vo9Var2, j2));
                    i11 += h2;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    List list4 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls5 = vq9.a;
                    int size3 = list4.size();
                    i11 += size3 == 0 ? 0 : (go9.o(i13 << 3) + 1) * size3;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    List list5 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls6 = vq9.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        boolean z = list5 instanceof tp9;
                        o6 = go9.o(i13 << 3) * size4;
                        if (z) {
                            tp9 tp9Var = (tp9) list5;
                            for (int i18 = 0; i18 < size4; i18++) {
                                Object b2 = tp9Var.b(i18);
                                if (b2 instanceof wn9) {
                                    int j4 = ((wn9) b2).j();
                                    o6 = s47.w(j4, j4, o6);
                                } else {
                                    o6 = go9.n((String) b2) + o6;
                                }
                            }
                        } else {
                            for (int i19 = 0; i19 < size4; i19++) {
                                Object obj = list5.get(i19);
                                if (obj instanceof wn9) {
                                    int j5 = ((wn9) obj).j();
                                    o6 = s47.w(j5, j5, o6);
                                } else {
                                    o6 = go9.n((String) obj) + o6;
                                }
                            }
                        }
                        i11 += o6;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o6 = 0;
                    i11 += o6;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    List list6 = (List) unsafe.getObject(vo9Var2, j2);
                    uq9 o11 = mq9Var.o(i9);
                    Class cls7 = vq9.a;
                    int size5 = list6.size();
                    if (size5 != 0) {
                        o6 = go9.o(i13 << 3) * size5;
                        for (int i20 = 0; i20 < size5; i20++) {
                            int a3 = ((in9) list6.get(i20)).a(o11);
                            o6 = s47.w(a3, a3, o6);
                        }
                        i11 += o6;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o6 = 0;
                    i11 += o6;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                    List list7 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls8 = vq9.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        o4 = go9.o(i13 << 3) * size6;
                        for (int i21 = 0; i21 < list7.size(); i21++) {
                            int j6 = ((wn9) list7.get(i21)).j();
                            o4 = s47.w(j6, j6, o4);
                        }
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    List list8 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls9 = vq9.a;
                    size = list8.size();
                    if (size != 0) {
                        n = vq9.m(list8);
                        o5 = go9.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 30:
                    List list9 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls10 = vq9.a;
                    size = list9.size();
                    if (size != 0) {
                        n = vq9.f(list9);
                        o5 = go9.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case 31:
                    h2 = vq9.g(i13, (List) unsafe.getObject(vo9Var2, j2));
                    i11 += h2;
                    i9 += 3;
                    i7 = 1048575;
                case 32:
                    h2 = vq9.h(i13, (List) unsafe.getObject(vo9Var2, j2));
                    i11 += h2;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                    List list10 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls11 = vq9.a;
                    size = list10.size();
                    if (size != 0) {
                        n = vq9.k(list10);
                        o5 = go9.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    List list11 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls12 = vq9.a;
                    size = list11.size();
                    if (size != 0) {
                        n = vq9.l(list11);
                        o5 = go9.o(i13 << 3);
                        o4 = (o5 * size) + n;
                        i11 += o4;
                        i9 += 3;
                        i7 = 1048575;
                    }
                    o4 = 0;
                    i11 += o4;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                    List list12 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls13 = vq9.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                    List list13 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls14 = vq9.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                    size2 = vq9.j((List) unsafe.getObject(vo9Var2, j2));
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                    size2 = vq9.n((List) unsafe.getObject(vo9Var2, j2));
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_DESTINATION /* 39 */:
                    size2 = vq9.i((List) unsafe.getObject(vo9Var2, j2));
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                    List list14 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls15 = vq9.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                    List list15 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls16 = vq9.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    List list16 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls17 = vq9.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    size2 = vq9.m((List) unsafe.getObject(vo9Var2, j2));
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                    size2 = vq9.f((List) unsafe.getObject(vo9Var2, j2));
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                    List list17 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls18 = vq9.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                    List list18 = (List) unsafe.getObject(vo9Var2, j2);
                    Class cls19 = vq9.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                    size2 = vq9.k((List) unsafe.getObject(vo9Var2, j2));
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 48:
                    size2 = vq9.l((List) unsafe.getObject(vo9Var2, j2));
                    if (size2 > 0) {
                        o7 = go9.o(size2);
                        o8 = go9.o(i13 << 3);
                        i11 += o8 + o7 + size2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    List list19 = (List) unsafe.getObject(vo9Var2, j2);
                    uq9 o12 = mq9Var.o(i9);
                    Class cls20 = vq9.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i6 = 0;
                    } else {
                        i6 = 0;
                        for (int i22 = 0; i22 < size7; i22++) {
                            in9 in9Var2 = (in9) list19.get(i22);
                            Logger logger5 = go9.e;
                            i6 += (go9.o(i13 << 3) << 1) + in9Var2.a(o12);
                        }
                    }
                    i11 += i6;
                    i9 += 3;
                    i7 = 1048575;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    Object object3 = unsafe.getObject(vo9Var2, j2);
                    Object obj2 = mq9Var.b[(i9 / 3) << 1];
                    if (object3 == null) {
                        obj2.getClass();
                        be4.c();
                        break;
                    } else {
                        be4.c();
                        break;
                    }
                case 51:
                    if (!mq9Var.i(i13, i9, vo9Var2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = s47.w(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 52:
                    if (!mq9Var.i(i13, i9, vo9Var2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = s47.w(i13 << 3, 4, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 53:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        i5 = i13 << 3;
                        p2 = go9.p(n(j2, vo9Var2));
                        i11 = s47.w(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 54:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        i5 = i13 << 3;
                        p2 = go9.p(n(j2, vo9Var2));
                        i11 = s47.w(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 55:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        i5 = i13 << 3;
                        p2 = go9.m(k(j2, vo9Var2));
                        i11 = s47.w(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 56:
                    if (!mq9Var.i(i13, i9, vo9Var2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = s47.w(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 57:
                    if (!mq9Var.i(i13, i9, vo9Var2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = s47.w(i13 << 3, 4, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 58:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        i11 = s47.w(i13 << 3, 1, i11);
                    }
                    i9 += 3;
                    i7 = 1048575;
                case 59:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        i5 = i13 << 3;
                        Object object4 = unsafe.getObject(vo9Var2, j2);
                        if (object4 instanceof wn9) {
                            Logger logger6 = go9.e;
                            a = ((wn9) object4).j();
                            o2 = go9.o(a);
                            i11 = s47.w(i5, o2 + a, i11);
                            i9 += 3;
                            i7 = 1048575;
                        } else {
                            p2 = go9.n((String) object4);
                            i11 = s47.w(i5, p2, i11);
                            i9 += 3;
                            i7 = 1048575;
                        }
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 60:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        Object object5 = unsafe.getObject(vo9Var2, j2);
                        uq9 o13 = mq9Var.o(i9);
                        Class cls21 = vq9.a;
                        i5 = i13 << 3;
                        Logger logger7 = go9.e;
                        a = ((in9) object5).a(o13);
                        o2 = go9.o(a);
                        i11 = s47.w(i5, o2 + a, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 61:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        i5 = i13 << 3;
                        wn9 wn9Var2 = (wn9) unsafe.getObject(vo9Var2, j2);
                        Logger logger8 = go9.e;
                        a = wn9Var2.j();
                        o2 = go9.o(a);
                        i11 = s47.w(i5, o2 + a, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 62:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        i5 = i13 << 3;
                        p2 = go9.o(k(j2, vo9Var2));
                        i11 = s47.w(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 63:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        i5 = i13 << 3;
                        p2 = go9.m(k(j2, vo9Var2));
                        i11 = s47.w(i5, p2, i11);
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 64:
                    if (!mq9Var.i(i13, i9, vo9Var2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = s47.w(i13 << 3, 4, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 65:
                    if (!mq9Var.i(i13, i9, vo9Var2)) {
                        i9 += 3;
                        i7 = 1048575;
                    }
                    i11 = s47.w(i13 << 3, 8, i11);
                    i9 += 3;
                    i7 = 1048575;
                case 66:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        int k = k(j2, vo9Var2);
                        i11 = s47.w((k << 1) ^ (k >> 31), go9.o(i13 << 3), i11);
                    }
                    i9 += 3;
                    i7 = 1048575;
                case 67:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        long n2 = n(j2, vo9Var2);
                        h2 = go9.p((n2 << 1) ^ (n2 >> 63)) + go9.o(i13 << 3);
                        i11 += h2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                case 68:
                    if (mq9Var.i(i13, i9, vo9Var2)) {
                        in9 in9Var3 = (in9) unsafe.getObject(vo9Var2, j2);
                        uq9 o14 = mq9Var.o(i9);
                        Logger logger9 = go9.e;
                        a2 = in9Var3.a(o14);
                        o3 = go9.o(i13 << 3);
                        i11 += (o3 << 1) + a2;
                        i9 += 3;
                        i7 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = 1048575;
                    }
                default:
                    i9 += 3;
                    i7 = 1048575;
            }
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01e6, code lost:

        if (r2 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:

        if (r2 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01e9, code lost:

        r1 = r6 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01e8, code lost:

        r6 = 1231;
     */
    @Override // defpackage.uq9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(vo9 vo9Var) {
        int i2;
        long doubleToLongBits;
        int i3;
        int floatToIntBits;
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i6 >= iArr.length) {
                this.g.getClass();
                vo9Var.zzc.getClass();
                return (i7 * 53) + 506991;
            }
            int m = m(i6);
            int i8 = 1048575 & m;
            int l = l(m);
            int i9 = iArr[i6];
            long j = i8;
            int i10 = 1237;
            int i11 = 37;
            switch (l) {
                case 0:
                    i2 = i7 * 53;
                    doubleToLongBits = Double.doubleToLongBits(gr9.c.k(vo9Var, j));
                    Charset charset = ep9.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i3 = i7 * 53;
                    floatToIntBits = Float.floatToIntBits(gr9.c.p(vo9Var, j));
                    i7 = floatToIntBits + i3;
                    break;
                case 2:
                    i2 = i7 * 53;
                    doubleToLongBits = gr9.f(vo9Var, j);
                    Charset charset2 = ep9.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i2 = i7 * 53;
                    doubleToLongBits = gr9.f(vo9Var, j);
                    Charset charset3 = ep9.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i3 = i7 * 53;
                    floatToIntBits = gr9.e(vo9Var, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 5:
                    i2 = i7 * 53;
                    doubleToLongBits = gr9.f(vo9Var, j);
                    Charset charset4 = ep9.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i3 = i7 * 53;
                    floatToIntBits = gr9.e(vo9Var, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 7:
                    i4 = i7 * 53;
                    boolean x = gr9.c.x(vo9Var, j);
                    Charset charset5 = ep9.a;
                    break;
                case 8:
                    i3 = i7 * 53;
                    floatToIntBits = ((String) gr9.g(vo9Var, j)).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case 9:
                    i5 = i7 * 53;
                    Object g = gr9.g(vo9Var, j);
                    if (g != null) {
                        i11 = g.hashCode();
                    }
                    i7 = i5 + i11;
                    break;
                case 10:
                    i3 = i7 * 53;
                    floatToIntBits = gr9.g(vo9Var, j).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case 11:
                    i3 = i7 * 53;
                    floatToIntBits = gr9.e(vo9Var, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 12:
                    i3 = i7 * 53;
                    floatToIntBits = gr9.e(vo9Var, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 13:
                    i3 = i7 * 53;
                    floatToIntBits = gr9.e(vo9Var, j);
                    i7 = floatToIntBits + i3;
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    i2 = i7 * 53;
                    doubleToLongBits = gr9.f(vo9Var, j);
                    Charset charset6 = ep9.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    i3 = i7 * 53;
                    floatToIntBits = gr9.e(vo9Var, j);
                    i7 = floatToIntBits + i3;
                    break;
                case 16:
                    i2 = i7 * 53;
                    doubleToLongBits = gr9.f(vo9Var, j);
                    Charset charset7 = ep9.a;
                    i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    i5 = i7 * 53;
                    Object g2 = gr9.g(vo9Var, j);
                    if (g2 != null) {
                        i11 = g2.hashCode();
                    }
                    i7 = i5 + i11;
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
                    i3 = i7 * 53;
                    floatToIntBits = gr9.g(vo9Var, j).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    i3 = i7 * 53;
                    floatToIntBits = gr9.g(vo9Var, j).hashCode();
                    i7 = floatToIntBits + i3;
                    break;
                case 51:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) gr9.g(vo9Var, j)).doubleValue());
                        Charset charset8 = ep9.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 52:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) gr9.g(vo9Var, j)).floatValue());
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 53:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, vo9Var);
                        Charset charset9 = ep9.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 54:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, vo9Var);
                        Charset charset10 = ep9.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 55:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, vo9Var);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 56:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, vo9Var);
                        Charset charset11 = ep9.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 57:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, vo9Var);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 58:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i4 = i7 * 53;
                        boolean booleanValue = ((Boolean) gr9.g(vo9Var, j)).booleanValue();
                        Charset charset12 = ep9.a;
                        break;
                    }
                case 59:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = ((String) gr9.g(vo9Var, j)).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 60:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = gr9.g(vo9Var, j).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 61:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = gr9.g(vo9Var, j).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 62:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, vo9Var);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 63:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, vo9Var);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 64:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, vo9Var);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 65:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, vo9Var);
                        Charset charset13 = ep9.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 66:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = k(j, vo9Var);
                        i7 = floatToIntBits + i3;
                        break;
                    }
                case 67:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i2 = i7 * 53;
                        doubleToLongBits = n(j, vo9Var);
                        Charset charset14 = ep9.a;
                        i7 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 68:
                    if (!i(i9, i6, vo9Var)) {
                        break;
                    } else {
                        i3 = i7 * 53;
                        floatToIntBits = gr9.g(vo9Var, j).hashCode();
                        i7 = floatToIntBits + i3;
                        break;
                    }
            }
            i6 += 3;
        }
    }

    @Override // defpackage.uq9
    public final boolean f(Object obj) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.e) {
            int i8 = this.d[i6];
            int[] iArr = this.a;
            int i9 = iArr[i8];
            int m = m(i8);
            int i10 = iArr[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i7) {
                if (i11 != 1048575) {
                    i5 = i.getInt(obj, i11);
                }
                i3 = i8;
                i4 = i5;
                i2 = i11;
            } else {
                int i13 = i5;
                i2 = i7;
                i3 = i8;
                i4 = i13;
            }
            if ((268435456 & m) == 0 || v(obj, i3, i2, i4, i12)) {
                int l = l(m);
                if (l == 9 || l == 17) {
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(gr9.g(obj, m & 1048575))) {
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                } else {
                    if (l != 27) {
                        if (l == 60 || l == 68) {
                            if (i(i9, i3, obj) && !o(i3).f(gr9.g(obj, m & 1048575))) {
                            }
                        } else if (l != 49) {
                            if (l == 50) {
                                gr9.g(obj, m & 1048575).getClass();
                                be4.c();
                                return false;
                            }
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) gr9.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        uq9 o = o(i3);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (o.f(list.get(i14))) {
                            }
                        }
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.uq9
    public final void g(Object obj, vn5 vn5Var) {
        int i2;
        mq9 mq9Var = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = mq9Var.a;
            if (i4 >= iArr.length) {
                mq9Var.g.getClass();
                cr9 cr9Var = ((vo9) obj).zzc;
                return;
            }
            int m = mq9Var.m(i4);
            int l = l(m);
            int i7 = iArr[i4];
            Unsafe unsafe = i;
            if (l <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i3;
                if (i9 != i6) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j = m & i3;
            switch (l) {
                case 0:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        ((go9) vn5Var.b).f(i7, Double.doubleToRawLongBits(gr9.c.k(obj, j)));
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 1:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        ((go9) vn5Var.b).d(i7, Float.floatToRawIntBits(gr9.c.p(obj, j)));
                        break;
                    }
                    break;
                case 2:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        ((go9) vn5Var.b).k(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        ((go9) vn5Var.b).k(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        go9 go9Var = (go9) vn5Var.b;
                        go9Var.j(i7 << 3);
                        if (i10 >= 0) {
                            go9Var.j(i10);
                            break;
                        } else {
                            go9Var.l(i10);
                            break;
                        }
                    }
                    break;
                case 5:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        ((go9) vn5Var.b).f(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        ((go9) vn5Var.b).d(i7, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        boolean x = gr9.c.x(obj, j);
                        go9 go9Var2 = (go9) vn5Var.b;
                        go9Var2.j(i7 << 3);
                        go9Var2.a(x ? (byte) 1 : (byte) 0);
                        break;
                    }
                    break;
                case 8:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((go9) vn5Var.b).h(i7, (String) object);
                            break;
                        } else {
                            ((go9) vn5Var.b).c(i7, (wn9) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        vn5Var.l(i7, unsafe.getObject(obj, j), mq9Var.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 10:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        ((go9) vn5Var.b).c(i7, (wn9) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        int i11 = unsafe.getInt(obj, j);
                        go9 go9Var3 = (go9) vn5Var.b;
                        go9Var3.j(i7 << 3);
                        go9Var3.j(i11);
                        break;
                    }
                    break;
                case 12:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        int i12 = unsafe.getInt(obj, j);
                        go9 go9Var4 = (go9) vn5Var.b;
                        go9Var4.j(i7 << 3);
                        if (i12 >= 0) {
                            go9Var4.j(i12);
                            break;
                        } else {
                            go9Var4.l(i12);
                            break;
                        }
                    }
                    break;
                case 13:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        ((go9) vn5Var.b).d(i7, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        ((go9) vn5Var.b).f(i7, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        int i13 = unsafe.getInt(obj, j);
                        int i14 = (i13 << 1) ^ (i13 >> 31);
                        go9 go9Var5 = (go9) vn5Var.b;
                        go9Var5.j(i7 << 3);
                        go9Var5.j(i14);
                        break;
                    }
                    break;
                case 16:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((go9) vn5Var.b).k(i7, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    if (mq9Var.v(obj, i4, i6, i5, i2)) {
                        vn5Var.k(i7, unsafe.getObject(obj, j), mq9Var.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    vq9.q(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    vq9.u(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case 20:
                    vq9.w(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case 21:
                    vq9.d(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case 22:
                    vq9.v(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case 23:
                    vq9.t(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    vq9.s(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    vq9.p(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    int i15 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = vq9.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        go9 go9Var6 = (go9) vn5Var.b;
                        if (list instanceof tp9) {
                            tp9 tp9Var = (tp9) list;
                            for (int i16 = 0; i16 < list.size(); i16++) {
                                Object b = tp9Var.b(i16);
                                if (b instanceof String) {
                                    go9Var6.h(i15, (String) b);
                                } else {
                                    go9Var6.c(i15, (wn9) b);
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < list.size(); i17++) {
                                go9Var6.h(i15, (String) list.get(i17));
                            }
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    int i18 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    uq9 o = mq9Var.o(i4);
                    Class cls2 = vq9.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i19 = 0; i19 < list2.size(); i19++) {
                            vn5Var.l(i18, list2.get(i19), o);
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                    int i20 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = vq9.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        vn5Var.getClass();
                        for (int i21 = 0; i21 < list3.size(); i21++) {
                            ((go9) vn5Var.b).c(i20, (wn9) list3.get(i21));
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    vq9.c(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case 30:
                    vq9.r(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case 31:
                    vq9.x(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case 32:
                    vq9.y(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                    vq9.a(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    vq9.b(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, false);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                    vq9.q(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                    vq9.u(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                    vq9.w(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                    vq9.d(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_DESTINATION /* 39 */:
                    vq9.v(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                    vq9.t(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                    vq9.s(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    vq9.p(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    vq9.c(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                    vq9.r(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                    vq9.x(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                    vq9.y(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                    vq9.a(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case 48:
                    vq9.b(iArr[i4], (List) unsafe.getObject(obj, j), vn5Var, true);
                    i4 += 3;
                    continue;
                    i3 = 1048575;
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    int i22 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    uq9 o2 = mq9Var.o(i4);
                    Class cls4 = vq9.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i23 = 0; i23 < list4.size(); i23++) {
                            vn5Var.k(i22, list4.get(i23), o2);
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    if (unsafe.getObject(obj, j) != null) {
                        mq9Var.b[(i4 / 3) << 1].getClass();
                        be4.c();
                        return;
                    } else {
                        i4 += 3;
                        continue;
                        i3 = 1048575;
                    }
                case 51:
                    if (mq9Var.i(i7, i4, obj)) {
                        ((go9) vn5Var.b).f(i7, Double.doubleToRawLongBits(((Double) gr9.g(obj, j)).doubleValue()));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 52:
                    if (mq9Var.i(i7, i4, obj)) {
                        ((go9) vn5Var.b).d(i7, Float.floatToRawIntBits(((Float) gr9.g(obj, j)).floatValue()));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 53:
                    if (mq9Var.i(i7, i4, obj)) {
                        ((go9) vn5Var.b).k(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 54:
                    if (mq9Var.i(i7, i4, obj)) {
                        ((go9) vn5Var.b).k(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 55:
                    if (mq9Var.i(i7, i4, obj)) {
                        int k = k(j, obj);
                        go9 go9Var7 = (go9) vn5Var.b;
                        go9Var7.j(i7 << 3);
                        if (k >= 0) {
                            go9Var7.j(k);
                        } else {
                            go9Var7.l(k);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 56:
                    if (mq9Var.i(i7, i4, obj)) {
                        ((go9) vn5Var.b).f(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 57:
                    if (mq9Var.i(i7, i4, obj)) {
                        ((go9) vn5Var.b).d(i7, k(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 58:
                    if (mq9Var.i(i7, i4, obj)) {
                        boolean booleanValue = ((Boolean) gr9.g(obj, j)).booleanValue();
                        go9 go9Var8 = (go9) vn5Var.b;
                        go9Var8.j(i7 << 3);
                        go9Var8.a(booleanValue ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 59:
                    if (mq9Var.i(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            ((go9) vn5Var.b).h(i7, (String) object2);
                        } else {
                            ((go9) vn5Var.b).c(i7, (wn9) object2);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 60:
                    if (mq9Var.i(i7, i4, obj)) {
                        vn5Var.l(i7, unsafe.getObject(obj, j), mq9Var.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 61:
                    if (mq9Var.i(i7, i4, obj)) {
                        ((go9) vn5Var.b).c(i7, (wn9) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 62:
                    if (mq9Var.i(i7, i4, obj)) {
                        int k2 = k(j, obj);
                        go9 go9Var9 = (go9) vn5Var.b;
                        go9Var9.j(i7 << 3);
                        go9Var9.j(k2);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 63:
                    if (mq9Var.i(i7, i4, obj)) {
                        int k3 = k(j, obj);
                        go9 go9Var10 = (go9) vn5Var.b;
                        go9Var10.j(i7 << 3);
                        if (k3 >= 0) {
                            go9Var10.j(k3);
                        } else {
                            go9Var10.l(k3);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 64:
                    if (mq9Var.i(i7, i4, obj)) {
                        ((go9) vn5Var.b).d(i7, k(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 65:
                    if (mq9Var.i(i7, i4, obj)) {
                        ((go9) vn5Var.b).f(i7, n(j, obj));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 66:
                    if (mq9Var.i(i7, i4, obj)) {
                        int k4 = k(j, obj);
                        int i24 = (k4 << 1) ^ (k4 >> 31);
                        go9 go9Var11 = (go9) vn5Var.b;
                        go9Var11.j(i7 << 3);
                        go9Var11.j(i24);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 67:
                    if (mq9Var.i(i7, i4, obj)) {
                        long n = n(j, obj);
                        ((go9) vn5Var.b).k(i7, (n << 1) ^ (n >> 63));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                case 68:
                    if (mq9Var.i(i7, i4, obj)) {
                        vn5Var.k(i7, unsafe.getObject(obj, j), mq9Var.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                default:
                    i4 += 3;
                    i3 = 1048575;
            }
            mq9Var = this;
            i4 += 3;
            i3 = 1048575;
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        return gr9.e(obj, (long) (this.a[i3 + 2] & 1048575)) == i2;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final uq9 o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        uq9 uq9Var = (uq9) objArr[i3];
        if (uq9Var != null) {
            return uq9Var;
        }
        uq9 a = rq9.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = a;
        return a;
    }

    public final void q(int i2, Object obj, Object obj2) {
        if (u(i2, obj2)) {
            long m = m(i2) & 1048575;
            Unsafe unsafe = i;
            Object object = unsafe.getObject(obj2, m);
            if (object == null) {
                f67.f(this.a[i2], obj2);
                return;
            }
            uq9 o = o(i2);
            if (!u(i2, obj)) {
                if (h(object)) {
                    vo9 zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                } else {
                    unsafe.putObject(obj, m, object);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                vo9 zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
        }
    }

    public final void r(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (i(i3, i2, obj2)) {
            long m = m(i2) & 1048575;
            Unsafe unsafe = i;
            Object object = unsafe.getObject(obj2, m);
            if (object == null) {
                f67.f(iArr[i2], obj2);
                return;
            }
            uq9 o = o(i2);
            if (!i(i3, i2, obj)) {
                if (h(object)) {
                    vo9 zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                } else {
                    unsafe.putObject(obj, m, object);
                }
                gr9.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                vo9 zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
        }
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        gr9.h(obj, j, gr9.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(vo9 vo9Var, vo9 vo9Var2, int i2) {
        return u(i2, vo9Var) == u(i2, vo9Var2);
    }

    public final boolean u(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = i3 & 1048575;
        if (j != 1048575) {
            return (gr9.e(obj, j) & (1 << (i3 >>> 20))) != 0;
        }
        int m = m(i2);
        long j2 = 1048575 & m;
        switch (l(m)) {
            case 0:
                if (Double.doubleToRawLongBits(gr9.c.k(obj, j2)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(gr9.c.p(obj, j2)) != 0) {
                }
                break;
            case 2:
                if (gr9.f(obj, j2) != 0) {
                }
                break;
            case 3:
                if (gr9.f(obj, j2) != 0) {
                }
                break;
            case 4:
                if (gr9.e(obj, j2) != 0) {
                }
                break;
            case 5:
                if (gr9.f(obj, j2) != 0) {
                }
                break;
            case 6:
                if (gr9.e(obj, j2) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object g = gr9.g(obj, j2);
                if (!(g instanceof String)) {
                    if (!(g instanceof wn9)) {
                        eu4.f();
                        break;
                    } else if (!wn9.c.equals(g)) {
                    }
                } else if (!((String) g).isEmpty()) {
                }
                break;
            case 9:
                if (gr9.g(obj, j2) != null) {
                }
                break;
            case 10:
                if (!wn9.c.equals(gr9.g(obj, j2))) {
                }
                break;
            case 11:
                if (gr9.e(obj, j2) != 0) {
                }
                break;
            case 12:
                if (gr9.e(obj, j2) != 0) {
                }
                break;
            case 13:
                if (gr9.e(obj, j2) != 0) {
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                if (gr9.f(obj, j2) != 0) {
                }
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                if (gr9.e(obj, j2) != 0) {
                }
                break;
            case 16:
                if (gr9.f(obj, j2) != 0) {
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                if (gr9.g(obj, j2) != null) {
                }
                break;
            default:
                eu4.f();
                break;
        }
        return false;
    }

    public final boolean v(Object obj, int i2, int i3, int i4, int i5) {
        return i3 == 1048575 ? u(i2, obj) : (i4 & i5) != 0;
    }

    @Override // defpackage.uq9
    public final vo9 zzc() {
        return (vo9) ((vo9) this.c).h(4, null);
    }
}
