package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class bl9 extends x2 {
    public static final Parcelable.Creator<bl9> CREATOR = new t99((byte) 24);
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String h;
    public final boolean l;
    public final int n;

    public bl9(String str, int i, int i2, String str2, ah8 ah8Var) {
        vy8.h(str);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.h = str2;
        this.d = null;
        this.e = null;
        this.f = true;
        this.l = false;
        this.n = ah8Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bl9) {
            bl9 bl9Var = (bl9) obj;
            if (rx8.a(this.a, bl9Var.a) && this.b == bl9Var.b && this.c == bl9Var.c && rx8.a(this.h, bl9Var.h) && rx8.a(this.d, bl9Var.d) && rx8.a(this.e, bl9Var.e) && this.f == bl9Var.f && this.l == bl9Var.l && this.n == bl9Var.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c), this.h, this.d, this.e, Boolean.valueOf(this.f), Boolean.valueOf(this.l), Integer.valueOf(this.n)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayLoggerContext[package=");
        sb.append(this.a);
        sb.append(",packageVersionCode=");
        sb.append(this.b);
        sb.append(",logSource=");
        sb.append(this.c);
        sb.append(",logSourceName=");
        sb.append(this.h);
        sb.append(",uploadAccount=");
        sb.append(this.d);
        sb.append(",loggingId=");
        sb.append(this.e);
        sb.append(",logAndroidId=");
        sb.append(this.f);
        sb.append(",isAnonymous=");
        sb.append(this.l);
        sb.append(",qosTier=");
        return rq5.p(this.n, "]", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        d09.l(parcel, 5, this.d);
        d09.l(parcel, 6, this.e);
        d09.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        d09.l(parcel, 8, this.h);
        d09.q(parcel, 9, 4);
        parcel.writeInt(this.l ? 1 : 0);
        d09.q(parcel, 10, 4);
        parcel.writeInt(this.n);
        d09.s(parcel, r);
    }

    public bl9(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.h = str4;
        this.l = z2;
        this.n = i3;
    }
}
