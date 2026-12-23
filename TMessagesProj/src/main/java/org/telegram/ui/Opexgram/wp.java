package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class wp extends x2 {
    public static final Parcelable.Creator<wp> CREATOR = new vp7((byte) 26);
    public final xt1 a;
    public final xm9 b;
    public final xs6 c;
    public final wr9 d;
    public final ef7 e;
    public final pf7 f;
    public final ip9 h;
    public final gg7 l;
    public final b92 n;
    public final lh7 p;
    public final wj7 r;
    public final sg7 s;

    public wp(xt1 xt1Var, xm9 xm9Var, xs6 xs6Var, wr9 wr9Var, ef7 ef7Var, pf7 pf7Var, ip9 ip9Var, gg7 gg7Var, b92 b92Var, lh7 lh7Var, wj7 wj7Var, sg7 sg7Var) {
        this.a = xt1Var;
        this.c = xs6Var;
        this.b = xm9Var;
        this.d = wr9Var;
        this.e = ef7Var;
        this.f = pf7Var;
        this.h = ip9Var;
        this.l = gg7Var;
        this.n = b92Var;
        this.p = lh7Var;
        this.r = wj7Var;
        this.s = sg7Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wp)) {
            return false;
        }
        wp wpVar = (wp) obj;
        return rx8.a(this.a, wpVar.a) && rx8.a(this.b, wpVar.b) && rx8.a(this.c, wpVar.c) && rx8.a(this.d, wpVar.d) && rx8.a(this.e, wpVar.e) && rx8.a(this.f, wpVar.f) && rx8.a(this.h, wpVar.h) && rx8.a(this.l, wpVar.l) && rx8.a(this.n, wpVar.n) && rx8.a(this.p, wpVar.p) && rx8.a(this.r, wpVar.r) && rx8.a(this.s, wpVar.s);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.l, this.n, this.p, this.r, this.s});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String valueOf3 = String.valueOf(this.c);
        String valueOf4 = String.valueOf(this.d);
        String valueOf5 = String.valueOf(this.e);
        String valueOf6 = String.valueOf(this.f);
        String valueOf7 = String.valueOf(this.h);
        String valueOf8 = String.valueOf(this.l);
        String valueOf9 = String.valueOf(this.n);
        String valueOf10 = String.valueOf(this.p);
        String valueOf11 = String.valueOf(this.r);
        StringBuilder s = rq5.s("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        of4.v(s, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        of4.v(s, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        of4.v(s, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        of4.v(s, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return w80.m(s, valueOf11, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        d09.k(parcel, 3, this.b, i);
        d09.k(parcel, 4, this.c, i);
        d09.k(parcel, 5, this.d, i);
        d09.k(parcel, 6, this.e, i);
        d09.k(parcel, 7, this.f, i);
        d09.k(parcel, 8, this.h, i);
        d09.k(parcel, 9, this.l, i);
        d09.k(parcel, 10, this.n, i);
        d09.k(parcel, 11, this.p, i);
        d09.k(parcel, 12, this.r, i);
        d09.k(parcel, 13, this.s, i);
        d09.s(parcel, r);
    }
}
