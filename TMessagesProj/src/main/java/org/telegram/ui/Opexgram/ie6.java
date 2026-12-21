package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Objects;
import java.util.ArrayList;

public final class ie6 extends mi2 {
    public final String b;
    public final sj2 c;

    public ie6(String str, String str2, gb5 gb5Var) {
        super(str);
        wy8.g(!gb5Var.isEmpty());
        this.b = str2;
        sj2 q = sj2.q(gb5Var);
        this.c = q;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // mi2, su3
    public final void b(fe3 fe3Var) {
        char c;
        Integer valueOf;
        String str = this.a;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 2581856:
                if (str.equals("TPOS")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 2584864:
                if (str.equals("TSST")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        sj2 sj2Var = this.c;
        try {
            switch (c) {
                case 0:
                case '\n':
                    fe3Var.c = (CharSequence) sj2Var.get(0);
                    break;
                case 1:
                case 11:
                    fe3Var.A = (CharSequence) sj2Var.get(0);
                    break;
                case 2:
                case '\r':
                    String str2 = (String) sj2Var.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    fe3Var.u = Integer.valueOf(parseInt);
                    fe3Var.v = Integer.valueOf(parseInt2);
                    break;
                case 3:
                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    fe3Var.b = (CharSequence) sj2Var.get(0);
                    break;
                case 4:
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    fe3Var.d = (CharSequence) sj2Var.get(0);
                    break;
                case 5:
                case 20:
                    fe3Var.B = (CharSequence) sj2Var.get(0);
                    break;
                case 6:
                case 22:
                    String str3 = (String) sj2Var.get(0);
                    String str4 = et6.a;
                    String[] split = str3.split("/", -1);
                    int parseInt3 = Integer.parseInt(split[0]);
                    valueOf = split.length > 1 ? Integer.valueOf(Integer.parseInt(split[1])) : null;
                    fe3Var.o = Integer.valueOf(parseInt3);
                    fe3Var.p = valueOf;
                    break;
                case 7:
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    fe3Var.a = (CharSequence) sj2Var.get(0);
                    break;
                case '\b':
                case 16:
                    fe3Var.z = (CharSequence) sj2Var.get(0);
                    break;
                case '\t':
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    fe3Var.t = Integer.valueOf(Integer.parseInt((String) sj2Var.get(0)));
                    break;
                case '\f':
                    Integer f = wr8.f((String) sj2Var.get(0));
                    if (f != null) {
                        String a = ni2.a(f.intValue());
                        if (a != null) {
                            fe3Var.F = a;
                            break;
                        }
                    } else {
                        fe3Var.F = (CharSequence) sj2Var.get(0);
                        break;
                    }
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    ArrayList d = d((String) sj2Var.get(0));
                    int size = d.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                fe3Var.v = (Integer) d.get(2);
                            }
                        }
                        fe3Var.u = (Integer) d.get(1);
                    }
                    fe3Var.t = (Integer) d.get(0);
                    break;
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    ArrayList d2 = d((String) sj2Var.get(0));
                    int size2 = d2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                fe3Var.y = (Integer) d2.get(2);
                            }
                        }
                        fe3Var.x = (Integer) d2.get(1);
                    }
                    fe3Var.w = (Integer) d2.get(0);
                    break;
                case 21:
                    String str5 = (String) sj2Var.get(0);
                    String str6 = et6.a;
                    String[] split2 = str5.split("/", -1);
                    int parseInt4 = Integer.parseInt(split2[0]);
                    valueOf = split2.length > 1 ? Integer.valueOf(Integer.parseInt(split2[1])) : null;
                    fe3Var.D = Integer.valueOf(parseInt4);
                    fe3Var.E = valueOf;
                    break;
                case 23:
                    fe3Var.C = (CharSequence) sj2Var.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ie6.class != obj.getClass()) {
            return false;
        }
        ie6 ie6Var = (ie6) obj;
        return this.a.equals(ie6Var.a) && Objects.equals(this.b, ie6Var.b) && this.c.equals(ie6Var.c);
    }

    public final int hashCode() {
        int n = xu0.n(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((n + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // mi2
    public final String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.c;
    }
}
