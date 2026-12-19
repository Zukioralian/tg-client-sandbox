package org.telegram.ui.Opexgram;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.LinkedHashMap;

public final class f32 implements ae2, yj5, ww6 {
    public final m12 a;
    public final vw6 b;
    public uw6 c;
    public su2 d = null;
    public xj5 e = null;

    public f32(m12 m12Var, vw6 vw6Var) {
        this.a = m12Var;
        this.b = vw6Var;
    }

    public final void a(gu2 gu2Var) {
        this.d.e(gu2Var);
    }

    public final void b() {
        if (this.d == null) {
            this.d = new su2(this);
            xj5 xj5Var = new xj5(this);
            this.e = xj5Var;
            xj5Var.a();
        }
    }

    @Override // ae2
    public final w41 getDefaultViewModelCreationExtras() {
        Application application;
        m12 m12Var = this.a;
        Context applicationContext = m12Var.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        yx3 yx3Var = new yx3();
        LinkedHashMap linkedHashMap = yx3Var.a;
        if (application != null) {
            linkedHashMap.put(tw6.E, application);
        }
        linkedHashMap.put(em7.a, m12Var);
        linkedHashMap.put(em7.b, this);
        if (m12Var.getArguments() != null) {
            linkedHashMap.put(em7.c, m12Var.getArguments());
        }
        return yx3Var;
    }

    @Override // ae2
    public final uw6 getDefaultViewModelProviderFactory() {
        Application application;
        m12 m12Var = this.a;
        uw6 defaultViewModelProviderFactory = m12Var.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(m12Var.mDefaultFactory)) {
            this.c = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        uw6 uw6Var = this.c;
        if (uw6Var != null) {
            return uw6Var;
        }
        Context applicationContext = m12Var.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        zj5 zj5Var = new zj5(application, m12Var, m12Var.getArguments());
        this.c = zj5Var;
        return zj5Var;
    }

    @Override // qu2
    public final iu2 getLifecycle() {
        b();
        return this.d;
    }

    @Override // yj5
    public final wj5 getSavedStateRegistry() {
        b();
        return this.e.b;
    }

    @Override // ww6
    public final vw6 getViewModelStore() {
        b();
        return this.b;
    }
}
