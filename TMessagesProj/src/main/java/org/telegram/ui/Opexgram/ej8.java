package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

public final class ej8 implements uk8 {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final k18 e;
    public final int[] f;
    public final int g;
    public final int h;
    public final cp9 i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new n1((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public ej8(int[] iArr, Object[] objArr, int i, int i2, k18 k18Var, int[] iArr2, int i3, int i4, cp9 cp9Var, b99 b99Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = cp9Var;
        this.e = k18Var;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof wb8) {
            return ((wb8) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) hp8.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) hp8.g(obj, j2)).longValue();
    }

    public static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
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
            throw new RuntimeException(s.toString(), e);
        }
    }

    @Override // uk8
    public final void a(Object obj, byte[] bArr, int i, int i2, j87 j87Var) {
        o(obj, bArr, i, i2, 0, j87Var);
    }

    @Override // uk8
    public final boolean b(wb8 wb8Var, wb8 wb8Var2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(wb8Var, wb8Var2, i)) {
                            break;
                        } else {
                            es6 es6Var = hp8.c;
                            if (Double.doubleToLongBits(es6Var.k(wb8Var, j2)) != Double.doubleToLongBits(es6Var.k(wb8Var2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(wb8Var, wb8Var2, i)) {
                            break;
                        } else {
                            es6 es6Var2 = hp8.c;
                            if (Float.floatToIntBits(es6Var2.p(wb8Var, j2)) != Float.floatToIntBits(es6Var2.p(wb8Var2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(wb8Var, wb8Var2, i) && hp8.f(wb8Var, j2) == hp8.f(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(wb8Var, wb8Var2, i) && hp8.f(wb8Var, j2) == hp8.f(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(wb8Var, wb8Var2, i) && hp8.e(wb8Var, j2) == hp8.e(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(wb8Var, wb8Var2, i) && hp8.f(wb8Var, j2) == hp8.f(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(wb8Var, wb8Var2, i) && hp8.e(wb8Var, j2) == hp8.e(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(wb8Var, wb8Var2, i)) {
                            break;
                        } else {
                            es6 es6Var3 = hp8.c;
                            if (es6Var3.x(wb8Var, j2) != es6Var3.x(wb8Var2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(wb8Var, wb8Var2, i) && il8.e(hp8.g(wb8Var, j2), hp8.g(wb8Var2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(wb8Var, wb8Var2, i) && il8.e(hp8.g(wb8Var, j2), hp8.g(wb8Var2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(wb8Var, wb8Var2, i) && il8.e(hp8.g(wb8Var, j2), hp8.g(wb8Var2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(wb8Var, wb8Var2, i) && hp8.e(wb8Var, j2) == hp8.e(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(wb8Var, wb8Var2, i) && hp8.e(wb8Var, j2) == hp8.e(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(wb8Var, wb8Var2, i) && hp8.e(wb8Var, j2) == hp8.e(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        if (j(wb8Var, wb8Var2, i) && hp8.f(wb8Var, j2) == hp8.f(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        if (j(wb8Var, wb8Var2, i) && hp8.e(wb8Var, j2) == hp8.e(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(wb8Var, wb8Var2, i) && hp8.f(wb8Var, j2) == hp8.f(wb8Var2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        if (j(wb8Var, wb8Var2, i) && il8.e(hp8.g(wb8Var, j2), hp8.g(wb8Var2, j2))) {
                            continue;
                            i += 3;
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
                        e = il8.e(hp8.g(wb8Var, j2), hp8.g(wb8Var2, j2));
                        break;
                    case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                        e = il8.e(hp8.g(wb8Var, j2), hp8.g(wb8Var2, j2));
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
                        long j3 = iArr[i + 2] & 1048575;
                        if (hp8.e(wb8Var, j3) == hp8.e(wb8Var2, j3) && il8.e(hp8.g(wb8Var, j2), hp8.g(wb8Var2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        i += 3;
                }
                if (e) {
                    i += 3;
                }
            } else if (wb8Var.zzc.equals(wb8Var2.zzc)) {
                return true;
            }
        }
        return false;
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
    @Override // uk8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(wb8 wb8Var) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                return wb8Var.zzc.hashCode() + (i6 * 53);
            }
            int s = s(i5);
            int i7 = 1048575 & s;
            int r = r(s);
            int i8 = iArr[i5];
            long j2 = i7;
            int i9 = 1237;
            int i10 = 37;
            switch (r) {
                case 0:
                    i = i6 * 53;
                    doubleToLongBits = Double.doubleToLongBits(hp8.c.k(wb8Var, j2));
                    Charset charset = bd8.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    floatToIntBits = Float.floatToIntBits(hp8.c.p(wb8Var, j2));
                    i6 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    doubleToLongBits = hp8.f(wb8Var, j2);
                    Charset charset2 = bd8.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    doubleToLongBits = hp8.f(wb8Var, j2);
                    Charset charset3 = bd8.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    floatToIntBits = hp8.e(wb8Var, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    doubleToLongBits = hp8.f(wb8Var, j2);
                    Charset charset4 = bd8.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    floatToIntBits = hp8.e(wb8Var, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean x = hp8.c.x(wb8Var, j2);
                    Charset charset5 = bd8.a;
                    break;
                case 8:
                    i2 = i6 * 53;
                    floatToIntBits = ((String) hp8.g(wb8Var, j2)).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object g = hp8.g(wb8Var, j2);
                    if (g != null) {
                        i10 = g.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 10:
                    i2 = i6 * 53;
                    floatToIntBits = hp8.g(wb8Var, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    floatToIntBits = hp8.e(wb8Var, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    floatToIntBits = hp8.e(wb8Var, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    floatToIntBits = hp8.e(wb8Var, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    i = i6 * 53;
                    doubleToLongBits = hp8.f(wb8Var, j2);
                    Charset charset6 = bd8.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    i2 = i6 * 53;
                    floatToIntBits = hp8.e(wb8Var, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    doubleToLongBits = hp8.f(wb8Var, j2);
                    Charset charset7 = bd8.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    i4 = i6 * 53;
                    Object g2 = hp8.g(wb8Var, j2);
                    if (g2 != null) {
                        i10 = g2.hashCode();
                    }
                    i6 = i4 + i10;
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
                    i2 = i6 * 53;
                    floatToIntBits = hp8.g(wb8Var, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    i2 = i6 * 53;
                    floatToIntBits = hp8.g(wb8Var, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 51:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) hp8.g(wb8Var, j2)).doubleValue());
                        Charset charset8 = bd8.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 52:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) hp8.g(wb8Var, j2)).floatValue());
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 53:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, wb8Var);
                        Charset charset9 = bd8.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 54:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, wb8Var);
                        Charset charset10 = bd8.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 55:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, wb8Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 56:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, wb8Var);
                        Charset charset11 = bd8.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 57:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, wb8Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 58:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i3 = i6 * 53;
                        boolean booleanValue = ((Boolean) hp8.g(wb8Var, j2)).booleanValue();
                        Charset charset12 = bd8.a;
                        break;
                    }
                case 59:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ((String) hp8.g(wb8Var, j2)).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 60:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = hp8.g(wb8Var, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 61:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = hp8.g(wb8Var, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 62:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, wb8Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 63:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, wb8Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 64:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, wb8Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 65:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, wb8Var);
                        Charset charset13 = bd8.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 66:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, wb8Var);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 67:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, wb8Var);
                        Charset charset14 = bd8.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 68:
                    if (!n(i8, i5, wb8Var)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = hp8.g(wb8Var, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
            }
            i5 += 3;
        }
    }

    @Override // uk8
    public final boolean d(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.g) {
            int i7 = this.f[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int s = s(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = k.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & s) == 0 || l(obj, i2, i, i3, i11)) {
                int r = r(s);
                if (r == 9 || r == 17) {
                    if (l(obj, i2, i, i3, i11) && !v(i2).d(hp8.g(obj, s & 1048575))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (r != 27) {
                        if (r == 60 || r == 68) {
                            if (n(i8, i2, obj) && !v(i2).d(hp8.g(obj, s & 1048575))) {
                            }
                        } else if (r != 49) {
                            if (r == 50 && !((kh8) hp8.g(obj, s & 1048575)).isEmpty()) {
                                w(i2).getClass();
                                be4.c();
                                return false;
                            }
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) hp8.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        uk8 v = v(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (v.d(list.get(i13))) {
                            }
                        }
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override // uk8
    public final void e(Object obj, k95 k95Var) {
        Exception e = null;
        int i;
        int i2;
        ej8 ej8Var = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = ej8Var.a;
            if (i4 >= iArr.length) {
                ((wb8) obj).zzc.d(k95Var);
                return;
            }
            int s = ej8Var.s(i4);
            int r = r(s);
            int i7 = iArr[i4];
            Unsafe unsafe = k;
            if (r <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i3;
                if (i9 != i6) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j2 = s & i3;
            switch (r) {
                case 0:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).h(i7, Double.doubleToRawLongBits(hp8.c.k(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).f(i7, Float.floatToRawIntBits(hp8.c.p(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        byte x = hp8.c.x(obj, j2);
                        v58 v58Var = (v58) k95Var.b;
                        v58Var.o(i7 << 3);
                        int i10 = v58Var.d;
                        try {
                            int i11 = i10 + 1;
                            try {
                                v58Var.b[i10] = x;
                                v58Var.d = i11;
                                break;
                            } catch (IndexOutOfBoundsException e$1) {{
                                e = e$1;
                                i10 = i11;
                                throw new iv0(i10, v58Var.c, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            e = e2;
                        }
                    } else {
                        continue;
                    }
                case 8:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            ((v58) k95Var.b).l(i7, (String) object);
                            break;
                        } else {
                            ((v58) k95Var.b).e(i7, (s48) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        k95Var.C(i7, unsafe.getObject(obj, j2), ej8Var.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).e(i7, (s48) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).n(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        ((v58) k95Var.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        int i12 = unsafe.getInt(obj, j2);
                        ((v58) k95Var.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((v58) k95Var.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    if (ej8Var.l(obj, i4, i6, i5, i)) {
                        k95Var.B(i7, unsafe.getObject(obj, j2), ej8Var.v(i4));
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    il8.q(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    il8.u(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case 20:
                    il8.w(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case 21:
                    il8.d(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case 22:
                    il8.v(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case 23:
                    il8.t(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    il8.s(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    il8.p(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    int i13 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j2);
                    cp9 cp9Var = il8.a;
                    if (list != null && !list.isEmpty()) {
                        v58 v58Var2 = (v58) k95Var.b;
                        if (list instanceof af8) {
                            af8 af8Var = (af8) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object zza = af8Var.zza();
                                if (zza instanceof String) {
                                    v58Var2.l(i13, (String) zza);
                                } else {
                                    v58Var2.e(i13, (s48) zza);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                v58Var2.l(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    }
                    break;
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    int i16 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    uk8 v = ej8Var.v(i4);
                    cp9 cp9Var2 = il8.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            k95Var.C(i16, list2.get(i17), v);
                        }
                        break;
                    }
                    break;
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                    int i18 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    cp9 cp9Var3 = il8.a;
                    if (list3 != null && !list3.isEmpty()) {
                        k95Var.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((v58) k95Var.b).e(i18, (s48) list3.get(i19));
                        }
                        break;
                    }
                    break;
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    il8.c(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case 30:
                    il8.r(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case 31:
                    il8.x(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case 32:
                    il8.y(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                    il8.a(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    il8.b(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, false);
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                    il8.q(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                    il8.u(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                    il8.w(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                    il8.d(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_DESTINATION /* 39 */:
                    il8.v(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                    il8.t(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                    il8.s(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    il8.p(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    il8.c(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                    il8.r(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                    il8.x(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                    il8.y(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                    il8.a(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case 48:
                    il8.b(iArr[i4], (List) unsafe.getObject(obj, j2), k95Var, true);
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    int i20 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    uk8 v2 = ej8Var.v(i4);
                    cp9 cp9Var4 = il8.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            k95Var.B(i20, list4.get(i21), v2);
                        }
                        break;
                    }
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    if (unsafe.getObject(obj, j2) != null) {
                        ej8Var.w(i4).getClass();
                        be4.c();
                        return;
                    }
                    break;
                case 51:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).h(i7, Double.doubleToRawLongBits(((Double) hp8.g(obj, j2)).doubleValue()));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).f(i7, Float.floatToRawIntBits(((Float) hp8.g(obj, j2)).floatValue()));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (ej8Var.n(i7, i4, obj)) {
                        byte booleanValue = ((Boolean) hp8.g(obj, j2)).booleanValue();
                        v58 v58Var3 = (v58) k95Var.b;
                        v58Var3.o(i7 << 3);
                        int i22 = v58Var3.d;
                        try {
                            i2 = i22 + 1;
                        } catch (IndexOutOfBoundsException e3) {
                            e = e3;
                        }
                        try {
                            v58Var3.b[i22] = booleanValue;
                            v58Var3.d = i2;
                            break;
                        } catch (IndexOutOfBoundsException e4) {
                            e = e4;
                            i22 = i2;
                            throw new iv0(i22, v58Var3.c, 1, e);
                        }
                    } else {
                        continue;
                    }
                case 59:
                    if (ej8Var.n(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof String) {
                            ((v58) k95Var.b).l(i7, (String) object2);
                            break;
                        } else {
                            ((v58) k95Var.b).e(i7, (s48) object2);
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (ej8Var.n(i7, i4, obj)) {
                        k95Var.C(i7, unsafe.getObject(obj, j2), ej8Var.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).e(i7, (s48) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).n(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (ej8Var.n(i7, i4, obj)) {
                        ((v58) k95Var.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (ej8Var.n(i7, i4, obj)) {
                        int p = p(j2, obj);
                        ((v58) k95Var.b).n(i7, (p << 1) ^ (p >> 31));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (ej8Var.n(i7, i4, obj)) {
                        long t = t(j2, obj);
                        ((v58) k95Var.b).p(i7, (t << 1) ^ (t >> 63));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (ej8Var.n(i7, i4, obj)) {
                        k95Var.B(i7, unsafe.getObject(obj, j2), ej8Var.v(i4));
                        break;
                    } else {
                        break;
                    }
            }
            i4 += 3;
            i3 = 1048575;
            ej8Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:275:0x0575, code lost:

        if (r0.l(r1, r2, r3, r4, r5) != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x062d, code lost:

        r8 = s47.d(r11 << 3, 8, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x057d, code lost:

        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x067d, code lost:

        r8 = s47.d(r11 << 3, 4, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0624, code lost:

        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x062b, code lost:

        if (r0.l(r1, r2, r3, r4, r5) != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x067b, code lost:

        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    @Override // uk8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(wb8 wb8Var) {
        int i;
        int b;
        int c;
        int b2;
        int j2;
        int b3;
        int b4;
        int b5;
        int i2;
        int i3;
        int b6;
        int size;
        int n;
        int b7;
        int b8;
        int size2;
        int b9;
        int i4;
        int b10;
        int c2;
        int b11;
        int j3;
        ej8 ej8Var = this;
        wb8 wb8Var2 = wb8Var;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = ej8Var.a;
            if (i7 >= iArr.length) {
                return wb8Var2.zzc.a() + i9;
            }
            int s = ej8Var.s(i7);
            int r = r(s);
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i5;
            Unsafe unsafe = k;
            if (r <= 17) {
                if (i12 != i6) {
                    i8 = i12 == i5 ? 0 : unsafe.getInt(wb8Var2, i12);
                    i6 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i13 = s & i5;
            if (r >= w88.b.a) {
                byte b12 = w88.c.a;
            }
            long j4 = i13;
            switch (r) {
                case 0:
                    if (!ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    i9 = s47.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 1:
                    break;
                case 2:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        long j5 = unsafe.getLong(wb8Var2, j4);
                        b = v58.b(i10 << 3);
                        c = v58.c(j5);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 3:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        long j6 = unsafe.getLong(wb8Var2, j4);
                        b = v58.b(i10 << 3);
                        c = v58.c(j6);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 4:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        long j7 = unsafe.getInt(wb8Var2, j4);
                        b = v58.b(i10 << 3);
                        c = v58.c(j7);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        i9 = s47.d(i10 << 3, 1, i9);
                    }
                    wb8Var2 = wb8Var;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 8:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(wb8Var2, j4);
                        if (object instanceof s48) {
                            b2 = v58.b(i14);
                            j2 = ((s48) object).j();
                            i9 = s47.e(j2, j2, b2, i9);
                        } else {
                            i9 += v58.a((String) object) + v58.b(i14);
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 9:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        Object object2 = unsafe.getObject(wb8Var2, j4);
                        uk8 v = ej8Var.v(i7);
                        cp9 cp9Var = il8.a;
                        b3 = v58.b(i10 << 3);
                        b4 = ((k18) object2).b(v);
                        i9 = s47.e(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 10:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        s48 s48Var = (s48) unsafe.getObject(wb8Var2, j4);
                        b2 = v58.b(i10 << 3);
                        j2 = s48Var.j();
                        i9 = s47.e(j2, j2, b2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 11:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        i9 = s47.d(unsafe.getInt(wb8Var2, j4), v58.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 12:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        long j8 = unsafe.getInt(wb8Var2, j4);
                        b = v58.b(i10 << 3);
                        c = v58.c(j8);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 13:
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        int i15 = unsafe.getInt(wb8Var2, j4);
                        b5 = v58.b(i10 << 3);
                        i2 = (i15 << 1) ^ (i15 >> 31);
                        i9 = s47.d(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 16:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        long j9 = unsafe.getLong(wb8Var2, j4);
                        b = v58.b(i10 << 3);
                        c = v58.c((j9 << 1) ^ (j9 >> 63));
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    if (ej8Var.l(wb8Var2, i7, i6, i8, i)) {
                        i3 = v58.r(i10, (k18) unsafe.getObject(wb8Var2, j4), ej8Var.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    i3 = il8.h(i10, (List) unsafe.getObject(wb8Var2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    i3 = il8.g(i10, (List) unsafe.getObject(wb8Var2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 20:
                    List list = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var2 = il8.a;
                    if (list.size() != 0) {
                        b6 = (v58.b(i10 << 3) * list.size()) + il8.j(list);
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 21:
                    List list2 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var3 = il8.a;
                    size = list2.size();
                    if (size != 0) {
                        n = il8.n(list2);
                        b7 = v58.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 22:
                    List list3 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var4 = il8.a;
                    size = list3.size();
                    if (size != 0) {
                        n = il8.i(list3);
                        b7 = v58.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 23:
                    i3 = il8.h(i10, (List) unsafe.getObject(wb8Var2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    i3 = il8.g(i10, (List) unsafe.getObject(wb8Var2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    List list4 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var5 = il8.a;
                    int size3 = list4.size();
                    i9 += size3 == 0 ? 0 : (v58.b(i10 << 3) + 1) * size3;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    List list5 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var6 = il8.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        b6 = v58.b(i10 << 3) * size4;
                        if (list5 instanceof af8) {
                            af8 af8Var = (af8) list5;
                            for (int i16 = 0; i16 < size4; i16++) {
                                Object zza = af8Var.zza();
                                if (zza instanceof s48) {
                                    int j10 = ((s48) zza).j();
                                    b6 = s47.d(j10, j10, b6);
                                } else {
                                    b6 = v58.a((String) zza) + b6;
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object obj = list5.get(i17);
                                if (obj instanceof s48) {
                                    int j11 = ((s48) obj).j();
                                    b6 = s47.d(j11, j11, b6);
                                } else {
                                    b6 = v58.a((String) obj) + b6;
                                }
                            }
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    List list6 = (List) unsafe.getObject(wb8Var2, j4);
                    uk8 v2 = ej8Var.v(i7);
                    cp9 cp9Var7 = il8.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        b8 = 0;
                    } else {
                        b8 = v58.b(i10 << 3) * size5;
                        for (int i18 = 0; i18 < size5; i18++) {
                            int b13 = ((k18) list6.get(i18)).b(v2);
                            b8 = s47.d(b13, b13, b8);
                        }
                    }
                    i9 += b8;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                    List list7 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var8 = il8.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        b6 = v58.b(i10 << 3) * size6;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int j12 = ((s48) list7.get(i19)).j();
                            b6 = s47.d(j12, j12, b6);
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                    List list8 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var9 = il8.a;
                    size = list8.size();
                    if (size != 0) {
                        n = il8.m(list8);
                        b7 = v58.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 30:
                    List list9 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var10 = il8.a;
                    size = list9.size();
                    if (size != 0) {
                        n = il8.f(list9);
                        b7 = v58.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 31:
                    i3 = il8.g(i10, (List) unsafe.getObject(wb8Var2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 32:
                    i3 = il8.h(i10, (List) unsafe.getObject(wb8Var2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                    List list10 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var11 = il8.a;
                    size = list10.size();
                    if (size != 0) {
                        n = il8.k(list10);
                        b7 = v58.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    List list11 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var12 = il8.a;
                    size = list11.size();
                    if (size != 0) {
                        n = il8.l(list11);
                        b7 = v58.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                    List list12 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var13 = il8.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_STRAIGHT /* 36 */:
                    List list13 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var14 = il8.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                    size2 = il8.j((List) unsafe.getObject(wb8Var2, j4));
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                    size2 = il8.n((List) unsafe.getObject(wb8Var2, j4));
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_DESTINATION /* 39 */:
                    size2 = il8.i((List) unsafe.getObject(wb8Var2, j4));
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                    List list14 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var15 = il8.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                    List list15 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var16 = il8.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                    List list16 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var17 = il8.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                    size2 = il8.m((List) unsafe.getObject(wb8Var2, j4));
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                    size2 = il8.f((List) unsafe.getObject(wb8Var2, j4));
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                    List list17 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var18 = il8.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                    List list18 = (List) unsafe.getObject(wb8Var2, j4);
                    cp9 cp9Var19 = il8.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                    size2 = il8.k((List) unsafe.getObject(wb8Var2, j4));
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 48:
                    size2 = il8.l((List) unsafe.getObject(wb8Var2, j4));
                    if (size2 > 0) {
                        b9 = v58.b(i10 << 3);
                        i9 = s47.e(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                    List list19 = (List) unsafe.getObject(wb8Var2, j4);
                    uk8 v3 = ej8Var.v(i7);
                    cp9 cp9Var20 = il8.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i20 = 0; i20 < size7; i20++) {
                            i4 += v58.r(i10, (k18) list19.get(i20), v3);
                        }
                    }
                    i9 += i4;
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    kh8 kh8Var = (kh8) unsafe.getObject(wb8Var2, j4);
                    if (ej8Var.w(i7) != null) {
                        be4.c();
                        return 0;
                    }
                    if (kh8Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = kh8Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 51:
                    if (!ej8Var.n(i10, i7, wb8Var2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    i9 = s47.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 52:
                    if (!ej8Var.n(i10, i7, wb8Var2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    i9 = s47.d(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 53:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        long t = t(j4, wb8Var2);
                        b10 = v58.b(i10 << 3);
                        c2 = v58.c(t);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 54:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        long t2 = t(j4, wb8Var2);
                        b10 = v58.b(i10 << 3);
                        c2 = v58.c(t2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 55:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        long p = p(j4, wb8Var2);
                        b10 = v58.b(i10 << 3);
                        c2 = v58.c(p);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 56:
                    if (!ej8Var.n(i10, i7, wb8Var2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    i9 = s47.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 57:
                    if (!ej8Var.n(i10, i7, wb8Var2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    i9 = s47.d(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 58:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        i9 = s47.d(i10 << 3, 1, i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 59:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        int i21 = i10 << 3;
                        Object object3 = unsafe.getObject(wb8Var2, j4);
                        if (object3 instanceof s48) {
                            b11 = v58.b(i21);
                            j3 = ((s48) object3).j();
                            i9 = s47.e(j3, j3, b11, i9);
                            i7 += 3;
                            i5 = 1048575;
                            ej8Var = this;
                        } else {
                            i3 = v58.a((String) object3) + v58.b(i21);
                            i9 += i3;
                            i7 += 3;
                            i5 = 1048575;
                            ej8Var = this;
                        }
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 60:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        Object object4 = unsafe.getObject(wb8Var2, j4);
                        uk8 v4 = ej8Var.v(i7);
                        cp9 cp9Var21 = il8.a;
                        b3 = v58.b(i10 << 3);
                        b4 = ((k18) object4).b(v4);
                        i9 = s47.e(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 61:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        s48 s48Var2 = (s48) unsafe.getObject(wb8Var2, j4);
                        b11 = v58.b(i10 << 3);
                        j3 = s48Var2.j();
                        i9 = s47.e(j3, j3, b11, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 62:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        i2 = p(j4, wb8Var2);
                        b5 = v58.b(i10 << 3);
                        i9 = s47.d(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 63:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        long p2 = p(j4, wb8Var2);
                        b10 = v58.b(i10 << 3);
                        c2 = v58.c(p2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 64:
                    if (!ej8Var.n(i10, i7, wb8Var2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    i9 = s47.d(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 65:
                    if (!ej8Var.n(i10, i7, wb8Var2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                    i9 = s47.d(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 66:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        int p3 = p(j4, wb8Var2);
                        i9 = s47.d((p3 << 1) ^ (p3 >> 31), v58.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
                case 67:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        long t3 = t(j4, wb8Var2);
                        b10 = v58.b(i10 << 3);
                        c2 = v58.c((t3 << 1) ^ (t3 >> 63));
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                case 68:
                    if (ej8Var.n(i10, i7, wb8Var2)) {
                        i3 = v58.r(i10, (k18) unsafe.getObject(wb8Var2, j4), ej8Var.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ej8Var = this;
                    }
                default:
                    i7 += 3;
                    i5 = 1048575;
                    ej8Var = this;
            }
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        if (k(i, obj2)) {
            long s = s(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, s);
            if (object == null) {
                f67.f(this.a[i], obj2);
                return;
            }
            uk8 v = v(i);
            if (!k(i, obj)) {
                if (m(object)) {
                    wb8 zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                } else {
                    unsafe.putObject(obj, s, object);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                wb8 zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
        }
    }

    public final void h(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (n(i2, i, obj2)) {
            long s = s(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, s);
            if (object == null) {
                f67.f(iArr[i], obj2);
                return;
            }
            uk8 v = v(i);
            if (!n(i2, i, obj)) {
                if (m(object)) {
                    wb8 zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                } else {
                    unsafe.putObject(obj, s, object);
                }
                hp8.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                wb8 zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
        }
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        hp8.h(obj, j2, hp8.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(wb8 wb8Var, wb8 wb8Var2, int i) {
        return k(i, wb8Var) == k(i, wb8Var2);
    }

    public final boolean k(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            return (hp8.e(obj, j2) & (1 << (i2 >>> 20))) != 0;
        }
        int s = s(i);
        long j3 = 1048575 & s;
        switch (r(s)) {
            case 0:
                if (Double.doubleToRawLongBits(hp8.c.k(obj, j3)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(hp8.c.p(obj, j3)) != 0) {
                }
                break;
            case 2:
                if (hp8.f(obj, j3) != 0) {
                }
                break;
            case 3:
                if (hp8.f(obj, j3) != 0) {
                }
                break;
            case 4:
                if (hp8.e(obj, j3) != 0) {
                }
                break;
            case 5:
                if (hp8.f(obj, j3) != 0) {
                }
                break;
            case 6:
                if (hp8.e(obj, j3) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object g = hp8.g(obj, j3);
                if (!(g instanceof String)) {
                    if (!(g instanceof s48)) {
                        eu4.f();
                        break;
                    } else if (!s48.c.equals(g)) {
                    }
                } else if (!((String) g).isEmpty()) {
                }
                break;
            case 9:
                if (hp8.g(obj, j3) != null) {
                }
                break;
            case 10:
                if (!s48.c.equals(hp8.g(obj, j3))) {
                }
                break;
            case 11:
                if (hp8.e(obj, j3) != 0) {
                }
                break;
            case 12:
                if (hp8.e(obj, j3) != 0) {
                }
                break;
            case 13:
                if (hp8.e(obj, j3) != 0) {
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                if (hp8.f(obj, j3) != 0) {
                }
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                if (hp8.e(obj, j3) != 0) {
                }
                break;
            case 16:
                if (hp8.f(obj, j3) != 0) {
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                if (hp8.g(obj, j3) != null) {
                }
                break;
            default:
                eu4.f();
                break;
        }
        return false;
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? k(i, obj) : (i3 & i4) != 0;
    }

    public final boolean n(int i, int i2, Object obj) {
        return hp8.e(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:529:0x030f, code lost:

        f67.n("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x0314, code lost:

        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0d6b, code lost:

        if (r2 == 1048575) goto L549;
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0376, code lost:

        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0d6d, code lost:

        r10.putInt(r8, r2, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x02bb, code lost:

        f67.n("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x02c0, code lost:

        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0d71, code lost:

        r3 = r37.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0d77, code lost:

        if (r3 >= r37.h) goto L683;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0d79, code lost:

        r4 = r37.f[r3];
        r6 = r30[r4];
        r6 = hp8.g(r8, s(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0d8d, code lost:

        if (r6 == null) goto L684;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0d93, code lost:

        if (u(r4) != null) goto L682;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0d98, code lost:

        r6 = (kh8) r6;
        w(r4).getClass();
        be4.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0da6, code lost:

        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0d95, code lost:

        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0dab, code lost:

        if (r0 != 0) goto L564;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0dad, code lost:

        if (r1 == r5) goto L566;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0daf, code lost:

        f67.n("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0db2, code lost:

        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0db7, code lost:

        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0db3, code lost:

        if (r1 > r5) goto L567;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0db5, code lost:

        if (r14 != r0) goto L567;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0db8, code lost:

        f67.n("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0dbb, code lost:

        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0d12 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0d20 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x09c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x09d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0275  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o(Object obj, byte[] bArr, int i, int i2, int i3, j87 j87Var) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        Object obj2;
        int i5;
        int q;
        int i6;
        int i7;
        co8 co8Var;
        j87 j87Var2;
        int i8;
        byte[] bArr2;
        int i9;
        int i10;
        int i11;
        int i12;
        byte[] bArr3;
        j87 j87Var3;
        int i13;
        int i14;
        int i15;
        int i16;
        Unsafe unsafe2;
        j87 j87Var4;
        Object obj3;
        Unsafe unsafe3;
        int i17;
        byte[] bArr4;
        j87 j87Var5;
        Object obj4;
        Unsafe unsafe4;
        int i18;
        int i19;
        int a;
        int f;
        int i20;
        int i21;
        int i22;
        int i23;
        kh8 kh8Var;
        int i24;
        int i25;
        int i26;
        int i27;
        byte[] bArr5;
        j87 j87Var6;
        int i28;
        int a2;
        int f2;
        int i29;
        int i30;
        int i31;
        int d;
        int f3;
        int f4;
        int h;
        uc8 uc8Var;
        int i32;
        int i33;
        q08 q08Var;
        int i34;
        ej8 ej8Var = this;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        int i35 = i2;
        j87 j87Var7 = j87Var;
        if (!m(obj5)) {
            bq2.j("Mutating immutable message: ".concat(String.valueOf(obj5)));
            return 0;
        }
        int i36 = i;
        int i37 = -1;
        int i38 = 0;
        int i39 = 1048575;
        int i40 = 0;
        int i41 = 0;
        while (true) {
            int[] iArr2 = ej8Var.a;
            Unsafe unsafe5 = k;
            if (i36 < i35) {
                int i42 = i36 + 1;
                int i43 = bArr6[i36];
                if (i43 < 0) {
                    i42 = g79.g(i43, bArr6, i42, j87Var7);
                    i43 = j87Var7.a;
                }
                int i44 = i42;
                i41 = i43;
                int i45 = i41 >>> 3;
                int i46 = ej8Var.d;
                int i47 = ej8Var.c;
                if (i45 > i37) {
                    q = (i45 < i47 || i45 > i46) ? -1 : ej8Var.q(i45, i38 / 3);
                } else {
                    q = (i45 < i47 || i45 > i46) ? -1 : ej8Var.q(i45, 0);
                }
                co8 co8Var2 = co8.f;
                if (q == -1) {
                    i4 = i3;
                    i6 = i39;
                    i7 = i40;
                    unsafe = unsafe5;
                    co8Var = co8Var2;
                    iArr = iArr2;
                    i38 = 0;
                    j87Var2 = j87Var;
                    i8 = i45;
                    obj2 = obj5;
                    bArr2 = bArr6;
                    i9 = i44;
                    i10 = i41;
                } else {
                    int i48 = i41 & 7;
                    int i49 = iArr2[q + 1];
                    int r = r(i49);
                    long j2 = i49 & 1048575;
                    Unsafe unsafe6 = k;
                    String str = "";
                    if (r <= 17) {
                        int i50 = iArr2[q + 2];
                        int i51 = 1 << (i50 >>> 20);
                        int i52 = i50 & 1048575;
                        if (i52 != i39) {
                            int i53 = 1048575;
                            i11 = i48;
                            if (i39 != 1048575) {
                                unsafe5.putInt(obj5, i39, i40);
                                i53 = 1048575;
                            }
                            i12 = i52;
                            i40 = i52 == i53 ? 0 : unsafe5.getInt(obj5, i52);
                        } else {
                            i11 = i48;
                            i12 = i39;
                        }
                        switch (r) {
                            case 0:
                                bArr3 = bArr;
                                j87Var3 = j87Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 1) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    hp8.c.v(obj5, j2, Double.longBitsToDouble(g79.l(i13, bArr3)));
                                    i35 = i2;
                                    j87Var7 = j87Var3;
                                    bArr6 = bArr3;
                                    i36 = i13 + 8;
                                    i40 = i16 | i51;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 1:
                                bArr3 = bArr;
                                j87Var3 = j87Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i36 = i13 + 4;
                                    i40 = i16 | i51;
                                    hp8.c.w(obj5, j2, Float.intBitsToFloat(g79.b(bArr3, i13)));
                                    i35 = i2;
                                    j87Var7 = j87Var3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                j87Var3 = j87Var;
                                unsafe2 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int i54 = g79.i(bArr3, i13, j87Var3);
                                    unsafe2.putLong(obj5, j2, j87Var3.b);
                                    i35 = i2;
                                    j87Var7 = j87Var3;
                                    bArr6 = bArr3;
                                    i36 = i54;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 4:
                            case 11:
                                bArr3 = bArr;
                                j87Var3 = j87Var;
                                unsafe2 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int f5 = g79.f(bArr3, i13, j87Var3);
                                    unsafe2.putInt(obj5, j2, j87Var3.a);
                                    i36 = f5;
                                    j87Var7 = j87Var3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                    i35 = i2;
                                }
                            case 5:
                            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                                bArr3 = bArr;
                                Object obj6 = obj5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 1) {
                                    j87Var3 = j87Var;
                                    unsafe2 = unsafe5;
                                    obj5 = obj6;
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    obj5 = obj6;
                                    unsafe5.putLong(obj5, j2, g79.l(i13, bArr3));
                                    i35 = i2;
                                    j87Var7 = j87Var;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i36 = i13 + 8;
                                    i37 = i15;
                                    i40 = i16 | i51;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 6:
                            case 13:
                                bArr3 = bArr;
                                j87Var4 = j87Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    j87Var3 = j87Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    unsafe3.putInt(obj3, j2, g79.b(bArr3, i13));
                                    i35 = i2;
                                    j87Var7 = j87Var4;
                                    i36 = i13 + 4;
                                    i40 = i16 | i51;
                                    obj5 = obj3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 7:
                                bArr3 = bArr;
                                j87Var4 = j87Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    j87Var3 = j87Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    int i55 = i16 | i51;
                                    int i56 = g79.i(bArr3, i13, j87Var4);
                                    hp8.c.s(obj3, j2, j87Var4.b != 0);
                                    i35 = i2;
                                    j87Var7 = j87Var4;
                                    i40 = i55;
                                    i36 = i56;
                                    obj5 = obj3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 8:
                                bArr3 = bArr;
                                j87Var4 = j87Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 2) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    j87Var3 = j87Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    if ((i49 & 536870912) != 0) {
                                        int i57 = i16 | i51;
                                        int f6 = g79.f(bArr3, i13, j87Var4);
                                        int i58 = j87Var4.a;
                                        if (i58 < 0) {
                                            f67.n("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        if (i58 == 0) {
                                            j87Var4.d = "";
                                            i21 = i57;
                                        } else {
                                            int i59 = wp8.a;
                                            int length = bArr3.length;
                                            if ((f6 | i58 | ((length - f6) - i58)) < 0) {
                                                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(f6), Integer.valueOf(i58)));
                                            }
                                            int i60 = f6 + i58;
                                            char[] cArr = new char[i58];
                                            int i61 = 0;
                                            while (f6 < i60) {
                                                byte b = bArr3[f6];
                                                if (b >= 0) {
                                                    f6++;
                                                    cArr[i61] = (char) b;
                                                    i61++;
                                                } else {
                                                    while (f6 < i60) {
                                                        int i62 = f6 + 1;
                                                        byte b2 = bArr3[f6];
                                                        if (b2 >= 0) {
                                                            cArr[i61] = (char) b2;
                                                            i61++;
                                                            f6 = i62;
                                                            while (f6 < i60) {
                                                                byte b3 = bArr3[f6];
                                                                if (b3 >= 0) {
                                                                    f6++;
                                                                    cArr[i61] = (char) b3;
                                                                    i61++;
                                                                }
                                                            }
                                                        } else {
                                                            int i63 = i57;
                                                            if (b2 >= -32) {
                                                                int i64 = i60;
                                                                if (b2 < -16) {
                                                                    if (i62 >= i64 - 1) {
                                                                        f67.n("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    int i65 = i61 + 1;
                                                                    int i66 = f6 + 2;
                                                                    byte b4 = bArr3[i62];
                                                                    f6 += 3;
                                                                    byte b5 = bArr3[i66];
                                                                    if (!r89.a(b4)) {
                                                                        if (b2 == -32) {
                                                                            if (b4 < -96) {
                                                                                break;
                                                                            } else {
                                                                                b2 = -32;
                                                                            }
                                                                        }
                                                                        if (b2 == -19) {
                                                                            if (b4 >= -96) {
                                                                                break;
                                                                            } else {
                                                                                b2 = -19;
                                                                            }
                                                                        }
                                                                        if (r89.a(b5)) {
                                                                            break;
                                                                        } else {
                                                                            cArr[i61] = (char) (((b2 & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                            i60 = i64;
                                                                            i57 = i63;
                                                                            i61 = i65;
                                                                        }
                                                                    } else {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    if (i62 >= i64 - 2) {
                                                                        f67.n("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    byte b6 = bArr3[i62];
                                                                    int i67 = f6 + 3;
                                                                    byte b7 = bArr3[f6 + 2];
                                                                    f6 += 4;
                                                                    byte b8 = bArr3[i67];
                                                                    if (!r89.a(b6) && (((b6 + 112) + (b2 << 28)) >> 30) == 0 && !r89.a(b7) && !r89.a(b8)) {
                                                                        int i68 = ((b2 & 7) << 18) | ((b6 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
                                                                        cArr[i61] = (char) ((i68 >>> 10) + 55232);
                                                                        cArr[i61 + 1] = (char) ((i68 & 1023) + 56320);
                                                                        i61 += 2;
                                                                        i60 = i64;
                                                                    }
                                                                }
                                                            } else {
                                                                if (i62 >= i60) {
                                                                    f67.n("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                int i69 = i61 + 1;
                                                                f6 += 2;
                                                                byte b9 = bArr3[i62];
                                                                int i70 = i60;
                                                                if (b2 >= -62 && !r89.a(b9)) {
                                                                    cArr[i61] = (char) (((b2 & 31) << 6) | (b9 & 63));
                                                                    i60 = i70;
                                                                    i61 = i69;
                                                                }
                                                            }
                                                            i57 = i63;
                                                        }
                                                    }
                                                    int i71 = i60;
                                                    i21 = i57;
                                                    str = new String(cArr, 0, i61);
                                                    j87Var4.d = str;
                                                    f6 = i71;
                                                }
                                            }
                                            while (f6 < i60) {
                                            }
                                            int i712 = i60;
                                            i21 = i57;
                                            str = new String(cArr, 0, i61);
                                            j87Var4.d = str;
                                            f6 = i712;
                                        }
                                        f = f6;
                                        i20 = i21;
                                    } else {
                                        f = g79.f(bArr3, i13, j87Var4);
                                        int i72 = j87Var4.a;
                                        if (i72 < 0) {
                                            f67.n("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        i20 = i16 | i51;
                                        if (i72 == 0) {
                                            j87Var4.d = "";
                                        } else {
                                            str = new String(bArr3, f, i72, bd8.a);
                                            j87Var4.d = str;
                                            f += i72;
                                        }
                                    }
                                    unsafe3.putObject(obj3, j2, str);
                                    i35 = i2;
                                    i40 = i20;
                                    obj5 = obj3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i39 = i12;
                                    j87Var7 = j87Var4;
                                    i36 = f;
                                    i37 = i15;
                                    i41 = i14;
                                }
                                break;
                            case 9:
                                Object obj7 = obj5;
                                i17 = i40;
                                if (i11 != 2) {
                                    bArr3 = bArr;
                                    i13 = i44;
                                    unsafe = unsafe5;
                                    obj5 = obj7;
                                    i14 = i41;
                                    i15 = i45;
                                    j87Var3 = j87Var;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i17 | i51;
                                    Object x = ej8Var.x(q, obj7);
                                    j87Var7 = j87Var;
                                    int k2 = g79.k(x, ej8Var.v(q), bArr, i44, i2, j87Var7);
                                    unsafe6.putObject(obj, ej8Var.s(q) & 1048575, x);
                                    ej8Var.i(q, obj);
                                    i35 = i2;
                                    i36 = k2;
                                    obj5 = obj;
                                    bArr6 = bArr;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 10:
                                bArr4 = bArr;
                                j87Var5 = j87Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 2) {
                                    j87 j87Var8 = j87Var5;
                                    bArr3 = bArr4;
                                    j87Var3 = j87Var8;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = g79.a(bArr4, i18, j87Var5);
                                    unsafe4.putObject(obj4, j2, j87Var5.d);
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    j87Var7 = j87Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 12:
                                bArr4 = bArr;
                                j87Var5 = j87Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    j87 j87Var82 = j87Var5;
                                    bArr3 = bArr4;
                                    j87Var3 = j87Var82;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    a = g79.f(bArr4, i18, j87Var5);
                                    int i73 = j87Var5.a;
                                    q08 u = ej8Var.u(q);
                                    if ((i49 & Integer.MIN_VALUE) == 0 || u == null || u.a(i73)) {
                                        i19 = i17 | i51;
                                        unsafe4.putInt(obj4, j2, i73);
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i19;
                                        bArr6 = bArr4;
                                        j87Var7 = j87Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    } else {
                                        wb8 wb8Var = (wb8) obj4;
                                        co8 co8Var3 = wb8Var.zzc;
                                        if (co8Var3 == co8Var2) {
                                            co8Var3 = co8.b();
                                            wb8Var.zzc = co8Var3;
                                        }
                                        co8Var3.c(i41, Long.valueOf(i73));
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i17;
                                        bArr6 = bArr4;
                                        j87Var7 = j87Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    }
                                }
                            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                                bArr4 = bArr;
                                j87Var5 = j87Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    j87 j87Var822 = j87Var5;
                                    bArr3 = bArr4;
                                    j87Var3 = j87Var822;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = g79.f(bArr4, i18, j87Var5);
                                    int i74 = j87Var5.a;
                                    unsafe4.putInt(obj4, j2, (i74 >>> 1) ^ (-(i74 & 1)));
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    j87Var7 = j87Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 16:
                                if (i11 != 0) {
                                    bArr3 = bArr;
                                    j87Var3 = j87Var;
                                    obj5 = obj5;
                                    unsafe = unsafe5;
                                    i14 = i41;
                                    i15 = i45;
                                    i13 = i44;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 |= i51;
                                    int i75 = g79.i(bArr, i44, j87Var);
                                    long j3 = j87Var.b;
                                    unsafe5.putLong(obj5, j2, (-(j3 & 1)) ^ (j3 >>> 1));
                                    i35 = i2;
                                    bArr6 = bArr;
                                    j87Var7 = j87Var;
                                    i38 = q;
                                    i36 = i75;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            default:
                                if (i11 != 3) {
                                    bArr3 = bArr;
                                    j87Var3 = j87Var;
                                    unsafe = unsafe5;
                                    i13 = i44;
                                    i14 = i41;
                                    i15 = i45;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    co8Var = co8Var2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    j87Var2 = j87Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    Object x2 = ej8Var.x(q, obj5);
                                    int j4 = g79.j(x2, ej8Var.v(q), bArr, i44, i2, (i45 << 3) | 4, j87Var);
                                    bArr4 = bArr;
                                    j87Var5 = j87Var;
                                    unsafe6.putObject(obj5, ej8Var.s(q) & 1048575, x2);
                                    ej8Var.i(q, obj5);
                                    i35 = i2;
                                    i40 |= i51;
                                    i36 = j4;
                                    bArr6 = bArr4;
                                    j87Var7 = j87Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                        }
                    } else {
                        i6 = i39;
                        unsafe = unsafe5;
                        i7 = i40;
                        if (r != 27) {
                            Object obj8 = obj5;
                            if (r > 49) {
                                i41 = i41;
                                i22 = i44;
                                i23 = i45;
                                iArr = iArr2;
                                if (r != 50) {
                                    obj2 = obj;
                                    long j5 = iArr[q + 2] & 1048575;
                                    switch (r) {
                                        case 51:
                                            bArr2 = bArr;
                                            j87Var2 = j87Var;
                                            co8Var = co8Var2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(g79.l(i24, bArr2))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                    i4 = i3;
                                                    i9 = i36;
                                                    i38 = i25;
                                                    i10 = i26;
                                                    break;
                                                } else {
                                                    ej8Var = this;
                                                    i35 = i2;
                                                    obj5 = obj2;
                                                    bArr6 = bArr2;
                                                    j87Var7 = j87Var2;
                                                    i37 = i8;
                                                    i38 = i25;
                                                    i41 = i26;
                                                    break;
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                        case 52:
                                            bArr2 = bArr;
                                            j87Var2 = j87Var;
                                            co8Var = co8Var2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(g79.b(bArr2, i24))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            bArr2 = bArr;
                                            j87Var2 = j87Var;
                                            co8Var = co8Var2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = g79.i(bArr2, i24, j87Var2);
                                                unsafe.putObject(obj2, j2, Long.valueOf(j87Var2.b));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            bArr2 = bArr;
                                            j87Var2 = j87Var;
                                            co8Var = co8Var2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = g79.f(bArr2, i24, j87Var2);
                                                unsafe.putObject(obj2, j2, Integer.valueOf(j87Var2.a));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            bArr2 = bArr;
                                            j87Var2 = j87Var;
                                            co8Var = co8Var2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Long.valueOf(g79.l(i24, bArr2)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            bArr2 = bArr;
                                            j87Var2 = j87Var;
                                            co8Var = co8Var2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Integer.valueOf(g79.b(bArr2, i24)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 58:
                                            bArr2 = bArr;
                                            j87Var2 = j87Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 0) {
                                                i27 = g79.i(bArr2, i24, j87Var2);
                                                co8Var = co8Var2;
                                                i26 = i41;
                                                unsafe.putObject(obj2, j2, Boolean.valueOf(j87Var2.b != 0));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            co8Var = co8Var2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 59:
                                            bArr2 = bArr;
                                            j87Var2 = j87Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 2) {
                                                int f7 = g79.f(bArr2, i24, j87Var2);
                                                int i76 = j87Var2.a;
                                                if (i76 == 0) {
                                                    unsafe.putObject(obj2, j2, "");
                                                } else {
                                                    int i77 = f7 + i76;
                                                    if ((i49 & 536870912) != 0 && !wp8.d(f7, i77, bArr2)) {
                                                        f67.n("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    unsafe.putObject(obj2, j2, new String(bArr2, f7, i76, bd8.a));
                                                    f7 = i77;
                                                }
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = f7;
                                                co8Var = co8Var2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            }
                                            co8Var = co8Var2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 60:
                                            i8 = i23;
                                            if (i48 == 2) {
                                                Object y = ej8Var.y(i8, q, obj2);
                                                i24 = i22;
                                                int k3 = g79.k(y, ej8Var.v(q), bArr, i24, i2, j87Var);
                                                unsafe6.putObject(obj2, ej8Var.s(q) & 1048575, y);
                                                hp8.h(obj2, iArr[r9] & 1048575, i8);
                                                bArr2 = bArr;
                                                j87Var2 = j87Var;
                                                i36 = k3;
                                                i25 = q;
                                                co8Var = co8Var2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                bArr2 = bArr;
                                                j87Var2 = j87Var;
                                                co8Var = co8Var2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        case 61:
                                            bArr5 = bArr;
                                            j87Var6 = j87Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 2) {
                                                a2 = g79.a(bArr5, i28, j87Var6);
                                                unsafe.putObject(obj2, j2, j87Var6.d);
                                                unsafe.putInt(obj2, j5, i8);
                                                j87Var2 = j87Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                co8Var = co8Var2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            j87Var2 = j87Var6;
                                            i24 = i28;
                                            i25 = q;
                                            co8Var = co8Var2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 63:
                                            bArr5 = bArr;
                                            j87Var6 = j87Var;
                                            co8Var = co8Var2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                a2 = g79.f(bArr5, i28, j87Var6);
                                                int i78 = j87Var6.a;
                                                q08 u2 = ej8Var.u(q);
                                                if (u2 == null || u2.a(i78)) {
                                                    co8Var2 = co8Var;
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(i78));
                                                    unsafe.putInt(obj2, j5, i8);
                                                } else {
                                                    wb8 wb8Var2 = (wb8) obj2;
                                                    co8 co8Var4 = wb8Var2.zzc;
                                                    co8Var2 = co8Var;
                                                    if (co8Var4 == co8Var2) {
                                                        co8Var4 = co8.b();
                                                        wb8Var2.zzc = co8Var4;
                                                    }
                                                    co8Var4.c(i41, Long.valueOf(i78));
                                                }
                                                j87Var2 = j87Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                co8Var = co8Var2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            j87Var2 = j87Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 66:
                                            bArr5 = bArr;
                                            j87Var6 = j87Var;
                                            co8Var = co8Var2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = g79.f(bArr5, i28, j87Var6);
                                                int i79 = j87Var6.a;
                                                unsafe.putObject(obj2, j2, Integer.valueOf((i79 >>> 1) ^ (-(i79 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                j87Var2 = j87Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            j87Var2 = j87Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 67:
                                            bArr5 = bArr;
                                            j87Var6 = j87Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = g79.i(bArr5, i28, j87Var6);
                                                co8Var = co8Var2;
                                                long j6 = j87Var6.b;
                                                unsafe.putObject(obj2, j2, Long.valueOf((j6 >>> 1) ^ (-(j6 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                j87Var2 = j87Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            j87Var2 = j87Var6;
                                            i24 = i28;
                                            i25 = q;
                                            co8Var = co8Var2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 68:
                                            if (i48 == 3) {
                                                i8 = i23;
                                                Object y2 = ej8Var.y(i8, q, obj2);
                                                int j7 = g79.j(y2, ej8Var.v(q), bArr, i22, i2, (i41 & (-8)) | 4, j87Var);
                                                unsafe6.putObject(obj2, ej8Var.s(q) & 1048575, y2);
                                                hp8.h(obj2, iArr[r9] & 1048575, i8);
                                                i36 = j7;
                                                bArr2 = bArr;
                                                j87Var2 = j87Var;
                                                co8Var = co8Var2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                i8 = i23;
                                                bArr2 = bArr;
                                                j87Var2 = j87Var;
                                                i25 = q;
                                                co8Var = co8Var2;
                                                i24 = i22;
                                                i26 = i41;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        default:
                                            bArr2 = bArr;
                                            j87Var2 = j87Var;
                                            co8Var = co8Var2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                    }
                                } else {
                                    if (i48 == 2) {
                                        Object w = ej8Var.w(q);
                                        Object object = unsafe.getObject(obj, j2);
                                        if (!((kh8) object).a) {
                                            kh8 kh8Var2 = kh8.b;
                                            if (kh8Var2.isEmpty()) {
                                                kh8Var = new kh8();
                                            } else {
                                                kh8 kh8Var3 = new kh8(kh8Var2);
                                                kh8Var3.a = true;
                                                kh8Var = kh8Var3;
                                            }
                                            b99.m(kh8Var, object);
                                            unsafe.putObject(obj, j2, kh8Var);
                                        }
                                        w.getClass();
                                        be4.c();
                                        return 0;
                                    }
                                    obj2 = obj;
                                    bArr2 = bArr;
                                    i4 = i3;
                                    j87Var2 = j87Var;
                                    i9 = i22;
                                }
                            } else {
                                iArr = iArr2;
                                long j8 = i49;
                                uc8 uc8Var2 = (uc8) unsafe.getObject(obj8, j2);
                                if (!((u18) uc8Var2).a) {
                                    uc8Var2 = uc8Var2.zzd(uc8Var2.size() << 1);
                                    unsafe.putObject(obj8, j2, uc8Var2);
                                }
                                uc8 uc8Var3 = uc8Var2;
                                switch (r) {
                                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            be4.c();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            be4.c();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                            obj2 = obj;
                                            bArr2 = bArr;
                                            i4 = i3;
                                            j87Var2 = j87Var;
                                            i9 = i36;
                                            break;
                                        } else {
                                            obj5 = obj;
                                            bArr6 = bArr;
                                            i35 = i2;
                                            j87Var7 = j87Var;
                                            i38 = q;
                                            i37 = i23;
                                            break;
                                        }
                                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                                    case Maneuver.TYPE_STRAIGHT /* 36 */:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            be4.c();
                                            return 0;
                                        }
                                        if (i48 == 5) {
                                            be4.c();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                                    case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            be4.c();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            be4.c();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 22:
                                    case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                                    case Maneuver.TYPE_DESTINATION /* 39 */:
                                    case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                                        i23 = i45;
                                        i30 = i44;
                                        i31 = i41;
                                        if (i48 == 2) {
                                            d = g79.d(bArr, i30, uc8Var3, j87Var);
                                            i41 = i31;
                                            i36 = d;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                i41 = i31;
                                                i29 = i30;
                                                i36 = g79.h(i31, bArr, i30, i2, uc8Var3, j87Var);
                                                if (i36 != i29) {
                                                }
                                            }
                                            i41 = i31;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                                    case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                                        i31 = i41;
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            be4.c();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            be4.c();
                                            return 0;
                                        }
                                        i41 = i31;
                                        i29 = i30;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                                    case 31:
                                    case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                                    case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                                        i23 = i45;
                                        i30 = i44;
                                        i31 = i41;
                                        if (i48 == 2) {
                                            bc8 bc8Var = (bc8) uc8Var3;
                                            f3 = g79.f(bArr, i30, j87Var);
                                            int i80 = j87Var.a;
                                            int i81 = f3 + i80;
                                            if (i81 > bArr.length) {
                                                f67.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            int i82 = (i80 / 4) + bc8Var.c;
                                            int length2 = bc8Var.b.length;
                                            if (i82 > length2) {
                                                if (length2 != 0) {
                                                    while (length2 < i82) {
                                                        length2 = Math.max(((length2 * 3) / 2) + 1, 10);
                                                    }
                                                    bc8Var.b = Arrays.copyOf(bc8Var.b, length2);
                                                } else {
                                                    bc8Var.b = new int[Math.max(i82, 10)];
                                                }
                                            }
                                            while (f3 < i81) {
                                                bc8Var.j(g79.b(bArr, f3));
                                                f3 += 4;
                                            }
                                            if (f3 != i81) {
                                                f67.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            i41 = i31;
                                            i36 = f3;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            if (i48 == 5) {
                                                d = i30 + 4;
                                                bc8 bc8Var2 = (bc8) uc8Var3;
                                                bc8Var2.j(g79.b(bArr, i30));
                                                while (d < i2) {
                                                    int f8 = g79.f(bArr, d, j87Var);
                                                    if (i31 == j87Var.a) {
                                                        bc8Var2.j(g79.b(bArr, f8));
                                                        d = f8 + 4;
                                                    } else {
                                                        i41 = i31;
                                                        i36 = d;
                                                        i29 = i30;
                                                        if (i36 != i29) {
                                                        }
                                                    }
                                                }
                                                i41 = i31;
                                                i36 = d;
                                                i29 = i30;
                                                if (i36 != i29) {
                                                }
                                            }
                                            i41 = i31;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case Maneuver.TYPE_FORK_LEFT /* 25 */:
                                    case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                                        i31 = i41;
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            be4.c();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            be4.c();
                                            return 0;
                                        }
                                        i41 = i31;
                                        i29 = i30;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                                        i23 = i45;
                                        i30 = i44;
                                        i31 = i41;
                                        if (i48 == 2) {
                                            if ((j8 & 536870912) == 0) {
                                                f4 = g79.f(bArr, i30, j87Var);
                                                int i83 = j87Var.a;
                                                if (i83 < 0) {
                                                    f67.n("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i83 == 0) {
                                                    uc8Var3.add("");
                                                } else {
                                                    uc8Var3.add(new String(bArr, f4, i83, bd8.a));
                                                    f4 += i83;
                                                }
                                                while (f4 < i2) {
                                                    int f9 = g79.f(bArr, f4, j87Var);
                                                    if (i31 == j87Var.a) {
                                                        f4 = g79.f(bArr, f9, j87Var);
                                                        int i84 = j87Var.a;
                                                        if (i84 < 0) {
                                                            f67.n("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i84 == 0) {
                                                            uc8Var3.add("");
                                                        } else {
                                                            uc8Var3.add(new String(bArr, f4, i84, bd8.a));
                                                            f4 += i84;
                                                        }
                                                    }
                                                }
                                            } else {
                                                f4 = g79.f(bArr, i30, j87Var);
                                                int i85 = j87Var.a;
                                                if (i85 < 0) {
                                                    f67.n("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i85 == 0) {
                                                    uc8Var3.add("");
                                                } else {
                                                    int i86 = f4 + i85;
                                                    if (!wp8.d(f4, i86, bArr)) {
                                                        f67.n("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    uc8Var3.add(new String(bArr, f4, i85, bd8.a));
                                                    f4 = i86;
                                                }
                                                while (f4 < i2) {
                                                    int f10 = g79.f(bArr, f4, j87Var);
                                                    if (i31 == j87Var.a) {
                                                        f4 = g79.f(bArr, f10, j87Var);
                                                        int i87 = j87Var.a;
                                                        if (i87 < 0) {
                                                            f67.n("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i87 == 0) {
                                                            uc8Var3.add("");
                                                        } else {
                                                            int i88 = f4 + i87;
                                                            if (!wp8.d(f4, i88, bArr)) {
                                                                f67.n("Protocol message had invalid UTF-8.");
                                                                return 0;
                                                            }
                                                            uc8Var3.add(new String(bArr, f4, i87, bd8.a));
                                                            f4 = i88;
                                                        }
                                                    }
                                                }
                                            }
                                            i41 = i31;
                                            i36 = f4;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        }
                                        i41 = i31;
                                        i29 = i30;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            int c = g79.c(ej8Var.v(q), i41, bArr, i30, i2, uc8Var3, j87Var);
                                            i41 = i41;
                                            i36 = c;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            i31 = i41;
                                            i41 = i31;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            f3 = g79.f(bArr, i30, j87Var);
                                            int i89 = j87Var.a;
                                            if (i89 < 0) {
                                                f67.n("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            if (i89 > bArr.length - f3) {
                                                f67.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            if (i89 == 0) {
                                                uc8Var3.add(s48.c);
                                            } else {
                                                uc8Var3.add(s48.l(f3, i89, bArr));
                                                f3 += i89;
                                            }
                                            while (f3 < i2) {
                                                int f11 = g79.f(bArr, f3, j87Var);
                                                if (i41 == j87Var.a) {
                                                    f3 = g79.f(bArr, f11, j87Var);
                                                    int i90 = j87Var.a;
                                                    if (i90 < 0) {
                                                        f67.n("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i90 > bArr.length - f3) {
                                                        f67.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        return 0;
                                                    }
                                                    if (i90 == 0) {
                                                        uc8Var3.add(s48.c);
                                                    } else {
                                                        uc8Var3.add(s48.l(f3, i90, bArr));
                                                        f3 += i90;
                                                    }
                                                } else {
                                                    i41 = i41;
                                                    i36 = f3;
                                                    i29 = i30;
                                                    if (i36 != i29) {
                                                    }
                                                }
                                            }
                                            i41 = i41;
                                            i36 = f3;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            i41 = i41;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case 30:
                                    case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                                        i41 = i41;
                                        i29 = i44;
                                        if (i48 == 2) {
                                            h = g79.d(bArr, i29, uc8Var3, j87Var);
                                            i30 = i29;
                                            i32 = i41;
                                            uc8Var = uc8Var3;
                                        } else {
                                            if (i48 == 0) {
                                                h = g79.h(i41, bArr, i29, i2, uc8Var3, j87Var);
                                                i30 = i29;
                                                uc8Var = uc8Var3;
                                                i32 = i41;
                                            }
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        q08 u3 = ej8Var.u(q);
                                        cp9 cp9Var = il8.a;
                                        if (u3 != null) {
                                            int size = uc8Var.size();
                                            co8 co8Var5 = null;
                                            i33 = h;
                                            i23 = i45;
                                            int i91 = 0;
                                            int i92 = 0;
                                            while (i91 < size) {
                                                co8 co8Var6 = co8Var5;
                                                Integer num = (Integer) uc8Var.get(i91);
                                                int intValue = num.intValue();
                                                if (u3.a(intValue)) {
                                                    if (i91 != i92) {
                                                        uc8Var.set(i92, num);
                                                    }
                                                    i92++;
                                                    q08Var = u3;
                                                    co8Var5 = co8Var6;
                                                    i34 = i91;
                                                } else {
                                                    if (co8Var6 == null) {
                                                        ej8Var.i.getClass();
                                                        wb8 wb8Var3 = (wb8) obj;
                                                        q08Var = u3;
                                                        co8 co8Var7 = wb8Var3.zzc;
                                                        if (co8Var7 == co8Var2) {
                                                            co8Var7 = co8.b();
                                                            wb8Var3.zzc = co8Var7;
                                                        }
                                                        co8Var5 = co8Var7;
                                                    } else {
                                                        q08Var = u3;
                                                        co8Var5 = co8Var6;
                                                    }
                                                    i34 = i91;
                                                    co8Var5.c(i23 << 3, Long.valueOf(intValue));
                                                }
                                                i91 = i34 + 1;
                                                u3 = q08Var;
                                            }
                                            if (i92 != size) {
                                                uc8Var.subList(i92, size).clear();
                                            }
                                        } else {
                                            i33 = h;
                                            i23 = i45;
                                        }
                                        i36 = i33;
                                        i41 = i32;
                                        i29 = i30;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                                    case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                                        i41 = i41;
                                        i29 = i44;
                                        if (i48 == 2) {
                                            bc8 bc8Var3 = (bc8) uc8Var3;
                                            i36 = g79.f(bArr, i29, j87Var);
                                            int i93 = j87Var.a + i36;
                                            while (i36 < i93) {
                                                int f12 = g79.f(bArr, i36, j87Var);
                                                int i94 = j87Var.a;
                                                bc8Var3.j((i94 >>> 1) ^ (-(i94 & 1)));
                                                i36 = f12;
                                            }
                                            if (i36 != i93) {
                                                f67.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                bc8 bc8Var4 = (bc8) uc8Var3;
                                                i36 = g79.f(bArr, i29, j87Var);
                                                int i95 = j87Var.a;
                                                bc8Var4.j((i95 >>> 1) ^ (-(i95 & 1)));
                                                while (i36 < i2) {
                                                    int f13 = g79.f(bArr, i36, j87Var);
                                                    if (i41 == j87Var.a) {
                                                        i36 = g79.f(bArr, f13, j87Var);
                                                        int i96 = j87Var.a;
                                                        bc8Var4.j((i96 >>> 1) ^ (-(i96 & 1)));
                                                    }
                                                }
                                            }
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        i23 = i45;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                                    case 48:
                                        i41 = i41;
                                        if (i48 == 2) {
                                            be4.c();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            be4.c();
                                            return 0;
                                        }
                                        i29 = i44;
                                        i23 = i45;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    default:
                                        if (i48 == 3) {
                                            int i97 = (i41 & (-8)) | 4;
                                            uk8 v = ej8Var.v(q);
                                            wb8 zze = v.zze();
                                            int i98 = i44;
                                            i41 = i41;
                                            int j9 = g79.j(zze, v, bArr, i98, i2, i97, j87Var);
                                            int i99 = i97;
                                            j87 j87Var9 = j87Var;
                                            v.zzf(zze);
                                            j87Var9.d = zze;
                                            uc8Var3.add(zze);
                                            while (true) {
                                                if (j9 < i2) {
                                                    int i100 = i98;
                                                    int f14 = g79.f(bArr, j9, j87Var9);
                                                    if (i41 == j87Var9.a) {
                                                        int i101 = i99;
                                                        wb8 zze2 = v.zze();
                                                        j9 = g79.j(zze2, v, bArr, f14, i2, i101, j87Var);
                                                        i99 = i101;
                                                        j87Var9 = j87Var;
                                                        v.zzf(zze2);
                                                        j87Var9.d = zze2;
                                                        uc8Var3.add(zze2);
                                                        i98 = i100;
                                                    } else {
                                                        i98 = i100;
                                                    }
                                                }
                                            }
                                            i29 = i98;
                                            i23 = i45;
                                            i36 = j9;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            i41 = i41;
                                            i29 = i44;
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                }
                            }
                            i39 = i6;
                            i40 = i7;
                        } else if (i48 == 2) {
                            uc8 uc8Var4 = (uc8) unsafe.getObject(obj5, j2);
                            if (!((u18) uc8Var4).a) {
                                int size2 = uc8Var4.size();
                                uc8Var4 = uc8Var4.zzd(size2 == 0 ? 10 : size2 << 1);
                                unsafe.putObject(obj5, j2, uc8Var4);
                            }
                            bArr6 = bArr;
                            i35 = i2;
                            i36 = g79.c(ej8Var.v(q), i41, bArr6, i44, i35, uc8Var4, j87Var);
                            j87Var7 = j87Var;
                            i38 = q;
                            i37 = i45;
                            i40 = i7;
                            i41 = i41;
                            obj5 = obj5;
                            i39 = i6;
                        } else {
                            obj2 = obj5;
                            iArr = iArr2;
                            i22 = i44;
                            i23 = i45;
                            i41 = i41;
                            bArr2 = bArr;
                            i4 = i3;
                            j87Var2 = j87Var;
                            i9 = i22;
                        }
                        i38 = q;
                        co8Var = co8Var2;
                        i10 = i41;
                        i8 = i23;
                    }
                }
                if (i10 != i4 || i4 == 0) {
                    wb8 wb8Var4 = (wb8) obj2;
                    co8 co8Var8 = wb8Var4.zzc;
                    if (co8Var8 == co8Var) {
                        co8Var8 = co8.b();
                        wb8Var4.zzc = co8Var8;
                    }
                    ej8Var = this;
                    j87Var7 = j87Var;
                    i41 = i10;
                    i36 = g79.e(i10, bArr2, i9, i2, co8Var8, j87Var2);
                    i35 = i2;
                    obj5 = obj2;
                    i37 = i8;
                    i39 = i6;
                    i40 = i7;
                    bArr6 = bArr;
                } else {
                    i35 = i2;
                    i41 = i10;
                    i36 = i9;
                    i5 = i6;
                    i40 = i7;
                }
            } else {
                i4 = i3;
                int i102 = i39;
                unsafe = unsafe5;
                iArr = iArr2;
                obj2 = obj5;
                i5 = i102;
            }
        }
    }

    public final int q(int i, int i2) {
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

    public final int s(int i) {
        return this.a[i + 1];
    }

    public final q08 u(int i) {
        return (q08) this.b[((i / 3) << 1) + 1];
    }

    public final uk8 v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        uk8 uk8Var = (uk8) objArr[i2];
        if (uk8Var != null) {
            return uk8Var;
        }
        uk8 a = ck8.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        uk8 v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        wb8 zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        uk8 v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        wb8 zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override // uk8
    public final wb8 zze() {
        return (wb8) ((wb8) this.e).d(4);
    }

    @Override // uk8
    public final void zzf(Object obj) {
        if (!m(obj)) {
            return;
        }
        if (obj instanceof wb8) {
            wb8 wb8Var = (wb8) obj;
            wb8Var.l();
            wb8Var.zza = 0;
            wb8Var.j();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.i.getClass();
                co8 co8Var = ((wb8) obj).zzc;
                if (co8Var.e) {
                    co8Var.e = false;
                    return;
                }
                return;
            }
            int s = s(i);
            int i2 = 1048575 & s;
            int r = r(s);
            long j2 = i2;
            Unsafe unsafe = k;
            if (r != 9) {
                if (r != 60 && r != 68) {
                    switch (r) {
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
                            u18 u18Var = (u18) ((uc8) hp8.g(obj, j2));
                            if (!u18Var.a) {
                                break;
                            } else {
                                u18Var.a = false;
                                break;
                            }
                        case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                            Object object = unsafe.getObject(obj, j2);
                            if (object == null) {
                                break;
                            } else {
                                ((kh8) object).a = false;
                                unsafe.putObject(obj, j2, object);
                                break;
                            }
                    }
                } else if (n(iArr[i], i, obj)) {
                    v(i).zzf(unsafe.getObject(obj, j2));
                }
                i += 3;
            }
            if (k(i, obj)) {
                v(i).zzf(unsafe.getObject(obj, j2));
            }
            i += 3;
        }
    }

    @Override // uk8
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (!m(obj)) {
            bq2.j("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                il8.o(obj, obj2);
                return;
            }
            int s = s(i);
            int i2 = s & 1048575;
            int r = r(s);
            int i3 = iArr[i];
            long j2 = i2;
            switch (r) {
                case 0:
                    obj3 = obj;
                    if (!k(i, obj2)) {
                        break;
                    } else {
                        es6 es6Var = hp8.c;
                        es6Var.v(obj3, j2, es6Var.k(obj2, j2));
                        i(i, obj3);
                        continue;
                    }
                case 1:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        es6 es6Var2 = hp8.c;
                        es6Var2.w(obj3, j2, es6Var2.p(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.c.a.putLong(obj3, j2, hp8.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.c.a.putLong(obj3, j2, hp8.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.h(obj3, j2, hp8.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.c.a.putLong(obj3, j2, hp8.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.h(obj3, j2, hp8.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        es6 es6Var3 = hp8.c;
                        es6Var3.s(obj3, j2, es6Var3.x(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.i(obj3, j2, hp8.g(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    obj3 = obj;
                    g(i, obj3, obj2);
                    continue;
                case 10:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.i(obj3, j2, hp8.g(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.h(obj3, j2, hp8.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.h(obj3, j2, hp8.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.h(obj3, j2, hp8.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.c.a.putLong(obj3, j2, hp8.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        hp8.h(obj3, j2, hp8.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (k(i, obj2)) {
                        obj3 = obj;
                        hp8.c.a.putLong(obj3, j2, hp8.f(obj2, j2));
                        i(i, obj3);
                        break;
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    g(i, obj, obj2);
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
                    uc8 uc8Var = (uc8) hp8.g(obj, j2);
                    uc8 uc8Var2 = (uc8) hp8.g(obj2, j2);
                    int size = uc8Var.size();
                    int size2 = uc8Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((u18) uc8Var).a) {
                            uc8Var = uc8Var.zzd(size2 + size);
                        }
                        uc8Var.addAll(uc8Var2);
                    }
                    if (size > 0) {
                        uc8Var2 = uc8Var;
                    }
                    hp8.i(obj, j2, uc8Var2);
                    break;
                case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                    cp9 cp9Var = il8.a;
                    hp8.i(obj, j2, b99.m(hp8.g(obj, j2), hp8.g(obj2, j2)));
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
                    if (n(i3, i, obj2)) {
                        hp8.i(obj, j2, hp8.g(obj2, j2));
                        hp8.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case 60:
                    h(i, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (n(i3, i, obj2)) {
                        hp8.i(obj, j2, hp8.g(obj2, j2));
                        hp8.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case 68:
                    h(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }
}
