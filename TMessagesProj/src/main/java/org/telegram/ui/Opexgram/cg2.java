package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class cg2 {
    public final wf2 a;
    public final boolean b;
    public final HashMap c;
    public final HashMap d;
    public final HashMap e;
    public sj2 f;
    public sj2 g;
    public sj2 h;
    public sj2 i;

    public cg2(wf2 wf2Var) {
        this.a = wf2Var;
        this.b = wf2Var.n != null;
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
    }

    public static void e(String str, String str2, HashMap hashMap) {
        try {
        if (!hashMap.containsKey(str) || str2.equals(hashMap.get(str))) {
            hashMap.put(str, str2);
            return;
        }
        throw wr4.b("The group ID " + str + " is associated with more than one pathway from variants", null);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final sj2 a(List list, HashMap hashMap) {
        try {
        boolean z;
        cg2 cg2Var;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        int i = 0;
        while (true) {
            int size = list.size();
            z = this.b;
            String str = null;
            if (i >= size) {
                break;
            }
            uf2 uf2Var = (uf2) list.get(i);
            Uri uri = uf2Var.a;
            dg2 dg2Var = new dg2(uf2Var.b, uf2Var.e, uf2Var.d);
            if (z && (str = (String) hashMap.get(uf2Var.c)) == null) {
                cg2Var = this;
            } else {
                Uri uri2 = uf2Var.a;
                cg2Var = this;
                cg2Var.d(uri2, str, i, arrayList, dg2Var, hashMap2, hashMap3);
            }
            i++;
        }
        cg2 cg2Var2 = this;
        if (z) {
            eg2 eg2Var = (eg2) cg2Var2.f.get(0);
            eg2Var.getClass();
            ek2 a = eg2Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((eg2) arrayList.get(i2)).a().equals(a)) {
                    throw wr4.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return sj2.q(arrayList);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final sj2 b(int i) {
        c();
        wf2 wf2Var = this.a;
        if (i == 1) {
            sj2 sj2Var = this.g;
            if (sj2Var != null) {
                return sj2Var;
            }
            sj2 a = a(wf2Var.f, this.c);
            this.g = a;
            return a;
        }
        if (i == 2) {
            sj2 sj2Var2 = this.h;
            if (sj2Var2 != null) {
                return sj2Var2;
            }
            sj2 a2 = a(wf2Var.g, this.d);
            this.h = a2;
            return a2;
        }
        if (i != 3) {
            bq2.j("Invalid type for creating rendition redundant group list");
            return null;
        }
        sj2 sj2Var3 = this.i;
        if (sj2Var3 != null) {
            return sj2Var3;
        }
        sj2 a3 = a(wf2Var.h, this.e);
        this.i = a3;
        return a3;
    }

    public final void c() {
        try {
        boolean z;
        if (this.f == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                wf2 wf2Var = this.a;
                int size = wf2Var.e.size();
                z = this.b;
                if (i >= size) {
                    break;
                }
                vf2 vf2Var = (vf2) wf2Var.e.get(i);
                cg2 cg2Var = this;
                String d = cg2Var.d(vf2Var.a, vf2Var.g, i, arrayList, new dg2(vf2Var.b, vf2Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = vf2Var.c;
                    if (str != null) {
                        e(str, d, cg2Var.c);
                    }
                    String str2 = vf2Var.d;
                    if (str2 != null) {
                        e(str2, d, cg2Var.d);
                    }
                    String str3 = vf2Var.e;
                    if (str3 != null) {
                        e(str3, d, cg2Var.e);
                    }
                }
                i++;
            }
            cg2 cg2Var2 = this;
            sj2 q = sj2.q(arrayList);
            cg2Var2.f = q;
            if (z) {
                eg2 eg2Var = (eg2) q.get(0);
                eg2Var.getClass();
                ek2 a = eg2Var.a();
                for (int i2 = 1; i2 < cg2Var2.f.size(); i2++) {
                    if (!((eg2) cg2Var2.f.get(i2)).a().equals(a)) {
                        throw wr4.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final String d(Uri uri, String str, int i, ArrayList arrayList, dg2 dg2Var, HashMap hashMap, HashMap hashMap2) {
        try {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(dg2Var);
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(dg2Var, 1);
                str = ".";
            } else {
                hashMap2.put(dg2Var, 0);
            }
            eg2 eg2Var = new eg2(dg2Var, str, uri, i);
            hashMap.put(dg2Var, Integer.valueOf(arrayList.size()));
            arrayList.add(eg2Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(dg2Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.b && intValue >= 1) {
                throw wr4.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                wy8.b(i4, "invalid count: %s", i4 >= 0);
                str2 = i4 == 0 ? "" : ".";
            } else {
                long j = i4;
                int i5 = (int) j;
                if (i5 != j) {
                    throw new ArrayIndexOutOfBoundsException(x93.h(j, "Required array size too large: "));
                }
                char[] cArr = new char[i5];
                ".".getChars(0, 1, cArr, 0);
                while (true) {
                    i2 = i5 - i3;
                    if (i3 >= i2) {
                        break;
                    }
                    System.arraycopy(cArr, 0, cArr, i3, i3);
                    i3 <<= 1;
                }
                System.arraycopy(cArr, 0, cArr, i3, i2);
                str2 = new String(cArr);
            }
            hashMap2.put(dg2Var, Integer.valueOf(i4));
            str = str2;
        }
        eg2 eg2Var2 = (eg2) arrayList.get(num.intValue());
        Uri uri2 = (Uri) eg2Var2.b.get(str);
        if (uri2 == null || uri.equals(uri2)) {
            eg2Var2.b.put(str, uri);
            if (i != -1) {
                eg2Var2.c.add(Integer.valueOf(i));
            }
            return str;
        }
        throw wr4.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
