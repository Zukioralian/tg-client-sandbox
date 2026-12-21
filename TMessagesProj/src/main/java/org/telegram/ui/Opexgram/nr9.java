package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

public final class nr9 extends x2 {
    public static final Parcelable.Creator<nr9> CREATOR = new up9((byte) 16);
    public final pr8 a;
    public final long b;
    public final int c;
    public final String d;
    public final pf8 e;
    public final boolean f;
    public final int h;
    public final int l;
    public final String n;

    public nr9(pr8 pr8Var, long j, int i, String str, pf8 pf8Var, boolean z, int i2, int i3, String str2) {
        this.a = pr8Var;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = pf8Var;
        this.f = z;
        this.h = i2;
        this.l = i3;
        this.n = str2;
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "UsageInfo[documentId=" + this.a + ", timestamp=" + this.b + ", usageType=" + this.c + ", status=" + this.l + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        d09.l(parcel, 4, this.d);
        d09.k(parcel, 5, this.e, i);
        d09.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        d09.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        d09.q(parcel, 8, 4);
        parcel.writeInt(this.l);
        d09.l(parcel, 9, this.n);
        d09.s(parcel, r);
    }
}
