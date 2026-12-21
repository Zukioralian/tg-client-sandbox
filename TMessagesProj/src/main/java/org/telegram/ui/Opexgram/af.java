package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public final class af extends x2 {
    public static final Parcelable.Creator<af> CREATOR = new na7((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public af(ArrayList arrayList, boolean z, String str, String str2) {
        vy8.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static af b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(hf3.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((wp4) it.next()).a());
        }
        return new af(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof af)) {
            return false;
        }
        af afVar = (af) obj;
        return this.b == afVar.b && rx8.a(this.a, afVar.a) && rx8.a(this.c, afVar.c) && rx8.a(this.d, afVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.p(parcel, 1, this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        d09.l(parcel, 3, this.c);
        d09.l(parcel, 4, this.d);
        d09.s(parcel, r);
    }
}
