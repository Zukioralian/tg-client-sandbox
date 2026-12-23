package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public final class dt0 {
    public final LinkedHashMap a;

    public dt0(byte b) {
        switch (b) {
            case 1:
                this.a = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public final void a(ct0 ct0Var) {
        long[] jArr = ct0Var.e;
        if (jArr.length > 0) {
            Long valueOf = Long.valueOf(jArr[0]);
            LinkedHashMap linkedHashMap = this.a;
            if (linkedHashMap.containsKey(valueOf)) {
                return;
            }
            linkedHashMap.put(Long.valueOf(ct0Var.e[0]), ct0Var);
        }
    }

    public final ct0 b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object value : this.a.values()) {
            ct0 ct0Var = (ct0) value;
            arrayList.add(ct0Var.b);
            arrayList2.add(ct0Var.c);
            arrayList3.add(ct0Var.d);
            arrayList4.add(ct0Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        wy8.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new ct0(iArr3, au8.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), au8.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), au8.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }
}
