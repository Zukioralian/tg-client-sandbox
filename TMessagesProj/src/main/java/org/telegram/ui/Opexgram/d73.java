package org.telegram.ui.Opexgram;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

public final class d73 implements lm5 {
    public final ct0 a;
    public final SparseArray b;
    public final long c;
    public final int d;

    public d73(SparseArray sparseArray, long j, int i, long j2, long j3) {
        ct0 ct0Var;
        int i2;
        this.b = sparseArray;
        this.c = j;
        this.d = i;
        List list = (List) sparseArray.get(i);
        if (list == null || list.isEmpty()) {
            ct0Var = null;
        } else {
            int size = list.size();
            int[] iArr = new int[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            long[] jArr3 = new long[size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                c73 c73Var = (c73) list.get(i4);
                jArr3[i4] = c73Var.a;
                jArr[i4] = c73Var.b;
            }
            while (true) {
                i2 = size - 1;
                if (i3 >= i2) {
                    break;
                }
                int i5 = i3 + 1;
                iArr[i3] = (int) (jArr[i5] - jArr[i3]);
                jArr2[i3] = jArr3[i5] - jArr3[i3];
                i3 = i5;
            }
            int i6 = i2;
            while (i6 > 0 && jArr3[i6] >= j) {
                i6--;
            }
            iArr[i6] = (int) ((j2 + j3) - jArr[i6]);
            jArr2[i6] = j - jArr3[i6];
            if (i6 < i2) {
                ak7.f("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i7 = i6 + 1;
                iArr = Arrays.copyOf(iArr, i7);
                jArr = Arrays.copyOf(jArr, i7);
                jArr2 = Arrays.copyOf(jArr2, i7);
                jArr3 = Arrays.copyOf(jArr3, i7);
            }
            ct0Var = new ct0(iArr, jArr, jArr2, jArr3);
        }
        this.a = ct0Var;
    }

    @Override // lm5
    public final boolean d() {
        List list = (List) this.b.get(this.d);
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // lm5
    public final boolean e() {
        return false;
    }

    @Override // lm5
    public final km5 f(long j) {
        ct0 ct0Var = this.a;
        if (ct0Var != null) {
            return ct0Var.f(j);
        }
        nm5 nm5Var = nm5.c;
        return new km5(nm5Var, nm5Var);
    }

    @Override // lm5
    public final long h() {
        return this.c;
    }
}
