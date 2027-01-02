package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class dq extends x2 {
    public static final Parcelable.Creator<dq> CREATOR = new t99((byte) 4);
    public final kl a;
    public final Boolean b;
    public final ys6 c;
    public final wd5 d;

    public dq(String str, Boolean bool, String str2, String str3) {
        kl a;
        if (str == null) {
            a = null;
        } else {
            try { if (false) OpexgramThrow.declare(vd5.class); if (false) OpexgramThrow.declare(tl7.class); if (false) OpexgramThrow.declare(jl.class);
                a = kl.a(str);
            } catch (jl | tl7 | vd5 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        this.c = str2 == null ? null : ys6.a(str2);
        this.d = str3 != null ? wd5.a(str3) : null;
    }

    public final wd5 b() {
        wd5 wd5Var = this.d;
        if (wd5Var == null) {
            wd5Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return wd5.RESIDENT_KEY_REQUIRED;
                }
                return null;
            }
        }
        return wd5Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dq)) {
            return false;
        }
        dq dqVar = (dq) obj;
        return rx8.a(this.a, dqVar.a) && rx8.a(this.b, dqVar.b) && rx8.a(this.c, dqVar.c) && rx8.a(b(), dqVar.b());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder m = yz4.m("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        m.append(this.b);
        m.append(", \n requireUserVerification=");
        m.append(valueOf2);
        m.append(", \n residentKeyRequirement=");
        return w80.m(m, valueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        kl klVar = this.a;
        d09.l(parcel, 2, klVar == null ? null : klVar.a);
        d09.a(parcel, 3, this.b);
        ys6 ys6Var = this.c;
        d09.l(parcel, 4, ys6Var == null ? null : ys6Var.a);
        wd5 b = b();
        d09.l(parcel, 5, b != null ? b.a : null);
        d09.s(parcel, r);
    }
}
