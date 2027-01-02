package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.Arrays;

public final class pj1 {
    public final ArrayList a;
    public final int[] b;
    public final int[] c;
    public final oj1 d;
    public final int e;
    public final int f;
    public final boolean g;

    public pj1(oj1 oj1Var, ArrayList arrayList, int[] iArr, int[] iArr2, boolean z) {
        int i;
        int i2;
        this.a = arrayList;
        this.b = iArr;
        this.c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.d = oj1Var;
        int oldListSize = oj1Var.getOldListSize();
        this.e = oldListSize;
        int newListSize = oj1Var.getNewListSize();
        this.f = newListSize;
        this.g = z;
        sj1 sj1Var = arrayList.isEmpty() ? null : (sj1) arrayList.get(0);
        if (sj1Var == null || sj1Var.a != 0 || sj1Var.b != 0) {
            sj1 sj1Var2 = new sj1();
            sj1Var2.a = 0;
            sj1Var2.b = 0;
            sj1Var2.d = false;
            sj1Var2.c = 0;
            sj1Var2.e = false;
            arrayList.add(0, sj1Var2);
        }
        int size = arrayList.size() - 1;
        while (size >= 0) {
            sj1 sj1Var3 = (sj1) arrayList.get(size);
            int i3 = sj1Var3.a;
            int i4 = sj1Var3.c;
            int i5 = i3 + i4;
            int i6 = sj1Var3.b + i4;
            if (this.g) {
                while (oldListSize > i5) {
                    if (iArr[oldListSize - 1] == 0) {
                        c(oldListSize, newListSize, size, false);
                    }
                    oldListSize--;
                }
                while (newListSize > i6) {
                    if (iArr2[newListSize - 1] == 0) {
                        c(oldListSize, newListSize, size, true);
                    }
                    newListSize--;
                }
            }
            int i7 = 0;
            while (true) {
                int i8 = sj1Var3.c;
                i = sj1Var3.a;
                i2 = sj1Var3.b;
                if (i7 < i8) {
                    int i9 = i + i7;
                    int i10 = i2 + i7;
                    int i11 = this.d.areContentsTheSame(i9, i10) ? 1 : 2;
                    iArr[i9] = (i10 << 5) | i11;
                    iArr2[i10] = (i9 << 5) | i11;
                    i7++;
                } else {
                    break;
                }
            }
            size--;
            oldListSize = i;
            newListSize = i2;
        }
    }

    public static qj1 d(ArrayList arrayList, int i, boolean z) {
        int size = arrayList.size() - 1;
        while (size >= 0) {
            qj1 qj1Var = (qj1) arrayList.get(size);
            if (qj1Var.a == i && qj1Var.c == z) {
                arrayList.remove(size);
                while (size < arrayList.size()) {
                    ((qj1) arrayList.get(size)).b += z ? 1 : -1;
                    size++;
                }
                return qj1Var;
            }
            size--;
        }
        return null;
    }

