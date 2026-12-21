package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class df extends x2 {
    public static final Parcelable.Creator<df> CREATOR = d50.b;
    public static final df d;
    public final wx0 a;
    public final boolean b;
    public boolean c;

    static {
        df dfVar = new df(null, false);
        dfVar.c = false;
        d = dfVar;
    }

    public df(wx0 wx0Var, boolean z) {
        this.a = wx0Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof df)) {
            return false;
        }
        df dfVar = (df) obj;
        return rx8.a(this.a, dfVar.a) && this.c == dfVar.c && this.b == dfVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return x93.k("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        d09.s(parcel, r);
    }
}
