package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

public final class xd1 {
    public final ViewGroup a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d = false;
    public boolean e = false;

    public xd1(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public static void a(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = ow6.a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                a(arrayList, childAt);
            }
        }
    }

    public static void e(qi qiVar, View view) {
        WeakHashMap weakHashMap = mw6.a;
        String f = ew6.f(view);
        if (f != null) {
            qiVar.put(f, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    e(qiVar, childAt);
                }
            }
        }
    }

    public static xd1 h(ViewGroup viewGroup, l22 l22Var) {
        return i(viewGroup, l22Var.E());
    }

    public static xd1 i(ViewGroup viewGroup, kf9 kf9Var) {
        Object tag = viewGroup.getTag(2131296662);
        if (tag instanceof xd1) {
            return (xd1) tag;
        }
        kf9Var.getClass();
        xd1 xd1Var = new xd1(viewGroup);
        viewGroup.setTag(2131296662, xd1Var);
        return xd1Var;
    }

    public static void j(qi qiVar, Collection collection) {
        Iterator it = ((mi) qiVar.entrySet()).iterator();
        while (true) {
            pi piVar = (pi) it;
            if (!piVar.hasNext()) {
                return;
            }
            piVar.next();
            View view = (View) piVar.getValue();
            WeakHashMap weakHashMap = mw6.a;
            if (!collection.contains(ew6.f(view))) {
                piVar.remove();
            }
        }
    }

    public final void b(int i, int i2, t22 t22Var) {
        synchronized (this.b) {
            e90 e90Var = new e90();
            nx5 f = f(t22Var.c);
            if (f != null) {
                f.c(i, i2);
                return;
            }
            nx5 nx5Var = new nx5(i, i2, t22Var, e90Var);
            this.b.add(nx5Var);
            nx5Var.d.add(new z42(this, nx5Var, false, (byte) 1));
            nx5Var.d.add(new gv7((Object) this, (Object) nx5Var, false, (byte) 13));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:313:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x05c4  */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v9, types: [nv5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        HashMap hashMap;
        TransitionSet transitionSet;
        String str;
        nx5 nx5Var;
        int i;
        qi r9;
        ArrayList arrayList3;
        int i2;
        String str2;
        int i3;
        nx5 nx5Var2;
        ArrayList arrayList4;
        TransitionSet transitionSet2;
        View view;
        View view2;
        Rect rect;
        c32 c32Var;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i4;
        HashMap hashMap2;
        View view3;
        boolean z2;
        View view4;
        TransitionSet transitionSet3;
        int i5;
        c32 c32Var2;
        boolean z3;
        c32 c32Var3;
        int i6;
        int i7;
        View view5;
        boolean z4;
        int i8;
        int i9;
        boolean z5 = z;
        int size = arrayList.size();
        nx5 nx5Var3 = null;
        nx5 nx5Var4 = null;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            nx5 nx5Var5 = (nx5) obj;
            int j = rq5.j(nx5Var5.c.mView);
            int E = yz4.E(nx5Var5.a);
            if (E != 0) {
                if (E != 1) {
                    if (E != 2 && E != 3) {
                    }
                } else if (j != 2) {
                    nx5Var4 = nx5Var5;
                }
            }
            if (j == 2 && nx5Var3 == null) {
                nx5Var3 = nx5Var5;
            }
        }
        String str3 = " to ";
        String str4 = "FragmentManager";
        if (l22.G(2)) {
            Log.v("FragmentManager", "Executing operations from " + nx5Var3 + " to " + nx5Var4);
        }
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList(arrayList);
        m12 m12Var = ((nx5) w80.i(1, arrayList)).c;
        int size2 = arrayList.size();
        byte b = 1;
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList.get(i11);
            i11++;
            k12 k12Var = ((nx5) obj2).c.mAnimationInfo;
            k12 k12Var2 = m12Var.mAnimationInfo;
            k12Var.b = k12Var2.b;
            k12Var.c = k12Var2.c;
            k12Var.d = k12Var2.d;
            k12Var.e = k12Var2.e;
        }
        int size3 = arrayList.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj3 = arrayList.get(i12);
            i12++;
            nx5 nx5Var6 = (nx5) obj3;
            e90 e90Var = new e90();
            nx5Var6.d();
            HashSet hashSet = nx5Var6.e;
            hashSet.add(e90Var);
            ud1 ud1Var = new ud1(nx5Var6, e90Var);
            ud1Var.d = false;
            ud1Var.c = z5;
            arrayList7.add(ud1Var);
            e90 e90Var2 = new e90();
            nx5Var6.d();
            hashSet.add(e90Var2);
            arrayList8.add(new wd1(nx5Var6, e90Var2, z5, !z5 ? nx5Var6 != nx5Var4 : nx5Var6 != nx5Var3));
            nx5Var6.d.add(new gv7((Object) this, (Object) arrayList9, (Object) nx5Var6, (byte) 2));
        }
        HashMap hashMap3 = new HashMap();
        int size4 = arrayList8.size();
        c32 c32Var4 = null;
        int i13 = 0;
        while (i13 < size4) {
            Object obj4 = arrayList8.get(i13);
            i13++;
            wd1 wd1Var = (wd1) obj4;
            boolean h = wd1Var.h();
            m12 m12Var2 = ((nx5) wd1Var.a).c;
            int i14 = size4;
            Object obj5 = wd1Var.c;
            if (h) {
                size4 = i14;
            } else {
                c32 k = wd1Var.k(obj5);
                Object obj6 = wd1Var.e;
                c32 k2 = wd1Var.k(obj6);
                String str5 = str3;
                ArrayList arrayList10 = arrayList7;
                if (k != null && k2 != null && k != k2) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + m12Var2 + " returned Transition " + obj5 + " which uses a different Transition  type than its shared element transition " + obj6);
                }
                if (k == null) {
                    k = k2;
                }
                if (c32Var4 == null) {
                    c32Var4 = k;
                } else if (k != null && c32Var4 != k) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + m12Var2 + " returned Transition " + obj5 + " which uses a different Transition  type than other Fragments.");
                }
                size4 = i14;
                i13 = i13;
                str3 = str5;
                arrayList7 = arrayList10;
            }
        }
        ArrayList arrayList11 = arrayList7;
        String str6 = str3;
        ViewGroup viewGroup = this.a;
        if (c32Var4 == null) {
            int size5 = arrayList8.size();
            int i15 = 0;
            while (i15 < size5) {
                Object obj7 = arrayList8.get(i15);
                i15++;
                wd1 wd1Var2 = (wd1) obj7;
                hashMap3.put((nx5) wd1Var2.a, Boolean.FALSE);
                wd1Var2.d();
            }
            hashMap = hashMap3;
            str = "FragmentManager";
            arrayList2 = arrayList9;
            i = 0;
            nx5Var = nx5Var4;
        } else {
            View view6 = new View(viewGroup.getContext());
            Rect rect2 = new Rect();
            ArrayList arrayList12 = new ArrayList();
            ArrayList arrayList13 = new ArrayList();
            qi qiVar = new qi(0);
            int size6 = arrayList8.size();
            arrayList2 = arrayList9;
            boolean z6 = false;
            View view7 = null;
            TransitionSet transitionSet4 = null;
            int i16 = 0;
            while (i16 < size6) {
                Object obj8 = arrayList8.get(i16);
                int i17 = i16 + 1;
                int i18 = size6;
                Object obj9 = ((wd1) obj8).e;
                if (obj9 != null && nx5Var3 != null) {
                    m12 m12Var3 = nx5Var3.c;
                    if (nx5Var4 != null) {
                        m12 m12Var4 = nx5Var4.c;
                        i4 = i17;
                        Transition clone = ((Transition) obj9).clone();
                        arrayList6 = arrayList8;
                        if (clone == null) {
                            transitionSet3 = null;
                        } else {
                            transitionSet3 = new TransitionSet();
                            transitionSet3.addTransition(clone);
                        }
                        ArrayList<String> sharedElementSourceNames = m12Var4.getSharedElementSourceNames();
                        HashMap hashMap4 = hashMap3;
                        ArrayList<String> sharedElementSourceNames2 = m12Var3.getSharedElementSourceNames();
                        View view8 = view6;
                        ArrayList<String> sharedElementTargetNames = m12Var3.getSharedElementTargetNames();
                        Rect rect3 = rect2;
                        c32Var = c32Var4;
                        int i19 = 0;
                        while (i19 < sharedElementTargetNames.size()) {
                            int indexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i19));
                            ArrayList<String> arrayList14 = sharedElementTargetNames;
                            if (indexOf != -1) {
                                sharedElementSourceNames.set(indexOf, sharedElementSourceNames2.get(i19));
                            }
                            i19++;
                            sharedElementTargetNames = arrayList14;
                        }
                        ArrayList<String> sharedElementTargetNames2 = m12Var4.getSharedElementTargetNames();
                        if (z5) {
                            m12Var3.getEnterTransitionCallback();
                            m12Var4.getExitTransitionCallback();
                        } else {
                            m12Var3.getExitTransitionCallback();
                            m12Var4.getEnterTransitionCallback();
                        }
                        int i20 = 0;
                        for (int size7 = sharedElementSourceNames.size(); i20 < size7; size7 = size7) {
                            qiVar.put(sharedElementSourceNames.get(i20), sharedElementTargetNames2.get(i20));
                            i20++;
                        }
                        if (l22.G(2)) {
                            Log.v("FragmentManager", ">>> entering view names <<<");
                            int i21 = 0;
                            for (int size8 = sharedElementTargetNames2.size(); i21 < size8; size8 = size8) {
                                String str7 = sharedElementTargetNames2.get(i21);
                                Log.v("FragmentManager", "Name: " + str7);
                                i21++;
                            }
                            Log.v("FragmentManager", ">>> exiting view names <<<");
                            int i22 = 0;
                            for (int size9 = sharedElementSourceNames.size(); i22 < size9; size9 = size9) {
                                String str8 = sharedElementSourceNames.get(i22);
                                Log.v("FragmentManager", "Name: " + str8);
                                i22++;
                            }
                        }
                        qi qiVar2 = new qi(0);
                        e(qiVar2, m12Var3.mView);
                        qiVar2.k(sharedElementSourceNames);
                        qiVar.k(qiVar2.keySet());
                        qi qiVar3 = new qi(0);
                        e(qiVar3, m12Var4.mView);
                        qiVar3.k(sharedElementTargetNames2);
                        qiVar3.k(qiVar.values());
                        c32 c32Var5 = x22.a;
                        int i23 = qiVar.c - 1;
                        while (i23 >= 0) {
                            m12 m12Var5 = m12Var3;
                            if (!qiVar3.containsKey((String) qiVar.h(i23))) {
                                qiVar.f(i23);
                            }
                            i23--;
                            m12Var3 = m12Var5;
                        }
                        m12 m12Var6 = m12Var3;
                        j(qiVar2, qiVar.keySet());
                        j(qiVar3, qiVar.values());
                        if (qiVar.isEmpty()) {
                            arrayList12.clear();
                            arrayList13.clear();
                            z2 = z6;
                            view4 = view7;
                            arrayList5 = arrayList13;
                            view3 = view8;
                            rect = rect3;
                            hashMap2 = hashMap4;
                            transitionSet4 = null;
                        } else {
                            if (z5) {
                                m12Var6.getEnterTransitionCallback();
                            } else {
                                m12Var4.getEnterTransitionCallback();
                            }
                            a74.a(viewGroup, new td1(nx5Var4, nx5Var3, z5, qiVar3));
                            arrayList12.addAll(qiVar2.values());
                            if (sharedElementSourceNames.isEmpty()) {
                                i5 = 0;
                                view4 = view7;
                            } else {
                                i5 = 0;
                                view4 = (View) qiVar2.get(sharedElementSourceNames.get(0));
                                if (view4 != null) {
                                    Rect rect4 = new Rect();
                                    c32.b(view4, rect4);
                                    transitionSet3.setEpicenterCallback(new y22(rect4, (byte) 0));
                                }
                            }
                            arrayList13.addAll(qiVar3.values());
                            if (sharedElementTargetNames2.isEmpty() || (view5 = (View) qiVar3.get(sharedElementTargetNames2.get(i5))) == null) {
                                c32Var2 = c32Var;
                                rect = rect3;
                                z3 = z6;
                            } else {
                                c32Var2 = c32Var;
                                rect = rect3;
                                a74.a(viewGroup, new gv7((Object) c32Var2, (Object) view5, (Object) rect, (byte) 6));
                                z3 = true;
                            }
                            List<View> targets = transitionSet3.getTargets();
                            targets.clear();
                            int size10 = arrayList12.size();
                            int i24 = 0;
                            while (i24 < size10) {
                                boolean z7 = z3;
                                View view9 = (View) arrayList12.get(i24);
                                int size11 = targets.size();
                                int i25 = size10;
                                int i26 = 0;
                                while (true) {
                                    c32Var3 = c32Var2;
                                    if (i26 >= size11) {
                                        WeakHashMap weakHashMap = mw6.a;
                                        if (ew6.f(view9) != null) {
                                            targets.add(view9);
                                        }
                                        int i27 = size11;
                                        while (i27 < targets.size()) {
                                            View view10 = targets.get(i27);
                                            if (view10 instanceof ViewGroup) {
                                                ViewGroup viewGroup2 = (ViewGroup) view10;
                                                int childCount = viewGroup2.getChildCount();
                                                i6 = i27;
                                                int i28 = 0;
                                                while (i28 < childCount) {
                                                    int i29 = childCount;
                                                    View childAt = viewGroup2.getChildAt(i28);
                                                    int i30 = i28;
                                                    int i31 = 0;
                                                    while (true) {
                                                        i7 = size11;
                                                        if (i31 < size11) {
                                                            if (targets.get(i31) != childAt) {
                                                                i31++;
                                                                size11 = i7;
                                                            } else {
                                                                break;
                                                            }
                                                        } else {
                                                            if (ew6.f(childAt) != null) {
                                                                targets.add(childAt);
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    i28 = i30 + 1;
                                                    childCount = i29;
                                                    size11 = i7;
                                                }
                                            } else {
                                                i6 = i27;
                                            }
                                            i27 = i6 + 1;
                                            size11 = size11;
                                        }
                                        break;
                                    } else if (targets.get(i26) != view9) {
                                        i26++;
                                        c32Var2 = c32Var3;
                                    } else {
                                        break;
                                    }
                                }
                                i24++;
                                z3 = z7;
                                size10 = i25;
                                c32Var2 = c32Var3;
                            }
                            boolean z8 = z3;
                            c32Var = c32Var2;
                            view3 = view8;
                            targets.add(view3);
                            arrayList12.add(view3);
                            c32.a(transitionSet3, arrayList12);
                            ArrayList arrayList15 = arrayList13;
                            arrayList5 = arrayList15;
                            transitionSet3.addListener((Transition.TransitionListener) new a32(c32Var, null, null, transitionSet3, arrayList15));
                            Boolean bool = Boolean.TRUE;
                            hashMap2 = hashMap4;
                            hashMap2.put(nx5Var3, bool);
                            hashMap2.put(nx5Var4, bool);
                            z2 = z8;
                            transitionSet4 = transitionSet3;
                        }
                        arrayList13 = arrayList5;
                        z6 = z2;
                        view7 = view4;
                        c32Var4 = c32Var;
                        i16 = i4;
                        arrayList8 = arrayList6;
                        z5 = z;
                        view6 = view3;
                        hashMap3 = hashMap2;
                        rect2 = rect;
                        size6 = i18;
                    }
                }
                rect = rect2;
                c32Var = c32Var4;
                arrayList5 = arrayList13;
                arrayList6 = arrayList8;
                i4 = i17;
                hashMap2 = hashMap3;
                view3 = view6;
                z2 = z6;
                view4 = view7;
                arrayList13 = arrayList5;
                z6 = z2;
                view7 = view4;
                c32Var4 = c32Var;
                i16 = i4;
                arrayList8 = arrayList6;
                z5 = z;
                view6 = view3;
                hashMap3 = hashMap2;
                rect2 = rect;
                size6 = i18;
            }
            Rect rect5 = rect2;
            c32 c32Var6 = c32Var4;
            ArrayList arrayList16 = arrayList13;
            ArrayList arrayList17 = arrayList8;
            hashMap = hashMap3;
            View view11 = view6;
            ArrayList arrayList18 = new ArrayList();
            int size12 = arrayList17.size();
            qi qiVar4 = qiVar;
            TransitionSet transitionSet5 = null;
            TransitionSet transitionSet6 = null;
            int i32 = 0;
            while (i32 < size12) {
                ArrayList arrayList19 = arrayList17;
                Object obj10 = arrayList19.get(i32);
                int i33 = i32 + 1;
                int i34 = size12;
                wd1 wd1Var3 = (wd1) obj10;
                boolean h2 = wd1Var3.h();
                nx5 nx5Var7 = (nx5) wd1Var3.a;
                String str9 = str4;
                if (h2) {
                    hashMap.put(nx5Var7, Boolean.FALSE);
                    wd1Var3.d();
                    size12 = i34;
                    i32 = i33;
                    str4 = str9;
                    arrayList17 = arrayList19;
                } else {
                    Object obj11 = wd1Var3.c;
                    Transition clone2 = obj11 != null ? ((Transition) obj11).clone() : null;
                    byte b2 = (transitionSet4 == null || !(nx5Var7 == nx5Var3 || nx5Var7 == nx5Var4)) ? (byte) 0 : b;
                    if (clone2 == null) {
                        if (b2 == 0) {
                            hashMap.put(nx5Var7, Boolean.FALSE);
                            wd1Var3.d();
                        }
                        view = view11;
                        nx5Var2 = nx5Var4;
                        arrayList4 = arrayList19;
                        transitionSet2 = transitionSet4;
                        view2 = view7;
                    } else {
                        nx5Var2 = nx5Var4;
                        ArrayList arrayList20 = new ArrayList();
                        arrayList4 = arrayList19;
                        m12 m12Var7 = nx5Var7.c;
                        transitionSet2 = transitionSet4;
                        a(arrayList20, m12Var7.mView);
                        if (b2 != 0) {
                            if (nx5Var7 == nx5Var3) {
                                arrayList20.removeAll(arrayList12);
                            } else {
                                arrayList20.removeAll(arrayList16);
                            }
                        }
                        if (arrayList20.isEmpty()) {
                            clone2.addTarget(view11);
                            view = view11;
                        } else {
                            c32.a(clone2, arrayList20);
                            clone2.addListener(new a32(c32Var6, clone2, arrayList20, null, null));
                            view = view11;
                            if (nx5Var7.a == 3) {
                                arrayList2.remove(nx5Var7);
                                ArrayList arrayList21 = new ArrayList(arrayList20);
                                arrayList21.remove(m12Var7.mView);
                                clone2.addListener(new z22(arrayList21, m12Var7.mView));
                                a74.a(viewGroup, new cn2(arrayList20, (byte) 4));
                            }
                        }
                        if (nx5Var7.a == 2) {
                            arrayList18.addAll(arrayList20);
                            if (z6) {
                                clone2.setEpicenterCallback(new y22(rect5, b));
                            }
                        } else if (view7 != null) {
                            Rect rect6 = new Rect();
                            view2 = view7;
                            c32.b(view2, rect6);
                            clone2.setEpicenterCallback(new y22(rect6, (byte) 0));
                            hashMap.put(nx5Var7, Boolean.TRUE);
                            if (wd1Var3.d) {
                                TransitionSet transitionSet7 = new TransitionSet();
                                if (transitionSet6 != null) {
                                    transitionSet7.addTransition(transitionSet6);
                                }
                                transitionSet7.addTransition(clone2);
                                transitionSet6 = transitionSet7;
                            } else {
                                TransitionSet transitionSet8 = new TransitionSet();
                                if (transitionSet5 != null) {
                                    transitionSet8.addTransition(transitionSet5);
                                }
                                transitionSet8.addTransition(clone2);
                                transitionSet5 = transitionSet8;
                            }
                        }
                        view2 = view7;
                        hashMap.put(nx5Var7, Boolean.TRUE);
                        if (wd1Var3.d) {
                        }
                    }
                    view7 = view2;
                    view11 = view;
                    size12 = i34;
                    i32 = i33;
                    arrayList17 = arrayList4;
                    transitionSet4 = transitionSet2;
                    str4 = str9;
                    nx5Var4 = nx5Var2;
                    b = 1;
                }
            }
            nx5 nx5Var8 = nx5Var4;
            String str10 = str4;
            TransitionSet transitionSet9 = transitionSet4;
            ArrayList arrayList22 = arrayList17;
            if (transitionSet5 != null) {
                transitionSet6 = transitionSet6 != null ? new TransitionSet().addTransition(transitionSet5).addTransition(transitionSet6).setOrdering(1) : transitionSet5;
            } else if (transitionSet6 == null) {
                transitionSet6 = null;
            }
            if (transitionSet9 != null) {
                TransitionSet transitionSet10 = new TransitionSet();
                if (transitionSet6 != null) {
                    transitionSet10.addTransition(transitionSet6);
                }
                transitionSet = transitionSet9;
                transitionSet10.addTransition(transitionSet);
                transitionSet6 = transitionSet10;
            } else {
                transitionSet = transitionSet9;
            }
            if (transitionSet6 == null) {
                str = str10;
                nx5Var = nx5Var8;
            } else {
                int size13 = arrayList22.size();
                int i35 = 0;
                while (i35 < size13) {
                    ArrayList arrayList23 = arrayList22;
                    Object obj12 = arrayList23.get(i35);
                    i35++;
                    wd1 wd1Var4 = (wd1) obj12;
                    boolean h3 = wd1Var4.h();
                    nx5 nx5Var9 = (nx5) wd1Var4.a;
                    if (h3) {
                        arrayList22 = arrayList23;
                    } else {
                        Object obj13 = wd1Var4.c;
                        nx5 nx5Var10 = nx5Var8;
                        boolean z9 = transitionSet != null && (nx5Var9 == nx5Var3 || nx5Var9 == nx5Var10);
                        if (obj13 != null || z9) {
                            WeakHashMap weakHashMap2 = mw6.a;
                            if (viewGroup.isLaidOut()) {
                                str2 = str10;
                                i3 = size13;
                                transitionSet6.addListener((Transition.TransitionListener) new b32(new z42(wd1Var4, nx5Var9, (byte) 5)));
                            } else {
                                if (l22.G(2)) {
                                    str2 = str10;
                                    Log.v(str2, "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + nx5Var9);
                                } else {
                                    str2 = str10;
                                }
                                wd1Var4.d();
                                i3 = size13;
                            }
                        } else {
                            i3 = size13;
                            str2 = str10;
                        }
                        size13 = i3;
                        arrayList22 = arrayList23;
                        nx5Var8 = nx5Var10;
                        str10 = str2;
                    }
                }
                str = str10;
                nx5Var = nx5Var8;
                WeakHashMap weakHashMap3 = mw6.a;
                if (viewGroup.isLaidOut()) {
                    x22.a(4, arrayList18);
                    ArrayList arrayList24 = new ArrayList();
                    int size14 = arrayList16.size();
                    for (int i36 = 0; i36 < size14; i36++) {
                        View view12 = (View) arrayList16.get(i36);
                        WeakHashMap weakHashMap4 = mw6.a;
                        arrayList24.add(ew6.f(view12));
                        ew6.k(view12, null);
                    }
                    if (l22.G(2)) {
                        Log.v(str, ">>>>> Beginning transition <<<<<");
                        Log.v(str, ">>>>> SharedElementFirstOutViews <<<<<");
                        int i37 = 0;
                        for (int size15 = arrayList12.size(); i37 < size15; size15 = size15) {
                            Object obj14 = arrayList12.get(i37);
                            i37++;
                            View view13 = (View) obj14;
                            Log.v(str, "View: " + view13 + " Name: " + ew6.f(view13));
                        }
                        Log.v(str, ">>>>> SharedElementLastInViews <<<<<");
                        int i38 = 0;
                        for (int size16 = arrayList16.size(); i38 < size16; size16 = size16) {
                            Object obj15 = arrayList16.get(i38);
                            i38++;
                            View view14 = (View) obj15;
                            Log.v(str, "View: " + view14 + " Name: " + ew6.f(view14));
                        }
                    }
                    TransitionManager.beginDelayedTransition(viewGroup, transitionSet6);
                    int size17 = arrayList16.size();
                    ArrayList arrayList25 = new ArrayList();
                    int i39 = 0;
                    while (i39 < size17) {
                        View view15 = (View) arrayList12.get(i39);
                        WeakHashMap weakHashMap5 = mw6.a;
                        String f = ew6.f(view15);
                        arrayList25.add(f);
                        if (f == null) {
                            i2 = size17;
                            arrayList3 = arrayList25;
                            r9 = qiVar4;
                        } else {
                            ew6.k(view15, null);
                            r9 = qiVar4;
                            String str11 = (String) r9.get(f);
                            arrayList3 = arrayList25;
                            int i40 = 0;
                            while (true) {
                                i2 = size17;
                                if (i40 >= size17) {
                                    break;
                                }
                                if (str11.equals(arrayList24.get(i40))) {
                                    ew6.k((View) arrayList16.get(i40), f);
                                    break;
                                } else {
                                    i40++;
                                    size17 = i2;
                                }
                            }
                        }
                        i39++;
                        qiVar4 = r9;
                        arrayList25 = arrayList3;
                        size17 = i2;
                    }
                    a74.a(viewGroup, new d32(arrayList16, arrayList24, arrayList12, arrayList25, size17));
                    i = 0;
                    x22.a(0, arrayList18);
                    if (transitionSet != null) {
                        transitionSet.getTargets().clear();
                        transitionSet.getTargets().addAll(arrayList16);
                        c32.d(transitionSet, arrayList12, arrayList16);
                    }
                }
            }
            i = 0;
        }
        boolean containsValue = hashMap.containsValue(Boolean.TRUE);
        Context context = viewGroup.getContext();
        ArrayList arrayList26 = new ArrayList();
        int size18 = arrayList11.size();
        int i41 = i;
        int i42 = i41;
        while (i42 < size18) {
            ArrayList arrayList27 = arrayList11;
            Object obj16 = arrayList27.get(i42);
            i42++;
            ud1 ud1Var2 = (ud1) obj16;
            if (ud1Var2.h()) {
                ud1Var2.d();
            } else {
                pr1 k3 = ud1Var2.k(context);
                if (k3 == null) {
                    ud1Var2.d();
                } else {
                    Animator animator = (Animator) k3.c;
                    if (animator == null) {
                        arrayList26.add(ud1Var2);
                    } else {
                        nx5 nx5Var11 = (nx5) ud1Var2.a;
                        z4 = containsValue;
                        m12 m12Var8 = nx5Var11.c;
                        i8 = size18;
                        i9 = i41;
                        if (Boolean.TRUE.equals(hashMap.get(nx5Var11))) {
                            if (l22.G(2)) {
                                Log.v(str, "Ignoring Animator set on " + m12Var8 + " as this Fragment was involved in a Transition.");
                            }
                            ud1Var2.d();
                            containsValue = z4;
                            size18 = i8;
                            i41 = i9;
                            arrayList11 = arrayList27;
                        } else {
                            boolean z10 = nx5Var11.a == 3;
                            ArrayList arrayList28 = arrayList2;
                            if (z10) {
                                arrayList28.remove(nx5Var11);
                            }
                            View view16 = m12Var8.mView;
                            viewGroup.startViewTransition(view16);
                            ViewGroup viewGroup3 = viewGroup;
                            animator.addListener(new rd1(viewGroup3, view16, z10, nx5Var11, ud1Var2));
                            animator.setTarget(view16);
                            animator.start();
                            if (l22.G(2)) {
                                Log.v(str, "Animator from operation " + nx5Var11 + " has started.");
                            }
                            ((e90) ud1Var2.b).b(new ni3((Object) animator, (Object) nx5Var11, (byte) 25));
                            containsValue = z4;
                            arrayList2 = arrayList28;
                            viewGroup = viewGroup3;
                            arrayList11 = arrayList27;
                            i41 = 1;
                            size18 = i8;
                        }
                    }
                }
            }
            z4 = containsValue;
            i8 = size18;
            i9 = i41;
            containsValue = z4;
            size18 = i8;
            i41 = i9;
            arrayList11 = arrayList27;
        }
        boolean z11 = containsValue;
        int i43 = i41;
        ArrayList arrayList29 = arrayList2;
        ViewGroup viewGroup4 = viewGroup;
        int size19 = arrayList26.size();
        int i44 = 0;
        while (i44 < size19) {
            Object obj17 = arrayList26.get(i44);
            i44++;
            ud1 ud1Var3 = (ud1) obj17;
            nx5 nx5Var12 = (nx5) ud1Var3.a;
            m12 m12Var9 = nx5Var12.c;
            if (z11) {
                if (l22.G(2)) {
                    Log.v(str, "Ignoring Animation set on " + m12Var9 + " as Animations cannot run alongside Transitions.");
                }
                ud1Var3.d();
            } else if (i43 != 0) {
                if (l22.G(2)) {
                    Log.v(str, "Ignoring Animation set on " + m12Var9 + " as Animations cannot run alongside Animators.");
                }
                ud1Var3.d();
            } else {
                View view17 = m12Var9.mView;
                pr1 k4 = ud1Var3.k(context);
                k4.getClass();
                Animation animation = (Animation) k4.b;
                animation.getClass();
                if (nx5Var12.a != 1) {
                    view17.startAnimation(animation);
                    ud1Var3.d();
                } else {
                    viewGroup4.startViewTransition(view17);
                    s12 s12Var = new s12(animation, viewGroup4, view17);
                    s12Var.setAnimationListener(new sd1(nx5Var12, viewGroup4, view17, ud1Var3));
                    view17.startAnimation(s12Var);
                    if (l22.G(2)) {
                        Log.v(str, "Animation from operation " + nx5Var12 + " has started.");
                    }
                }
                ViewGroup viewGroup5 = viewGroup4;
                ((e90) ud1Var3.b).b(new ir5(view17, viewGroup5, ud1Var3, nx5Var12, (byte) 10));
                viewGroup4 = viewGroup5;
            }
        }
        int size20 = arrayList29.size();
        int i45 = 0;
        while (i45 < size20) {
            Object obj18 = arrayList29.get(i45);
            i45++;
            nx5 nx5Var13 = (nx5) obj18;
            rq5.h(nx5Var13.a, nx5Var13.c.mView);
        }
        arrayList29.clear();
        if (l22.G(2)) {
            Log.v(str, "Completed executing operations from " + nx5Var3 + str6 + nx5Var);
        }
    }

    public final void d() {
        if (this.e) {
            return;
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = mw6.a;
        if (!viewGroup.isAttachedToWindow()) {
            g();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            if (!this.b.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.c);
                this.c.clear();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    nx5 nx5Var = (nx5) obj;
                    if (l22.G(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + nx5Var);
                    }
                    nx5Var.a();
                    if (!nx5Var.g) {
                        this.c.add(nx5Var);
                    }
                }
                k();
                ArrayList arrayList2 = new ArrayList(this.b);
                this.b.clear();
                this.c.addAll(arrayList2);
                if (l22.G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                }
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ((nx5) obj2).d();
                }
                c(arrayList2, this.d);
                this.d = false;
                if (l22.G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                }
            }
        }
    }

    public final nx5 f(m12 m12Var) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nx5 nx5Var = (nx5) obj;
            if (nx5Var.c.equals(m12Var) && !nx5Var.f) {
                return nx5Var;
            }
        }
        return null;
    }

    public final void g() {
        String str;
        String str2;
        if (l22.G(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = mw6.a;
        boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.b) {
            k();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((nx5) obj).d();
            }
            ArrayList arrayList2 = new ArrayList(this.c);
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                nx5 nx5Var = (nx5) obj2;
                if (l22.G(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    if (isAttachedToWindow) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.a + " is not attached to window. ";
                    }
                    sb.append(str2);
                    sb.append("Cancelling running operation ");
                    sb.append(nx5Var);
                    Log.v("FragmentManager", sb.toString());
                }
                nx5Var.a();
            }
            ArrayList arrayList3 = new ArrayList(this.b);
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                nx5 nx5Var2 = (nx5) obj3;
                if (l22.G(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (isAttachedToWindow) {
                        str = "";
                    } else {
                        str = "Container " + this.a + " is not attached to window. ";
                    }
                    sb2.append(str);
                    sb2.append("Cancelling pending operation ");
                    sb2.append(nx5Var2);
                    Log.v("FragmentManager", sb2.toString());
                }
                nx5Var2.a();
            }
        }
    }

    public final void k() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nx5 nx5Var = (nx5) obj;
            if (nx5Var.b == 2) {
                nx5Var.c(rq5.i(nx5Var.c.requireView().getVisibility()), 1);
            }
        }
    }
}
