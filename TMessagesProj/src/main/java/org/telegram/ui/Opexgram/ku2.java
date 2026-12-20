package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

public abstract class ku2 {
    protected final ou2 mLifecycleFragment;

    public ku2(ou2 ou2Var) {
        this.mLifecycleFragment = ou2Var;
    }

    public static ou2 getFragment(ju2 ju2Var) {
        de7 de7Var;
        cx7 cx7Var;
        Activity activity = ju2Var.a;
        if (!(activity instanceof r12)) {
            WeakHashMap weakHashMap = de7.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (de7Var = (de7) weakReference.get()) != null) {
                return de7Var;
            }
            try {
                de7 de7Var2 = (de7) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (de7Var2 == null || de7Var2.isRemoving()) {
                    de7Var2 = new de7();
                    activity.getFragmentManager().beginTransaction().add(de7Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(de7Var2));
                return de7Var2;
            } catch (ClassCastException e) {
                cn1.g("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        r12 r12Var = (r12) activity;
        WeakHashMap weakHashMap2 = cx7.b;
        l22 supportFragmentManager = r12Var.getSupportFragmentManager();
        WeakHashMap weakHashMap3 = cx7.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(r12Var);
        if (weakReference2 != null && (cx7Var = (cx7) weakReference2.get()) != null) {
            return cx7Var;
        }
        try {
            cx7 cx7Var2 = (cx7) supportFragmentManager.A("SLifecycleFragmentImpl");
            if (cx7Var2 == null || cx7Var2.isRemoving()) {
                cx7Var2 = new cx7();
                xs xsVar = new xs(supportFragmentManager);
                xsVar.e(0, cx7Var2, "SLifecycleFragmentImpl");
                xsVar.d(true);
            }
            weakHashMap3.put(r12Var, new WeakReference(cx7Var2));
            return cx7Var2;
        } catch (ClassCastException e2) {
            cn1.g("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity c = this.mLifecycleFragment.c();
        vy8.h(c);
        return c;
    }

    public abstract void onStop();

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public static ou2 getFragment(Activity activity) {
        return getFragment(new ju2(activity));
    }

    public static ou2 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
