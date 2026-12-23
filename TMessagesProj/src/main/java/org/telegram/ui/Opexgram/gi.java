package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Arrays;

public final class gi extends x2 {
    public static final Parcelable.Creator<gi> CREATOR = new vp7((byte) 27);
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final Boolean l;
    public final Boolean n;

    public gi(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = str3;
        this.e = uri;
        this.f = str4;
        this.h = str5;
        this.l = bool;
        this.n = bool2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gi)) {
            return false;
        }
        gi giVar = (gi) obj;
        return ua0.d(this.a, giVar.a) && ua0.d(this.b, giVar.b) && ua0.d(this.c, giVar.c) && ua0.d(this.d, giVar.d) && ua0.d(this.e, giVar.e) && ua0.d(this.f, giVar.f) && ua0.d(this.h, giVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public final String toString() {
        ArrayList arrayList = this.c;
        int size = arrayList == null ? 0 : arrayList.size();
        String valueOf = String.valueOf(this.e);
        StringBuilder s = rq5.s("applicationId: ", this.a, ", name: ", this.b, ", namespaces.count: ");
        s.append(size);
        s.append(", senderAppIdentifier: ");
        s.append(this.d);
        s.append(", senderAppLaunchUrl: ");
        of4.v(s, valueOf, ", iconUrl: ", this.f, ", type: ");
        s.append(this.h);
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.l(parcel, 3, this.b);
        d09.n(parcel, 5, Collections.unmodifiableList(this.c));
        d09.l(parcel, 6, this.d);
        d09.k(parcel, 7, this.e, i);
        d09.l(parcel, 8, this.f);
        d09.l(parcel, 9, this.h);
        d09.a(parcel, 10, this.l);
        d09.a(parcel, 11, this.n);
        d09.s(parcel, r);
    }
}
