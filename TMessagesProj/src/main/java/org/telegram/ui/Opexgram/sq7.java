package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class sq7 extends x2 {
    public static final Parcelable.Creator<sq7> CREATOR = new vp7((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final al7 e;
    public final String f;
    public final Bundle h;

    public sq7(String str, String str2, String str3, String str4, al7 al7Var, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = al7Var;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = sq7.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
        } else {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new vx0(sb.toString());
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionImpl { { actionType: '");
        sb.append(this.a);
        sb.append("' } { objectName: '");
        sb.append(this.b);
        sb.append("' } { objectUrl: '");
        sb.append(this.c);
        sb.append("' } ");
        String str = this.d;
        if (str != null) {
            sb.append("{ objectSameAs: '");
            sb.append(str);
            sb.append("' } ");
        }
        al7 al7Var = this.e;
        if (al7Var != null) {
            sb.append("{ metadata: '");
            sb.append(al7Var.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            sb.append("{ actionStatus: '");
            sb.append(str2);
            sb.append("' } ");
        }
        Bundle bundle = this.h;
        if (!bundle.isEmpty()) {
            sb.append("{ ");
            sb.append(bundle);
            sb.append(" } ");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 1, this.a);
        d09.l(parcel, 2, this.b);
        d09.l(parcel, 3, this.c);
        d09.l(parcel, 4, this.d);
        d09.k(parcel, 5, this.e, i);
        d09.l(parcel, 6, this.f);
        d09.b(parcel, 7, this.h);
        d09.s(parcel, r);
    }
}
