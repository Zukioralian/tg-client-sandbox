package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

public final class ce5 {
    public static ce5 i;
    public WeakHashMap a;
    public nv5 b;
    public jx5 c;
    public final WeakHashMap d = new WeakHashMap(0);
    public TypedValue e;
    public boolean f;
    public ag g;
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;
    public static final ae5 j = new ae5(6);

    public static synchronized ce5 d() {
        ce5 ce5Var;
        synchronized (ce5.class) {
            if (i == null) {
                ce5 ce5Var2 = new ce5();
                i = ce5Var2;
                j(ce5Var2);
            }
            ce5Var = i;
        }
        return ce5Var;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (ce5.class) {
            ae5 ae5Var = j;
            ae5Var.getClass();
            int i3 = (31 + i2) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) ae5Var.a(Integer.valueOf(mode.hashCode() + i3));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public static void j(ce5 ce5Var) {
        if (Build.VERSION.SDK_INT < 24) {
            ce5Var.a("vector", new be5((byte) 3));
            ce5Var.a("animated-vector", new be5((byte) 2));
            ce5Var.a("animated-selector", new be5((byte) 1));
            ce5Var.a("drawable", new be5((byte) 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(Drawable drawable, lj3 lj3Var, int[] iArr) {
        ColorStateList colorStateList;
        int[] state = drawable.getState();
        int[] iArr2 = zk1.a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (lj3Var.b) {
            colorStateList = (ColorStateList) lj3Var.c;
        } else {
            if (!lj3Var.a) {
                drawable.clearColorFilter();
                if (Build.VERSION.SDK_INT > 23) {
                    drawable.invalidateSelf();
                    return;
                }
                return;
            }
            colorStateList = null;
        }
        PorterDuff.Mode mode = lj3Var.a ? (PorterDuff.Mode) lj3Var.d : h;
        if (colorStateList != null && mode != null) {
            porterDuffColorFilter = h(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilter);
        if (Build.VERSION.SDK_INT > 23) {
        }
    }

    public final void a(String str, be5 be5Var) {
        nv5 nv5Var = this.b;
        if (nv5Var == null) {
            nv5Var = new nv5(0);
            this.b = nv5Var;
        }
        nv5Var.put(str, be5Var);
    }

    public final synchronized void b(Context context, long j2, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            m33 m33Var = (m33) this.d.get(context);
            if (m33Var == null) {
                m33Var = new m33();
                this.d.put(context, m33Var);
            }
            m33Var.k(j2, new WeakReference(constantState));
        }
    }

    public final Drawable c(Context context, int i2) {
        TypedValue typedValue = this.e;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.e = typedValue;
        }
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable e = e(context, j2);
        if (e != null) {
            return e;
        }
        LayerDrawable layerDrawable = null;
        if (this.g != null) {
            if (i2 == 2131230802) {
                layerDrawable = new LayerDrawable(new Drawable[]{f(context, 2131230801), f(context, 2131230803)});
            } else if (i2 == 2131230837) {
                layerDrawable = ag.g(this, context, 2131165243);
            } else if (i2 == 2131230836) {
                layerDrawable = ag.g(this, context, 2131165244);
            } else if (i2 == 2131230838) {
                layerDrawable = ag.g(this, context, 2131165245);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable e(Context context, long j2) {
        m33 m33Var = (m33) this.d.get(context);
        if (m33Var == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) m33Var.f(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            m33Var.l(j2);
        }
        return null;
    }

    public final synchronized Drawable f(Context context, int i2) {
        return g(context, i2, false);
    }

    public final synchronized Drawable g(Context context, int i2, boolean z) {
        Drawable k;
        if (!this.f) {
            this.f = true;
            Drawable f = f(context, 2131230864);
            if (f == null || (!(f instanceof au6) && !"android.graphics.drawable.VectorDrawable".equals(f.getClass().getName()))) {
                this.f = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        k = k(context, i2);
        if (k == null) {
            k = c(context, i2);
        }
        if (k == null) {
            k = context.getDrawable(i2);
        }
        if (k != null) {
            k = m(context, i2, z, k);
        }
        if (k != null) {
            zk1.a(k);
        }
        return k;
    }

    public final synchronized ColorStateList i(Context context, int i2) {
        ColorStateList colorStateList;
        jx5 jx5Var;
        WeakHashMap weakHashMap = this.a;
        colorStateList = (weakHashMap == null || (jx5Var = (jx5) weakHashMap.get(context)) == null) ? null : (ColorStateList) lm7.a(jx5Var, i2);
        if (colorStateList == null) {
            ag agVar = this.g;
            ColorStateList h2 = agVar != null ? agVar.h(context, i2) : null;
            if (h2 != null) {
                WeakHashMap weakHashMap2 = this.a;
                if (weakHashMap2 == null) {
                    weakHashMap2 = new WeakHashMap();
                    this.a = weakHashMap2;
                }
                jx5 jx5Var2 = (jx5) weakHashMap2.get(context);
                if (jx5Var2 == null) {
                    jx5Var2 = new jx5();
                    this.a.put(context, jx5Var2);
                }
                jx5Var2.a(i2, h2);
            }
            colorStateList = h2;
        }
        return colorStateList;
    }

    public final Drawable k(Context context, int i2) {
        int next;
        nv5 nv5Var = this.b;
        if (nv5Var == null || nv5Var.isEmpty()) {
            return null;
        }
        jx5 jx5Var = this.c;
        if (jx5Var != null) {
            String str = (String) lm7.a(jx5Var, i2);
            if ("appcompat_skip_skip".equals(str)) {
                return null;
            }
            if (str != null && this.b.get(str) == null) {
                return null;
            }
        } else {
            this.c = new jx5();
        }
        TypedValue typedValue = this.e;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.e = typedValue;
        }
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long j2 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable e = e(context, j2);
        if (e != null) {
            return e;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        String name = xml.getName();
                        this.c.a(i2, name);
                        be5 be5Var = (be5) this.b.get(name);
                        if (be5Var != null) {
                            e = be5Var.a(context, xml, asAttributeSet, context.getTheme());
                        }
                        if (e != null) {
                            e.setChangingConfigurations(typedValue.changingConfigurations);
                            b(context, j2, e);
                        }
                    }
                } while (next != 1);
                throw new XmlPullParserException("No start tag found");
            } catch (Exception e2) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e2);
            }
        }
        if (e == null) {
            this.c.a(i2, "appcompat_skip_skip");
        }
        return e;
    }

    public final synchronized void l(ag agVar) {
        this.g = agVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable m(Context context, int i2, boolean z, Drawable drawable) {
        boolean z2;
        int i3;
        PorterDuffColorFilter h2;
        ColorStateList i4 = i(context, i2);
        PorterDuff.Mode mode = null;
        if (i4 != null) {
            int[] iArr = zk1.a;
            Drawable mutate = drawable.mutate();
            mutate.setTintList(i4);
            if (this.g != null && i2 == 2131230851) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                mutate.setTintMode(mode);
            }
            return mutate;
        }
        int i5 = 2130968729;
        if (this.g != null) {
            if (i2 == 2131230846) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int c = qf6.c(context, 2130968729);
                PorterDuff.Mode mode2 = bg.b;
                ag.k(findDrawableByLayerId, c, mode2);
                ag.k(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), qf6.c(context, 2130968729), mode2);
                ag.k(layerDrawable.findDrawableByLayerId(R.id.progress), qf6.c(context, 2130968727), mode2);
                return drawable;
            }
            if (i2 == 2131230837 || i2 == 2131230836 || i2 == 2131230838) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.background);
                int b = qf6.b(context, 2130968729);
                PorterDuff.Mode mode3 = bg.b;
                ag.k(findDrawableByLayerId2, b, mode3);
                ag.k(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), qf6.c(context, 2130968727), mode3);
                ag.k(layerDrawable2.findDrawableByLayerId(R.id.progress), qf6.c(context, 2130968727), mode3);
                return drawable;
            }
        }
        ag agVar = this.g;
        boolean z3 = false;
        if (agVar != null) {
            PorterDuff.Mode mode4 = bg.b;
            if (!ag.c(i2, (int[]) agVar.a)) {
                if (ag.c(i2, (int[]) agVar.c)) {
                    i5 = 2130968727;
                } else {
                    boolean c2 = ag.c(i2, (int[]) agVar.d);
                    i5 = R.attr.colorBackground;
                    if (c2) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i2 == 2131230823) {
                        i5 = R.attr.colorForeground;
                        i3 = 41;
                        z2 = true;
                        if (z2) {
                            int[] iArr2 = zk1.a;
                            Drawable mutate2 = drawable.mutate();
                            int c3 = qf6.c(context, i5);
                            synchronized (bg.class) {
                                h2 = h(c3, mode4);
                            }
                            mutate2.setColorFilter(h2);
                            if (i3 != -1) {
                                mutate2.setAlpha(i3);
                            }
                            z3 = true;
                        }
                    } else if (i2 != 2131230805) {
                        z2 = false;
                        i5 = 0;
                        i3 = -1;
                        if (z2) {
                        }
                    }
                }
            }
            z2 = true;
            i3 = -1;
            if (z2) {
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
