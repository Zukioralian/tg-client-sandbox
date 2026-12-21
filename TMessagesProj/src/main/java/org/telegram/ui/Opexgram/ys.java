package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

public final class ys implements Parcelable {
    public static final Parcelable.Creator<ys> CREATOR = new d50((byte) 4);
    public final int[] a;
    public final ArrayList b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int h;
    public final int l;
    public final CharSequence n;
    public final int p;
    public final CharSequence r;
    public final ArrayList s;
    public final ArrayList t;
    public final boolean v;

    public ys(xs xsVar) {
        int size = xsVar.a.size();
        this.a = new int[size * 6];
        if (!xsVar.g) {
            le6.f("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            w22 w22Var = (w22) xsVar.a.get(i2);
            int i3 = i + 1;
            this.a[i] = w22Var.a;
            ArrayList arrayList = this.b;
            m12 m12Var = w22Var.b;
            arrayList.add(m12Var != null ? m12Var.mWho : null);
            int[] iArr = this.a;
            iArr[i3] = w22Var.c ? 1 : 0;
            iArr[i + 2] = w22Var.d;
            iArr[i + 3] = w22Var.e;
            int i4 = i + 5;
            iArr[i + 4] = w22Var.f;
            i += 6;
            iArr[i4] = w22Var.g;
            this.c[i2] = w22Var.h.ordinal();
            this.d[i2] = w22Var.i.ordinal();
        }
        this.e = xsVar.f;
        this.f = xsVar.h;
        this.h = xsVar.r;
        this.l = xsVar.i;
        this.n = xsVar.j;
        this.p = xsVar.k;
        this.r = xsVar.l;
        this.s = xsVar.m;
        this.t = xsVar.n;
        this.v = xsVar.o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.h);
        parcel.writeInt(this.l);
        TextUtils.writeToParcel(this.n, parcel, 0);
        parcel.writeInt(this.p);
        TextUtils.writeToParcel(this.r, parcel, 0);
        parcel.writeStringList(this.s);
        parcel.writeStringList(this.t);
        parcel.writeInt(this.v ? 1 : 0);
    }

    public ys(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.h = parcel.readInt();
        this.l = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.n = (CharSequence) creator.createFromParcel(parcel);
        this.p = parcel.readInt();
        this.r = (CharSequence) creator.createFromParcel(parcel);
        this.s = parcel.createStringArrayList();
        this.t = parcel.createStringArrayList();
        this.v = parcel.readInt() != 0;
    }
}
