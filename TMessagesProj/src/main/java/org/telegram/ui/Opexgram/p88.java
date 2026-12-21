package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class p88 extends x2 {
    public static final Parcelable.Creator<p88> CREATOR = new z68((byte) 14);
    public final jk8 a;
    public final jk8 b;

    public p88(jk8 jk8Var, jk8 jk8Var2) {
        this.a = jk8Var;
        this.b = jk8Var2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p88)) {
            return false;
        }
        p88 p88Var = (p88) obj;
        return rx8.a(this.a, p88Var.a) && rx8.a(this.b, p88Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        jk8 jk8Var = this.a;
        d09.c(parcel, 1, jk8Var == null ? null : jk8Var.p());
        jk8 jk8Var2 = this.b;
        d09.c(parcel, 2, jk8Var2 != null ? jk8Var2.p() : null);
        d09.s(parcel, r);
    }
}
