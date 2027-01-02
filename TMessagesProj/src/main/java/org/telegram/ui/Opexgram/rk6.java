package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

public final class rk6 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static rk6 r;
    public static rk6 s;
    public final View a;
    public final CharSequence b;
    public final int c;
    public final qk6 d;
    public final qk6 e;
    public int f;
    public int h;
    public sk6 l;
    public boolean n;
    public boolean p;

    /* JADX WARN: Type inference failed for: r0v0, types: [qk6] */
    /* JADX WARN: Type inference failed for: r0v1, types: [qk6] */
    public rk6(View view, CharSequence charSequence) {
        final byte b = 0;
        this.d = new Runnable(this) { // from class: qk6
            public final /* synthetic */ rk6 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                rk6 rk6Var = this.b;
                switch (b2) {
                    case 0:
                        rk6Var.c(false);
                        break;
                    default:
                        rk6Var.a();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.e = new Runnable(this) { // from class: qk6
            public final /* synthetic */ rk6 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                rk6 rk6Var = this.b;
                switch (b22) {
                    case 0:
                        rk6Var.c(false);
                        break;
                    default:
                        rk6Var.a();
                        break;
                }
            }
        };
        this.a = view;
        this.b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = nw6.a;
        this.c = Build.VERSION.SDK_INT >= 28 ? bf.l(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.p = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(rk6 rk6Var) {
        rk6 rk6Var2 = r;
        if (rk6Var2 != null) {
            rk6Var2.a.removeCallbacks(rk6Var2.d);
        }
        r = rk6Var;
        if (rk6Var != null) {
            rk6Var.a.postDelayed(rk6Var.d, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        rk6 rk6Var = s;
        View view = this.a;
        if (rk6Var == this) {
            s = null;
            sk6 sk6Var = this.l;
            if (sk6Var != null) {
                View view2 = (View) sk6Var.b;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) sk6Var.a).getSystemService("window")).removeView(view2);
                }
                this.l = null;
                this.p = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (r == this) {
            b(null);
        }
        view.removeCallbacks(this.e);
    }

    public final void c(boolean z) {
        int height;
        int i;
        int i2;
        boolean z2;
        int i3;
        int i4;
        long longPressTimeout;
        long j;
        long j2;
        WeakHashMap weakHashMap = mw6.a;
        View view = this.a;
        if (view.isAttachedToWindow()) {
            b(null);
            rk6 rk6Var = s;
            if (rk6Var != null) {
                rk6Var.a();
            }
            s = this;
            this.n = z;
            Context context = view.getContext();
            sk6 sk6Var = new sk6();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            sk6Var.d = layoutParams;
            sk6Var.e = new Rect();
            sk6Var.f = new int[2];
            sk6Var.h = new int[2];
            sk6Var.a = context;
            View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
            sk6Var.b = inflate;
            sk6Var.c = (TextView) inflate.findViewById(2131296515);
            layoutParams.setTitle(sk6.class.getSimpleName());
            layoutParams.packageName = context.getPackageName();
            layoutParams.type = 1002;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = 2131755014;
            layoutParams.flags = 24;
            View view2 = (View) sk6Var.b;
            Context context2 = (Context) sk6Var.a;
            this.l = sk6Var;
            int i5 = this.f;
            int i6 = this.h;
            boolean z3 = this.n;
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) sk6Var.d;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context2.getSystemService("window")).removeView(view2);
            }
            ((TextView) sk6Var.c).setText(this.b);
            int[] iArr = (int[]) sk6Var.h;
            int[] iArr2 = (int[]) sk6Var.f;
            Rect rect = (Rect) sk6Var.e;
            layoutParams2.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(2131165359);
            if (view.getWidth() < dimensionPixelOffset) {
                i5 = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(2131165358);
                height = i6 + dimensionPixelOffset2;
                i = i6 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams2.gravity = 49;
            int dimensionPixelOffset3 = context2.getResources().getDimensionPixelOffset(z3 ? 2131165362 : 2131165361);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
            int i7 = i5;
            if (!(layoutParams3 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams3).type != 2) {
                Context context3 = view.getContext();
                while (true) {
                    if (!(context3 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context3 instanceof Activity) {
                        rootView = ((Activity) context3).getWindow().getDecorView();
                        break;
                    }
                    context3 = ((ContextWrapper) context3).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i4 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i2 = i;
                    z2 = z3;
                    i3 = 0;
                    i4 = 1;
                } else {
                    Resources resources = context2.getResources();
                    i4 = 1;
                    i2 = i;
                    z2 = z3;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i3 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i8 = iArr2[i3] - iArr[i3];
                iArr2[i3] = i8;
                iArr2[i4] = iArr2[i4] - iArr[i4];
                layoutParams2.x = (i8 + i7) - (rootView.getWidth() / 2);
                view2.measure(i3, i3);
                int measuredHeight = view2.getMeasuredHeight();
                int i9 = iArr2[i4];
                int i10 = ((i9 + i2) - dimensionPixelOffset3) - measuredHeight;
                int i11 = i9 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i10 >= 0) {
                        layoutParams2.y = i10;
                    } else {
                        layoutParams2.y = i11;
                    }
                } else if (measuredHeight + i11 <= rect.height()) {
                    layoutParams2.y = i11;
                } else {
                    layoutParams2.y = i10;
                }
            }
            ((WindowManager) context2.getSystemService("window")).addView(view2, layoutParams2);
            view.addOnAttachStateChangeListener(this);
            if (this.n) {
                j2 = 2500;
            } else {
                if ((view.getWindowSystemUiVisibility() & 1) == i4) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            qk6 qk6Var = this.e;
            view.removeCallbacks(qk6Var);
            view.postDelayed(qk6Var, j2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        if (java.lang.Math.abs(r5 - r3.h) <= r2) goto L27;
     */
    @Override // android.view.View.OnHoverListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.l == null || !this.n) {
            View view2 = this.a;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.p = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.l == null) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (!this.p) {
                        int abs = Math.abs(x - this.f);
                        int i = this.c;
                        if (abs <= i) {
                        }
                    }
                    this.f = x;
                    this.h = y;
                    this.p = false;
                    b(this);
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f = view.getWidth() / 2;
        this.h = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
