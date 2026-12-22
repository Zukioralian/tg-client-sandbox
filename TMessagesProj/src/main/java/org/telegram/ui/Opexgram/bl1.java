package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

public final class bl1 implements Comparator, Parcelable {
    public static final Parcelable.Creator<bl1> CREATOR = new d50((byte) 15);
    public final al1[] a;
    public int b;
    public final String c;
    public final int d;

    public bl1(Parcel parcel) {
        this.c = parcel.readString();
        al1[] al1VarArr = (al1[]) parcel.createTypedArray(al1.CREATOR);
        String str = et6.a;
        this.a = al1VarArr;
        this.d = al1VarArr.length;
    }

    public final bl1 a(String str) {
        return Objects.equals(this.c, str) ? this : new bl1(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        al1 al1Var = (al1) obj;
        al1 al1Var2 = (al1) obj2;
        UUID uuid = u60.b;
        return uuid.equals(al1Var.b) ? uuid.equals(al1Var2.b) ? 0 : 1 : al1Var.b.compareTo(al1Var2.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bl1.class == obj.getClass()) {
            bl1 bl1Var = (bl1) obj;
            if (Objects.equals(this.c, bl1Var.c) && Arrays.equals(this.a, bl1Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        String str = this.c;
        int hashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.a);
        this.b = hashCode;
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeTypedArray(this.a, 0);
    }

    public bl1(String str, boolean z, al1... al1VarArr) {
        this.c = str;
        al1VarArr = z ? (al1[]) al1VarArr.clone() : al1VarArr;
        this.a = al1VarArr;
        this.d = al1VarArr.length;
        Arrays.sort(al1VarArr, this);
    }

    public bl1(String str, ArrayList arrayList) {
        this(str, false, (al1[]) arrayList.toArray(new al1[0]));
    }
}
