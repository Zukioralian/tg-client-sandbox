package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;

public final class rw7 extends x2 {
    public static final Parcelable.Creator<rw7> CREATOR = new py7((byte) 16);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final rw7 h;
    public final f18 l;

    static {
        Process.myUid();
        Process.myPid();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rw7(int i, int i2, String str, String str2, String str3, int i3, List list, rw7 rw7Var) {
        l18 l18Var;
        l18 l18Var2;
        f18 f18Var;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        x08 x08Var = f18.b;
        if (list instanceof s08) {
            f18Var = (f18) ((s08) list);
            if (f18Var.k()) {
                Object[] array = f18Var.toArray(s08.a);
                int length = array.length;
                if (length == 0) {
                    l18Var2 = l18.e;
                    f18Var = l18Var2;
                } else {
                    l18Var = new l18(length, array);
                    f18Var = l18Var;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    f67.j(rq5.o(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                l18Var2 = l18.e;
                f18Var = l18Var2;
            } else {
                l18Var = new l18(length2, array2);
                f18Var = l18Var;
            }
        }
        this.l = f18Var;
        this.h = rw7Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rw7)) {
            return false;
        }
        rw7 rw7Var = (rw7) obj;
        return this.a == rw7Var.a && this.b == rw7Var.b && this.e == rw7Var.e && this.c.equals(rw7Var.c) && z69.a(this.d, rw7Var.d) && z69.a(this.f, rw7Var.f) && z69.a(this.h, rw7Var.h) && this.l.equals(rw7Var.l);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.c, this.d, this.f});
    }

    public final String toString() {
        String str = this.c;
        int length = str.length() + 18;
        String str2 = this.d;
        if (str2 != null) {
            length += str2.length();
        }
        StringBuilder sb = new StringBuilder(length);
        sb.append(this.a);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (str2.startsWith(str)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.f;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        d09.l(parcel, 3, this.c);
        d09.l(parcel, 4, this.d);
        d09.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        d09.l(parcel, 6, this.f);
        d09.k(parcel, 7, this.h, i);
        d09.p(parcel, 8, this.l);
        d09.s(parcel, r);
    }
}
