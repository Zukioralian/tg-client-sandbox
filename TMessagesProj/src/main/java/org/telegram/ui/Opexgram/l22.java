package org.telegram.ui.Opexgram;
import androidx.activity.result.ActivityResultRegistryOwner;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;

public abstract class l22 {
    public j6 A;
    public j6 B;
    public ArrayDeque C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public o22 L;
    public final cn2 M;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public f54 g;
    public final pr1 l;
    public final CopyOnWriteArrayList m;
    public final d22 n;
    public final d22 o;
    public final d22 p;
    public final d22 q;
    public final f22 r;
    public int s;
    public a22 t;
    public t12 u;
    public m12 v;
    public m12 w;
    public final g22 x;
    public final kf9 y;
    public j6 z;
    public final ArrayList a = new ArrayList();
    public final ir5 c = new ir5((byte) 1);
    public final c22 f = new c22(this);
    public final e22 h = new e22(this);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [d22] */
    /* JADX WARN: Type inference failed for: r0v13, types: [d22] */
    /* JADX WARN: Type inference failed for: r0v14, types: [d22] */
    /* JADX WARN: Type inference failed for: r0v15, types: [d22] */
    public l22() {
        Collections.synchronizedMap(new HashMap());
        this.l = new pr1(this);
        this.m = new CopyOnWriteArrayList();
        final byte b = 0;
        this.n = new n01(this) { // from class: d22
            public final /* synthetic */ l22 b;

            {
                this.b = this;
            }

            @Override // n01
            public final void accept(Object obj) {
                byte b2 = b;
                l22 l22Var = this.b;
                switch (b2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (l22Var.I()) {
                            l22Var.h(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (l22Var.I() && num.intValue() == 80) {
                            l22Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        qx3 qx3Var = (qx3) obj;
                        if (l22Var.I()) {
                            l22Var.m(qx3Var.a, false);
                            break;
                        }
                        break;
                    default:
                        lw4 lw4Var = (lw4) obj;
                        if (l22Var.I()) {
                            l22Var.r(lw4Var.a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.o = new n01(this) { // from class: d22
            public final /* synthetic */ l22 b;

            {
                this.b = this;
            }

            @Override // n01
            public final void accept(Object obj) {
                byte b22 = b2;
                l22 l22Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (l22Var.I()) {
                            l22Var.h(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (l22Var.I() && num.intValue() == 80) {
                            l22Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        qx3 qx3Var = (qx3) obj;
                        if (l22Var.I()) {
                            l22Var.m(qx3Var.a, false);
                            break;
                        }
                        break;
                    default:
                        lw4 lw4Var = (lw4) obj;
                        if (l22Var.I()) {
                            l22Var.r(lw4Var.a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.p = new n01(this) { // from class: d22
            public final /* synthetic */ l22 b;

            {
                this.b = this;
            }

            @Override // n01
            public final void accept(Object obj) {
                byte b22 = b3;
                l22 l22Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (l22Var.I()) {
                            l22Var.h(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (l22Var.I() && num.intValue() == 80) {
                            l22Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        qx3 qx3Var = (qx3) obj;
                        if (l22Var.I()) {
                            l22Var.m(qx3Var.a, false);
                            break;
                        }
                        break;
                    default:
                        lw4 lw4Var = (lw4) obj;
                        if (l22Var.I()) {
                            l22Var.r(lw4Var.a, false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.q = new n01(this) { // from class: d22
            public final /* synthetic */ l22 b;

            {
                this.b = this;
            }

            @Override // n01
            public final void accept(Object obj) {
                byte b22 = b4;
                l22 l22Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (l22Var.I()) {
                            l22Var.h(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (l22Var.I() && num.intValue() == 80) {
                            l22Var.l(false);
                            break;
                        }
                        break;
                    case 2:
                        qx3 qx3Var = (qx3) obj;
                        if (l22Var.I()) {
                            l22Var.m(qx3Var.a, false);
                            break;
                        }
                        break;
                    default:
                        lw4 lw4Var = (lw4) obj;
                        if (l22Var.I()) {
                            l22Var.r(lw4Var.a, false);
                            break;
                        }
                        break;
                }
            }
        };
        this.r = new f22(this);
        this.s = -1;
        this.x = new g22(this);
        this.y = new kf9((byte) 18);
        this.C = new ArrayDeque();
        this.M = new cn2((Object) this, (byte) 11);
    }

    public static boolean G(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean H(m12 m12Var) {
        if (m12Var.mHasMenu && m12Var.mMenuVisible) {
            return true;
        }
        ArrayList q = m12Var.mChildFragmentManager.c.q();
        int size = q.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            m12 m12Var2 = (m12) obj;
            if (m12Var2 != null) {
                z = H(m12Var2);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(m12 m12Var) {
        if (m12Var == null) {
            return true;
        }
        l22 l22Var = m12Var.mFragmentManager;
        return m12Var.equals(l22Var.w) && J(l22Var.v);
    }

    public static void Z(m12 m12Var) {
        if (G(2)) {
            Log.v("FragmentManager", "show: " + m12Var);
        }
        if (m12Var.mHidden) {
            m12Var.mHidden = false;
            m12Var.mHiddenChanged = !m12Var.mHiddenChanged;
        }
    }

    public final m12 A(String str) {
        ir5 ir5Var = this.c;
        ArrayList arrayList = (ArrayList) ir5Var.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m12 m12Var = (m12) arrayList.get(size);
            if (m12Var != null && str.equals(m12Var.mTag)) {
                return m12Var;
            }
        }
        for (t22 t22Var : ((HashMap) ir5Var.c).values()) {
            if (t22Var != null) {
                m12 m12Var2 = t22Var.c;
                if (str.equals(m12Var2.mTag)) {
                    return m12Var2;
                }
            }
        }
        return null;
    }

    public final void B() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            xd1 xd1Var = (xd1) it.next();
            if (xd1Var.e) {
                if (G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                xd1Var.e = false;
                xd1Var.d();
            }
        }
    }

    public final ViewGroup C(m12 m12Var) {
        ViewGroup viewGroup = m12Var.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (m12Var.mContainerId <= 0 || !this.u.c()) {
            return null;
        }
        View b = this.u.b(m12Var.mContainerId);
        if (b instanceof ViewGroup) {
            return (ViewGroup) b;
        }
        return null;
    }

    public final g22 D() {
        m12 m12Var = this.v;
        return m12Var != null ? m12Var.mFragmentManager.D() : this.x;
    }

    public final kf9 E() {
        m12 m12Var = this.v;
        return m12Var != null ? m12Var.mFragmentManager.E() : this.y;
    }

    public final void F(m12 m12Var) {
        if (G(2)) {
            Log.v("FragmentManager", "hide: " + m12Var);
        }
        if (m12Var.mHidden) {
            return;
        }
        m12Var.mHidden = true;
        m12Var.mHiddenChanged = !m12Var.mHiddenChanged;
        Y(m12Var);
    }

    public final boolean I() {
        m12 m12Var = this.v;
        if (m12Var == null) {
            return true;
        }
        return m12Var.isAdded() && this.v.getParentFragmentManager().I();
    }

    public final boolean K() {
        return this.E || this.F;
    }

    public final void L(int i, boolean z) {
        a22 a22Var;
        if (this.t == null && i != -1) {
            le6.f("No activity");
            return;
        }
        if (z || i != this.s) {
            this.s = i;
            ir5 ir5Var = this.c;
            HashMap hashMap = (HashMap) ir5Var.c;
            ArrayList arrayList = (ArrayList) ir5Var.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                t22 t22Var = (t22) hashMap.get(((m12) obj).mWho);
                if (t22Var != null) {
                    t22Var.j();
                }
            }
            for (t22 t22Var2 : hashMap.values()) {
                if (t22Var2 != null) {
                    t22Var2.j();
                    m12 m12Var = t22Var2.c;
                    if (m12Var.mRemoving && !m12Var.isInBackStack()) {
                        if (m12Var.mBeingSaved && !((HashMap) ir5Var.d).containsKey(m12Var.mWho)) {
                            t22Var2.m();
                        }
                        ir5Var.x(t22Var2);
                    }
                }
            }
            a0();
            if (this.D && (a22Var = this.t) != null && this.s == 7) {
                ((q12) a22Var).e.invalidateMenu();
                this.D = false;
            }
        }
    }

    public final void M() {
        if (this.t != null) {
            this.E = false;
            this.F = false;
            this.L.g = false;
            for (m12 m12Var : this.c.r()) {
                if (m12Var != null) {
                    m12Var.noteStateNotSaved();
                }
            }
        }
    }

    public final boolean N() {
        return O(-1, 0);
    }

    public final boolean O(int i, int i2) {
        x(false);
        w(true);
        m12 m12Var = this.w;
        if (m12Var != null && i < 0 && m12Var.getChildFragmentManager().N()) {
            return true;
        }
        boolean P = P(i, i2, this.I, this.J);
        if (P) {
            this.b = true;
            try {
                R(this.I, this.J);
            } finally {
                d();
            }
        }
        c0();
        if (this.H) {
            this.H = false;
            a0();
        }
        ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
        return P;
    }

    public final boolean P(int i, int i2, ArrayList arrayList, ArrayList arrayList2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int i3 = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i >= 0) {
                int size = this.d.size() - 1;
                while (true) {
                    if (size < 0) {
                        i3 = size;
                        break;
                    }
                    xs xsVar = (xs) this.d.get(size);
                    if (i < 0 || i != xsVar.r) {
                        size--;
                    } else if (z) {
                        i3 = size;
                        while (i3 > 0) {
                            xs xsVar2 = (xs) this.d.get(i3 - 1);
                            if (i < 0 || i != xsVar2.r) {
                                break;
                            }
                            i3--;
                        }
                    } else if (size != this.d.size() - 1) {
                        i3 = size + 1;
                    }
                }
            } else {
                i3 = z ? 0 : this.d.size() - 1;
            }
        }
        if (i3 < 0) {
            return false;
        }
        for (int size2 = this.d.size() - 1; size2 >= i3; size2--) {
            arrayList.add((xs) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void Q(m12 m12Var) {
        if (G(2)) {
            Log.v("FragmentManager", "remove: " + m12Var + " nesting=" + m12Var.mBackStackNesting);
        }
        boolean isInBackStack = m12Var.isInBackStack();
        if (m12Var.mDetached && isInBackStack) {
            return;
        }
        ir5 ir5Var = this.c;
        synchronized (((ArrayList) ir5Var.b)) {
            ((ArrayList) ir5Var.b).remove(m12Var);
        }
        m12Var.mAdded = false;
        if (H(m12Var)) {
            this.D = true;
        }
        m12Var.mRemoving = true;
        Y(m12Var);
    }

    public final void R(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            le6.f("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((xs) arrayList.get(i)).o) {
                if (i2 != i) {
                    y(i2, i, arrayList, arrayList2);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((xs) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                y(i, i2, arrayList, arrayList2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            y(i2, size, arrayList, arrayList2);
        }
    }

    public final void S(Parcelable parcelable) {
        pr1 pr1Var;
        int i;
        boolean z;
        int i2;
        t22 t22Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.t.b.getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.t.b.getClassLoader());
                arrayList.add((s22) bundle.getParcelable("state"));
            }
        }
        ir5 ir5Var = this.c;
        HashMap hashMap = (HashMap) ir5Var.d;
        HashMap hashMap2 = (HashMap) ir5Var.c;
        hashMap.clear();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            s22 s22Var = (s22) obj;
            hashMap.put(s22Var.b, s22Var);
        }
        n22 n22Var = (n22) bundle3.getParcelable("state");
        if (n22Var == null) {
            return;
        }
        hashMap2.clear();
        ArrayList arrayList2 = n22Var.a;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (true) {
            pr1Var = this.l;
            i = 2;
            if (i4 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i4);
            i4++;
            s22 s22Var2 = (s22) ((HashMap) ir5Var.d).remove((String) obj2);
            if (s22Var2 != null) {
                m12 m12Var = (m12) this.L.b.get(s22Var2.b);
                if (m12Var != null) {
                    if (G(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + m12Var);
                    }
                    t22Var = new t22(pr1Var, ir5Var, m12Var, s22Var2);
                } else {
                    t22Var = new t22(this.l, this.c, this.t.b.getClassLoader(), D(), s22Var2);
                }
                m12 m12Var2 = t22Var.c;
                m12Var2.mFragmentManager = this;
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + m12Var2.mWho + "): " + m12Var2);
                }
                t22Var.k(this.t.b.getClassLoader());
                ir5Var.w(t22Var);
                t22Var.e = this.s;
            }
        }
        o22 o22Var = this.L;
        o22Var.getClass();
        ArrayList arrayList3 = new ArrayList(o22Var.b.values());
        int size3 = arrayList3.size();
        int i5 = 0;
        while (true) {
            z = true;
            if (i5 >= size3) {
                break;
            }
            Object obj3 = arrayList3.get(i5);
            i5++;
            m12 m12Var3 = (m12) obj3;
            if (hashMap2.get(m12Var3.mWho) == null) {
                if (G(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + m12Var3 + " that was not found in the set of active Fragments " + n22Var.a);
                }
                this.L.e(m12Var3);
                m12Var3.mFragmentManager = this;
                t22 t22Var2 = new t22(pr1Var, ir5Var, m12Var3);
                t22Var2.e = 1;
                t22Var2.j();
                m12Var3.mRemoving = true;
                t22Var2.j();
            }
        }
        ArrayList arrayList4 = n22Var.b;
        ((ArrayList) ir5Var.b).clear();
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                String str3 = (String) obj4;
                m12 m = ir5Var.m(str3);
                if (m == null) {
                    le6.f(x93.j("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + m);
                }
                ir5Var.g(m);
            }
        }
        if (n22Var.c != null) {
            this.d = new ArrayList(n22Var.c.length);
            int i7 = 0;
            while (true) {
                ys[] ysVarArr = n22Var.c;
                if (i7 >= ysVarArr.length) {
                    break;
                }
                ys ysVar = ysVarArr[i7];
                ArrayList arrayList5 = ysVar.b;
                xs xsVar = new xs(this);
                int[] iArr = ysVar.a;
                int i8 = 0;
                int i9 = 0;
                while (i8 < iArr.length) {
                    w22 w22Var = new w22();
                    int i10 = i8 + 1;
                    int i11 = i;
                    w22Var.a = iArr[i8];
                    if (G(i11)) {
                        Log.v("FragmentManager", "Instantiate " + xsVar + " op #" + i9 + " base fragment #" + iArr[i10]);
                    }
                    w22Var.h = hu2.values()[ysVar.c[i9]];
                    w22Var.i = hu2.values()[ysVar.d[i9]];
                    int i12 = i8 + 2;
                    w22Var.c = iArr[i10] != 0 ? z : false;
                    int i13 = iArr[i12];
                    w22Var.d = i13;
                    int i14 = iArr[i8 + 3];
                    w22Var.e = i14;
                    int i15 = i8 + 5;
                    int i16 = iArr[i8 + 4];
                    w22Var.f = i16;
                    i8 += 6;
                    int[] iArr2 = iArr;
                    int i17 = iArr2[i15];
                    w22Var.g = i17;
                    xsVar.b = i13;
                    xsVar.c = i14;
                    xsVar.d = i16;
                    xsVar.e = i17;
                    xsVar.b(w22Var);
                    i9++;
                    i = i11;
                    iArr = iArr2;
                    z = true;
                }
                int i18 = i;
                xsVar.f = ysVar.e;
                xsVar.h = ysVar.f;
                xsVar.g = true;
                xsVar.i = ysVar.l;
                xsVar.j = ysVar.n;
                xsVar.k = ysVar.p;
                xsVar.l = ysVar.r;
                xsVar.m = ysVar.s;
                xsVar.n = ysVar.t;
                xsVar.o = ysVar.v;
                xsVar.r = ysVar.h;
                for (int i19 = 0; i19 < arrayList5.size(); i19++) {
                    String str4 = (String) arrayList5.get(i19);
                    if (str4 != null) {
                        ((w22) xsVar.a.get(i19)).b = ir5Var.m(str4);
                    }
                }
                xsVar.c(1);
                if (G(i18)) {
                    StringBuilder r = rq5.r(i7, "restoreAllState: back stack #", " (index ");
                    r.append(xsVar.r);
                    r.append("): ");
                    r.append(xsVar);
                    Log.v("FragmentManager", r.toString());
                    PrintWriter printWriter = new PrintWriter(new v03());
                    xsVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(xsVar);
                i7++;
                i = i18;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = null;
        }
        this.i.set(n22Var.d);
        String str5 = n22Var.e;
        if (str5 != null) {
            m12 m2 = ir5Var.m(str5);
            this.w = m2;
            q(m2);
        }
        ArrayList arrayList6 = n22Var.f;
        if (arrayList6 != null) {
            while (i2 < arrayList6.size()) {
                this.j.put((String) arrayList6.get(i2), (zs) n22Var.h.get(i2));
                i2++;
            }
        }
        this.C = new ArrayDeque(n22Var.l);
    }

    public final Bundle T() {
        int i;
        ArrayList arrayList;
        ys[] ysVarArr;
        int size;
        Bundle bundle = new Bundle();
        B();
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((xd1) it.next()).g();
        }
        x(true);
        this.E = true;
        this.L.g = true;
        ir5 ir5Var = this.c;
        ir5Var.getClass();
        HashMap hashMap = (HashMap) ir5Var.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        for (t22 t22Var : hashMap.values()) {
            if (t22Var != null) {
                m12 m12Var = t22Var.c;
                t22Var.m();
                arrayList2.add(m12Var.mWho);
                if (G(2)) {
                    Log.v("FragmentManager", "Saved state of " + m12Var + ": " + m12Var.mSavedFragmentState);
                }
            }
        }
        ir5 ir5Var2 = this.c;
        ir5Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) ir5Var2.d).values());
        if (!arrayList3.isEmpty()) {
            ir5 ir5Var3 = this.c;
            synchronized (((ArrayList) ir5Var3.b)) {
                i = 0;
                if (((ArrayList) ir5Var3.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) ir5Var3.b).size());
                    ArrayList arrayList4 = (ArrayList) ir5Var3.b;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        m12 m12Var2 = (m12) obj;
                        arrayList.add(m12Var2.mWho);
                        if (G(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + m12Var2.mWho + "): " + m12Var2);
                        }
                    }
                }
            }
            ArrayList arrayList5 = this.d;
            if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                ysVarArr = null;
            } else {
                ysVarArr = new ys[size];
                for (int i3 = 0; i3 < size; i3++) {
                    ysVarArr[i3] = new ys((xs) this.d.get(i3));
                    if (G(2)) {
                        StringBuilder r = rq5.r(i3, "saveAllState: adding back stack #", ": ");
                        r.append(this.d.get(i3));
                        Log.v("FragmentManager", r.toString());
                    }
                }
            }
            n22 n22Var = new n22();
            n22Var.e = null;
            ArrayList arrayList6 = new ArrayList();
            n22Var.f = arrayList6;
            ArrayList arrayList7 = new ArrayList();
            n22Var.h = arrayList7;
            n22Var.a = arrayList2;
            n22Var.b = arrayList;
            n22Var.c = ysVarArr;
            n22Var.d = this.i.get();
            m12 m12Var3 = this.w;
            if (m12Var3 != null) {
                n22Var.e = m12Var3.mWho;
            }
            arrayList6.addAll(this.j.keySet());
            arrayList7.addAll(this.j.values());
            n22Var.l = new ArrayList(this.C);
            bundle.putParcelable("state", n22Var);
            for (String str : this.k.keySet()) {
                bundle.putBundle(yz4.j("result_", str), (Bundle) this.k.get(str));
            }
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj2 = arrayList3.get(i);
                i++;
                s22 s22Var = (s22) obj2;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", s22Var);
                bundle.putBundle("fragment_" + s22Var.b, bundle2);
            }
        } else if (G(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void U() {
        synchronized (this.a) {
            if (this.a.size() == 1) {
                this.t.c.removeCallbacks(this.M);
                this.t.c.post(this.M);
                c0();
            }
        }
    }

    public final void V(m12 m12Var, boolean z) {
        ViewGroup C = C(m12Var);
        if (C == null || !(C instanceof u12)) {
            return;
        }
        ((u12) C).setDrawDisappearingViewsLast(!z);
    }

    public final void W(m12 m12Var, hu2 hu2Var) {
        if (m12Var.equals(this.c.m(m12Var.mWho)) && (m12Var.mHost == null || m12Var.mFragmentManager == this)) {
            m12Var.mMaxState = hu2Var;
        } else {
            h12.j("Fragment ", m12Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void X(m12 m12Var) {
        if (m12Var != null) {
            if (!m12Var.equals(this.c.m(m12Var.mWho)) || (m12Var.mHost != null && m12Var.mFragmentManager != this)) {
                h12.j("Fragment ", m12Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        m12 m12Var2 = this.w;
        this.w = m12Var;
        q(m12Var2);
        q(this.w);
    }

    public final void Y(m12 m12Var) {
        ViewGroup C = C(m12Var);
        if (C != null) {
            if (m12Var.getPopExitAnim() + m12Var.getPopEnterAnim() + m12Var.getExitAnim() + m12Var.getEnterAnim() > 0) {
                if (C.getTag(2131296734) == null) {
                    C.setTag(2131296734, m12Var);
                }
                ((m12) C.getTag(2131296734)).setPopDirection(m12Var.getPopDirection());
            }
        }
    }

    public final t22 a(m12 m12Var) {
        String str = m12Var.mPreviousWho;
        if (str != null) {
            v22.c(m12Var, str);
        }
        if (G(2)) {
            Log.v("FragmentManager", "add: " + m12Var);
        }
        t22 f = f(m12Var);
        m12Var.mFragmentManager = this;
        ir5 ir5Var = this.c;
        ir5Var.w(f);
        if (!m12Var.mDetached) {
            ir5Var.g(m12Var);
            m12Var.mRemoving = false;
            if (m12Var.mView == null) {
                m12Var.mHiddenChanged = false;
            }
            if (H(m12Var)) {
                this.D = true;
            }
        }
        return f;
    }

    public final void a0() {
        ArrayList p = this.c.p();
        int size = p.size();
        int i = 0;
        while (i < size) {
            Object obj = p.get(i);
            i++;
            t22 t22Var = (t22) obj;
            m12 m12Var = t22Var.c;
            if (m12Var.mDeferStart) {
                if (this.b) {
                    this.H = true;
                } else {
                    m12Var.mDeferStart = false;
                    t22Var.j();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(a22 a22Var, t12 t12Var, m12 m12Var) {
        o22 o22Var;
        if (this.t != null) {
            le6.f("Already attached");
            return;
        }
        this.t = a22Var;
        this.u = t12Var;
        this.v = m12Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.m;
        if (m12Var != null) {
            copyOnWriteArrayList.add(new h22(m12Var));
        } else if (a22Var instanceof p22) {
            copyOnWriteArrayList.add((p22) a22Var);
        }
        if (this.v != null) {
            c0();
        }
        if (a22Var instanceof g54) {
            g54 g54Var = (g54) a22Var;
            f54 onBackPressedDispatcher = g54Var.getOnBackPressedDispatcher();
            this.g = onBackPressedDispatcher;
            m12 m12Var2 = g54Var;
            if (m12Var != null) {
                m12Var2 = m12Var;
            }
            onBackPressedDispatcher.getClass();
            iu2 lifecycle = m12Var2.getLifecycle();
            if (((su2) lifecycle).b != hu2.a) {
                e22 e22Var = this.h;
                e22Var.b.add(new d54(onBackPressedDispatcher, lifecycle, e22Var));
                if (o40.a()) {
                    onBackPressedDispatcher.b();
                    e22Var.c = onBackPressedDispatcher.c;
                }
            }
        }
        byte b = 0;
        if (m12Var != null) {
            o22 o22Var2 = m12Var.mFragmentManager.L;
            HashMap hashMap = o22Var2.c;
            o22Var = (o22) hashMap.get(m12Var.mWho);
            if (o22Var == null) {
                o22Var = new o22(o22Var2.e);
                hashMap.put(m12Var.mWho, o22Var);
            }
            this.L = o22Var;
        } else if (a22Var instanceof ww6) {
            o22Var = (o22) new k95(((ww6) a22Var).getViewModelStore(), o22.h).x(o22.class);
            this.L = o22Var;
        } else {
            o22Var = new o22(false);
            this.L = o22Var;
        }
        o22Var.g = K();
        this.c.e = this.L;
        Object obj = this.t;
        if ((obj instanceof yj5) && m12Var == null) {
            wj5 savedStateRegistry = ((yj5) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new n12(this, (byte) 2));
            Bundle a = savedStateRegistry.a("android:support:fragments");
            if (a != null) {
                S(a);
            }
        }
        Object obj2 = this.t;
        if (obj2 instanceof ActivityResultRegistryOwner) {
            m6 activityResultRegistry = ((ActivityResultRegistryOwner) obj2).getActivityResultRegistry();
            String concat = "FragmentManager:".concat(m12Var != null ? w80.m(new StringBuilder(), m12Var.mWho, ":") : "");
            this.z = activityResultRegistry.c(concat.concat("StartActivityForResult"), new g6((byte) 1), new zd7(this));
            this.A = activityResultRegistry.c(concat.concat("StartIntentSenderForResult"), new g6((byte) 3), new vg5((Object) this, (byte) 21));
            this.B = activityResultRegistry.c(concat.concat("RequestPermissions"), new g6(b), new j53((Object) this, (byte) 14));
        }
        Object obj3 = this.t;
        if (obj3 instanceof l54) {
            ((l54) obj3).addOnConfigurationChangedListener(this.n);
        }
        Object obj4 = this.t;
        if (obj4 instanceof y54) {
            ((y54) obj4).addOnTrimMemoryListener(this.o);
        }
        Object obj5 = this.t;
        if (obj5 instanceof t54) {
            ((t54) obj5).addOnMultiWindowModeChangedListener(this.p);
        }
        Object obj6 = this.t;
        if (obj6 instanceof u54) {
            ((u54) obj6).addOnPictureInPictureModeChangedListener(this.q);
        }
        Object obj7 = this.t;
        if ((obj7 instanceof bm3) && m12Var == null) {
            ((bm3) obj7).addMenuProvider(this.r);
        }
    }

    public final void b0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new v03());
        a22 a22Var = this.t;
        if (a22Var == null) {
            try {
                u("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            ((q12) a22Var).e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final void c(m12 m12Var) {
        if (G(2)) {
            Log.v("FragmentManager", "attach: " + m12Var);
        }
        if (m12Var.mDetached) {
            m12Var.mDetached = false;
            if (m12Var.mAdded) {
                return;
            }
            this.c.g(m12Var);
            if (G(2)) {
                Log.v("FragmentManager", "add from attach: " + m12Var);
            }
            if (H(m12Var)) {
                this.D = true;
            }
        }
    }

    public final void c0() {
        synchronized (this.a) {
            if (!this.a.isEmpty()) {
                e22 e22Var = this.h;
                e22Var.a = true;
                yj yjVar = e22Var.c;
                if (yjVar != null) {
                    yjVar.accept(Boolean.TRUE);
                }
                return;
            }
            e22 e22Var2 = this.h;
            ArrayList arrayList = this.d;
            boolean z = (arrayList != null ? arrayList.size() : 0) > 0 && J(this.v);
            e22Var2.a = z;
            yj yjVar2 = e22Var2.c;
            if (yjVar2 != null) {
                yjVar2.accept(Boolean.valueOf(z));
            }
        }
    }

    public final void d() {
        this.b = false;
        this.J.clear();
        this.I.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList p = this.c.p();
        int size = p.size();
        int i = 0;
        while (i < size) {
            Object obj = p.get(i);
            i++;
            ViewGroup viewGroup = ((t22) obj).c.mContainer;
            if (viewGroup != null) {
                hashSet.add(xd1.i(viewGroup, E()));
            }
        }
        return hashSet;
    }

    public final t22 f(m12 m12Var) {
        String str = m12Var.mWho;
        ir5 ir5Var = this.c;
        t22 t22Var = (t22) ((HashMap) ir5Var.c).get(str);
        if (t22Var != null) {
            return t22Var;
        }
        t22 t22Var2 = new t22(this.l, ir5Var, m12Var);
        t22Var2.k(this.t.b.getClassLoader());
        t22Var2.e = this.s;
        return t22Var2;
    }

    public final void g(m12 m12Var) {
        if (G(2)) {
            Log.v("FragmentManager", "detach: " + m12Var);
        }
        if (m12Var.mDetached) {
            return;
        }
        m12Var.mDetached = true;
        if (m12Var.mAdded) {
            if (G(2)) {
                Log.v("FragmentManager", "remove from detach: " + m12Var);
            }
            ir5 ir5Var = this.c;
            synchronized (((ArrayList) ir5Var.b)) {
                ((ArrayList) ir5Var.b).remove(m12Var);
            }
            m12Var.mAdded = false;
            if (H(m12Var)) {
                this.D = true;
            }
            Y(m12Var);
        }
    }

    public final void h(boolean z, Configuration configuration) {
        if (z && (this.t instanceof l54)) {
            b0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (m12 m12Var : this.c.r()) {
            if (m12Var != null) {
                m12Var.performConfigurationChanged(configuration);
                if (z) {
                    m12Var.mChildFragmentManager.h(true, configuration);
                }
            }
        }
    }

    public final boolean i(MenuItem menuItem) {
        if (this.s < 1) {
            return false;
        }
        for (m12 m12Var : this.c.r()) {
            if (m12Var != null && m12Var.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(Menu menu, MenuInflater menuInflater) {
        if (this.s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (m12 m12Var : this.c.r()) {
            if (m12Var != null && m12Var.isMenuVisible() && m12Var.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(m12Var);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                m12 m12Var2 = (m12) this.e.get(i);
                if (arrayList == null || !arrayList.contains(m12Var2)) {
                    m12Var2.onDestroyOptionsMenu();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void k() {
        boolean z = true;
        this.G = true;
        x(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((xd1) it.next()).g();
        }
        a22 a22Var = this.t;
        boolean z2 = a22Var instanceof ww6;
        ir5 ir5Var = this.c;
        if (z2) {
            z = ((o22) ir5Var.e).f;
        } else {
            Context context = a22Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((zs) it2.next()).a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str = (String) obj;
                    o22 o22Var = (o22) ir5Var.e;
                    o22Var.getClass();
                    if (G(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    o22Var.d(str);
                }
            }
        }
        t(-1);
        Object obj2 = this.t;
        if (obj2 instanceof y54) {
            ((y54) obj2).removeOnTrimMemoryListener(this.o);
        }
        Object obj3 = this.t;
        if (obj3 instanceof l54) {
            ((l54) obj3).removeOnConfigurationChangedListener(this.n);
        }
        Object obj4 = this.t;
        if (obj4 instanceof t54) {
            ((t54) obj4).removeOnMultiWindowModeChangedListener(this.p);
        }
        Object obj5 = this.t;
        if (obj5 instanceof u54) {
            ((u54) obj5).removeOnPictureInPictureModeChangedListener(this.q);
        }
        Object obj6 = this.t;
        if ((obj6 instanceof bm3) && this.v == null) {
            ((bm3) obj6).removeMenuProvider(this.r);
        }
        this.t = null;
        this.u = null;
        this.v = null;
        if (this.g != null) {
            Iterator it3 = this.h.b.iterator();
            while (it3.hasNext()) {
                ((z80) it3.next()).cancel();
            }
            this.g = null;
        }
        j6 j6Var = this.z;
        if (j6Var != null) {
            j6Var.d.e(j6Var.b);
            j6 j6Var2 = this.A;
            j6Var2.d.e(j6Var2.b);
            j6 j6Var3 = this.B;
            j6Var3.d.e(j6Var3.b);
        }
    }

    public final void l(boolean z) {
        if (z && (this.t instanceof y54)) {
            b0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (m12 m12Var : this.c.r()) {
            if (m12Var != null) {
                m12Var.performLowMemory();
                if (z) {
                    m12Var.mChildFragmentManager.l(true);
                }
            }
        }
    }

    public final void m(boolean z, boolean z2) {
        if (z2 && (this.t instanceof t54)) {
            b0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (m12 m12Var : this.c.r()) {
            if (m12Var != null) {
                m12Var.performMultiWindowModeChanged(z);
                if (z2) {
                    m12Var.mChildFragmentManager.m(z, true);
                }
            }
        }
    }

    public final void n() {
        ArrayList q = this.c.q();
        int size = q.size();
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            m12 m12Var = (m12) obj;
            if (m12Var != null) {
                m12Var.onHiddenChanged(m12Var.isHidden());
                m12Var.mChildFragmentManager.n();
            }
        }
    }

    public final boolean o(MenuItem menuItem) {
        if (this.s < 1) {
            return false;
        }
        for (m12 m12Var : this.c.r()) {
            if (m12Var != null && m12Var.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void p(Menu menu) {
        if (this.s >= 1) {
            for (m12 m12Var : this.c.r()) {
                if (m12Var != null) {
                    m12Var.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    public final void q(m12 m12Var) {
        if (m12Var != null) {
            if (m12Var.equals(this.c.m(m12Var.mWho))) {
                m12Var.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void r(boolean z, boolean z2) {
        if (z2 && (this.t instanceof u54)) {
            b0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (m12 m12Var : this.c.r()) {
            if (m12Var != null) {
                m12Var.performPictureInPictureModeChanged(z);
                if (z2) {
                    m12Var.mChildFragmentManager.r(z, true);
                }
            }
        }
    }

    public final boolean s(Menu menu) {
        boolean z = false;
        if (this.s < 1) {
            return false;
        }
        for (m12 m12Var : this.c.r()) {
            if (m12Var != null && m12Var.isMenuVisible() && m12Var.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    public final void t(int i) {
        try {
            this.b = true;
            for (t22 t22Var : ((HashMap) this.c.c).values()) {
                if (t22Var != null) {
                    t22Var.e = i;
                }
            }
            L(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((xd1) it.next()).g();
            }
            this.b = false;
            x(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ConnectionsManager.RequestFlagNeedQuickAck);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        m12 m12Var = this.v;
        if (m12Var != null) {
            sb.append(m12Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.v)));
            sb.append("}");
        } else {
            a22 a22Var = this.t;
            if (a22Var != null) {
                sb.append(a22Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String k = nv1.k(str, "    ");
        ir5 ir5Var = this.c;
        ArrayList arrayList = (ArrayList) ir5Var.b;
        String k2 = nv1.k(str, "    ");
        HashMap hashMap = (HashMap) ir5Var.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (t22 t22Var : hashMap.values()) {
                printWriter.print(str);
                if (t22Var != null) {
                    m12 m12Var = t22Var.c;
                    printWriter.println(m12Var);
                    m12Var.dump(k2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                m12 m12Var2 = (m12) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(m12Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                m12 m12Var3 = (m12) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(m12Var3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                xs xsVar = (xs) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(xsVar.toString());
                xsVar.f(k, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            int size4 = this.a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size4; i4++) {
                    Object obj = (j22) this.a.get(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.u);
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public final void v(j22 j22Var, boolean z) {
        if (!z) {
            if (this.t == null) {
                if (this.G) {
                    le6.f("FragmentManager has been destroyed");
                    return;
                } else {
                    le6.f("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (K()) {
                le6.f("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            if (this.t == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.a.add(j22Var);
                U();
            }
        }
    }

    public final void w(boolean z) {
        if (this.b) {
            le6.f("FragmentManager is already executing transactions");
            return;
        }
        if (this.t == null) {
            if (this.G) {
                le6.f("FragmentManager has been destroyed");
                return;
            } else {
                le6.f("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.t.c.getLooper()) {
            le6.f("Must be called from main thread of fragment host");
            return;
        }
        if (!z && K()) {
            le6.f("Can not perform this action after onSaveInstanceState");
        } else if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
    }

    public final boolean x(boolean z) {
        boolean z2;
        w(z);
        boolean z3 = false;
        while (true) {
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = this.J;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    z2 = false;
                } else {
                    try {
                        int size = this.a.size();
                        z2 = false;
                        for (int i = 0; i < size; i++) {
                            z2 |= ((j22) this.a.get(i)).a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (!z2) {
                break;
            }
            z3 = true;
            this.b = true;
            try {
                R(this.I, this.J);
            } finally {
                d();
            }
        }
        c0();
        if (this.H) {
            this.H = false;
            a0();
        }
        ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
        return z3;
    }

    public final void y(int i, int i2, ArrayList arrayList, ArrayList arrayList2) {
        ViewGroup viewGroup;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        int i6;
        int i7;
        ir5 ir5Var = this.c;
        boolean z5 = ((xs) arrayList.get(i)).o;
        ArrayList arrayList3 = this.K;
        if (arrayList3 == null) {
            this.K = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.K.addAll(ir5Var.r());
        m12 m12Var = this.w;
        int i8 = i;
        boolean z6 = false;
        while (true) {
            int i9 = 1;
            if (i8 >= i2) {
                boolean z7 = z5;
                this.K.clear();
                if (!z7 && this.s >= 1) {
                    for (int i10 = i; i10 < i2; i10++) {
                        ArrayList arrayList4 = ((xs) arrayList.get(i10)).a;
                        int size = arrayList4.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList4.get(i11);
                            i11++;
                            m12 m12Var2 = ((w22) obj).b;
                            if (m12Var2 != null && m12Var2.mFragmentManager != null) {
                                ir5Var.w(f(m12Var2));
                            }
                        }
                    }
                }
                for (int i12 = i; i12 < i2; i12++) {
                    xs xsVar = (xs) arrayList.get(i12);
                    if (((Boolean) arrayList2.get(i12)).booleanValue()) {
                        xsVar.c(-1);
                        l22 l22Var = xsVar.p;
                        ArrayList arrayList5 = xsVar.a;
                        boolean z8 = true;
                        for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                            w22 w22Var = (w22) arrayList5.get(size2);
                            m12 m12Var3 = w22Var.b;
                            if (m12Var3 != null) {
                                m12Var3.mBeingSaved = false;
                                m12Var3.setPopDirection(z8);
                                int i13 = xsVar.f;
                                int i14 = 8194;
                                int i15 = 4097;
                                if (i13 != 4097) {
                                    if (i13 != 8194) {
                                        i14 = 4100;
                                        i15 = 8197;
                                        if (i13 != 8197) {
                                            if (i13 == 4099) {
                                                i14 = 4099;
                                            } else if (i13 != 4100) {
                                                i14 = 0;
                                            }
                                        }
                                    }
                                    i14 = i15;
                                }
                                m12Var3.setNextTransition(i14);
                                m12Var3.setSharedElementNames(xsVar.n, xsVar.m);
                            }
                            switch (w22Var.a) {
                                case 1:
                                    m12Var3.setAnimations(w22Var.d, w22Var.e, w22Var.f, w22Var.g);
                                    z8 = true;
                                    l22Var.V(m12Var3, true);
                                    l22Var.Q(m12Var3);
                                case 2:
                                default:
                                    h12.e(w22Var.a, "Unknown cmd: ");
                                    return;
                                case 3:
                                    m12Var3.setAnimations(w22Var.d, w22Var.e, w22Var.f, w22Var.g);
                                    l22Var.a(m12Var3);
                                    z8 = true;
                                case 4:
                                    m12Var3.setAnimations(w22Var.d, w22Var.e, w22Var.f, w22Var.g);
                                    l22Var.getClass();
                                    Z(m12Var3);
                                    z8 = true;
                                case 5:
                                    m12Var3.setAnimations(w22Var.d, w22Var.e, w22Var.f, w22Var.g);
                                    l22Var.V(m12Var3, true);
                                    l22Var.F(m12Var3);
                                    z8 = true;
                                case 6:
                                    m12Var3.setAnimations(w22Var.d, w22Var.e, w22Var.f, w22Var.g);
                                    l22Var.c(m12Var3);
                                    z8 = true;
                                case 7:
                                    m12Var3.setAnimations(w22Var.d, w22Var.e, w22Var.f, w22Var.g);
                                    l22Var.V(m12Var3, true);
                                    l22Var.g(m12Var3);
                                    z8 = true;
                                case 8:
                                    l22Var.X(null);
                                    z8 = true;
                                case 9:
                                    l22Var.X(m12Var3);
                                    z8 = true;
                                case 10:
                                    l22Var.W(m12Var3, w22Var.h);
                                    z8 = true;
                            }
                        }
                    } else {
                        xsVar.c(1);
                        l22 l22Var2 = xsVar.p;
                        ArrayList arrayList6 = xsVar.a;
                        int size3 = arrayList6.size();
                        for (int i16 = 0; i16 < size3; i16++) {
                            w22 w22Var2 = (w22) arrayList6.get(i16);
                            m12 m12Var4 = w22Var2.b;
                            if (m12Var4 != null) {
                                m12Var4.mBeingSaved = false;
                                m12Var4.setPopDirection(false);
                                m12Var4.setNextTransition(xsVar.f);
                                m12Var4.setSharedElementNames(xsVar.m, xsVar.n);
                            }
                            switch (w22Var2.a) {
                                case 1:
                                    m12Var4.setAnimations(w22Var2.d, w22Var2.e, w22Var2.f, w22Var2.g);
                                    l22Var2.V(m12Var4, false);
                                    l22Var2.a(m12Var4);
                                    break;
                                case 2:
                                default:
                                    h12.e(w22Var2.a, "Unknown cmd: ");
                                    return;
                                case 3:
                                    m12Var4.setAnimations(w22Var2.d, w22Var2.e, w22Var2.f, w22Var2.g);
                                    l22Var2.Q(m12Var4);
                                    break;
                                case 4:
                                    m12Var4.setAnimations(w22Var2.d, w22Var2.e, w22Var2.f, w22Var2.g);
                                    l22Var2.F(m12Var4);
                                    break;
                                case 5:
                                    m12Var4.setAnimations(w22Var2.d, w22Var2.e, w22Var2.f, w22Var2.g);
                                    l22Var2.V(m12Var4, false);
                                    Z(m12Var4);
                                    break;
                                case 6:
                                    m12Var4.setAnimations(w22Var2.d, w22Var2.e, w22Var2.f, w22Var2.g);
                                    l22Var2.g(m12Var4);
                                    break;
                                case 7:
                                    m12Var4.setAnimations(w22Var2.d, w22Var2.e, w22Var2.f, w22Var2.g);
                                    l22Var2.V(m12Var4, false);
                                    l22Var2.c(m12Var4);
                                    break;
                                case 8:
                                    l22Var2.X(m12Var4);
                                    break;
                                case 9:
                                    l22Var2.X(null);
                                    break;
                                case 10:
                                    l22Var2.W(m12Var4, w22Var2.i);
                                    break;
                            }
                        }
                    }
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                for (int i17 = i; i17 < i2; i17++) {
                    xs xsVar2 = (xs) arrayList.get(i17);
                    if (booleanValue) {
                        for (int size4 = xsVar2.a.size() - 1; size4 >= 0; size4--) {
                            m12 m12Var5 = ((w22) xsVar2.a.get(size4)).b;
                            if (m12Var5 != null) {
                                f(m12Var5).j();
                            }
                        }
                    } else {
                        ArrayList arrayList7 = xsVar2.a;
                        int size5 = arrayList7.size();
                        int i18 = 0;
                        while (i18 < size5) {
                            Object obj2 = arrayList7.get(i18);
                            i18++;
                            m12 m12Var6 = ((w22) obj2).b;
                            if (m12Var6 != null) {
                                f(m12Var6).j();
                            }
                        }
                    }
                }
                L(this.s, true);
                HashSet hashSet = new HashSet();
                for (int i19 = i; i19 < i2; i19++) {
                    ArrayList arrayList8 = ((xs) arrayList.get(i19)).a;
                    int size6 = arrayList8.size();
                    int i20 = 0;
                    while (i20 < size6) {
                        Object obj3 = arrayList8.get(i20);
                        i20++;
                        m12 m12Var7 = ((w22) obj3).b;
                        if (m12Var7 != null && (viewGroup = m12Var7.mContainer) != null) {
                            hashSet.add(xd1.i(viewGroup, E()));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    xd1 xd1Var = (xd1) it.next();
                    xd1Var.d = booleanValue;
                    synchronized (xd1Var.b) {
                        xd1Var.k();
                        xd1Var.e = false;
                        int size7 = xd1Var.b.size() - 1;
                        while (true) {
                            if (size7 >= 0) {
                                nx5 nx5Var = (nx5) xd1Var.b.get(size7);
                                int j = rq5.j(nx5Var.c.mView);
                                if (nx5Var.a != 2 || j == 2) {
                                    size7--;
                                } else {
                                    xd1Var.e = nx5Var.c.isPostponed();
                                }
                            }
                        }
                    }
                    xd1Var.d();
                }
                for (int i21 = i; i21 < i2; i21++) {
                    xs xsVar3 = (xs) arrayList.get(i21);
                    if (((Boolean) arrayList2.get(i21)).booleanValue() && xsVar3.r >= 0) {
                        xsVar3.r = -1;
                    }
                    xsVar3.getClass();
                }
                return;
            }
            xs xsVar4 = (xs) arrayList.get(i8);
            boolean booleanValue2 = ((Boolean) arrayList2.get(i8)).booleanValue();
            ArrayList arrayList9 = this.K;
            if (booleanValue2) {
                z = z5;
                i3 = i8;
                z2 = z6;
                int i22 = 1;
                ArrayList arrayList10 = xsVar4.a;
                int size8 = arrayList10.size() - 1;
                while (size8 >= 0) {
                    w22 w22Var3 = (w22) arrayList10.get(size8);
                    int i23 = w22Var3.a;
                    if (i23 != i22) {
                        if (i23 != 3) {
                            switch (i23) {
                                case 8:
                                    m12Var = null;
                                    break;
                                case 9:
                                    m12Var = w22Var3.b;
                                    break;
                                case 10:
                                    w22Var3.i = w22Var3.h;
                                    break;
                            }
                            size8--;
                            i22 = 1;
                        }
                        arrayList9.add(w22Var3.b);
                        size8--;
                        i22 = 1;
                    }
                    arrayList9.remove(w22Var3.b);
                    size8--;
                    i22 = 1;
                }
            } else {
                ArrayList arrayList11 = xsVar4.a;
                int i24 = 0;
                while (i24 < arrayList11.size()) {
                    w22 w22Var4 = (w22) arrayList11.get(i24);
                    int i25 = w22Var4.a;
                    if (i25 != i9) {
                        if (i25 != 2) {
                            if (i25 == 3 || i25 == 6) {
                                z3 = z5;
                                arrayList9.remove(w22Var4.b);
                                m12 m12Var8 = w22Var4.b;
                                if (m12Var8 == m12Var) {
                                    arrayList11.add(i24, new w22(9, m12Var8));
                                    i24++;
                                    i5 = i8;
                                    z4 = z6;
                                    i4 = 1;
                                    m12Var = null;
                                }
                            } else if (i25 == 7) {
                                z3 = z5;
                                i4 = 1;
                            } else if (i25 != 8) {
                                z3 = z5;
                            } else {
                                z3 = z5;
                                arrayList11.add(i24, new w22(9, m12Var, 0));
                                w22Var4.c = true;
                                i24++;
                                m12Var = w22Var4.b;
                            }
                            i5 = i8;
                            z4 = z6;
                            i4 = 1;
                        } else {
                            z3 = z5;
                            m12 m12Var9 = w22Var4.b;
                            int i26 = m12Var9.mContainerId;
                            int size9 = arrayList9.size() - 1;
                            boolean z9 = false;
                            while (size9 >= 0) {
                                int i27 = i8;
                                m12 m12Var10 = (m12) arrayList9.get(size9);
                                boolean z10 = z6;
                                if (m12Var10.mContainerId != i26) {
                                    i6 = i26;
                                } else if (m12Var10 == m12Var9) {
                                    i6 = i26;
                                    z9 = true;
                                } else {
                                    if (m12Var10 == m12Var) {
                                        i6 = i26;
                                        i7 = 0;
                                        arrayList11.add(i24, new w22(9, m12Var10, 0));
                                        i24++;
                                        m12Var = null;
                                    } else {
                                        i6 = i26;
                                        i7 = 0;
                                    }
                                    w22 w22Var5 = new w22(3, m12Var10, i7);
                                    w22Var5.d = w22Var4.d;
                                    w22Var5.f = w22Var4.f;
                                    w22Var5.e = w22Var4.e;
                                    w22Var5.g = w22Var4.g;
                                    arrayList11.add(i24, w22Var5);
                                    arrayList9.remove(m12Var10);
                                    i24++;
                                    m12Var = m12Var;
                                }
                                size9--;
                                i26 = i6;
                                z6 = z10;
                                i8 = i27;
                            }
                            i5 = i8;
                            z4 = z6;
                            i4 = 1;
                            if (z9) {
                                arrayList11.remove(i24);
                                i24--;
                            } else {
                                w22Var4.a = 1;
                                w22Var4.c = true;
                                arrayList9.add(m12Var9);
                            }
                        }
                        i24 += i4;
                        i9 = i4;
                        z5 = z3;
                        z6 = z4;
                        i8 = i5;
                    } else {
                        z3 = z5;
                        i4 = i9;
                    }
                    i5 = i8;
                    z4 = z6;
                    arrayList9.add(w22Var4.b);
                    i24 += i4;
                    i9 = i4;
                    z5 = z3;
                    z6 = z4;
                    i8 = i5;
                }
                z = z5;
                i3 = i8;
                z2 = z6;
            }
            z6 = z2 || xsVar4.g;
            i8 = i3 + 1;
            z5 = z;
        }
    }

    public final m12 z(int i) {
        ir5 ir5Var = this.c;
        ArrayList arrayList = (ArrayList) ir5Var.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m12 m12Var = (m12) arrayList.get(size);
            if (m12Var != null && m12Var.mFragmentId == i) {
                return m12Var;
            }
        }
        for (t22 t22Var : ((HashMap) ir5Var.c).values()) {
            if (t22Var != null) {
                m12 m12Var2 = t22Var.c;
                if (m12Var2.mFragmentId == i) {
                    return m12Var2;
                }
            }
        }
        return null;
    }
}
