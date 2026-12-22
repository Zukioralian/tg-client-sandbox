package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public abstract class r12 extends fy0 {
    boolean mCreated;
    boolean mResumed;
    final z12 mFragments = new z12(new q12(this));
    final su2 mFragmentLifecycleRegistry = new su2(this);
    boolean mStopped = true;

    public r12() {
        getSavedStateRegistry().c("android:support:lifecycle", new n12(this, (byte) 0));
        final byte b = 0;
        addOnConfigurationChangedListener(new n01(this) { // from class: o12
            public final /* synthetic */ r12 b;

            {
                this.b = this;
            }

            @Override // n01
            public final void accept(Object obj) {
                byte b2 = b;
                r12 r12Var = this.b;
                switch (b2) {
                    case 0:
                        r12Var.mFragments.a();
                        break;
                    default:
                        r12Var.mFragments.a();
                        break;
                }
            }
        });
        final byte b2 = 1;
        addOnNewIntentListener(new n01(this) { // from class: o12
            public final /* synthetic */ r12 b;

            {
                this.b = this;
            }

            @Override // n01
            public final void accept(Object obj) {
                byte b22 = b2;
                r12 r12Var = this.b;
                switch (b22) {
                    case 0:
                        r12Var.mFragments.a();
                        break;
                    default:
                        r12Var.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new p12(this, (byte) 0));
    }

    public static boolean d(l22 l22Var) {
        boolean z = false;
        for (Object __obj1 : l22Var.c.r()) {
            m12 m12Var = (m12) __obj1;
            if (m12Var != null) {
                if (m12Var.getHost() != null) {
                    z |= d(m12Var.getChildFragmentManager());
                }
                f32 f32Var = m12Var.mViewLifecycleOwner;
                hu2 hu2Var = hu2.c;
                hu2 hu2Var2 = hu2.d;
                if (f32Var != null) {
                    f32Var.b();
                    if (f32Var.d.b.compareTo(hu2Var2) >= 0) {
                        su2 su2Var = m12Var.mViewLifecycleOwner.d;
                        su2Var.d("setCurrentState");
                        su2Var.f(hu2Var);
                        z = true;
                    }
                }
                if (m12Var.mLifecycleRegistry.b.compareTo(hu2Var2) >= 0) {
                    su2 su2Var2 = m12Var.mLifecycleRegistry;
                    su2Var2.d("setCurrentState");
                    su2Var2.f(hu2Var);
                    z = true;
                }
            }
        }
        return z;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.a.d.f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                new xy2(this, getViewModelStore()).a(str2, printWriter);
            }
            this.mFragments.a.d.u(str, fileDescriptor, printWriter, strArr);
        }
    }

    public l22 getSupportFragmentManager() {
        return this.mFragments.a.d;
    }

    @Deprecated
    public uy2 getSupportLoaderManager() {
        return new xy2(this, getViewModelStore());
    }

    public void markFragmentsCreated() {
        while (d(getSupportFragmentManager())) {
        }
    }

    @Override // fy0, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i, i2, intent);
    }

    @Override // fy0, ey0, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.e(gu2.ON_CREATE);
        m22 m22Var = this.mFragments.a.d;
        m22Var.E = false;
        m22Var.F = false;
        m22Var.L.g = false;
        m22Var.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.a.d.k();
        this.mFragmentLifecycleRegistry.e(gu2.ON_DESTROY);
    }

    @Override // fy0, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.mFragments.a.d.i(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.a.d.t(5);
        this.mFragmentLifecycleRegistry.e(gu2.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // fy0, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.a.d.x(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.e(gu2.ON_RESUME);
        m22 m22Var = this.mFragments.a.d;
        m22Var.E = false;
        m22Var.F = false;
        m22Var.L.g = false;
        m22Var.t(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            m22 m22Var = this.mFragments.a.d;
            m22Var.E = false;
            m22Var.F = false;
            m22Var.L.g = false;
            m22Var.t(4);
        }
        this.mFragments.a.d.x(true);
        this.mFragmentLifecycleRegistry.e(gu2.ON_START);
        m22 m22Var2 = this.mFragments.a.d;
        m22Var2.E = false;
        m22Var2.F = false;
        m22Var2.L.g = false;
        m22Var2.t(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        m22 m22Var = this.mFragments.a.d;
        m22Var.F = true;
        m22Var.L.g = true;
        m22Var.t(4);
        this.mFragmentLifecycleRegistry.e(gu2.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Deprecated
    public void onAttachFragment(m12 m12Var) {
    }

    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }
}
