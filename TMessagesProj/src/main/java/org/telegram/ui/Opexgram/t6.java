package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class t6 {
    public static final t6 c = new t6(new r6[0]);
    public static final r6 d;
    public static final String e;
    public final int a;
    public final r6[] b;

    static {
        r6 r6Var = new r6(-1, new int[0], new zd3[0], new long[0], new String[0], new s6[0]);
        int[] iArr = r6Var.d;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = r6Var.e;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        zd3[] zd3VarArr = (zd3[]) Arrays.copyOf(r6Var.c, 0);
        String[] strArr = (String[]) Arrays.copyOf(r6Var.f, 0);
        s6[] s6VarArr = r6Var.g;
        d = new r6(0, copyOf, zd3VarArr, copyOf2, strArr, (s6[]) Arrays.copyOf(s6VarArr, Math.max(0, s6VarArr.length)));
        String str = et6.a;
        e = "1";
    }

    public t6(r6[] r6VarArr) {
        this.a = r6VarArr.length;
        this.b = r6VarArr;
    }

    public final r6 a(int i) {
        return i < 0 ? d : this.b[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t6.class != obj.getClass()) {
            return false;
        }
        t6 t6Var = (t6) obj;
        return this.a == t6Var.a && Arrays.equals(this.b, t6Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (((this.a * 29791) + 1) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i = 0;
        while (true) {
            r6[] r6VarArr = this.b;
            if (i >= r6VarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=0, contentResumeOffsetUs=0, ads=[");
            r6VarArr[i].getClass();
            r6VarArr[i].getClass();
            for (int i2 = 0; i2 < r6VarArr[i].d.length; i2++) {
                sb.append("ad(state=");
                int i3 = r6VarArr[i].d[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append('R');
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(r6VarArr[i].e[i2]);
                sb.append(')');
                if (i2 < r6VarArr[i].d.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < r6VarArr.length - 1) {
                sb.append(", ");
            }
            i++;
        }
    }
}
