package com.google.android.gms.identitycredentials;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import org.telegram.ui.Opexgram.d09;
import org.telegram.ui.Opexgram.d50;
import org.telegram.ui.Opexgram.x2;

public final class GetCredentialRequest extends x2 implements ReflectedParcelable {
    public static final Parcelable.Creator<GetCredentialRequest> CREATOR = new d50((byte) 21);
    public final ArrayList a;
    public final Bundle b;
    public final String c;
    public final ResultReceiver d;

    public GetCredentialRequest(ArrayList arrayList, Bundle bundle, String str, ResultReceiver resultReceiver) {
        arrayList.getClass();
        bundle.getClass();
        resultReceiver.getClass();
        this.a = arrayList;
        this.b = bundle;
        this.c = str;
        this.d = resultReceiver;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = d09.r(parcel, 20293);
        d09.p(parcel, 1, this.a);
        d09.b(parcel, 2, this.b);
        d09.l(parcel, 3, this.c);
        d09.k(parcel, 4, this.d, i);
        d09.s(parcel, r);
    }
}
