package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class kb6 {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ lb6 E;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public fm3 z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public kb6(lb6 lb6Var, Menu menu) {
        this.E = lb6Var;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        lb6 lb6Var = this.E;
        Context context = lb6Var.c;
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.y != null) {
            if (context.isRestricted()) {
                le6.f("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            Object obj = lb6Var.d;
            if (obj == null) {
                obj = lb6.a(context);
                lb6Var.d = obj;
            }
            String str = this.y;
            jb6 jb6Var = new jb6();
            jb6Var.b = obj;
            Class<?> cls = obj.getClass();
            try {
                jb6Var.c = cls.getMethod(str, jb6.d);
                menuItem.setOnMenuItemClickListener(jb6Var);
            } catch (Exception e) {
                StringBuilder m = yz4.m("Couldn't resolve menu item onClick handler ", str, " in class ");
                m.append(cls.getName());
                InflateException inflateException = new InflateException(m.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof em3) {
                em3 em3Var = (em3) menuItem;
                em3Var.x = (em3Var.x & (-5)) | 4;
            } else if (menuItem instanceof im3) {
                im3 im3Var = (im3) menuItem;
                mb6 mb6Var = im3Var.c;
                try {
                    Method method = im3Var.d;
                    if (method == null) {
                        method = mb6Var.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        im3Var.d = method;
                    }
                    method.invoke(mb6Var, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str2 = this.x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, lb6.e, lb6Var.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        fm3 fm3Var = this.z;
        if (fm3Var != null) {
            if (menuItem instanceof mb6) {
                ((mb6) menuItem).a(fm3Var);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof mb6;
        if (z2) {
            ((mb6) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            vm.i(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((mb6) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            vm.m(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((mb6) menuItem).setAlphabeticShortcut(c, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            vm.h(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((mb6) menuItem).setNumericShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            vm.l(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((mb6) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                vm.k(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((mb6) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                vm.j(menuItem, colorStateList);
            }
        }
    }
}
