package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;

public final class r5 implements tm3 {
    public o5 E;
    public o5 F;
    public gv7 G;
    public p5 H;
    public final Context a;
    public Context b;
    public zl3 c;
    public final LayoutInflater d;
    public sm3 e;
    public wm3 l;
    public q5 n;
    public Drawable p;
    public boolean r;
    public boolean s;
    public boolean t;
    public int v;
    public int w;
    public int x;
    public boolean y;
    public final int f = 2131492867;
    public final int h = 2131492866;
    public final SparseBooleanArray z = new SparseBooleanArray();
    public final w72 I = new w72((Object) this, (byte) 3);

    public r5(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [vm3] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final View a(em3 em3Var, View view, ViewGroup viewGroup) {
        View actionView = em3Var.getActionView();
        if (actionView == null || em3Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof vm3 ? (vm3) view : (vm3) this.d.inflate(this.h, viewGroup, false);
            actionMenuItemView.a(em3Var);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.l);
            p5 p5Var = this.H;
            if (p5Var == null) {
                p5Var = new p5(this);
                this.H = p5Var;
            }
            actionMenuItemView2.setPopupCallback(p5Var);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(em3Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof t5)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tm3
    public final boolean b(fa6 fa6Var) {
        boolean z;
        if (fa6Var.hasVisibleItems()) {
            fa6 fa6Var2 = fa6Var;
            while (true) {
                zl3 zl3Var = fa6Var2.z;
                if (zl3Var == this.c) {
                    break;
                }
                fa6Var2 = (fa6) zl3Var;
            }
            em3 em3Var = fa6Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.l;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof vm3) && ((vm3) childAt).getItemData() == em3Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = fa6Var.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = fa6Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                o5 o5Var = new o5(this, this.b, fa6Var, view);
                this.F = o5Var;
                o5Var.g = z;
                jm3 jm3Var = o5Var.i;
                if (jm3Var != null) {
                    jm3Var.n(z);
                }
                o5 o5Var2 = this.F;
                if (!o5Var2.b()) {
                    if (o5Var2.e == null) {
                        le6.f("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    o5Var2.d(0, 0, false, false);
                }
                sm3 sm3Var = this.e;
                if (sm3Var != null) {
                    sm3Var.K(fa6Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // tm3
    public final void c(zl3 zl3Var, boolean z) {
        e();
        o5 o5Var = this.F;
        if (o5Var != null && o5Var.b()) {
            o5Var.i.dismiss();
        }
        sm3 sm3Var = this.e;
        if (sm3Var != null) {
            sm3Var.c(zl3Var, z);
        }
    }

    @Override // tm3
    public final boolean d() {
        ArrayList arrayList;
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        zl3 zl3Var = this.c;
        View view = null;
        if (zl3Var != null) {
            arrayList = zl3Var.l();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i3 = this.x;
        int i4 = this.w;
        ViewGroup viewGroup = (ViewGroup) this.l;
        int i5 = 0;
        boolean z4 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= i) {
                break;
            }
            em3 em3Var = (em3) arrayList.get(i5);
            int i8 = em3Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z4 = true;
            }
            if (this.y && em3Var.C) {
                i3 = 0;
            }
            i5++;
        }
        if (this.s && (z4 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = this.z;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            em3 em3Var2 = (em3) arrayList.get(i10);
            int i12 = em3Var2.y;
            boolean z5 = (i12 & 2) == i2 ? z : false;
            int i13 = em3Var2.b;
            if (z5) {
                View a = a(em3Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                em3Var2.f(z);
                z2 = z;
            } else if ((i12 & 1) == (z ? 1 : 0)) {
                boolean z6 = sparseBooleanArray.get(i13);
                boolean z7 = ((i9 > 0 || z6) && i4 > 0) ? z : false;
                if (z7) {
                    View a2 = a(em3Var2, view, viewGroup);
                    a2.measure(0, 0);
                    int measuredWidth2 = a2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z7 &= i4 + i11 > 0 ? z : false;
                }
                if (z7 && i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                } else if (z6) {
                    sparseBooleanArray.put(i13, false);
                    int i14 = 0;
                    while (i14 < i10) {
                        em3 em3Var3 = (em3) arrayList.get(i14);
                        if (em3Var3.b == i13) {
                            z3 = z;
                            if ((em3Var3.x & 32) == 32) {
                                i9++;
                            }
                            em3Var3.f(false);
                        } else {
                            z3 = z;
                        }
                        i14++;
                        z = z3;
                    }
                }
                z2 = z;
                if (z7) {
                    i9--;
                }
                em3Var2.f(z7);
            } else {
                z2 = z;
                em3Var2.f(false);
            }
            i10++;
            z = z2;
            view = null;
            i2 = 2;
        }
        return z;
    }

    public final boolean e() {
        Object obj;
        gv7 gv7Var = this.G;
        if (gv7Var != null && (obj = this.l) != null) {
            ((View) obj).removeCallbacks(gv7Var);
            this.G = null;
            return true;
        }
        o5 o5Var = this.E;
        if (o5Var == null) {
            return false;
        }
        if (o5Var.b()) {
            o5Var.i.dismiss();
        }
        return true;
    }

    @Override // tm3
    public final boolean f(em3 em3Var) {
        return false;
    }

    @Override // tm3
    public final void g(sm3 sm3Var) {
        throw null;
    }

    @Override // tm3
    public final boolean h(em3 em3Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tm3
    public final void i() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.l;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            zl3 zl3Var = this.c;
            if (zl3Var != null) {
                zl3Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    em3 em3Var = (em3) l.get(i2);
                    if ((em3Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        em3 itemData = childAt instanceof vm3 ? ((vm3) childAt).getItemData() : null;
                        View a = a(em3Var, childAt, viewGroup);
                        if (em3Var != itemData) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a);
                            }
                            ((ViewGroup) this.l).addView(a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.n) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.l).requestLayout();
        zl3 zl3Var2 = this.c;
        if (zl3Var2 != null) {
            zl3Var2.i();
            ArrayList arrayList2 = zl3Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                fm3 fm3Var = ((em3) arrayList2.get(i3)).A;
            }
        }
        zl3 zl3Var3 = this.c;
        if (zl3Var3 != null) {
            zl3Var3.i();
            arrayList = zl3Var3.j;
        }
        if (this.s && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((em3) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        q5 q5Var = this.n;
        if (z) {
            if (q5Var == null) {
                q5Var = new q5(this, this.a);
                this.n = q5Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) q5Var.getParent();
            if (viewGroup3 != this.l) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.n);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.l;
                q5 q5Var2 = this.n;
                actionMenuView.getClass();
                t5 i4 = ActionMenuView.i();
                i4.a = true;
                actionMenuView.addView(q5Var2, i4);
            }
        } else if (q5Var != null) {
            Object parent = q5Var.getParent();
            Object obj = this.l;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.n);
            }
        }
        ((ActionMenuView) this.l).setOverflowReserved(this.s);
    }

    @Override // tm3
    public final void j(Context context, zl3 zl3Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = zl3Var;
        Resources resources = context.getResources();
        if (!this.t) {
            this.s = true;
        }
        int i = 2;
        this.v = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.x = i;
        int i4 = this.v;
        if (this.s) {
            if (this.n == null) {
                q5 q5Var = new q5(this, this.a);
                this.n = q5Var;
                if (this.r) {
                    q5Var.setImageDrawable(this.p);
                    this.p = null;
                    this.r = false;
                }
                this.n.measure(0, 0);
            }
            i4 -= this.n.getMeasuredWidth();
        } else {
            this.n = null;
        }
        this.w = i4;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean k() {
        o5 o5Var = this.E;
        return o5Var != null && o5Var.b();
    }

    public final boolean l() {
        zl3 zl3Var;
        boolean z = false;
        if (this.s && !k() && (zl3Var = this.c) != null && this.l != null && this.G == null) {
            zl3Var.i();
            if (!zl3Var.j.isEmpty()) {
                gv7 gv7Var = new gv7((Object) this, (Object) new o5(this, this.b, this.c, this.n), z, (byte) 3);
                this.G = gv7Var;
                ((View) this.l).post(gv7Var);
                return true;
            }
        }
        return false;
    }
}
