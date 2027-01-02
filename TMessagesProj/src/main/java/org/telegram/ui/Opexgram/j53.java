package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.telegram.messenger.R;
import org.telegram.messenger.AndroidUtilities;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.reflect.Method;

public class j53 implements vj4, b54, lh, i63, bz1 {
    public static final Object c = new Object();
    public static j53 d;

    public j53(android.os.Looper looper) {
        this.a = 0;
        this.b = new ya5(looper, (byte) 0);
    }

    public static j53 m() {
        synchronized (c) {
            if (d == null) {
                android.os.HandlerThread thread = new android.os.HandlerThread("MLHandler", 9);
                thread.start();
                d = new j53(thread.getLooper());
            }
            return d;
        }
    }

    public static com.google.android.gms.tasks.Task t(java.util.concurrent.Callable callable) {
        com.google.android.gms.tasks.TaskCompletionSource source = new com.google.android.gms.tasks.TaskCompletionSource();
        s47.a(1, new gv7(callable, source, (byte) 19));
        return source.getTask();
    }

    public final /* synthetic */ byte a;
    public Object b;

    public j53(Object obj, byte b) {
        this.b = obj;
        this.a = b;
    }

    public j53(byte b, boolean unused) {
        this.a = b;
    }

    public j53(byte b) {
        this.a = b;
        if (b == 21) {
            this.b = new android.os.Bundle();
        }
    }

    public j53(android.support.v4.media.MediaMetadataCompat metadata) {
        this.a = 21;
        android.os.Bundle bundle = new android.os.Bundle(metadata.a);
        this.b = bundle;
        oi3.a(bundle);
    }

    public final void q(String key, android.graphics.Bitmap bitmap) {
        qi types = android.support.v4.media.MediaMetadataCompat.d;
        if (types.containsKey(key) && ((Integer) types.get(key)).intValue() != 2) {
            bq2.j("The " + key + " key cannot be used to put a Bitmap");
            return;
        }
        ((android.os.Bundle) this.b).putParcelable(key, bitmap);
    }

    public final void r(long duration) {
        String key = "android.media.metadata.DURATION";
        qi types = android.support.v4.media.MediaMetadataCompat.d;
        if (types.containsKey(key) && ((Integer) types.get(key)).intValue() != 0) {
            bq2.j("The android.media.metadata.DURATION key cannot be used to put a long");
            return;
        }
        ((android.os.Bundle) this.b).putLong(key, duration);
    }

    public final void s(String key, String value) {
        qi types = android.support.v4.media.MediaMetadataCompat.d;
        if (types.containsKey(key) && ((Integer) types.get(key)).intValue() != 1) {
            bq2.j("The " + key + " key cannot be used to put a String");
            return;
        }
        ((android.os.Bundle) this.b).putCharSequence(key, value);
    }

    public final Object f(j42 callback, qb6 continuation) {
        return ((z81) this.b).f(new nz4(callback, null, (byte) 0), continuation);
    }

    public final void n(int i) {
        zj4 p0 = (zj4) this.b;
        if (p0.listView == null) {
            return;
        }
        float v1 = p0.d == p0.c ? 1.0f : (i - p0.c) / (float) (p0.d - p0.c);
        p0.listView.setTranslationY(AndroidUtilities.lerp(p0.e, p0.f, v1));
        if (i != p0.d) {
            return;
        }
        if (p0.listView.getPaddingTop() != p0.d) {
            float ty = p0.listView.getTranslationY();
            p0.listView.setPadding(0, p0.d, 0, 0);
            p0.f(-Math.round(ty));
        }
        p0.listView.setTranslationY(0.0f);
    }

    public final void o(int i, int i2) {
        zj4 p0 = (zj4) this.b;
        if (p0.listView == null) {
            return;
        }
        int min = Math.min(i, i2);
        float ty = p0.listView.getTranslationY();
        if (p0.listView.getPaddingTop() != min) {
            p0.listView.setPadding(0, min, 0, 0);
        }
        int f = p0.f(Math.round((i - min) - ty));
        p0.c = i;
        p0.d = i2;
        float e = ty - f;
        p0.e = e;
        p0.f = i2 - min;
        p0.listView.setTranslationY(e);
    }

