package org.telegram.ui.Opexgram;

public final class zz6 implements su3 {
    public final String a;
    public final String b;

    public zz6(String str, String str2) {
        this.a = qv7.d(str);
        this.b = str2;
    }

    @Override // su3
    public final t02 a() {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // su3
    public final void b(fe3 fe3Var) {
        String str = this.a;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    c = 0;
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    c = 1;
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    c = 2;
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    c = 3;
                    break;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    c = 4;
                    break;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    c = 5;
                    break;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    c = 6;
                    break;
                }
                break;
            case 905239725:
                if (str.equals("DISCSUBTITLE")) {
                    c = 7;
                    break;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    c = '\b';
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c = '\t';
                    break;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c = '\n';
                    break;
                }
                break;
        }
        String str2 = this.b;
        switch (c) {
            case 0:
                Integer f = wr8.f(str2);
                if (f != null) {
                    fe3Var.p = f;
                    break;
                }
                break;
            case 1:
                Integer f2 = wr8.f(str2);
                if (f2 != null) {
                    fe3Var.E = f2;
                    break;
                }
                break;
            case 2:
                Integer f3 = wr8.f(str2);
                if (f3 != null) {
                    fe3Var.o = f3;
                    break;
                }
                break;
            case 3:
                fe3Var.c = str2;
                break;
            case 4:
                fe3Var.F = str2;
                break;
            case 5:
                fe3Var.a = str2;
                break;
            case 6:
                fe3Var.g = str2;
                break;
            case 7:
                fe3Var.C = str2;
                break;
            case '\b':
                Integer f4 = wr8.f(str2);
                if (f4 != null) {
                    fe3Var.D = f4;
                    break;
                }
                break;
            case '\t':
                fe3Var.d = str2;
                break;
            case '\n':
                fe3Var.b = str2;
                break;
        }
    }

    @Override // su3
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zz6.class == obj.getClass()) {
            zz6 zz6Var = (zz6) obj;
            if (this.a.equals(zz6Var.a) && this.b.equals(zz6Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + xu0.n(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
