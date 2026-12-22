package org.telegram.ui.Opexgram;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public abstract class c77 extends i77 {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public ml2[] d;
    public ml2 e;
    public l77 f;
    public ml2 g;
    public int h;

    public c77(l77 l77Var, WindowInsets windowInsets) {
        super(l77Var);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private ml2 u(int i2, boolean z) {
        ml2 ml2Var = ml2.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                ml2Var = ml2.a(ml2Var, v(i3, z));
            }
        }
        return ml2Var;
    }

    private ml2 w() {
        l77 l77Var = this.f;
        return l77Var != null ? l77Var.a.i() : ml2.e;
    }

    private ml2 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            c37.b("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!i) {
            z();
        }
        Method method = j;
        if (method != null && k != null && l != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) l.get(m.get(invoke));
                if (rect != null) {
                    return ml2.b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void z() {
        try {
            j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            k = cls;
            l = cls.getDeclaredField("mVisibleInsets");
            m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            l.setAccessible(true);
            m.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        i = true;
    }

    public void A(ml2 ml2Var) {
        this.g = ml2Var;
    }

    @Override // i77
    public void d(View view) {
        ml2 x = x(view);
        if (x == null) {
            x = ml2.e;
        }
        A(x);
    }

    @Override // i77
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        c77 c77Var = (c77) obj;
        return Objects.equals(this.g, c77Var.g) && B(this.h, c77Var.h);
    }

    @Override // i77
    public ml2 f(int i2) {
        return u(i2, false);
    }

    @Override // i77
    public ml2 g(int i2) {
        return u(i2, true);
    }

    @Override // i77
    public final ml2 k() {
        ml2 ml2Var = this.e;
        if (ml2Var != null) {
            return ml2Var;
        }
        WindowInsets windowInsets = this.c;
        ml2 b = ml2.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = b;
        return b;
    }

    @Override // i77
    public l77 m(int i2, int i3, int i4, int i5) {
        l77 h = l77.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        b77 a77Var = i6 >= 34 ? new a77(h) : i6 >= 30 ? new z67(h) : i6 >= 29 ? new y67(h) : new x67(h);
        a77Var.g(l77.e(k(), i2, i3, i4, i5));
        a77Var.e(l77.e(i(), i2, i3, i4, i5));
        return a77Var.b();
    }

    @Override // i77
    public boolean o() {
        return this.c.isRound();
    }

    @Override // i77
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // i77
    public void q(ml2[] ml2VarArr) {
        this.d = ml2VarArr;
    }

    @Override // i77
    public void r(l77 l77Var) {
        this.f = l77Var;
    }

    @Override // i77
    public void t(int i2) {
        this.h = i2;
    }

    public ml2 v(int i2, boolean z) {
        ml2 i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ml2 ml2Var = ml2.e;
        int i8 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    ml2[] ml2VarArr = this.d;
                    i3 = ml2VarArr != null ? ml2VarArr[u39.a(8)] : null;
                    if (i3 != null) {
                        return i3;
                    }
                    ml2 k2 = k();
                    ml2 w = w();
                    int i9 = k2.d;
                    if (i9 > w.d) {
                        return ml2.b(0, 0, 0, i9);
                    }
                    ml2 ml2Var2 = this.g;
                    if (ml2Var2 != null && !ml2Var2.equals(ml2Var) && (i4 = this.g.d) > w.d) {
                        return ml2.b(0, 0, 0, i4);
                    }
                } else {
                    if (i2 == 16) {
                        return j();
                    }
                    if (i2 == 32) {
                        return h();
                    }
                    if (i2 == 64) {
                        return l();
                    }
                    if (i2 == 128) {
                        l77 l77Var = this.f;
                        ck1 e = l77Var != null ? l77Var.a.e() : e();
                        if (e != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int i10 = bf.i(e.a);
                                i6 = bf.k(e.a);
                                i7 = bf.j(e.a);
                                i8 = bf.h(e.a);
                                i5 = i10;
                            } else {
                                i5 = 0;
                                i6 = 0;
                                i7 = 0;
                            }
                            return ml2.b(i5, i6, i7, i8);
                        }
                    }
                }
            } else {
                if (z) {
                    ml2 w2 = w();
                    ml2 i11 = i();
                    return ml2.b(Math.max(w2.a, i11.a), 0, Math.max(w2.c, i11.c), Math.max(w2.d, i11.d));
                }
                if ((this.h & 2) == 0) {
                    ml2 k3 = k();
                    l77 l77Var2 = this.f;
                    i3 = l77Var2 != null ? l77Var2.a.i() : null;
                    int i12 = k3.d;
                    if (i3 != null) {
                        i12 = Math.min(i12, i3.d);
                    }
                    return ml2.b(k3.a, 0, k3.c, i12);
                }
            }
        } else {
            if (z) {
                return ml2.b(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return ml2.b(0, k().b, 0, 0);
            }
        }
        return ml2Var;
    }

    public boolean y(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !v(i2, false).equals(ml2.e);
    }
}
