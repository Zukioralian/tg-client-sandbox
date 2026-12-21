package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class ij9 extends x2 {
    public static final Parcelable.Creator<ij9> CREATOR = new t99((byte) 21);
    public final long a;
    public final jk8 b;
    public final jk8 c;
    public final jk8 d;

    public ij9(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        vy8.h(bArr);
        jk8 o = jk8.o(bArr.length, bArr);
        vy8.h(bArr2);
        jk8 o2 = jk8.o(bArr2.length, bArr2);
        vy8.h(bArr3);
        jk8 o3 = jk8.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ij9)) {
            return false;
        }
        ij9 ij9Var = (ij9) obj;
        return this.a == ij9Var.a && rx8.a(this.b, ij9Var.b) && rx8.a(this.c, ij9Var.c) && rx8.a(this.d, ij9Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        d09.c(parcel, 2, this.b.p());
        d09.c(parcel, 3, this.c.p());
        d09.c(parcel, 4, this.d.p());
        d09.s(parcel, r);
    }
}
