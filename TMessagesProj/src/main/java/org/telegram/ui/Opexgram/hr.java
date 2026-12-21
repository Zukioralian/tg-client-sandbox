package org.telegram.ui.Opexgram;
import java.util.HashMap;

public final class hr {
    public final String a;
    public final Integer b;
    public final hp1 c;
    public final long d;
    public final long e;
    public final HashMap f;

    public hr(String str, Integer num, hp1 hp1Var, long j, long j2, HashMap hashMap) {
        this.a = str;
        this.b = num;
        this.c = hp1Var;
        this.d = j;
        this.e = j2;
        this.f = hashMap;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final ag c() {
        ag agVar = new ag();
        String str = this.a;
        if (str == null) {
            f67.j("Null transportName");
            return null;
        }
        agVar.a = str;
        agVar.b = this.b;
        hp1 hp1Var = this.c;
        if (hp1Var == null) {
            f67.j("Null encodedPayload");
            return null;
        }
        agVar.c = hp1Var;
        agVar.d = Long.valueOf(this.d);
        agVar.e = Long.valueOf(this.e);
        agVar.f = new HashMap(this.f);
        return agVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hr)) {
            return false;
        }
        hr hrVar = (hr) obj;
        if (!this.a.equals(hrVar.a)) {
            return false;
        }
        Integer num = hrVar.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        return this.c.equals(hrVar.c) && this.d == hrVar.d && this.e == hrVar.e && this.f.equals(hrVar.f);
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (hashCode2 ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        long j2 = this.e;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
