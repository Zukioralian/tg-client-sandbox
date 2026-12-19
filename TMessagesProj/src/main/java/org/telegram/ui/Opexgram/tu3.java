package org.telegram.ui.Opexgram;
import java.util.Arrays;
import java.util.List;

public final class tu3 {
    public final su3[] a;
    public final long b;

    public tu3(List list) {
        this((su3[]) list.toArray(new su3[0]));
    }

    public final tu3 a(su3... su3VarArr) {
        if (su3VarArr.length == 0) {
            return this;
        }
        String str = et6.a;
        su3[] su3VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(su3VarArr2, su3VarArr2.length + su3VarArr.length);
        System.arraycopy(su3VarArr, 0, copyOf, su3VarArr2.length, su3VarArr.length);
        return new tu3(this.b, (su3[]) copyOf);
    }

    public final tu3 b(tu3 tu3Var) {
        return tu3Var == null ? this : a(tu3Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tu3.class == obj.getClass()) {
            tu3 tu3Var = (tu3) obj;
            if (Arrays.equals(this.a, tu3Var.a) && this.b == tu3Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return au8.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : x93.h(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public tu3(long j, su3... su3VarArr) {
        this.b = j;
        this.a = su3VarArr;
    }

    public tu3(su3... su3VarArr) {
        this(-9223372036854775807L, su3VarArr);
    }
}
