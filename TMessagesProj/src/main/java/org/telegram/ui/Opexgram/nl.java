package org.telegram.ui.Opexgram;
import java.util.Map;

public final class nl implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public ol c;

    public final Object clone() {
        try {
            return (nl) super.clone();
        } catch (CloneNotSupportedException e) {
            le6.i(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nl.class == obj.getClass()) {
            nl nlVar = (nl) obj;
            String str = this.a;
            String str2 = nlVar.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = nlVar.b;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        String str = this.a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        String str;
        String str2 = (String) obj;
        ol olVar = this.c;
        String str3 = this.a;
        int g = olVar.g(str3);
        String str4 = "";
        if (g != -1 && (str = olVar.c[g]) != null) {
            str4 = str;
        }
        int g2 = olVar.g(str3);
        if (g2 != -1) {
            olVar.c[g2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
