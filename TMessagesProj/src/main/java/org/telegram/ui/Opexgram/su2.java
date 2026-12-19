package org.telegram.ui.Opexgram;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

public final class su2 extends iu2 {
    public lt1 a;
    public hu2 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final j56 h;

    public su2(qu2 qu2Var) {
        new AtomicReference(null);
        this.a = new lt1();
        hu2 hu2Var = hu2.b;
        this.b = hu2Var;
        this.g = new ArrayList();
        this.c = new WeakReference(qu2Var);
        this.h = new j56(hu2Var);
    }

    @Override // iu2
    public final void a(pu2 pu2Var) {
        nu2 ad1Var;
        Object obj;
        qu2 qu2Var;
        d("addObserver");
        hu2 hu2Var = this.b;
        hu2 hu2Var2 = hu2.a;
        if (hu2Var != hu2Var2) {
            hu2Var2 = hu2.b;
        }
        ru2 ru2Var = new ru2();
        HashMap hashMap = tu2.a;
        boolean z = pu2Var instanceof nu2;
        boolean z2 = pu2Var instanceof tn1;
        byte b = 2;
        Object obj2 = null;
        if (z && z2) {
            ad1Var = new ad1((tn1) pu2Var, (nu2) pu2Var, r6);
        } else if (z2) {
            ad1Var = new ad1((tn1) pu2Var, obj2, r6);
        } else if (z) {
            ad1Var = (nu2) pu2Var;
        } else {
            Class<?> cls = pu2Var.getClass();
            if (tu2.b(cls) == 2) {
                Object obj3 = tu2.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    tu2.a((Constructor) list.get(0), pu2Var);
                    throw null;
                }
                int size = list.size();
                s52[] s52VarArr = new s52[size];
                if (size > 0) {
                    tu2.a((Constructor) list.get(0), pu2Var);
                    throw null;
                }
                ad1Var = new y85(s52VarArr, b);
            } else {
                ad1Var = new ad1(pu2Var);
            }
        }
        ru2Var.b = ad1Var;
        ru2Var.a = hu2Var2;
        lt1 lt1Var = this.a;
        ui5 g = lt1Var.g(pu2Var);
        if (g != null) {
            obj = g.b;
        } else {
            HashMap hashMap2 = lt1Var.e;
            ui5 ui5Var = new ui5(pu2Var, ru2Var);
            lt1Var.d++;
            ui5 ui5Var2 = lt1Var.b;
            if (ui5Var2 == null) {
                lt1Var.a = ui5Var;
                lt1Var.b = ui5Var;
            } else {
                ui5Var2.c = ui5Var;
                ui5Var.d = ui5Var2;
                lt1Var.b = ui5Var;
            }
            hashMap2.put(pu2Var, ui5Var);
            obj = null;
        }
        if (((ru2) obj) != null || (qu2Var = (qu2) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        hu2 c = c(pu2Var);
        this.d++;
        while (ru2Var.a.compareTo(c) < 0 && this.a.e.containsKey(pu2Var)) {
            hu2 hu2Var3 = ru2Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(hu2Var3);
            eu2 eu2Var = gu2.Companion;
            hu2 hu2Var4 = ru2Var.a;
            eu2Var.getClass();
            hu2Var4.getClass();
            int ordinal = hu2Var4.ordinal();
            gu2 gu2Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : gu2.ON_RESUME : gu2.ON_START : gu2.ON_CREATE;
            if (gu2Var == null) {
                h12.q(ru2Var.a, "no event up from ");
                return;
            } else {
                ru2Var.a(qu2Var, gu2Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(pu2Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // iu2
    public final void b(pu2 pu2Var) {
        pu2Var.getClass();
        d("removeObserver");
        this.a.i(pu2Var);
    }

    public final hu2 c(pu2 pu2Var) {
        HashMap hashMap = this.a.e;
        ui5 ui5Var = hashMap.containsKey(pu2Var) ? ((ui5) hashMap.get(pu2Var)).d : null;
        hu2 hu2Var = ui5Var != null ? ((ru2) ui5Var.b).a : null;
        ArrayList arrayList = this.g;
        hu2 hu2Var2 = arrayList.isEmpty() ? null : (hu2) w80.i(1, arrayList);
        hu2 hu2Var3 = this.b;
        if (hu2Var == null || hu2Var.compareTo(hu2Var3) >= 0) {
            hu2Var = hu2Var3;
        }
        return (hu2Var2 == null || hu2Var2.compareTo(hu2Var) >= 0) ? hu2Var : hu2Var2;
    }

    public final void d(String str) {
        hi.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(x93.j("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(gu2 gu2Var) {
        gu2Var.getClass();
        d("handleLifecycleEvent");
        f(gu2Var.a());
    }

    public final void f(hu2 hu2Var) {
        hu2 hu2Var2 = this.b;
        if (hu2Var2 != hu2Var) {
            hu2 hu2Var3 = hu2.b;
            hu2 hu2Var4 = hu2.a;
            if (hu2Var2 == hu2Var3 && hu2Var == hu2Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(hu2Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = hu2Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == hu2Var4) {
                this.a = new lt1();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r11.f = false;
        r11.h.d(null, r11.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        qu2 qu2Var = (qu2) this.c.get();
        if (qu2Var == null) {
            le6.f("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            lt1 lt1Var = this.a;
            if (lt1Var.d == 0) {
                break;
            }
            ui5 ui5Var = lt1Var.a;
            ui5Var.getClass();
            hu2 hu2Var = ((ru2) ui5Var.b).a;
            ui5 ui5Var2 = this.a.b;
            ui5Var2.getClass();
            hu2 hu2Var2 = ((ru2) ui5Var2.b).a;
            if (hu2Var == hu2Var2 && this.b == hu2Var2) {
                break;
            }
            this.f = false;
            hu2 hu2Var3 = this.b;
            ui5 ui5Var3 = this.a.a;
            ui5Var3.getClass();
            int compareTo = hu2Var3.compareTo(((ru2) ui5Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                lt1 lt1Var2 = this.a;
                ti5 ti5Var = new ti5(lt1Var2.b, lt1Var2.a, (byte) 1);
                lt1Var2.c.put(ti5Var, Boolean.FALSE);
                while (ti5Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) ti5Var.next();
                    entry.getClass();
                    pu2 pu2Var = (pu2) entry.getKey();
                    ru2 ru2Var = (ru2) entry.getValue();
                    while (ru2Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(pu2Var)) {
                        eu2 eu2Var = gu2.Companion;
                        hu2 hu2Var4 = ru2Var.a;
                        eu2Var.getClass();
                        hu2Var4.getClass();
                        int ordinal = hu2Var4.ordinal();
                        gu2 gu2Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : gu2.ON_PAUSE : gu2.ON_STOP : gu2.ON_DESTROY;
                        if (gu2Var == null) {
                            h12.q(ru2Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(gu2Var.a());
                            ru2Var.a(qu2Var, gu2Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            ui5 ui5Var4 = this.a.b;
            if (!this.f && ui5Var4 != null && this.b.compareTo(((ru2) ui5Var4.b).a) > 0) {
                lt1 lt1Var3 = this.a;
                vi5 vi5Var = new vi5(lt1Var3);
                lt1Var3.c.put(vi5Var, Boolean.FALSE);
                while (vi5Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) vi5Var.next();
                    pu2 pu2Var2 = (pu2) entry2.getKey();
                    ru2 ru2Var2 = (ru2) entry2.getValue();
                    while (ru2Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(pu2Var2)) {
                        arrayList.add(ru2Var2.a);
                        eu2 eu2Var2 = gu2.Companion;
                        hu2 hu2Var5 = ru2Var2.a;
                        eu2Var2.getClass();
                        hu2Var5.getClass();
                        int ordinal2 = hu2Var5.ordinal();
                        gu2 gu2Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : gu2.ON_RESUME : gu2.ON_START : gu2.ON_CREATE;
                        if (gu2Var2 == null) {
                            h12.q(ru2Var2.a, "no event up from ");
                            return;
                        } else {
                            ru2Var2.a(qu2Var, gu2Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
