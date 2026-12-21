package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class nr extends q03 {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final qr g;

    public nr(long j, Integer num, long j2, byte[] bArr, String str, long j3, qr qrVar) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = qrVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q03)) {
            return false;
        }
        q03 q03Var = (q03) obj;
        nr nrVar = (nr) q03Var;
        if (this.a != nrVar.a) {
            return false;
        }
        Integer num = nrVar.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (this.c != nrVar.c) {
            return false;
        }
        if (!Arrays.equals(this.d, (q03Var instanceof nr ? (nr) q03Var : nrVar).d)) {
            return false;
        }
        String str = nrVar.e;
        String str2 = this.e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f != nrVar.f) {
            return false;
        }
        qr qrVar = nrVar.g;
        qr qrVar2 = this.g;
        return qrVar2 == null ? qrVar == null : qrVar2.equals(qrVar);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j2 = this.c;
        int hashCode2 = (((hashCode ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.f;
        int i2 = (hashCode3 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        qr qrVar = this.g;
        return i2 ^ (qrVar != null ? qrVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }
}
