package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class f69 extends x2 implements zk7 {
    public static final Parcelable.Creator<f69> CREATOR = new t99((byte) 2);
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String h;
    public final byte l;
    public final byte n;
    public final byte p;
    public final byte r;
    public final String s;

    public f69(int i, String str, String str2, String str3, String str4, String str5, String str6, byte b, byte b2, byte b3, byte b4, String str7) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.h = str6;
        this.l = b;
        this.n = b2;
        this.p = b3;
        this.r = b4;
        this.s = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f69.class != obj.getClass()) {
            return false;
        }
        f69 f69Var = (f69) obj;
        if (this.a != f69Var.a || this.l != f69Var.l || this.n != f69Var.n || this.p != f69Var.p || this.r != f69Var.r || !this.b.equals(f69Var.b)) {
            return false;
        }
        String str = f69Var.c;
        String str2 = this.c;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (!this.d.equals(f69Var.d) || !this.e.equals(f69Var.e) || !this.f.equals(f69Var.f)) {
            return false;
        }
        String str3 = f69Var.h;
        String str4 = this.h;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = f69Var.s;
        String str6 = this.s;
        return str6 != null ? str6.equals(str5) : str5 == null;
    }

    public final int hashCode() {
        int n = xu0.n((this.a + 31) * 31, 31, this.b);
        String str = this.c;
        int n2 = xu0.n(xu0.n(xu0.n((n + (str != null ? str.hashCode() : 0)) * 31, 31, this.d), 31, this.e), 31, this.f);
        String str2 = this.h;
        int hashCode = (((((((((n2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.l) * 31) + this.n) * 31) + this.p) * 31) + this.r) * 31;
        String str3 = this.s;
        return hashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AncsNotificationParcelable{, id=");
        sb.append(this.a);
        sb.append(", appId='");
        sb.append(this.b);
        sb.append("', dateTime='");
        sb.append(this.c);
        sb.append("', eventId=");
        sb.append((int) this.l);
        sb.append(", eventFlags=");
        xu0.w(sb, this.n, ", categoryId=", this.p, ", categoryCount=");
        sb.append((int) this.r);
        sb.append(", packageName='");
        sb.append(this.s);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        String str = this.b;
        d09.l(parcel, 3, str);
        d09.l(parcel, 4, this.c);
        d09.l(parcel, 5, this.d);
        d09.l(parcel, 6, this.e);
        d09.l(parcel, 7, this.f);
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        d09.l(parcel, 8, str);
        d09.q(parcel, 9, 4);
        parcel.writeInt(this.l);
        d09.q(parcel, 10, 4);
        parcel.writeInt(this.n);
        d09.q(parcel, 11, 4);
        parcel.writeInt(this.p);
        d09.q(parcel, 12, 4);
        parcel.writeInt(this.r);
        d09.l(parcel, 13, this.s);
        d09.s(parcel, r);
    }
}
