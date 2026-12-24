package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;

public abstract class mw6 {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;
    public static final int[] d = {2131296272, 2131296273, 2131296284, 2131296295, 2131296298, 2131296299, 2131296300, 2131296301, 2131296302, 2131296303, 2131296274, 2131296275, 2131296276, 2131296277, 2131296278, 2131296279, 2131296280, 2131296281, 2131296282, 2131296283, 2131296285, 2131296286, 2131296287, 2131296288, 2131296289, 2131296290, 2131296291, 2131296292, 2131296293, 2131296294, 2131296296, 2131296297};
    public static final zv6 e = new zv6();
    public static final bw6 f = new bw6();

    public static kx6 a(View view) {
        WeakHashMap weakHashMap = a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            a = weakHashMap;
        }
        kx6 kx6Var = (kx6) weakHashMap.get(view);
        if (kx6Var != null) {
            return kx6Var;
        }
        kx6 kx6Var2 = new kx6(view);
        a.put(view, kx6Var2);
        return kx6Var2;
    }

    public static l77 b(View view, l77 l77Var) {
        WindowInsets g = l77Var.g();
        if (g != null) {
            WindowInsets a2 = Build.VERSION.SDK_INT >= 30 ? jw6.a(view, g) : cw6.a(view, g);
            if (!a2.equals(g)) {
                return l77.h(view, a2);
            }
        }
        return l77Var;
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = lw6.d;
        lw6 lw6Var = (lw6) view.getTag(2131296695);
        if (lw6Var == null) {
            lw6Var = new lw6();
            lw6Var.a = null;
            lw6Var.b = null;
            lw6Var.c = null;
            view.setTag(2131296695, lw6Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = lw6Var.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = lw6.d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    if (lw6Var.a == null) {
                        lw6Var.a = new WeakHashMap();
                    }
                    for (int size = arrayList2.size() - 1; size >= 0; size--) {
                        ArrayList arrayList3 = lw6.d;
                        View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                        if (view2 == null) {
                            arrayList3.remove(size);
                        } else {
                            lw6Var.a.put(view2, Boolean.TRUE);
                            for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                lw6Var.a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
        View a2 = lw6Var.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (a2 != null && !KeyEvent.isModifierKey(keyCode)) {
                SparseArray sparseArray = lw6Var.b;
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    lw6Var.b = sparseArray;
                }
                sparseArray.put(keyCode, new WeakReference(a2));
            }
        }
        return a2 != null;
    }

    public static boolean d(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = lw6.d;
            lw6 lw6Var = (lw6) view.getTag(2131296695);
            WeakReference weakReference = null;
            if (lw6Var == null) {
                lw6Var = new lw6();
                lw6Var.a = null;
                lw6Var.b = null;
                lw6Var.c = null;
                view.setTag(2131296695, lw6Var);
            }
            WeakReference weakReference2 = lw6Var.c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                lw6Var.c = new WeakReference(keyEvent);
                SparseArray sparseArray = lw6Var.b;
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    lw6Var.b = sparseArray;
                }
                if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
                    sparseArray.removeAt(indexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(2131296696)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    be4.c();
                    return false;
                }
            }
        }
        return false;
    }

    public static View.AccessibilityDelegate e(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return iw6.a(view);
        }
        if (c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(2131296683);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(2131296683, arrayList2);
        return arrayList2;
    }

    public static String[] g(dg dgVar) {
        return Build.VERSION.SDK_INT >= 31 ? kw6.a(dgVar) : (String[]) dgVar.getTag(2131296690);
    }

    public static void h(int i, View view) {
        Object tag;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            int i2 = Build.VERSION.SDK_INT;
            CharSequence charSequence = null;
            if (i2 >= 28) {
                tag = hw6.a(view);
            } else {
                tag = view.getTag(2131296686);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            boolean z = ((CharSequence) tag) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z ? 32 : ConnectionsManager.RequestFlagListenAfterCancel);
                obtain.setContentChangeTypes(i);
                if (z) {
                    List<CharSequence> text = obtain.getText();
                    if (i2 >= 28) {
                        charSequence = hw6.a(view);
                    } else {
                        Object tag2 = view.getTag(2131296686);
                        if (CharSequence.class.isInstance(tag2)) {
                            charSequence = (CharSequence) tag2;
                        }
                    }
                    text.add(charSequence);
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            obtain2.setContentChangeTypes(i);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            List<CharSequence> text2 = obtain2.getText();
            if (i2 >= 28) {
                charSequence = hw6.a(view);
            } else {
                Object tag3 = view.getTag(2131296686);
                if (CharSequence.class.isInstance(tag3)) {
                    charSequence = (CharSequence) tag3;
                }
            }
            text2.add(charSequence);
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    public static l77 i(View view, l77 l77Var) {
        WindowInsets g = l77Var.g();
        if (g != null) {
            WindowInsets b2 = cw6.b(view, g);
            if (!b2.equals(g)) {
                return l77.h(view, b2);
            }
        }
        return l77Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c21 j(View view, c21 c21Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c21Var + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return kw6.b(view, c21Var);
        }
        qe6 qe6Var = (qe6) view.getTag(2131296689);
        v54 v54Var = e;
        if (qe6Var == null) {
            if (view instanceof v54) {
                v54Var = (v54) view;
            }
            return v54Var.a(c21Var);
        }
        c21 a2 = qe6.a(view, c21Var);
        if (a2 == null) {
            return null;
        }
        if (view instanceof v54) {
            v54Var = (v54) view;
        }
        return v54Var.a(a2);
    }

    public static void k(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            iw6.b(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    public static void l(View view, j3 j3Var) {
        if (j3Var == null && (e(view) instanceof i3)) {
            j3Var = new j3();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(j3Var == null ? null : j3Var.getBridge());
    }

    public static void m(View view, CharSequence charSequence) {
        new aw6(2131296686, CharSequence.class, 8, 28, (byte) 1).a(view, charSequence);
        bw6 bw6Var = f;
        if (charSequence == null) {
            bw6Var.a.remove(view);
            view.removeOnAttachStateChangeListener(bw6Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(bw6Var);
        } else {
            bw6Var.a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(bw6Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(bw6Var);
            }
        }
    }
}
