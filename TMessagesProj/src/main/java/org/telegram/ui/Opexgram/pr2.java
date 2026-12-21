package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class pr2 extends x2 {
    public static final Parcelable.Creator<pr2> CREATOR = new up9((byte) 4);
    public final long a;
    public final int b;
    public final boolean c;
    public final String d;
    public final rw7 e;

    public pr2(long j, int i, boolean z, String str, rw7 rw7Var) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = rw7Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pr2)) {
            return false;
        }
        pr2 pr2Var = (pr2) obj;
        return this.a == pr2Var.a && this.b == pr2Var.b && this.c == pr2Var.c && rx8.a(this.d, pr2Var.d) && rx8.a(this.e, pr2Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder n = nv1.n("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            n.append("maxAge=");
            lz7.a(n, j);
        }
        int i = this.b;
        if (i != 0) {
            n.append(", ");
            if (i == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i != 2) {
                    eu4.f();
                    return null;
                }
                str = "GRANULARITY_FINE";
            }
            n.append(str);
        }
        if (this.c) {
            n.append(", bypass");
        }
        String str2 = this.d;
        if (str2 != null) {
            n.append(", moduleId=");
            n.append(str2);
        }
        rw7 rw7Var = this.e;
        if (rw7Var != null) {
            n.append(", impersonation=");
            n.append(rw7Var);
        }
        n.append(']');
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.l(parcel, 4, this.d);
        d09.k(parcel, 5, this.e, i);
        d09.s(parcel, r);
    }
}
