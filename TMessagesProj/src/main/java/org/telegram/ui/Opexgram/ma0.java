package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

public final class ma0 extends jm3 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public int E;
    public int F;
    public boolean H;
    public sm3 I;
    public ViewTreeObserver J;
    public km3 K;
    public boolean L;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public View v;
    public View w;
    public int x;
    public boolean y;
    public boolean z;
    public final ArrayList h = new ArrayList();
    public final ArrayList l = new ArrayList();
    public final qg n = new qg(this, (byte) (2));
    public final ja0 p = new ja0(this, (byte) 0);
    public final vg5 r = new vg5((Object) this, (byte) 9);
    public int s = 0;
    public int t = 0;
    public boolean G = false;

    public ma0(Context context, View view, int i, boolean z) {
        this.b = context;
        this.v = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = mw6.a;
        this.x = view.getLayoutDirection() != 1 ? (byte) 1 : (byte) 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override // xu5
    public final boolean a() {
        ArrayList arrayList = this.l;
        return arrayList.size() > 0 && ((la0) arrayList.get(0)).a.K.isShowing();
    }

    @Override // tm3
    public final boolean b(fa6 fa6Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            la0 la0Var = (la0) obj;
            if (fa6Var == la0Var.b) {
                la0Var.a.c.requestFocus();
                return true;
            }
        }
        if (!fa6Var.hasVisibleItems()) {
            return false;
        }
        k(fa6Var);
        sm3 sm3Var = this.I;
        if (sm3Var != null) {
            sm3Var.K(fa6Var);
        }
        return true;
    }

    @Override // tm3
    public final void c(zl3 zl3Var, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (zl3Var == ((la0) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((la0) arrayList.get(i2)).b.c(false);
            }
            la0 la0Var = (la0) arrayList.remove(i);
            zl3 zl3Var2 = la0Var.b;
            rm3 rm3Var = la0Var.a;
            jg jgVar = rm3Var.K;
            zl3Var2.r(this);
            if (this.L) {
                nm3.b(jgVar, null);
                jgVar.setAnimationStyle(0);
            }
            rm3Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.x = ((la0) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.v;
                WeakHashMap weakHashMap = mw6.a;
                this.x = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((la0) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            sm3 sm3Var = this.I;
            if (sm3Var != null) {
                sm3Var.c(zl3Var, true);
            }
            ViewTreeObserver viewTreeObserver = this.J;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.J.removeGlobalOnLayoutListener(this.n);
                }
                this.J = null;
            }
            this.w.removeOnAttachStateChangeListener(this.p);
            this.K.onDismiss();
        }
    }

    @Override // tm3
    public final boolean d() {
        return false;
    }

    @Override // xu5
    public final void dismiss() {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        if (size > 0) {
            la0[] la0VarArr = (la0[]) arrayList.toArray(new la0[size]);
            for (int i = size - 1; i >= 0; i--) {
                la0 la0Var = la0VarArr[i];
                if (la0Var.a.K.isShowing()) {
                    la0Var.a.dismiss();
                }
            }
        }
    }

    @Override // xu5
    public final void e() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t((zl3) obj);
        }
        arrayList.clear();
        View view = this.v;
        this.w = view;
        if (view != null) {
            boolean z = this.J == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.J = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.n);
            }
            this.w.addOnAttachStateChangeListener(this.p);
        }
    }

    @Override // tm3
    public final void g(sm3 sm3Var) {
        this.I = sm3Var;
    }

    @Override // xu5
    public final pl1 getListView() {
        ArrayList arrayList = this.l;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((la0) w80.i(1, arrayList)).a.c;
    }

    @Override // tm3
    public final void i() {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((la0) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((wl3) adapter).notifyDataSetChanged();
        }
    }

    @Override // jm3
    public final void k(zl3 zl3Var) {
        zl3Var.b(this, this.b);
        if (a()) {
            t(zl3Var);
        } else {
            this.h.add(zl3Var);
        }
    }

    @Override // jm3
    public final void m(View view) {
        if (this.v != view) {
            this.v = view;
            int i = this.s;
            WeakHashMap weakHashMap = mw6.a;
            this.t = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // jm3
    public final void n(boolean z) {
        this.G = z;
    }

    @Override // jm3
    public final void o(int i) {
        if (this.s != i) {
            this.s = i;
            View view = this.v;
            WeakHashMap weakHashMap = mw6.a;
            this.t = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        la0 la0Var;
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                la0Var = null;
                break;
            }
            la0Var = (la0) arrayList.get(i);
            if (!la0Var.a.K.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (la0Var != null) {
            la0Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // jm3
    public final void p(int i) {
        this.y = true;
        this.E = i;
    }

    @Override // jm3
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.K = (km3) onDismissListener;
    }

    @Override // jm3
    public final void r(boolean z) {
        this.H = z;
    }

    @Override // jm3
    public final void s(int i) {
        this.z = true;
        this.F = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016a  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.LayoutInflater] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zl3 zl3Var) {
        boolean z;
        boolean z2;
        View view;
        la0 la0Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        wl3 wl3Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        LayoutInflater from = LayoutInflater.from(context);
        wl3 wl3Var2 = new wl3(zl3Var, from, this.e, 2131492875);
        if (!a() && this.G) {
            wl3Var2.c = true;
        } else if (a()) {
            int size = zl3Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = zl3Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            wl3Var2.c = z;
        }
        int l = jm3.l(wl3Var2, context, this.c);
        rm3 rm3Var = new rm3(context, null, this.d);
        rm3Var.O = this.r;
        rm3Var.x = this;
        jg jgVar = rm3Var.K;
        jgVar.setOnDismissListener(this);
        rm3Var.w = this.v;
        rm3Var.s = this.t;
        rm3Var.J = true;
        jgVar.setFocusable(true);
        jgVar.setInputMethodMode(2);
        rm3Var.o(wl3Var2);
        rm3Var.q(l);
        rm3Var.s = this.t;
        ArrayList arrayList = this.l;
        if (arrayList.size() > 0) {
            la0Var = (la0) w80.i(1, arrayList);
            zl3 zl3Var2 = la0Var.b;
            int size2 = zl3Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = zl3Var2.getItem(i6);
                if (menuItem.hasSubMenu() && zl3Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = false;
            } else {
                pl1 pl1Var = la0Var.a.c;
                ListAdapter adapter = pl1Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    wl3Var = (wl3) headerViewListAdapter.getWrappedAdapter();
                } else {
                    wl3Var = (wl3) adapter;
                    i4 = 0;
                }
                int count = wl3Var.getCount();
                int i7 = 0;
                z2 = false;
                z2 = false;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == wl3Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - pl1Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= pl1Var.getChildCount()) ? null : pl1Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = false;
            view = null;
            la0Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = rm3.P;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2 ? 1 : 0] = Boolean.FALSE;
                        method.invoke(jgVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                om3.a(jgVar, z2);
            }
            nm3.a(jgVar, null);
            pl1 pl1Var2 = ((la0) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            pl1Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.w.getWindowVisibleDisplayFrame(rect);
            if (this.x == 1) {
                if (pl1Var2.getWidth() + iArr[0] + l > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.x = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        rm3Var.w = view;
                        i2 = 0;
                        i3 = 0;
                    } else {
                        int[] iArr2 = new int[2];
                        this.v.getLocationOnScreen(iArr2);
                        int[] iArr3 = new int[2];
                        view.getLocationOnScreen(iArr3);
                        if ((this.t & 7) == 5) {
                            iArr2[0] = this.v.getWidth() + iArr2[0];
                            iArr3[0] = view.getWidth() + iArr3[0];
                        }
                        int i8 = iArr3[0] - iArr2[0];
                        i2 = iArr3[1] - iArr2[1];
                        i3 = i8;
                    }
                    if ((this.t & 5) == 5) {
                        if (z3) {
                            width = i3 + view.getWidth();
                            rm3Var.f = width;
                            rm3Var.r = true;
                            rm3Var.p = true;
                            rm3Var.j(i2);
                        }
                        width = i3 - l;
                        rm3Var.f = width;
                        rm3Var.r = true;
                        rm3Var.p = true;
                        rm3Var.j(i2);
                    } else if (z3) {
                        width = i3 + l;
                        rm3Var.f = width;
                        rm3Var.r = true;
                        rm3Var.p = true;
                        rm3Var.j(i2);
                    } else {
                        l = view.getWidth();
                        width = i3 - l;
                        rm3Var.f = width;
                        rm3Var.r = true;
                        rm3Var.p = true;
                        rm3Var.j(i2);
                    }
                }
                i = 1;
                if (i != 1) {
                }
                this.x = i;
                if (Build.VERSION.SDK_INT < 26) {
                }
                if ((this.t & 5) == 5) {
                }
            } else {
                if (iArr[0] - l >= 0) {
                    i = 0;
                    if (i != 1) {
                    }
                    this.x = i;
                    if (Build.VERSION.SDK_INT < 26) {
                    }
                    if ((this.t & 5) == 5) {
                    }
                }
                i = 1;
                if (i != 1) {
                }
                this.x = i;
                if (Build.VERSION.SDK_INT < 26) {
                }
                if ((this.t & 5) == 5) {
                }
            }
        } else {
            if (this.y) {
                rm3Var.f = this.E;
            }
            if (this.z) {
                rm3Var.j(this.F);
            }
            Rect rect2 = this.a;
            rm3Var.I = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new la0(rm3Var, zl3Var, this.x));
        rm3Var.e();
        pl1 pl1Var3 = rm3Var.c;
        pl1Var3.setOnKeyListener(this);
        if (la0Var == null && this.H && zl3Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(2131492882, pl1Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(zl3Var.m);
            pl1Var3.addHeaderView(frameLayout, null, false);
            rm3Var.e();
        }
    }
}
