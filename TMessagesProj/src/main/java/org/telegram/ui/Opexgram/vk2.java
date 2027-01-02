package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class vk2 implements sk2 {
    public static final Pattern i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
    public static final Pattern k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    public static final Pattern m = Pattern.compile("`+");
    public static final Pattern n = Pattern.compile("^`+");
    public static final Pattern o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
    public static final Pattern p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
    public static final Pattern q = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern s = Pattern.compile("\\s+");
    public static final Pattern t = Pattern.compile(" *$");
    public final BitSet a;
    public final BitSet b;
    public final HashMap c;
    public final pr1 d;
    public String e;
    public int f;
    public lf1 g;
    public a40 h;

    public vk2(pr1 pr1Var) {
        ArrayList arrayList = (ArrayList) pr1Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new uk((byte) 0), new uk((byte) 1)), hashMap);
        c(arrayList, hashMap);
        this.c = hashMap;
        Set keySet = hashMap.keySet();
        BitSet bitSet = new BitSet();
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            bitSet.set(((Character) it.next()).charValue());
        }
        this.b = bitSet;
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        this.a = bitSet2;
        this.d = pr1Var;
    }

    public static void b(char c, mf1 mf1Var, HashMap hashMap) {
        if (((mf1) hashMap.put(Character.valueOf(c), mf1Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        vy5 vy5Var;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mf1 mf1Var = (mf1) it.next();
            char e = mf1Var.e();
            char b = mf1Var.b();
            if (e == b) {
                mf1 mf1Var2 = (mf1) hashMap.get(Character.valueOf(e));
                if (mf1Var2 == null || mf1Var2.e() != mf1Var2.b()) {
                    b(e, mf1Var, hashMap);
                } else {
                    if (mf1Var2 instanceof vy5) {
                        vy5Var = (vy5) mf1Var2;
                    } else {
                        vy5 vy5Var2 = new vy5(e);
                        vy5Var2.f(mf1Var2);
                        vy5Var = vy5Var2;
                    }
                    vy5Var.f(mf1Var);
                    hashMap.put(Character.valueOf(e), vy5Var);
                }
            } else {
                b(e, mf1Var, hashMap);
                b(b, mf1Var, hashMap);
            }
        }
    }

    public static void e(ce6 ce6Var, ce6 ce6Var2, int i2) {
        if (ce6Var == null || ce6Var2 == null || ce6Var == ce6Var2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(ce6Var.f);
        n14 n14Var = ce6Var.e;
        n14 n14Var2 = ce6Var2.e;
        while (n14Var != n14Var2) {
            sb.append(((ce6) n14Var).f);
            n14 n14Var3 = n14Var.e;
            n14Var.e();
            n14Var = n14Var3;
        }
        ce6Var.f = sb.toString();
    }

    public static void f(n14 n14Var, n14 n14Var2) {
        ce6 ce6Var = null;
        ce6 ce6Var2 = null;
        int i2 = 0;
        while (n14Var != null) {
            if (n14Var instanceof ce6) {
                ce6Var2 = (ce6) n14Var;
                if (ce6Var == null) {
                    ce6Var = ce6Var2;
                }
                i2 = ce6Var2.f.length() + i2;
            } else {
                e(ce6Var, ce6Var2, i2);
                ce6Var = null;
                ce6Var2 = null;
                i2 = 0;
            }
            if (n14Var == n14Var2) {
                break;
            } else {
                n14Var = n14Var.e;
            }
        }
        e(ce6Var, ce6Var2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x04f2 A[LOOP:0: B:2:0x0013->B:7:0x04f2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x04f9 A[SYNTHETIC] */
    @Override // sk2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, n14 n14Var) {
        int i2;
        n14 yw5Var;
        n14 n14Var2;
        n14 ce6Var = null;
        ce6 ce6Var2;
        lv2 lv2Var = null;
        String d;
        n14 n14Var3 = null;
        int i3;
        boolean z;
        String str2;
        String str3;
        boolean z2;
        boolean z3;
        uk2 uk2Var;
        this.e = str.trim();
        int i4 = 0;
        this.f = 0;
        ce6 ce6Var3 = null;
        this.g = null;
        this.h = null;
        n14 n14Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (n14Var4 instanceof ce6) {
                        ce6 ce6Var4 = (ce6) n14Var4;
                        if (ce6Var4.f.endsWith(" ")) {
                            String str4 = ce6Var4.f;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                ce6Var4.f = xu0.p(end, 0, str4);
                            }
                            yw5Var = end >= 2 ? new xd2() : new yw5();
                            n14Var2 = yw5Var;
                        }
                    }
                    i2 = 0;
                    yw5Var = new yw5();
                    n14Var2 = yw5Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            ce6Var2 = new ce6(qg2.a(d2));
                            n14Var2 = ce6Var2;
                        }
                        n14Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case '[':
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    ce6 ce6Var5 = new ce6("[");
                                    a40 a40Var = this.h;
                                    a40 a40Var2 = new a40(ce6Var5, i5, a40Var, this.g, false);
                                    if (a40Var != null) {
                                        a40Var.g = true;
                                    }
                                    this.h = a40Var2;
                                    n14Var2 = ce6Var5;
                                    break;
                                case '\\':
                                    this.f++;
                                    if (g() == '\n') {
                                        ce6Var = new xd2();
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                ce6 ce6Var6 = new ce6(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                n14Var2 = ce6Var6;
                                                break;
                                            }
                                        }
                                        ce6Var = new ce6("\\");
                                    }
                                    n14Var2 = ce6Var;
                                    break;
                                case ']':
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    a40 a40Var3 = this.h;
                                    if (a40Var3 == null) {
                                        n14Var3 = new ce6("]");
                                        break;
                                    } else {
                                        ce6 ce6Var7 = a40Var3.a;
                                        boolean z4 = a40Var3.c;
                                        if (!a40Var3.f) {
                                            this.h = a40Var3.d;
                                            n14Var3 = new ce6("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = tt8.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = aq1.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = tt8.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = aq1.a(substring2);
                                                        }
                                                        d(pattern);
                                                    } else {
                                                        str3 = null;
                                                    }
                                                    if (g() == ')') {
                                                        this.f++;
                                                        z = true;
                                                    } else {
                                                        this.f = i8;
                                                        z = false;
                                                    }
                                                    if (!z) {
                                                        int i11 = this.f;
                                                        if (i11 < this.e.length() && this.e.charAt(this.f) == '[') {
                                                            int i12 = this.f + 1;
                                                            int b = tt8.b(i12, this.e);
                                                            int i13 = b - i12;
                                                            if (b != -1 && i13 <= 999 && b < this.e.length() && this.e.charAt(b) == ']') {
                                                                this.f = b + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !a40Var3.g ? this.e.substring(a40Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = aq1.a;
                                                            zv2 zv2Var = (zv2) ((Map) this.d.c).get(aq1.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (zv2Var != null) {
                                                                str2 = zv2Var.g;
                                                                str3 = zv2Var.h;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = this.h.d;
                                                        ce6Var = new ce6("]");
                                                    } else {
                                                        ce6Var = z4 ? new qi2(str2, str3) : new lv2(str2, str3);
                                                        n14 n14Var5 = ce6Var7.e;
                                                        while (n14Var5 != null) {
                                                            n14 n14Var6 = n14Var5.e;
                                                            ce6Var.b(n14Var5);
                                                            n14Var5 = n14Var6;
                                                        }
                                                        h(a40Var3.e);
                                                        n14 n14Var7 = ce6Var.b;
                                                        n14 n14Var8 = ce6Var.c;
                                                        if (n14Var7 != n14Var8) {
                                                            f(n14Var7, n14Var8);
                                                        }
                                                        ce6Var7.e();
                                                        a40 a40Var4 = this.h.d;
                                                        this.h = a40Var4;
                                                        if (!z4) {
                                                            while (a40Var4 != null) {
                                                                if (!a40Var4.c) {
                                                                    a40Var4.f = false;
                                                                }
                                                                a40Var4 = a40Var4.d;
                                                            }
                                                        }
                                                    }
                                                    n14Var2 = ce6Var;
                                                    break;
                                                } else {
                                                    z = false;
                                                }
                                            } else {
                                                i3 = 1;
                                                z = false;
                                                str2 = null;
                                            }
                                            str3 = null;
                                            if (!z) {
                                            }
                                            if (z) {
                                            }
                                            n14Var2 = ce6Var;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        mf1 mf1Var = (mf1) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < mf1Var.c()) {
                                            this.f = i15;
                                            uk2Var = null;
                                        } else {
                                            String substring4 = i15 == 0 ? "\n" : this.e.substring(i15 - 1, i15);
                                            char g3 = g();
                                            String valueOf = g3 != 0 ? String.valueOf(g3) : "\n";
                                            Pattern pattern3 = i;
                                            boolean matches = pattern3.matcher(substring4).matches();
                                            Pattern pattern4 = r;
                                            boolean matches2 = pattern4.matcher(substring4).matches();
                                            boolean matches3 = pattern3.matcher(valueOf).matches();
                                            boolean matches4 = pattern4.matcher(valueOf).matches();
                                            int i17 = (matches4 || !(!matches3 || matches2 || matches)) ? i4 : 1;
                                            int i18 = (matches2 || !(!matches || matches4 || matches3)) ? i4 : 1;
                                            if (g == '_') {
                                                int i19 = (i17 == 0 || !(i18 == 0 || matches)) ? i4 : 1;
                                                if (i18 == 0 || !(i17 == 0 || matches3)) {
                                                    z3 = i4 != 0;
                                                    z2 = i19 != 0;
                                                } else {
                                                    z3 = true;
                                                    z2 = i19 != 0;
                                                }
                                            } else {
                                                int i20 = (i17 == 0 || g != mf1Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != mf1Var.b()) ? i4 : 1;
                                                z2 = i20 != 0;
                                                z3 = i21 != 0;
                                            }
                                            this.f = i15;
                                            uk2Var = new uk2(i16, z2, z3);
                                        }
                                        if (uk2Var != null) {
                                            int i22 = uk2Var.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            ce6 ce6Var8 = new ce6(this.e.substring(i15, i23));
                                            boolean z5 = uk2Var.c;
                                            boolean z6 = uk2Var.b;
                                            lf1 lf1Var = this.g;
                                            lf1 lf1Var2 = new lf1(ce6Var8, g, z5, z6, lf1Var);
                                            this.g = lf1Var2;
                                            lf1Var2.g = i22;
                                            lf1Var2.h = i22;
                                            if (lf1Var != null) {
                                                lf1Var.f = lf1Var2;
                                            }
                                            n14Var2 = ce6Var8;
                                            i2 = i4;
                                            break;
                                        }
                                        n14Var2 = ce6Var3;
                                        i2 = i4;
                                    } else {
                                        int i24 = this.f;
                                        int length = this.e.length();
                                        while (true) {
                                            int i25 = this.f;
                                            if (i25 != length) {
                                                if (!this.a.get(this.e.charAt(i25))) {
                                                    this.f++;
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                        int i26 = this.f;
                                        if (i24 != i26) {
                                            n14Var2 = new ce6(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        n14Var2 = ce6Var3;
                                        i2 = i4;
                                    }
                                    break;
                            }
                        } else {
                            String d3 = d(n);
                            if (d3 != null) {
                                int i27 = this.f;
                                do {
                                    d = d(m);
                                    if (d == null) {
                                        this.f = i27;
                                        ce6Var2 = new ce6(d3);
                                        n14Var2 = ce6Var2;
                                    }
                                } while (!d.equals(d3));
                                zu0 zu0Var = new zu0();
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (ly8.b(' ', replace, 0, length2) != length2) {
                                        replace = xu0.p(1, 1, replace);
                                    }
                                }
                                zu0Var.f = replace;
                                n14Var3 = zu0Var;
                            }
                            n14Var2 = null;
                        }
                        n14Var2 = n14Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            String p2 = xu0.p(1, 1, d4);
                            lv2Var = new lv2("mailto:".concat(p2), null);
                            lv2Var.b(new ce6(p2));
                        } else {
                            String d5 = d(p);
                            if (d5 != null) {
                                String p3 = xu0.p(1, 1, d5);
                                lv2Var = new lv2(p3, null);
                                lv2Var.b(new ce6(p3));
                            } else {
                                n14Var2 = null;
                                if (n14Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        tg2 tg2Var = new tg2();
                                        tg2Var.f = d6;
                                        n14Var2 = tg2Var;
                                    } else {
                                        n14Var2 = null;
                                    }
                                }
                            }
                        }
                        n14Var2 = lv2Var;
                        if (n14Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        ce6 ce6Var9 = new ce6("![");
                        a40 a40Var5 = this.h;
                        a40 a40Var6 = new a40(ce6Var9, i28, a40Var5, this.g, true);
                        if (a40Var5 != null) {
                            a40Var5.g = true;
                        }
                        this.h = a40Var6;
                        n14Var2 = ce6Var9;
                        i2 = 0;
                    } else {
                        ce6Var = new ce6("!");
                        n14Var2 = ce6Var;
                        i2 = 0;
                    }
                }
                if (n14Var2 != null) {
                    n14Var4 = n14Var2;
                    if (n14Var4 != null) {
                        h(null);
                        n14 n14Var9 = n14Var.b;
                        n14 n14Var10 = n14Var.c;
                        if (n14Var9 == n14Var10) {
                            return;
                        }
                        f(n14Var9, n14Var10);
                        return;
                    }
                    n14Var.b(n14Var4);
                    i4 = i2;
                    ce6Var3 = null;
                } else {
                    this.f++;
                    ce6Var3 = new ce6(String.valueOf(g));
                }
            }
            n14Var4 = ce6Var3;
            if (n14Var4 != null) {
            }
        }
    }

    public final String d(Pattern pattern) {
        if (this.f >= this.e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.e);
        matcher.region(this.f, this.e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f = matcher.end();
        return matcher.group();
    }

    public final char g() {
        if (this.f < this.e.length()) {
            return this.e.charAt(this.f);
        }
        return (char) 0;
    }

    public final void h(lf1 lf1Var) {
        boolean z;
        n14 n14Var;
        HashMap hashMap = new HashMap();
        lf1 lf1Var2 = this.g;
        while (lf1Var2 != null) {
            lf1 lf1Var3 = lf1Var2.e;
            if (lf1Var3 == lf1Var) {
                break;
            } else {
                lf1Var2 = lf1Var3;
            }
        }
        while (lf1Var2 != null) {
            ce6 ce6Var = lf1Var2.a;
            char c = lf1Var2.b;
            mf1 mf1Var = (mf1) this.c.get(Character.valueOf(c));
            if (!lf1Var2.d || mf1Var == null) {
                lf1Var2 = lf1Var2.f;
            } else {
                char e = mf1Var.e();
                lf1 lf1Var4 = lf1Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    lf1Var4 = lf1Var4.e;
                    if (lf1Var4 == null || lf1Var4 == lf1Var || lf1Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (lf1Var4.c && lf1Var4.b == e) {
                        i2 = mf1Var.d(lf1Var4, lf1Var2);
                        z2 = true;
                        if (i2 > 0) {
                            z = true;
                            break;
                        }
                    }
                }
                z = z2;
                z2 = false;
                if (z2) {
                    ce6 ce6Var2 = lf1Var4.a;
                    lf1Var4.g -= i2;
                    lf1Var2.g -= i2;
                    ce6Var2.f = xu0.p(i2, 0, ce6Var2.f);
                    ce6Var.f = xu0.p(i2, 0, ce6Var.f);
                    lf1 lf1Var5 = lf1Var2.e;
                    while (lf1Var5 != null && lf1Var5 != lf1Var4) {
                        lf1 lf1Var6 = lf1Var5.e;
                        i(lf1Var5);
                        lf1Var5 = lf1Var6;
                    }
                    if (ce6Var2 != ce6Var && (n14Var = ce6Var2.e) != ce6Var) {
                        f(n14Var, ce6Var.d);
                    }
                    mf1Var.a(ce6Var2, ce6Var, i2);
                    if (lf1Var4.g == 0) {
                        lf1Var4.a.e();
                        i(lf1Var4);
                    }
                    if (lf1Var2.g == 0) {
                        lf1 lf1Var7 = lf1Var2.f;
                        ce6Var.e();
                        i(lf1Var2);
                        lf1Var2 = lf1Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), lf1Var2.e);
                        if (!lf1Var2.c) {
                            i(lf1Var2);
                        }
                    }
                    lf1Var2 = lf1Var2.f;
                }
            }
        }
        while (true) {
            lf1 lf1Var8 = this.g;
            if (lf1Var8 == null || lf1Var8 == lf1Var) {
                return;
            } else {
                i(lf1Var8);
            }
        }
    }

    public final void i(lf1 lf1Var) {
        lf1 lf1Var2 = lf1Var.e;
        if (lf1Var2 != null) {
            lf1Var2.f = lf1Var.f;
        }
        lf1 lf1Var3 = lf1Var.f;
        if (lf1Var3 == null) {
            this.g = lf1Var2;
        } else {
            lf1Var3.e = lf1Var2;
        }
    }
}
