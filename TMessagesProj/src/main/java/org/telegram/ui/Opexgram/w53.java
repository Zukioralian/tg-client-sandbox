package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;

public final class w53 {
    public final di a;

    public w53(s77 s77Var, u77 u77Var, zz4 zz4Var) {
        this.a = new di((Object) s77Var, (Object) u77Var, (Object) zz4Var, (byte) 26);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(di diVar, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        u77 u77Var;
        int size2;
        int h2;
        s77 s77Var = (s77) diVar.b;
        int i2 = au1.c;
        int i3 = 1;
        int g = jv0.g(1);
        t77 t77Var = w77.d;
        if ((Object) s77Var == t77Var) {
            g <<= 1;
        }
        switch (s77Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                int i4 = i + g;
                u77Var = (u77) diVar.c;
                int g2 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                    g2 <<= 1;
                }
                switch (u77Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i3 = 8;
                        break;
                    case 1:
                        ((Float) obj2).getClass();
                        i3 = 4;
                        break;
                    case 2:
                        i3 = jv0.i(((Long) obj2).longValue());
                        break;
                    case 3:
                        i3 = jv0.i(((Long) obj2).longValue());
                        break;
                    case 4:
                        i3 = jv0.i(((Integer) obj2).intValue());
                        break;
                    case 5:
                        ((Long) obj2).getClass();
                        i3 = 8;
                        break;
                    case 6:
                        ((Integer) obj2).getClass();
                        i3 = 4;
                        break;
                    case 7:
                        ((Boolean) obj2).getClass();
                        break;
                    case 8:
                        if (obj2 instanceof t60) {
                            size2 = ((t60) obj2).size();
                            h2 = jv0.h(size2);
                            i3 = h2 + size2;
                            break;
                        } else {
                            i3 = jv0.f((String) obj2);
                        }
                    case 9:
                        i3 = ((w52) ((l2) obj2)).a(null);
                        break;
                    case 10:
                        size2 = ((w52) ((l2) obj2)).a(null);
                        h2 = jv0.h(size2);
                        i3 = h2 + size2;
                        break;
                    case 11:
                        if (obj2 instanceof t60) {
                            size2 = ((t60) obj2).size();
                            h2 = jv0.h(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            h2 = jv0.h(size2);
                        }
                        i3 = h2 + size2;
                        break;
                    case 12:
                        i3 = jv0.h(((Integer) obj2).intValue());
                        break;
                    case 13:
                        i3 = jv0.i(((Integer) obj2).intValue());
                        break;
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        ((Integer) obj2).getClass();
                        i3 = 4;
                        break;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        ((Long) obj2).getClass();
                        i3 = 8;
                        break;
                    case 16:
                        int intValue = ((Integer) obj2).intValue();
                        i3 = jv0.h((intValue << 1) ^ (intValue >> 31));
                        break;
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        long longValue = ((Long) obj2).longValue();
                        i3 = jv0.i((longValue << 1) ^ (longValue >> 63));
                        break;
                    default:
                        h12.h("There is no way to get here, but the compiler thinks otherwise.");
                        break;
                }
            case 1:
                ((Float) obj).getClass();
                i = 4;
                int i42 = i + g;
                u77Var = (u77) diVar.c;
                int g22 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 2:
                i = jv0.i(((Long) obj).longValue());
                int i422 = i + g;
                u77Var = (u77) diVar.c;
                int g222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 3:
                i = jv0.i(((Long) obj).longValue());
                int i4222 = i + g;
                u77Var = (u77) diVar.c;
                int g2222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 4:
                i = jv0.i(((Integer) obj).intValue());
                int i42222 = i + g;
                u77Var = (u77) diVar.c;
                int g22222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 5:
                ((Long) obj).getClass();
                i = 8;
                int i422222 = i + g;
                u77Var = (u77) diVar.c;
                int g222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 6:
                ((Integer) obj).getClass();
                i = 4;
                int i4222222 = i + g;
                u77Var = (u77) diVar.c;
                int g2222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 7:
                ((Boolean) obj).getClass();
                i = 1;
                int i42222222 = i + g;
                u77Var = (u77) diVar.c;
                int g22222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 8:
                if (obj instanceof t60) {
                    size = ((t60) obj).size();
                    h = jv0.h(size);
                    i = size + h;
                    int i422222222 = i + g;
                    u77Var = (u77) diVar.c;
                    int g222222222 = jv0.g(2);
                    if ((Object) u77Var == t77Var) {
                    }
                    switch (u77Var.ordinal()) {
                    }
                } else {
                    i = jv0.f((String) obj);
                    int i4222222222 = i + g;
                    u77Var = (u77) diVar.c;
                    int g2222222222 = jv0.g(2);
                    if ((Object) u77Var == t77Var) {
                    }
                    switch (u77Var.ordinal()) {
                    }
                }
            case 9:
                i = ((w52) ((l2) obj)).a(null);
                int i42222222222 = i + g;
                u77Var = (u77) diVar.c;
                int g22222222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 10:
                size = ((w52) ((l2) obj)).a(null);
                h = jv0.h(size);
                i = size + h;
                int i422222222222 = i + g;
                u77Var = (u77) diVar.c;
                int g222222222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 11:
                if (obj instanceof t60) {
                    size = ((t60) obj).size();
                    h = jv0.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = jv0.h(size);
                }
                i = size + h;
                int i4222222222222 = i + g;
                u77Var = (u77) diVar.c;
                int g2222222222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 12:
                i = jv0.h(((Integer) obj).intValue());
                int i42222222222222 = i + g;
                u77Var = (u77) diVar.c;
                int g22222222222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 13:
                i = jv0.i(((Integer) obj).intValue());
                int i422222222222222 = i + g;
                u77Var = (u77) diVar.c;
                int g222222222222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((Integer) obj).getClass();
                i = 4;
                int i4222222222222222 = i + g;
                u77Var = (u77) diVar.c;
                int g2222222222222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((Long) obj).getClass();
                i = 8;
                int i42222222222222222 = i + g;
                u77Var = (u77) diVar.c;
                int g22222222222222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case 16:
                int intValue2 = ((Integer) obj).intValue();
                i = jv0.h((intValue2 << 1) ^ (intValue2 >> 31));
                int i422222222222222222 = i + g;
                u77Var = (u77) diVar.c;
                int g222222222222222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                long longValue2 = ((Long) obj).longValue();
                i = jv0.i((longValue2 << 1) ^ (longValue2 >> 63));
                int i4222222222222222222 = i + g;
                u77Var = (u77) diVar.c;
                int g2222222222222222222 = jv0.g(2);
                if ((Object) u77Var == t77Var) {
                }
                switch (u77Var.ordinal()) {
                }
            default:
                h12.h("There is no way to get here, but the compiler thinks otherwise.");
                break;
        }
        return 0;
    }
}
