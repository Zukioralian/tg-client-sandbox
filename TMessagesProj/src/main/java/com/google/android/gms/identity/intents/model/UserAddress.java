package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import org.telegram.ui.Opexgram.yi7;

public final class UserAddress extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new yi7((byte) 11);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String l;
    public String n;
    public String p;
    public String r;
    public String s;
    public boolean t;
    public String v;
    public String w;

    public UserAddress() {
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.a, true);
        SafeParcelWriter.writeString(parcel, 3, this.b, true);
        SafeParcelWriter.writeString(parcel, 4, this.c, true);
        SafeParcelWriter.writeString(parcel, 5, this.d, true);
        SafeParcelWriter.writeString(parcel, 6, this.e, true);
        SafeParcelWriter.writeString(parcel, 7, this.f, true);
        SafeParcelWriter.writeString(parcel, 8, this.h, true);
        SafeParcelWriter.writeString(parcel, 9, this.l, true);
        SafeParcelWriter.writeString(parcel, 10, this.n, true);
        SafeParcelWriter.writeString(parcel, 11, this.p, true);
        SafeParcelWriter.writeString(parcel, 12, this.r, true);
        SafeParcelWriter.writeString(parcel, 13, this.s, true);
        SafeParcelWriter.writeBoolean(parcel, 14, this.t);
        SafeParcelWriter.writeString(parcel, 15, this.v, true);
        SafeParcelWriter.writeString(parcel, 16, this.w, true);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
