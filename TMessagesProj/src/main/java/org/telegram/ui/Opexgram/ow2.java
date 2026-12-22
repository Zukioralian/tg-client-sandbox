package org.telegram.ui.Opexgram;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public final class ow2 implements js {
    public final gb5 a;
    public final int b;

    public ow2(int i, gb5 gb5Var) {
        this.b = i;
        this.a = gb5Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ow2 b(sr4 sr4Var, int i) {
        js a96Var;
        String str;
        int i2 = 4;
        uz7.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i3 = sr4Var.c;
        int i4 = -2;
        int i5 = 0;
        while (sr4Var.a() > 8) {
            int o = sr4Var.o();
            int o2 = sr4Var.b + sr4Var.o();
            sr4Var.M(o2);
            if (o != 1414744396) {
                os osVar = null;
                switch (o) {
                    case 1718776947:
                        if (i4 == 2) {
                            sr4Var.O(i2);
                            int o3 = sr4Var.o();
                            int o4 = sr4Var.o();
                            sr4Var.O(i2);
                            int o5 = sr4Var.o();
                            switch (o5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = "video/mp42";
                                    break;
                                case 859066445:
                                    str = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = "video/mjpeg";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                s02 s02Var = new s02();
                                s02Var.z = o3;
                                s02Var.A = o4;
                                s02Var.s = ev3.n(str);
                                a96Var = new a96(new t02(s02Var));
                                break;
                            } else {
                                yz4.t(o5, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                a96Var = osVar;
                                break;
                            }
                        } else {
                            if (i4 == 1) {
                                int t = sr4Var.t();
                                String str2 = t != 1 ? t != 85 ? t != 255 ? t != 8192 ? t != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int t2 = sr4Var.t();
                                    int o6 = sr4Var.o();
                                    sr4Var.O(6);
                                    int t3 = sr4Var.t();
                                    String str3 = et6.a;
                                    int F = et6.F(t3, ByteOrder.LITTLE_ENDIAN);
                                    int t4 = sr4Var.a() > 0 ? sr4Var.t() : 0;
                                    s02 s02Var2 = new s02();
                                    s02Var2.s = ev3.n(str2);
                                    s02Var2.M = t2;
                                    s02Var2.O = o6;
                                    if (str2.equals("audio/raw") && F != 0) {
                                        s02Var2.P = F;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && t4 > 0) {
                                        byte[] bArr = new byte[t4];
                                        sr4Var.k(0, t4, bArr);
                                        s02Var2.v = sj2.u(bArr);
                                    }
                                    a96Var = new a96(new t02(s02Var2));
                                    break;
                                } else {
                                    yz4.t(t, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                ak7.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(et6.K(i4)));
                            }
                            a96Var = osVar;
                        }
                    case 1751742049:
                        int o7 = sr4Var.o();
                        sr4Var.O(8);
                        int o8 = sr4Var.o();
                        int o9 = sr4Var.o();
                        sr4Var.O(i2);
                        sr4Var.o();
                        sr4Var.O(12);
                        a96Var = new ns(o7, o8, o9);
                        break;
                    case 1752331379:
                        int o10 = sr4Var.o();
                        sr4Var.O(12);
                        sr4Var.o();
                        int o11 = sr4Var.o();
                        int o12 = sr4Var.o();
                        sr4Var.O(i2);
                        int o13 = sr4Var.o();
                        int o14 = sr4Var.o();
                        sr4Var.O(i2);
                        osVar = new os(o10, o11, o12, o13, o14, sr4Var.o());
                        a96Var = osVar;
                        break;
                    case 1852994675:
                        a96Var = new c96(sr4Var.y(sr4Var.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        a96Var = osVar;
                        break;
                }
            } else {
                a96Var = b(sr4Var, sr4Var.o());
            }
            if (a96Var != null) {
                if (a96Var.getType() == 1752331379) {
                    i4 = ((os) a96Var).a();
                }
                int i6 = i5 + 1;
                int b = lj2.b(objArr.length, i6);
                if (b > objArr.length) {
                    objArr = Arrays.copyOf(objArr, b);
                }
                objArr[i5] = a96Var;
                i5 = i6;
            }
            sr4Var.N(o2);
            sr4Var.M(i3);
            i2 = 4;
        }
        return new ow2(i, sj2.o(i5, objArr));
    }

    public final js a(Class cls) {
        qj2 listIterator = this.a.listIterator(0);
        while (listIterator.hasNext()) {
            js jsVar = (js) listIterator.next();
            if (jsVar.getClass() == cls) {
                return jsVar;
            }
        }
        return null;
    }

    @Override // js
    public final int getType() {
        return this.b;
    }
}
