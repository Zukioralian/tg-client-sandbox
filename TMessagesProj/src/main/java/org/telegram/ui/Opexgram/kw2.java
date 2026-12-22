package org.telegram.ui.Opexgram;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class kw2 implements Iterable {
    public final gw2 a;
    public final ht1 c;
    public final jw2 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public kw2(gw2 gw2Var, Interpolator interpolator, long j) {
        this.a = gw2Var;
        this.d = new jw2(this, gw2Var);
        if (interpolator == null || j <= 0) {
            this.c = null;
        } else {
            this.c = new ht1(0, new gt1() {
                @Override
                public void onFactorChangeFinished(int i, float f, ht1 ht1Var) {
                    g(f);
                }

                @Override
                public void onFactorChanged(int i, float f, float f2, ht1 ht1Var) {
                    g(f);
                }
            }, interpolator, j);
        }
    }

    public final void g(float f) {
        jw2 jw2Var = this.d;
        boolean z = jw2Var.a.d(f) || (jw2Var.c.a(f) || (jw2Var.g.a(f) || (jw2Var.f.a(f) || (jw2Var.e.a(f) || (jw2Var.d.a(f) || jw2Var.b.a(f))))));
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hw2 hw2Var = (hw2) obj;
            boolean z2 = hw2Var.f.a(f) || (hw2Var.e.a(f) || (hw2Var.d.a(f) || hw2Var.c.a(f)));
            Object obj2 = hw2Var.a;
            if (obj2 instanceof lt6) {
                z2 = ((lt6) obj2).a(f) || z2;
            }
            z = z2 || z;
        }
        if (z) {
            this.a.onItemsChanged(this);
            if (f == 1.0f) {
                k(true);
            }
        }
    }

    public final void i(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            i5++;
            hw2 hw2Var = (hw2) obj;
            Object obj2 = hw2Var.a;
            kt6 kt6Var = hw2Var.f;
            lt6 lt6Var = hw2Var.e;
            if (obj2 instanceof iw2) {
                iw2 iw2Var = (iw2) obj2;
                boolean z2 = hw2Var.b == 0;
                arrayList2.size();
                int spacingStart = iw2Var.getSpacingStart(z2);
                int width = iw2Var.getWidth();
                int height = iw2Var.getHeight();
                int i6 = spacingStart + width + i;
                int i7 = i2 + spacingStart + height;
                if (!z || hw2Var.c() <= 0.0f) {
                    arrayList = arrayList2;
                    lt6Var.d(i, i2, i6, i7);
                    kt6Var.d(spacingStart);
                } else {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (lt6Var.b(f, f2, f3, f4)) {
                        j();
                        lt6Var.e(f, f2, f3, f4);
                    }
                    float f5 = spacingStart;
                    if (kt6Var.b(f5)) {
                        j();
                        kt6Var.c = f5;
                    }
                }
                i3 = Math.max(i3, width);
                i4 = Math.max(i4, height);
                i2 = i7;
                i = i6;
            } else {
                arrayList = arrayList2;
            }
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = this.b;
        if (z) {
            int size2 = arrayList3.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj3 = arrayList3.get(i8);
                i8++;
                Object obj4 = ((hw2) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((hw2) obj5).a;
        }
        jw2 jw2Var = this.d;
        if (!z) {
            jw2Var.f.d(i);
            jw2Var.g.d(i2);
            jw2Var.d.d(i3);
            jw2Var.e.d(i4);
            jw2Var.a.f();
            return;
        }
        kt6 kt6Var2 = jw2Var.f;
        gw2 gw2Var = jw2Var.a;
        kt6 kt6Var3 = jw2Var.e;
        kt6 kt6Var4 = jw2Var.d;
        kt6 kt6Var5 = jw2Var.g;
        float f6 = i;
        if (kt6Var2.b(f6)) {
            j();
            jw2Var.f.c = f6;
        }
        float f7 = i2;
        if (kt6Var5.b(f7)) {
            j();
            kt6Var5.c = f7;
        }
        float f8 = i3;
        if (kt6Var4.b(f8)) {
            j();
            kt6Var4.c = f8;
        }
        float f9 = i4;
        if (kt6Var3.b(f9)) {
            j();
            kt6Var3.c = f9;
        }
        if (gw2Var.c()) {
            j();
            gw2Var.e();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void j() {
        if (this.f) {
            return;
        }
        this.f = true;
        ht1 ht1Var = this.c;
        if (ht1Var == null) {
            k(false);
            return;
        }
        ht1Var.b();
        k(false);
        ht1Var.c(0.0f);
    }

    public final void k(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hw2 hw2Var = (hw2) arrayList.get(size);
            hw2Var.a(z);
            if (hw2Var.c() == 0.0f && hw2Var.h) {
                arrayList.remove(size);
                Object obj = hw2Var.a;
                if (obj instanceof sf1) {
                    ((sf1) obj).performDestroy();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        jw2 jw2Var = this.d;
        jw2Var.b.c(z);
        jw2Var.d.c(z);
        jw2Var.e.c(z);
        jw2Var.f.c(z);
        jw2Var.g.c(z);
        jw2Var.c.c(z);
        jw2Var.a.b(z);
    }

    public final void l(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ht1 ht1Var = this.c;
        jw2 jw2Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ht1Var != null) {
                ht1Var.b();
                k(false);
                ht1Var.c(0.0f);
            } else {
                k(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((hw2) arrayList2.get(size)).a;
                if (obj instanceof sf1) {
                    ((sf1) obj).performDestroy();
                }
            }
            arrayList2.clear();
            arrayList.clear();
            int size2 = list != null ? list.size() : 0;
            if (size2 > 0) {
                arrayList2.ensureCapacity(size2);
                arrayList.ensureCapacity(size2);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    hw2 hw2Var = new hw2(it.next(), true, arrayList.size());
                    arrayList2.add(hw2Var);
                    arrayList.add(hw2Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            jw2Var.a(size2, false);
            i(false);
            this.a.onItemsChanged(this);
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                isEmpty = true;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (!((hw2) arrayList.get(i2)).equals(list.get(i2))) {
                        isEmpty = false;
                        break;
                    }
                }
            } else {
                isEmpty = false;
            }
        } else {
            isEmpty = arrayList.isEmpty();
        }
        if (isEmpty) {
            return;
        }
        j();
        if (list == null || list.isEmpty()) {
            if (!this.f) {
                int size3 = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size3) {
                        break;
                    }
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    if (((hw2) obj2).d.b(0.0f)) {
                        j();
                        break;
                    }
                }
            }
            if (this.f) {
                int size4 = arrayList2.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    hw2 hw2Var2 = (hw2) obj3;
                    if (hw2Var2.d.b(0.0f)) {
                        j();
                        hw2Var2.d.c = 0.0f;
                        hw2Var2.h = true;
                        int binarySearch = Collections.binarySearch(arrayList, hw2Var2);
                        if (binarySearch >= 0) {
                            arrayList.remove(binarySearch);
                        }
                        jw2Var.a(arrayList.size(), true);
                    }
                }
            }
            z2 = true;
            z3 = false;
        } else {
            boolean z5 = false;
            int i5 = 0;
            boolean z6 = false;
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                hw2 hw2Var3 = (hw2) arrayList2.get(i6);
                Object obj4 = hw2Var3.a;
                kt6 kt6Var = hw2Var3.d;
                kt6 kt6Var2 = hw2Var3.c;
                int indexOf = list.indexOf(obj4);
                if (indexOf != -1) {
                    i5++;
                    float f = indexOf;
                    if (kt6Var2.b(f)) {
                        j();
                        kt6Var2.c = f;
                    }
                    if (hw2Var3.b != indexOf) {
                        hw2Var3.b = indexOf;
                        z5 = z5 || !hw2Var3.h;
                        z6 = true;
                    }
                    if (kt6Var.b(1.0f)) {
                        j();
                        kt6Var.c = 1.0f;
                        hw2Var3.h = false;
                        arrayList.add(hw2Var3);
                        jw2Var.a(arrayList.size(), true);
                        z5 = true;
                    }
                } else if (kt6Var.b(0.0f)) {
                    j();
                    kt6Var.c = 0.0f;
                    hw2Var3.h = true;
                    if (z5) {
                        z4 = arrayList.remove(hw2Var3);
                    } else {
                        int binarySearch2 = Collections.binarySearch(arrayList, hw2Var3);
                        if (binarySearch2 >= 0) {
                            arrayList.remove(binarySearch2);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (!z4) {
                        eu4.f();
                        return;
                    }
                    jw2Var.a(arrayList.size(), true);
                } else {
                    continue;
                }
            }
            if (z5) {
                Collections.sort(arrayList);
            }
            if (i5 < list.size()) {
                arrayList2.ensureCapacity((list.size() - i5) + arrayList2.size());
                int i7 = 0;
                for (Object obj5 : list) {
                    if (obj5 == null) {
                        int size5 = arrayList2.size();
                        i = 0;
                        int i8 = 0;
                        while (i8 < size5) {
                            Object obj6 = arrayList2.get(i8);
                            i8++;
                            if (((hw2) obj6).a == null) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        i = -1;
                    } else {
                        int size6 = arrayList2.size();
                        i = 0;
                        int i9 = 0;
                        while (i9 < size6) {
                            Object obj7 = arrayList2.get(i9);
                            i9++;
                            if (obj5.equals(((hw2) obj7).a)) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        i = -1;
                    }
                    if (i == -1) {
                        if (i7 != arrayList2.size()) {
                            z6 = true;
                        }
                        j();
                        hw2 hw2Var4 = new hw2(obj5, false, i7);
                        hw2Var4.d.c = 1.0f;
                        hw2Var4.h = false;
                        arrayList2.add(hw2Var4);
                        int binarySearch3 = Collections.binarySearch(arrayList, hw2Var4);
                        if (binarySearch3 >= 0) {
                            bq2.j("Element already exists in list");
                            return;
                        } else {
                            arrayList.add((-binarySearch3) - 1, hw2Var4);
                            jw2Var.a(arrayList.size(), true);
                        }
                    }
                    i7++;
                }
            }
            z3 = z6;
            z2 = true;
        }
        if (z3) {
            Collections.sort(arrayList2);
        }
        i(z2);
        if (this.f) {
            this.f = false;
            if (ht1Var != null) {
                ht1Var.a(1.0f);
                return;
            }
            return;
        }
        if (ht1Var == null) {
            int size7 = arrayList2.size();
            int i10 = 0;
            while (i10 < size7) {
                Object obj8 = arrayList2.get(i10);
                i10++;
                hw2 hw2Var5 = (hw2) obj8;
                kt6 kt6Var3 = hw2Var5.d;
                kt6Var3.b = kt6Var3.a;
                kt6 kt6Var4 = hw2Var5.c;
                kt6Var4.b = kt6Var4.a;
            }
        }
    }
}
