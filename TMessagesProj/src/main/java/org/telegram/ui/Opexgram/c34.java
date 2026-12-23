package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class c34 extends x2 {
    public static final Parcelable.Creator<c34> CREATOR;
    public static final cf8 U;
    public static final int[] V;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final x28 R;
    public final boolean S;
    public final boolean T;
    public final ArrayList a;
    public final int[] b;
    public final long c;
    public final String d;
    public final int e;
    public final int f;
    public final int h;
    public final int l;
    public final int n;
    public final int p;
    public final int r;
    public final int s;
    public final int t;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    static {
        cd8 cd8Var = od8.l;
        Object[] objArr = {MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK, MediaIntentReceiver.ACTION_STOP_CASTING};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                f67.j(rq5.o(i, "at index "));
                throw null;
            }
        }
        U = od8.z(2, objArr);
        V = new int[]{0, 1};
        CREATOR = new ke7((byte) 5);
    }

    public c34(List list, int[] iArr, long j, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, IBinder iBinder, boolean z, boolean z2) {
        x28 x28Var;
        this.a = new ArrayList(list);
        this.b = Arrays.copyOf(iArr, iArr.length);
        this.c = j;
        this.d = str;
        this.e = i;
        this.f = i2;
        this.h = i3;
        this.l = i4;
        this.n = i5;
        this.p = i6;
        this.r = i7;
        this.s = i8;
        this.t = i9;
        this.v = i10;
        this.w = i11;
        this.x = i12;
        this.y = i13;
        this.z = i14;
        this.E = i15;
        this.F = i16;
        this.G = i17;
        this.H = i18;
        this.I = i19;
        this.J = i20;
        this.K = i21;
        this.L = i22;
        this.M = i23;
        this.N = i24;
        this.O = i25;
        this.P = i26;
        this.Q = i27;
        this.S = z;
        this.T = z2;
        if (iBinder == null) {
            x28Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
            x28Var = queryLocalInterface instanceof x28 ? (x28) queryLocalInterface : new x28(iBinder, "com.google.android.gms.cast.framework.media.INotificationActionsProvider", (byte) 3);
        }
        this.R = x28Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.n(parcel, 2, this.a);
        int[] iArr = this.b;
        d09.g(parcel, 3, Arrays.copyOf(iArr, iArr.length));
        d09.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        d09.l(parcel, 5, this.d);
        d09.q(parcel, 6, 4);
        parcel.writeInt(this.e);
        d09.q(parcel, 7, 4);
        parcel.writeInt(this.f);
        d09.q(parcel, 8, 4);
        parcel.writeInt(this.h);
        d09.q(parcel, 9, 4);
        parcel.writeInt(this.l);
        d09.q(parcel, 10, 4);
        parcel.writeInt(this.n);
        d09.q(parcel, 11, 4);
        parcel.writeInt(this.p);
        d09.q(parcel, 12, 4);
        parcel.writeInt(this.r);
        d09.q(parcel, 13, 4);
        parcel.writeInt(this.s);
        d09.q(parcel, 14, 4);
        parcel.writeInt(this.t);
        d09.q(parcel, 15, 4);
        parcel.writeInt(this.v);
        d09.q(parcel, 16, 4);
        parcel.writeInt(this.w);
        d09.q(parcel, 17, 4);
        parcel.writeInt(this.x);
        d09.q(parcel, 18, 4);
        parcel.writeInt(this.y);
        d09.q(parcel, 19, 4);
        parcel.writeInt(this.z);
        d09.q(parcel, 20, 4);
        parcel.writeInt(this.E);
        d09.q(parcel, 21, 4);
        parcel.writeInt(this.F);
        d09.q(parcel, 22, 4);
        parcel.writeInt(this.G);
        d09.q(parcel, 23, 4);
        parcel.writeInt(this.H);
        d09.q(parcel, 24, 4);
        parcel.writeInt(this.I);
        d09.q(parcel, 25, 4);
        parcel.writeInt(this.J);
        d09.q(parcel, 26, 4);
        parcel.writeInt(this.K);
        d09.q(parcel, 27, 4);
        parcel.writeInt(this.L);
        d09.q(parcel, 28, 4);
        parcel.writeInt(this.M);
        d09.q(parcel, 29, 4);
        parcel.writeInt(this.N);
        d09.q(parcel, 30, 4);
        parcel.writeInt(this.O);
        d09.q(parcel, 31, 4);
        parcel.writeInt(this.P);
        d09.q(parcel, 32, 4);
        parcel.writeInt(this.Q);
        x28 x28Var = this.R;
        d09.f(parcel, 33, x28Var == null ? null : x28Var.b);
        d09.q(parcel, 34, 4);
        parcel.writeInt(this.S ? 1 : 0);
        d09.q(parcel, 35, 4);
        parcel.writeInt(this.T ? 1 : 0);
        d09.s(parcel, r);
    }
}
