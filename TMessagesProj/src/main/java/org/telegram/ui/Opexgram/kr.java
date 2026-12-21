package org.telegram.ui.Opexgram;

public final class kr {
    public final String a;
    public final String b;
    public final String c;
    public final yr d;
    public final int e;

    public kr(String str, String str2, String str3, yr yrVar, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = yrVar;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kr)) {
            return false;
        }
        kr krVar = (kr) obj;
        String str = krVar.a;
        String str2 = this.a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = krVar.b;
        String str4 = this.b;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = krVar.c;
        String str6 = this.c;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        yr yrVar = krVar.d;
        yr yrVar2 = this.d;
        if (yrVar2 == null) {
            if (yrVar != null) {
                return false;
            }
        } else if (!yrVar2.equals(yrVar)) {
            return false;
        }
        int i = krVar.e;
        int i2 = this.e;
        return i2 == 0 ? i == 0 : yz4.c(i2, i);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.b;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.c;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        yr yrVar = this.d;
        int hashCode4 = (hashCode3 ^ (yrVar == null ? 0 : yrVar.hashCode())) * 1000003;
        int i = this.e;
        return hashCode4 ^ (i != 0 ? yz4.E(i) : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.a);
        sb.append(", fid=");
        sb.append(this.b);
        sb.append(", refreshToken=");
        sb.append(this.c);
        sb.append(", authToken=");
        sb.append(this.d);
        sb.append(", responseCode=");
        int i = this.e;
        sb.append(i != 1 ? i != 2 ? "null" : "BAD_CONFIG" : "OK");
        sb.append("}");
        return sb.toString();
    }
}
