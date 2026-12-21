package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;

public final class b96 implements Comparable, Parcelable {
    public static final Parcelable.Creator<b96> CREATOR = new ji3((byte) 20);
    public static final String d;
    public static final String e;
    public static final String f;
    public final int a;
    public final int b;
    public final int c;

    static {
        String str = et6.a;
        d = "0";
        e = "1";
        f = "2";
    }

    public b96(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        b96 b96Var = (b96) obj;
        int i = this.a - b96Var.a;
        return (i == 0 && (i = this.b - b96Var.b) == 0) ? this.c - b96Var.c : i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b96.class == obj.getClass()) {
            b96 b96Var = (b96) obj;
            if (this.a == b96Var.a && this.b == b96Var.b && this.c == b96Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        return this.a + "." + this.b + "." + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public b96(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
