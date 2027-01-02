package org.telegram.ui.Opexgram;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class fy0 extends ey0 implements ww6, ae2, yj5, g54, n6, l54, y54, t54, u54, bm3 {
    private final m6 mActivityResultRegistry;
    private int mContentLayoutId;
    private uw6 mDefaultFactory;
    private boolean mDispatchingOnMultiWindowModeChanged;
    private boolean mDispatchingOnPictureInPictureModeChanged;
    private final AtomicInteger mNextLocalRequestCode;
    private final f54 mOnBackPressedDispatcher;
    private final CopyOnWriteArrayList<n01> mOnConfigurationChangedListeners;
    private final CopyOnWriteArrayList<n01> mOnMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<n01> mOnNewIntentListeners;
    private final CopyOnWriteArrayList<n01> mOnPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<n01> mOnTrimMemoryListeners;
    final xj5 mSavedStateRegistryController;
    private vw6 mViewModelStore;
    final g21 mContextAwareHelper = new g21();
    private final cm3 mMenuHostHelper = new cm3(new uh0(this, (byte) 24));
    private final su2 mLifecycleRegistry = new su2(this);

    public fy0() {
        xj5 xj5Var = new xj5(this);
        this.mSavedStateRegistryController = xj5Var;
        this.mOnBackPressedDispatcher = new f54(new cn2((Object) this, (byte) 2));
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new ay0(this);
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList<>();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        if (getLifecycle() == null) {
            le6.f("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        getLifecycle().a(new by0(this, (byte) 1));
        getLifecycle().a(new by0(this, (byte) 0));
        getLifecycle().a(new by0(this, (byte) 2));
        xj5Var.a();
        em7.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            iu2 lifecycle = getLifecycle();
            by0 by0Var = new by0();
            by0Var.b = this;
            lifecycle.a(by0Var);
        }
        getSavedStateRegistry().c("android:support:activity-result", new n12(this, (byte) 1));
        addOnContextAvailableListener(new p12(this, (byte) 1));
    }

    public final void a() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(2131296730, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(2131296733, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(2131296732, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(2131296731, this);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a();
        super.addContentView(view, layoutParams);
    }

    @Override // bm3
    public void addMenuProvider(um3 um3Var) {
        cm3 cm3Var = this.mMenuHostHelper;
        cm3Var.b.add(um3Var);
        cm3Var.a.run();
    }

    @Override // l54
    public final void addOnConfigurationChangedListener(n01 n01Var) {
        this.mOnConfigurationChangedListeners.add(n01Var);
    }

    public final void addOnContextAvailableListener(o54 o54Var) {
        g21 g21Var = this.mContextAwareHelper;
        if (g21Var.b != null) {
            o54Var.a(g21Var.b);
        }
        g21Var.a.add(o54Var);
    }

    @Override // t54
    public final void addOnMultiWindowModeChangedListener(n01 n01Var) {
        this.mOnMultiWindowModeChangedListeners.add(n01Var);
    }

    public final void addOnNewIntentListener(n01 n01Var) {
        this.mOnNewIntentListeners.add(n01Var);
    }

    @Override // u54
    public final void addOnPictureInPictureModeChangedListener(n01 n01Var) {
        this.mOnPictureInPictureModeChangedListeners.add(n01Var);
    }

    @Override // y54
    public final void addOnTrimMemoryListener(n01 n01Var) {
        this.mOnTrimMemoryListeners.add(n01Var);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        m6 m6Var = this.mActivityResultRegistry;
        m6Var.getClass();
        HashMap hashMap = m6Var.c;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(m6Var.e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) m6Var.h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", m6Var.a);
        return bundle;
    }

    public final void c() {
        Bundle a = getSavedStateRegistry().a("android:support:activity-result");
        if (a != null) {
            m6 m6Var = this.mActivityResultRegistry;
            HashMap hashMap = m6Var.c;
            HashMap hashMap2 = m6Var.b;
            Bundle bundle = m6Var.h;
            ArrayList<Integer> integerArrayList = a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            m6Var.e = a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            m6Var.a = (Random) a.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
            bundle.putAll(a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
            for (int i = 0; i < stringArrayList.size(); i++) {
                String str = stringArrayList.get(i);
                if (hashMap.containsKey(str)) {
                    Integer num = (Integer) hashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        hashMap2.remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i);
                num2.intValue();
                String str2 = stringArrayList.get(i);
                hashMap2.put(num2, str2);
                m6Var.c.put(str2, num2);
            }
        }
    }

    public void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            dy0 dy0Var = (dy0) getLastNonConfigurationInstance();
            if (dy0Var != null) {
                this.mViewModelStore = dy0Var.b;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new vw6();
            }
        }
    }

    @Override // n6
    public final m6 getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    @Override // ae2
    public w41 getDefaultViewModelCreationExtras() {
        yx3 yx3Var = new yx3();
        Application application = getApplication();
        LinkedHashMap linkedHashMap = yx3Var.a;
        if (application != null) {
            linkedHashMap.put(tw6.E, getApplication());
        }
        linkedHashMap.put(em7.a, this);
        linkedHashMap.put(em7.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(em7.c, getIntent().getExtras());
        }
        return yx3Var;
    }

    @Override // ae2
    public uw6 getDefaultViewModelProviderFactory() {
        uw6 uw6Var = this.mDefaultFactory;
        if (uw6Var == null) {
            uw6Var = new zj5(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.mDefaultFactory = uw6Var;
        }
        return uw6Var;
    }

    @Override // qu2
    public iu2 getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // g54
    public final f54 getOnBackPressedDispatcher() {
        return this.mOnBackPressedDispatcher;
    }

    @Override // yj5
    public final wj5 getSavedStateRegistry() {
        return this.mSavedStateRegistryController.b;
    }

    @Override // ww6
    public vw6 getViewModelStore() {
        if (getApplication() != null) {
            ensureViewModelStore();
            return this.mViewModelStore;
        }
        le6.f("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.mActivityResultRegistry.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.mOnBackPressedDispatcher.a();
    }

    void onBackPressedFromRunnable() {
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<n01> it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // ey0, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.b(bundle);
        g21 g21Var = this.mContextAwareHelper;
        g21Var.b = this;
        Iterator it = g21Var.a.iterator();
        while (it.hasNext()) {
            ((o54) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = uc5.b;
        sc5.b(this);
        if (o40.a()) {
            f54 f54Var = this.mOnBackPressedDispatcher;
            f54Var.e = cy0.a(this);
            f54Var.b();
        }
        int i2 = this.mContentLayoutId;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        cm3 cm3Var = this.mMenuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = cm3Var.b.iterator();
        while (it.hasNext()) {
            ((f22) ((um3) it.next())).a.j(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.mMenuHostHelper.a(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.mDispatchingOnMultiWindowModeChanged = false;
            Iterator<n01> it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                n01 next = it.next();
                configuration.getClass();
                next.accept(new qx3(z));
            }
        } catch (Throwable th) {
            this.mDispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator<n01> it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Iterator it = this.mMenuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((f22) ((um3) it.next())).a.p(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.mDispatchingOnPictureInPictureModeChanged = false;
            Iterator<n01> it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                n01 next = it.next();
                configuration.getClass();
                next.accept(new lw4(z));
            }
        } catch (Throwable th) {
            this.mDispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = this.mMenuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((f22) ((um3) it.next())).a.s(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.mActivityResultRegistry.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        dy0 dy0Var;
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        vw6 vw6Var = this.mViewModelStore;
        if (vw6Var == null && (dy0Var = (dy0) getLastNonConfigurationInstance()) != null) {
            vw6Var = dy0Var.b;
        }
        if (vw6Var == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        dy0 dy0Var2 = new dy0();
        dy0Var2.a = onRetainCustomNonConfigurationInstance;
        dy0Var2.b = vw6Var;
        return dy0Var2;
    }

    @Override // ey0, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        iu2 lifecycle = getLifecycle();
        if (lifecycle instanceof su2) {
            su2 su2Var = (su2) lifecycle;
            su2Var.d("setCurrentState");
            su2Var.f(hu2.c);
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.c(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator<n01> it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i));
        }
    }

    public final <I, O> h6 registerForActivityResult(f6 f6Var, m6 m6Var, e6 e6Var) {
        String str = "activity_rq#" + this.mNextLocalRequestCode.getAndIncrement();
        HashMap hashMap = m6Var.d;
        iu2 lifecycle = getLifecycle();
        if (((su2) lifecycle).b.compareTo(hu2.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            hu2 hu2Var = ((su2) lifecycle).b;
            sb.append(" is attempting to register while current state is ");
            sb.append(hu2Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        m6Var.d(str);
        l6 l6Var = (l6) hashMap.get(str);
        if (l6Var == null) {
            l6Var = new l6(lifecycle);
        }
        i6 i6Var = new i6(m6Var, str, e6Var, f6Var);
        l6Var.a.a(i6Var);
        l6Var.b.add(i6Var);
        hashMap.put(str, l6Var);
        return new j6(m6Var, str, f6Var, (byte) 0);
    }

    @Override // bm3
    public void removeMenuProvider(um3 um3Var) {
        cm3 cm3Var = this.mMenuHostHelper;
        cm3Var.b.remove(um3Var);
        if (cm3Var.c.remove(um3Var) == null) {
            cm3Var.a.run();
        } else {
            be4.c();
        }
    }

    @Override // l54
    public final void removeOnConfigurationChangedListener(n01 n01Var) {
        this.mOnConfigurationChangedListeners.remove(n01Var);
    }

    @Override // t54
    public final void removeOnMultiWindowModeChangedListener(n01 n01Var) {
        this.mOnMultiWindowModeChangedListeners.remove(n01Var);
    }

    @Override // u54
    public final void removeOnPictureInPictureModeChangedListener(n01 n01Var) {
        this.mOnPictureInPictureModeChangedListeners.remove(n01Var);
    }

    @Override // y54
    public final void removeOnTrimMemoryListener(n01 n01Var) {
        this.mOnTrimMemoryListeners.remove(n01Var);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (q29.b()) {
                q29.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        a();
        super.setContentView(i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        try {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        try {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        a();
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a();
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.mDispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<n01> it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new qx3(z));
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.mDispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<n01> it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new lw4(z));
        }
    }

    public final <I, O> h6 registerForActivityResult(f6 f6Var, e6 e6Var) {
        return registerForActivityResult(f6Var, this.mActivityResultRegistry, e6Var);
    }
}