    @Override
    public final l77 onApplyWindowInsets(View view, l77 insets) {
        boolean showStatusGuard;
        boolean updateActionModeMargins = false;
        int leftInset;
        int rightInset;
        int originalTopInset = insets.d();
        xf delegate = (xf) this.b;
        Context context = delegate.e;
        int contentTopInset = insets.d();
        ActionBarContextView actionModeView = delegate.v;
        if (actionModeView == null || !(actionModeView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            showStatusGuard = false;
        } else {
            ViewGroup.MarginLayoutParams actionModeMargins = (ViewGroup.MarginLayoutParams) actionModeView.getLayoutParams();
            if (actionModeView.isShown()) {
                if (delegate.h0 == null) {
                    delegate.h0 = new Rect();
                    delegate.i0 = new Rect();
                }
                Rect insetsRect = delegate.h0;
                Rect localInsets = delegate.i0;
                insetsRect.set(insets.b(), insets.d(), insets.c(), insets.a());
                ViewGroup decor = delegate.F;
                Method computeFitSystemWindows = px6.a;
                if (computeFitSystemWindows != null) {
                    try {
                        computeFitSystemWindows.invoke(decor, insetsRect, localInsets);
                    } catch (Exception exception) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", exception);
                    }
                }
                int top = insetsRect.top;
                int left = insetsRect.left;
                int right = insetsRect.right;
                l77 decorInsets = fw6.a(delegate.F);
                if (decorInsets == null) {
                    leftInset = 0;
                    rightInset = 0;
                } else {
                    leftInset = decorInsets.b();
                    rightInset = decorInsets.c();
                }
                if (actionModeMargins.topMargin != top || actionModeMargins.leftMargin != left || actionModeMargins.rightMargin != right) {
                    actionModeMargins.topMargin = top;
                    actionModeMargins.leftMargin = left;
                    actionModeMargins.rightMargin = right;
                    updateActionModeMargins = true;
                }
                if (top <= 0 || delegate.H != null) {
                    View statusGuard = delegate.H;
                    if (statusGuard != null) {
                        ViewGroup.MarginLayoutParams statusGuardMargins = (ViewGroup.MarginLayoutParams) statusGuard.getLayoutParams();
                        int guardHeight = statusGuardMargins.height;
                        int actionModeTop = actionModeMargins.topMargin;
                        if (guardHeight != actionModeTop || statusGuardMargins.leftMargin != leftInset || statusGuardMargins.rightMargin != rightInset) {
                            statusGuardMargins.height = actionModeTop;
                            statusGuardMargins.leftMargin = leftInset;
                            statusGuardMargins.rightMargin = rightInset;
                            statusGuard.setLayoutParams(statusGuardMargins);
                        }
                    }
                } else {
                    View statusGuard = new View(context);
                    delegate.H = statusGuard;
                    statusGuard.setVisibility(View.GONE);
                    FrameLayout.LayoutParams guardLayout = new FrameLayout.LayoutParams(-1, actionModeMargins.topMargin, android.view.Gravity.TOP | android.view.Gravity.LEFT);
                    guardLayout.leftMargin = leftInset;
                    guardLayout.rightMargin = rightInset;
                    delegate.F.addView(statusGuard, -1, guardLayout);
                }
                View statusGuard = delegate.H;
                boolean hasStatusGuard = statusGuard != null;
                if (hasStatusGuard && statusGuard.getVisibility() != View.VISIBLE) {
                    int colorId = (statusGuard.getWindowSystemUiVisibility() & View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR) != 0
                            ? androidx.appcompat.R.color.abc_decor_view_status_guard_light
                            : androidx.appcompat.R.color.abc_decor_view_status_guard;
                    statusGuard.setBackgroundColor(context.getColor(colorId));
                }
                if (!delegate.M && hasStatusGuard) {
                    contentTopInset = 0;
                }
                showStatusGuard = hasStatusGuard;
            } else {
                if (actionModeMargins.topMargin != 0) {
                    actionModeMargins.topMargin = 0;
                    updateActionModeMargins = true;
                }
                showStatusGuard = false;
            }
            if (updateActionModeMargins) {
                actionModeView.setLayoutParams(actionModeMargins);
            }
        }
        View statusGuard = delegate.H;
        if (statusGuard != null) {
            statusGuard.setVisibility(showStatusGuard ? View.VISIBLE : View.GONE);
        }
        return mw6.i(view, originalTopInset != contentTopInset
                ? insets.f(insets.b(), contentTopInset, insets.c(), insets.a())
                : insets);
    }

    @Override
    public void c(int i) {
    }

    @Override
    public void j(int i) {
    }

    @Override
    public Object b(Object obj, Object obj2) {
        return ((f42) this.b).apply(obj2);
    }




    @Override // org.telegram.ui.Opexgram.bz1
    public final Object g(cz1 cz1Var, j21 j21Var) {
        Object g = ((pr1) this.b).g(new k91(cz1Var, (byte) 0), j21Var);
        return g == c31.a ? g : kr6.a;
    }




    public final void p(tg3 tg3Var, xf3 xf3Var, ArrayList arrayList) {
        a82 a82Var = (a82) this.b;
        if (tg3Var != a82Var.y || xf3Var == null) {
            if (tg3Var == a82Var.e) {
                if (xf3Var != null) {
                    a82Var.n(a82Var.d, xf3Var);
                }
                a82Var.d.n(arrayList);
                return;
            }
            return;
        }
        bh3 bh3Var = a82Var.x.a;
        String d2 = xf3Var.d();
        ch3 ch3Var = new ch3(bh3Var, d2, a82Var.b(bh3Var, d2), false);
        ch3Var.i(xf3Var);
        if (a82Var.d != ch3Var) {
            a82Var.h(a82Var, ch3Var, a82Var.y, 3, a82Var.x, arrayList);
            a82Var.x = null;
            a82Var.y = null;
        }
    }




    public final void l() {
        Logger logger;
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj != null) {
                be4.c();
                return;
            }
            try {
                throw null;
            } catch (Exception e2) {
                logger = fz3.LOG;
                logger.log(Level.WARNING, "could not delete file ", (Throwable) e2);
            }
        }
        arrayList.clear();
    }
}
