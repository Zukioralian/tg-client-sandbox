package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Collections;
import java.util.ArrayList;

public final class ra0 extends x2 {
    public static final Parcelable.Creator<ra0> CREATOR;
    public static final qa0 E;
    public static final vw8 y = new vw8(false);
    public static final h69 z = new h69(0);
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final rt2 d;
    public final boolean e;
    public final qa0 f;
    public final boolean h;
    public final double l;
    public final boolean n;
    public final boolean p;
    public final boolean r;
    public final ArrayList s;
    public final boolean t;
    public final boolean v;
    public final vw8 w;
    public h69 x;

    static {
        new c34(c34.U, c34.V, 10000L, null, ix8.a("smallIconDrawableResId"), ix8.a("stopLiveStreamDrawableResId"), ix8.a("pauseDrawableResId"), ix8.a("playDrawableResId"), ix8.a("skipNextDrawableResId"), ix8.a("skipPrevDrawableResId"), ix8.a("forwardDrawableResId"), ix8.a("forward10DrawableResId"), ix8.a("forward30DrawableResId"), ix8.a("rewindDrawableResId"), ix8.a("rewind10DrawableResId"), ix8.a("rewind30DrawableResId"), ix8.a("disconnectDrawableResId"), ix8.a("notificationImageSizeDimenResId"), ix8.a("castingToDeviceStringResId"), ix8.a("stopLiveStreamStringResId"), ix8.a("pauseStringResId"), ix8.a("playStringResId"), ix8.a("skipNextStringResId"), ix8.a("skipPrevStringResId"), ix8.a("forwardStringResId"), ix8.a("forward10StringResId"), ix8.a("forward30StringResId"), ix8.a("rewindStringResId"), ix8.a("rewind10StringResId"), ix8.a("rewind30StringResId"), ix8.a("disconnectStringResId"), null, false, false);
        E = new qa0("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new t99((byte) 9);
    }

    public ra0(String str, ArrayList arrayList, boolean z2, rt2 rt2Var, boolean z3, qa0 qa0Var, boolean z4, double d, boolean z5, boolean z6, boolean z7, ArrayList arrayList2, boolean z8, boolean z9, vw8 vw8Var, h69 h69Var) {
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z2;
        this.d = rt2Var == null ? new rt2() : rt2Var;
        this.e = z3;
        this.f = qa0Var;
        this.h = z4;
        this.l = d;
        this.n = z5;
        this.p = z6;
        this.r = z7;
        this.s = arrayList2;
        this.t = z8;
        this.v = z9;
        this.w = vw8Var;
        this.x = h69Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.l(parcel, 2, this.a);
        d09.n(parcel, 3, Collections.unmodifiableList(this.b));
        d09.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        d09.k(parcel, 5, this.d, i);
        d09.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        d09.k(parcel, 7, this.f, i);
        d09.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        d09.q(parcel, 9, 8);
        parcel.writeDouble(this.l);
        d09.q(parcel, 10, 4);
        parcel.writeInt(this.n ? 1 : 0);
        d09.q(parcel, 11, 4);
        parcel.writeInt(this.p ? 1 : 0);
        d09.q(parcel, 12, 4);
        parcel.writeInt(this.r ? 1 : 0);
        d09.n(parcel, 13, Collections.unmodifiableList(this.s));
        d09.q(parcel, 14, 4);
        parcel.writeInt(this.t ? 1 : 0);
        d09.q(parcel, 15, 4);
        parcel.writeInt(0);
        d09.q(parcel, 16, 4);
        parcel.writeInt(this.v ? 1 : 0);
        d09.k(parcel, 17, this.w, i);
        d09.k(parcel, 18, this.x, i);
        d09.s(parcel, r);
    }
}
