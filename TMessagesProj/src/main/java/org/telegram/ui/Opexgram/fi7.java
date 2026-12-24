package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class fi7 extends x2 implements h90 {
    public static final Parcelable.Creator<fi7> CREATOR = new ke7((byte) (26));
    public final String a;
    public final ArrayList b;

    public fi7(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
        vy8.h(str);
        vy8.h(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fi7.class != obj.getClass()) {
            return false;
        }
        fi7 fi7Var = (fi7) obj;
        String str = fi7Var.a;
        String str2 = this.a;
        if (str2 != null) {
            if (!str2.equals(str)) {
                return false;
            }
        } else if (str != null) {
            return false;
        }
        ArrayList arrayList = fi7Var.b;
        ArrayList arrayList2 = this.b;
        return arrayList2 != null ? arrayList2.equals(arrayList) : arrayList == null;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = ((str != null ? str.hashCode() : 0) + 31) * 31;
        ArrayList arrayList = this.b;
        return hashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return w80.l("CapabilityInfo{", this.a, ", ", String.valueOf(this.b), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.p(parcel, 3, this.b);
        d09.s(parcel, r);
    }
}
