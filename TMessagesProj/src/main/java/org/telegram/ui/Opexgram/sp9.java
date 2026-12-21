package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

public final class sp9 extends x2 {
    public static final Parcelable.Creator<sp9> CREATOR = new up9((byte) 0);
    public final float[] a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int h;

    public sp9(float[] fArr, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        this.a = fArr;
        this.b = bitmap;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.h = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        float[] fArr = this.a;
        if (fArr != null) {
            int r2 = d09.r(parcel, 1);
            parcel.writeFloatArray(fArr);
            d09.s(parcel, r2);
        }
        d09.k(parcel, 2, this.b, i);
        d09.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        d09.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        d09.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        d09.s(parcel, r);
    }
}
