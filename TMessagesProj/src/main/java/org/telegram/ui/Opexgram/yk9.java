package org.telegram.ui.Opexgram;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public final class yk9 extends rb5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yk9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rb5
    public final void onAdBreakStatusUpdated() {
        switch (this.a) {
            case 2:
                ((lq9) this.b).b();
                break;
            default:
                super.onAdBreakStatusUpdated();
                break;
        }
    }

    @Override // rb5
    public final void onMetadataUpdated() {
        switch (this.a) {
            case 2:
                ((lq9) this.b).b();
                break;
            default:
                super.onMetadataUpdated();
                break;
        }
    }

    @Override // rb5
    public final void onPreloadStatusUpdated() {
        switch (this.a) {
            case 2:
                ((lq9) this.b).b();
                break;
            default:
                super.onPreloadStatusUpdated();
                break;
        }
    }

    @Override // rb5
    public final void onQueueStatusUpdated() {
        switch (this.a) {
            case 2:
                ((lq9) this.b).b();
                break;
            default:
                super.onQueueStatusUpdated();
                break;
        }
    }

    @Override // rb5
    public final void onStatusUpdated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ve3 ve3Var = (ve3) obj;
                long d = ve3Var.d();
                if (d != ve3Var.b) {
                    ve3Var.b = d;
                    ve3Var.b();
                    if (ve3Var.b != 0) {
                        ve3Var.c();
                        break;
                    }
                }
                break;
            case 2:
                ((lq9) obj).b();
                break;
        }
    }

    @Override // rb5
    public final void zza(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                j95 j95Var = ((sa0) this.b).l;
                if (j95Var != null) {
                    mr9 t = ((wv0) j95Var.b).t();
                    jh9 jh9Var = new jh9(str);
                    jh9Var.b = j;
                    jh9Var.c = i;
                    jh9Var.d = j2;
                    jh9Var.e = j3;
                    jj9 jj9Var = new jj9(jh9Var);
                    jj9Var.f = t.h;
                    t.d.add(jj9Var);
                    break;
                }
                break;
            default:
                super.zza(str, j, i, j2, j3);
                break;
        }
    }

    @Override // rb5
    public final void zzb(int[] iArr) {
        switch (this.a) {
            case 1:
                ve3 ve3Var = (ve3) this.b;
                ArrayList c = ua0.c(iArr);
                if (!ve3Var.d.equals(c)) {
                    ve3Var.h();
                    ve3Var.f.evictAll();
                    ve3Var.g.clear();
                    ve3Var.d = c;
                    ve3.a(ve3Var);
                    ve3Var.f();
                    ve3Var.e();
                    break;
                }
                break;
            default:
                super.zzb(iArr);
                break;
        }
    }

    @Override // rb5
    public final void zzc(int[] iArr, int i) {
        int i2;
        switch (this.a) {
            case 1:
                ve3 ve3Var = (ve3) this.b;
                if (i == 0) {
                    i2 = ve3Var.d.size();
                } else {
                    i2 = ve3Var.e.get(i, -1);
                    if (i2 == -1) {
                        ((ve3) this.b).c();
                        return;
                    }
                }
                int length = iArr.length;
                ((ve3) this.b).h();
                ((ve3) this.b).d.addAll(i2, ua0.c(iArr));
                ve3.a((ve3) this.b);
                ve3 ve3Var2 = (ve3) this.b;
                synchronized (ve3Var2.m) {
                    Iterator it = ve3Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((ve3) this.b).e();
                return;
            default:
                super.zzc(iArr, i);
                return;
        }
    }

    @Override // rb5
    public final void zzd(ye3[] ye3VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                ve3 ve3Var = (ve3) this.b;
                SparseIntArray sparseIntArray = ve3Var.e;
                ArrayList arrayList = ve3Var.g;
                arrayList.clear();
                int i = 0;
                for (ye3 ye3Var : ye3VarArr) {
                    int i2 = ye3Var.b;
                    ve3Var.f.put(Integer.valueOf(i2), ye3Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        ve3Var.c();
                        break;
                    } else {
                        hashSet.add(Integer.valueOf(i3));
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    int i4 = sparseIntArray.get(((Integer) obj).intValue(), -1);
                    if (i4 != -1) {
                        hashSet.add(Integer.valueOf(i4));
                    }
                }
                arrayList.clear();
                ArrayList arrayList2 = new ArrayList(hashSet);
                Collections.sort(arrayList2);
                ve3Var.h();
                ua0.e(arrayList2);
                ve3Var.g();
                ve3Var.e();
                break;
            default:
                super.zzd(ye3VarArr);
                break;
        }
    }

    @Override // rb5
    public final void zze(int[] iArr) {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int i : iArr) {
                    ((ve3) this.b).f.remove(Integer.valueOf(i));
                    int i2 = ((ve3) this.b).e.get(i, -1);
                    ve3 ve3Var = (ve3) this.b;
                    if (i2 == -1) {
                        ve3Var.c();
                        return;
                    } else {
                        ve3Var.e.delete(i);
                        arrayList.add(Integer.valueOf(i2));
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Collections.sort(arrayList);
                ((ve3) this.b).h();
                ((ve3) this.b).d.removeAll(ua0.c(iArr));
                ve3.a((ve3) this.b);
                ve3 ve3Var2 = (ve3) this.b;
                ua0.e(arrayList);
                synchronized (ve3Var2.m) {
                    Iterator it = ve3Var2.m.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((ve3) this.b).e();
                return;
            default:
                super.zze(iArr);
                return;
        }
    }

    @Override // rb5
    public final void zzf(List list, List list2, int i) {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                if (i == 0) {
                    ((ve3) this.b).d.size();
                } else {
                    boolean isEmpty = list2.isEmpty();
                    ve3 ve3Var = (ve3) this.b;
                    if (isEmpty) {
                        y03 y03Var = ve3Var.a;
                        Log.w(y03Var.a, y03Var.d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]));
                    } else if (ve3Var.e.get(i, -1) == -1) {
                        ve3 ve3Var2 = (ve3) this.b;
                        ve3Var2.e.get(((Integer) list2.get(0)).intValue(), -1);
                    }
                }
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    int i2 = ((ve3) this.b).e.get(((Integer) it.next()).intValue(), -1);
                    if (i2 == -1) {
                        ((ve3) this.b).c();
                        return;
                    }
                    arrayList.add(Integer.valueOf(i2));
                }
                ((ve3) this.b).h();
                ve3 ve3Var3 = (ve3) this.b;
                ve3Var3.d = list;
                ve3.a(ve3Var3);
                ve3 ve3Var4 = (ve3) this.b;
                synchronized (ve3Var4.m) {
                    Iterator it2 = ve3Var4.m.iterator();
                    if (it2.hasNext()) {
                        if (it2.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((ve3) this.b).e();
                return;
            default:
                super.zzf(list, list2, i);
                return;
        }
    }

    @Override // rb5
    public final void zzg(int[] iArr) {
        switch (this.a) {
            case 1:
                ve3 ve3Var = (ve3) this.b;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < iArr.length) {
                    int i2 = iArr[i];
                    ve3Var.f.remove(Integer.valueOf(i2));
                    int i3 = ve3Var.e.get(i2, -1);
                    if (i3 == -1) {
                        ve3Var.c();
                        break;
                    } else {
                        i = nv1.d(i3, i, 1, arrayList);
                    }
                }
                Collections.sort(arrayList);
                ve3Var.h();
                ua0.e(arrayList);
                ve3Var.g();
                ve3Var.e();
                break;
            default:
                super.zzg(iArr);
                break;
        }
    }

    @Override // rb5
    public final void zzh() {
        switch (this.a) {
            case 1:
                ((ve3) this.b).c();
                break;
            default:
                super.zzh();
                break;
        }
    }
}
