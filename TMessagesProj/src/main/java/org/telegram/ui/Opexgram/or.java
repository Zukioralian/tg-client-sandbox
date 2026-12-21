package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class or extends t03 {
    public final long a;
    public final long b;
    public final er c;
    public final Integer d;
    public final String e;
    public final ArrayList f;

    public or(long j, long j2, er erVar, Integer num, String str, ArrayList arrayList) {
        d65 d65Var = d65.a;
        this.a = j;
        this.b = j2;
        this.c = erVar;
        this.d = num;
        this.e = str;
        this.f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t03)) {
            return false;
        }
        or orVar = (or) ((t03) obj);
        if (this.a != orVar.a || this.b != orVar.b || !this.c.equals(orVar.c)) {
            return false;
        }
        Integer num = orVar.d;
        Integer num2 = this.d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str = orVar.e;
        String str2 = this.e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f.equals(orVar.f)) {
            return false;
        }
        Object obj2 = d65.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int hashCode = (((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.c.hashCode()) * 1000003;
        Integer num = this.d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        return ((((hashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f.hashCode()) * 1000003) ^ d65.a.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + d65.a + "}";
    }
}
