package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class nt1 extends x2 {
    public static final Parcelable.Creator<nt1> CREATOR = new yi7((byte) 18);
    public final String a;
    public final int b;
    public final long c;
    public final boolean d;

    public nt1(String str, int i, long j, boolean z) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    public final long b() {
        long j = this.c;
        return j == -1 ? this.b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nt1) {
            nt1 nt1Var = (nt1) obj;
            if (rx8.a(this.a, nt1Var.a) && b() == nt1Var.b() && this.d == nt1Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b()), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        pr1 pr1Var = new pr1(this);
        pr1Var.o(this.a, "name");
        pr1Var.o(Long.valueOf(b()), "version");
        pr1Var.o(Boolean.valueOf(this.d), "is_fully_rolled_out");
        return pr1Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        long b = b();
        d09.q(parcel, 3, 8);
        parcel.writeLong(b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        d09.s(parcel, r);
    }

    public nt1(String str, long j) {
        this(str, -1, j, false);
    }
}
