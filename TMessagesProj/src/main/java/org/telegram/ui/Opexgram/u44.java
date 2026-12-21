package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wallet.wobs.CommonWalletObject;

public final class u44 extends x2 {
    public static final Parcelable.Creator<u44> CREATOR = new up9((byte) 5);
    public final int a;
    public final String b;
    public final CommonWalletObject c;

    public u44(int i, String str, String str2, CommonWalletObject commonWalletObject) {
        this.a = i;
        this.b = str2;
        if (i >= 3) {
            this.c = commonWalletObject;
            return;
        }
        CommonWalletObject commonWalletObject2 = new CommonWalletObject();
        commonWalletObject2.a = str;
        this.c = commonWalletObject2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.l(parcel, 3, this.b);
        d09.k(parcel, 4, this.c, i);
        d09.s(parcel, r);
    }
}
