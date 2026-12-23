package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;

public abstract class cx2 implements xu5 {
    public static final Method L;
    public static final Method M;
    public static final Method N;
    public final Handler G;
    public Rect I;
    public boolean J;
    public final jg K;
    public final Context a;
    public ListAdapter b;
    public pl1 c;
    public int f;
    public int h;
    public boolean n;
    public boolean p;
    public boolean r;
    public t61 v;
    public View w;
    public AdapterView.OnItemClickListener x;
    public final int d = -2;
    public int e = -2;
    public final short l = 1002;
    public int s = 0;
    public final int t = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public final zw2 y = new zw2(this, (byte) 1);
    public final bx2 z = new bx2(this);
    public final ax2 E = new ax2(this);
    public final zw2 F = new zw2(this, (byte) 0);
    public final Rect H = new Rect();

    static {
        int i = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        Method clipToScreen = null;
        Method epicenterBounds = null;
        Method maxAvailableHeight = null;
        if (i <= 28) {
            try {
                clipToScreen = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                epicenterBounds = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                maxAvailableHeight = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
        L = clipToScreen;
        N = epicenterBounds;
        M = maxAvailableHeight;
    }

    public cx2(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        this.a = context;
        this.G = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w75.o, i, 0);
        this.f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.n = true;
        }
        obtainStyledAttributes.recycle();
        jg jgVar = new jg(context, attributeSet, i, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, w75.s, i, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            jgVar.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        jgVar.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : ev7.a(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.K = jgVar;
        jgVar.setInputMethodMode(1);
    }

    @Override // xu5
    public final boolean a() {
        return this.K.isShowing();
    }

    public final int b() {
        return this.f;
    }

    public final void c(int i) {
        this.f = i;
    }

    @Override // xu5
    public final void dismiss() {
        jg jgVar = this.K;
        jgVar.dismiss();
        jgVar.setContentView(null);
        this.c = null;
        this.G.removeCallbacks(this.y);
    }

    @Override // xu5
    public final void e() {
        int i;
        int a;
        int paddingBottom;
        pl1 pl1Var;
        pl1 pl1Var2 = this.c;
        Context context = this.a;
        jg jgVar = this.K;
        if (pl1Var2 == null) {
            pl1 p = p(context, !this.J);
            this.c = p;
            p.setAdapter(this.b);
            this.c.setOnItemClickListener(this.x);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new ww2(this, (byte) 0));
            this.c.setOnScrollListener(this.E);
            jgVar.setContentView(this.c);
        }
        Drawable background = jgVar.getBackground();
        Rect rect = this.H;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.n) {
                this.h = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        boolean z = jgVar.getInputMethodMode() == 2;
        View view = this.w;
        int i3 = this.h;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = M;
            if (method != null) {
                try {
                    a = ((Integer) method.invoke(jgVar, view, Integer.valueOf(i3), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            a = jgVar.getMaxAvailableHeight(view, i3);
        } else {
            a = xw2.a(jgVar, view, i3, z);
        }
        int i4 = this.d;
        if (i4 == -1) {
            paddingBottom = a + i;
        } else {
            int i5 = this.e;
            int a2 = this.c.a(i5 != -2 ? i5 != -1 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), a);
            paddingBottom = a2 + (a2 > 0 ? this.c.getPaddingBottom() + this.c.getPaddingTop() + i : 0);
        }
        boolean z2 = jgVar.getInputMethodMode() == 2;
        jgVar.setWindowLayoutType(this.l);
        if (jgVar.isShowing()) {
            View view2 = this.w;
            WeakHashMap weakHashMap = mw6.a;
            if (view2.isAttachedToWindow()) {
                int i6 = this.e;
                if (i6 == -1) {
                    i6 = -1;
                } else if (i6 == -2) {
                    i6 = this.w.getWidth();
                }
                if (i4 == -1) {
                    i4 = z2 ? paddingBottom : -1;
                    int i7 = this.e;
                    if (z2) {
                        jgVar.setWidth(i7 == -1 ? -1 : 0);
                        jgVar.setHeight(0);
                    } else {
                        jgVar.setWidth(i7 == -1 ? -1 : 0);
                        jgVar.setHeight(-1);
                    }
                } else if (i4 == -2) {
                    i4 = paddingBottom;
                }
                jgVar.setOutsideTouchable(true);
                View view3 = this.w;
                int i8 = i6;
                int i9 = this.f;
                int i10 = this.h;
                int i11 = i8 < 0 ? -1 : i8;
                if (i4 < 0) {
                    i4 = -1;
                }
                jgVar.update(view3, i9, i10, i11, i4);
                return;
            }
            return;
        }
        int i12 = this.e;
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = this.w.getWidth();
        }
        if (i4 == -1) {
            i4 = -1;
        } else if (i4 == -2) {
            i4 = paddingBottom;
        }
        jgVar.setWidth(i12);
        jgVar.setHeight(i4);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = L;
            if (method2 != null) {
                try {
                    method2.invoke(jgVar, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            yw2.b(jgVar, true);
        }
        jgVar.setOutsideTouchable(true);
        jgVar.setTouchInterceptor(this.z);
        if (this.r) {
            jgVar.setOverlapAnchor(this.p);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = N;
            if (method3 != null) {
                try {
                    method3.invoke(jgVar, this.I);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            yw2.a(jgVar, this.I);
        }
        jgVar.showAsDropDown(this.w, this.f, this.h, this.s);
        this.c.setSelection(-1);
        if ((!this.J || this.c.isInTouchMode()) && (pl1Var = this.c) != null) {
            pl1Var.setListSelectionHidden(true);
            pl1Var.requestLayout();
        }
        if (this.J) {
            return;
        }
        this.G.post(this.F);
    }

    public final Drawable f() {
        return this.K.getBackground();
    }

    @Override // xu5
    public final pl1 getListView() {
        return this.c;
    }

    public final void i(Drawable drawable) {
        this.K.setBackgroundDrawable(drawable);
    }

    public final void j(int i) {
        this.h = i;
        this.n = true;
    }

    public final int n() {
        if (this.n) {
            return this.h;
        }
        return 0;
    }

    public void o(ListAdapter listAdapter) {
        t61 t61Var = this.v;
        if (t61Var == null) {
            this.v = new t61(this, (byte) 1);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(t61Var);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.v);
        }
        pl1 pl1Var = this.c;
        if (pl1Var != null) {
            pl1Var.setAdapter(this.b);
        }
    }

    public pl1 p(Context context, boolean z) {
        return new pl1(context, z);
    }

    public final void q(int i) {
        Drawable background = this.K.getBackground();
        if (background == null) {
            this.e = i;
            return;
        }
        Rect rect = this.H;
        background.getPadding(rect);
        this.e = rect.left + rect.right + i;
    }
}