    public final void a(fx2 fx2Var) {
        int i;
        int i2;
        kv kvVar = fx2Var instanceof kv ? (kv) fx2Var : new kv(fx2Var);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size() - 1;
        int i3 = this.e;
        int i4 = this.f;
        while (size >= 0) {
            sj1 sj1Var = (sj1) arrayList2.get(size);
            int i5 = sj1Var.c;
            int i6 = sj1Var.a + i5;
            int i7 = sj1Var.b + i5;
            int[] iArr = this.b;
            boolean z = this.g;
            oj1 oj1Var = this.d;
            ArrayList arrayList3 = arrayList2;
            if (i6 < i3) {
                int i8 = i3 - i6;
                if (z) {
                    int i9 = i8 - 1;
                    while (i9 >= 0) {
                        int i10 = i6 + i9;
                        int i11 = iArr[i10];
                        int i12 = size;
                        int i13 = i11 & 31;
                        int[] iArr2 = iArr;
                        if (i13 == 0) {
                            i = i9;
                            i2 = i5;
                            int i14 = 1;
                            kvVar.onRemoved(i10, 1);
                            int size2 = arrayList.size();
                            int i15 = 0;
                            while (i15 < size2) {
                                Object obj = arrayList.get(i15);
                                i15++;
                                ((qj1) obj).b -= i14;
                                i14 = 1;
                            }
                        } else if (i13 == 4 || i13 == 8) {
                            int i16 = i11 >> 5;
                            i = i9;
                            i2 = i5;
                            qj1 d = d(arrayList, i16, false);
                            kvVar.onMoved(i10, d.b - 1);
                            if (i13 == 4) {
                                kvVar.onChanged(d.b - 1, 1, oj1Var.getChangePayload(i10, i16));
                            }
                        } else if (i13 != 16) {
                            le6.h(rq5.r(i10, "unknown flag for pos ", " "), Long.toBinaryString(i13));
                            return;
                        } else {
                            arrayList.add(new qj1(i10, i10, true));
                            i = i9;
                            i2 = i5;
                        }
                        i9 = i - 1;
                        size = i12;
                        iArr = iArr2;
                        i5 = i2;
                    }
                } else {
                    kvVar.onRemoved(i6, i8);
                }
            }
            int i17 = size;
            int[] iArr3 = iArr;
            int i18 = i5;
            if (i7 < i4) {
                int i19 = i4 - i7;
                if (z) {
                    for (int i20 = i19 - 1; i20 >= 0; i20--) {
                        int i21 = i7 + i20;
                        int i22 = this.c[i21];
                        int i23 = i22 & 31;
                        if (i23 == 0) {
                            boolean z2 = true;
                            kvVar.onInserted(i6, 1);
                            int size3 = arrayList.size();
                            int i24 = 0;
                            while (i24 < size3) {
                                Object obj2 = arrayList.get(i24);
                                i24++;
                                ((qj1) obj2).b++;
                                z2 = true;
                            }
                        } else if (i23 == 4 || i23 == 8) {
                            int i25 = i22 >> 5;
                            kvVar.onMoved(d(arrayList, i25, true).b, i6);
                            if (i23 == 4) {
                                kvVar.onChanged(i6, 1, oj1Var.getChangePayload(i25, i21));
                            }
                        } else {
                            if (i23 != 16) {
                                le6.h(rq5.r(i21, "unknown flag for pos ", " "), Long.toBinaryString(i23));
                                return;
                            }
                            arrayList.add(new qj1(i21, i6, false));
                        }
                    }
                } else {
                    kvVar.onInserted(i6, i19);
                }
            }
            int i26 = i18 - 1;
            while (true) {
                i3 = sj1Var.a;
                if (i26 >= 0) {
                    int i27 = i3 + i26;
                    if ((iArr3[i27] & 31) == 2) {
                        kvVar.onChanged(i27, 1, oj1Var.getChangePayload(i27, sj1Var.b + i26));
                    }
                    i26--;
                } else {
                    break;
                }
            }
            i4 = sj1Var.b;
            size = i17 - 1;
            arrayList2 = arrayList3;
        }
        kvVar.a();
    }

    public final void b(androidx.recyclerview.widget.RecyclerView.Adapter iVar) {
        a(new vg5((Object) iVar, (byte) 3));
    }

    public final void c(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        int i6;
        if (z) {
            i2--;
            i5 = i;
            i4 = i2;
        } else {
            i4 = i - 1;
            i5 = i4;
        }
        while (i3 >= 0) {
            sj1 sj1Var = (sj1) this.a.get(i3);
            int i7 = sj1Var.a;
            int i8 = sj1Var.c;
            int i9 = i7 + i8;
            int i10 = sj1Var.b + i8;
            int[] iArr = this.b;
            int[] iArr2 = this.c;
            oj1 oj1Var = this.d;
            if (z) {
                for (int i11 = i5 - 1; i11 >= i9; i11--) {
                    if (oj1Var.areItemsTheSame(i11, i4)) {
                        i6 = oj1Var.areContentsTheSame(i11, i4) ? 8 : 4;
                        iArr2[i4] = (i11 << 5) | 16;
                        iArr[i11] = (i4 << 5) | i6;
                        return;
                    }
                }
            } else {
                for (int i12 = i2 - 1; i12 >= i10; i12--) {
                    if (oj1Var.areItemsTheSame(i4, i12)) {
                        i6 = oj1Var.areContentsTheSame(i4, i12) ? 8 : 4;
                        int i13 = i - 1;
                        iArr[i13] = (i12 << 5) | 16;
                        iArr2[i12] = (i13 << 5) | i6;
                        return;
                    }
                }
            }
            i5 = sj1Var.a;
            i2 = sj1Var.b;
            i3--;
        }
    }
}
