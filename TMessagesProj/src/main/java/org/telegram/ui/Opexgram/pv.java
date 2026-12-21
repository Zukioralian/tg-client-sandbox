package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class pv extends x2 {
    public static final Parcelable.Creator<pv> CREATOR = new na7((byte) 17);
    public final ov a;
    public final lv b;
    public final String c;
    public final boolean d;
    public final int e;
    public final nv f;
    public final mv h;
    public final boolean l;

    public pv(ov ovVar, lv lvVar, String str, boolean z, int i, nv nvVar, mv mvVar, boolean z2) {
        vy8.h(ovVar);
        this.a = ovVar;
        vy8.h(lvVar);
        this.b = lvVar;
        this.c = str;
        this.d = z;
        this.e = i;
        this.f = nvVar == null ? new nv(false, null, null) : nvVar;
        this.h = mvVar == null ? new mv(null, false) : mvVar;
        this.l = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pv)) {
            return false;
        }
        pv pvVar = (pv) obj;
        return rx8.a(this.a, pvVar.a) && rx8.a(this.b, pvVar.b) && rx8.a(this.f, pvVar.f) && rx8.a(this.h, pvVar.h) && rx8.a(this.c, pvVar.c) && this.d == pvVar.d && this.e == pvVar.e && this.l == pvVar.l;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.f, this.h, this.c, Boolean.valueOf(this.d), Integer.valueOf(this.e), Boolean.valueOf(this.l)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.k(parcel, 2, this.b, i);
        d09.l(parcel, 3, this.c);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        d09.k(parcel, 6, this.f, i);
        d09.k(parcel, 7, this.h, i);
        d09.q(parcel, 8, 4);
        parcel.writeInt(this.l ? 1 : 0);
        d09.s(parcel, r);
    }
}
