package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class bd6 extends v0 {
    public final ArrayList c;
    public final ArrayList d;
    public final ad6 a = new ad6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public bd6(ArrayList arrayList, ArrayList arrayList2) {
        this.c = arrayList;
        this.d = arrayList2;
    }

    public static ArrayList i(CharSequence charSequence) {
        String trim = charSequence.toString().trim();
        if (trim.startsWith("|")) {
            trim = trim.substring(1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < trim.length()) {
            char charAt = trim.charAt(i);
            if (charAt == '\\') {
                int i2 = i + 1;
                if (i2 >= trim.length() || trim.charAt(i2) != '|') {
                    sb.append('\\');
                } else {
                    sb.append('|');
                    i = i2;
                }
            } else if (charAt != '|') {
                sb.append(charAt);
            } else {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
            i++;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    @Override // v0
    public final void a(CharSequence charSequence) {
        if (this.e) {
            this.e = false;
        } else {
            this.b.add(charSequence);
        }
    }

    @Override // v0
    public final zx e() {
        return this.a;
    }

    @Override // v0
    public final void g(sk2 sk2Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        hd6 hd6Var = new hd6();
        ad6 ad6Var = this.a;
        ad6Var.b(hd6Var);
        n14 id6Var = new id6();
        hd6Var.b(id6Var);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            gd6 gd6Var = new gd6();
            if (i < arrayList.size()) {
                gd6Var.g = (fd6) arrayList.get(i);
            }
            sk2Var.a(str.trim(), gd6Var);
            gd6Var.f = true;
            id6Var.b(gd6Var);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        n14 n14Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            n14 id6Var2 = new id6();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                gd6 gd6Var2 = new gd6();
                if (i4 < arrayList.size()) {
                    gd6Var2.g = (fd6) arrayList.get(i4);
                }
                sk2Var.a(str2.trim(), gd6Var2);
                id6Var2.b(gd6Var2);
                i4++;
            }
            if (n14Var == null) {
                n14Var = new cd6();
                ad6Var.b(n14Var);
            }
            n14Var.b(id6Var2);
        }
    }

    @Override // v0
    public final cv0 h(jk1 jk1Var) {
        if (jk1Var.a.toString().contains("|")) {
            return cv0.a(jk1Var.b);
        }
        return null;
    }
}
