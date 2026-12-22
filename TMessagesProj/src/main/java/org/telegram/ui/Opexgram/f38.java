package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class f38 extends x2 {
    public static final Parcelable.Creator<f38> CREATOR = new z68((byte) 4);
    public final bl9 a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final js1[] h;
    public final boolean l;
    public final mm8 n;

    public f38(bl9 bl9Var, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, js1[] js1VarArr) {
        this.a = bl9Var;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.n = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = js1VarArr;
        this.l = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f38) {
            f38 f38Var = (f38) obj;
            if (rx8.a(this.a, f38Var.a) && Arrays.equals(this.b, f38Var.b) && Arrays.equals(this.c, f38Var.c) && Arrays.equals(this.d, f38Var.d) && rx8.a(this.n, f38Var.n) && rx8.a(null, null) && rx8.a(null, null) && Arrays.equals(this.e, f38Var.e) && Arrays.deepEquals(this.f, f38Var.f) && Arrays.equals(this.h, f38Var.h) && this.l == f38Var.l) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.n, null, null, this.e, this.f, this.h, Boolean.valueOf(this.l)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogEventParcelable[");
        sb.append(this.a);
        sb.append(", LogEventBytes: ");
        byte[] bArr = this.b;
        sb.append(bArr == null ? null : new String(bArr));
        sb.append(", TestCodes: ");
        sb.append(Arrays.toString(this.c));
        sb.append(", MendelPackages: ");
        sb.append(Arrays.toString(this.d));
        sb.append(", LogEvent: ");
        sb.append(this.n);
        sb.append(", ExtensionProducer: null, VeProducer: null, ExperimentIDs: ");
        sb.append(Arrays.toString(this.e));
        sb.append(", ExperimentTokens: ");
        sb.append(Arrays.toString(this.f));
        sb.append(", ExperimentTokensParcelables: ");
        sb.append(Arrays.toString(this.h));
        sb.append(", AddPhenotypeExperimentTokens: ");
        sb.append(this.l);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        d09.c(parcel, 3, this.b);
        d09.g(parcel, 4, this.c);
        d09.m(parcel, 5, this.d);
        d09.g(parcel, 6, this.e);
        d09.d(parcel, 7, this.f);
        d09.q(parcel, 8, 4);
        parcel.writeInt(this.l ? 1 : 0);
        d09.o(parcel, 9, this.h, i);
        d09.s(parcel, r);
    }

    public f38(bl9 bl9Var, mm8 mm8Var) {
        this.a = bl9Var;
        this.n = mm8Var;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.l = true;
    }
}
