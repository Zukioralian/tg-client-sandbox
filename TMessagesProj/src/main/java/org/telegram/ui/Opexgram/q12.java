package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.Window;

public final class q12 extends a22 implements l54, y54, t54, u54, ww6, g54, n6, yj5, p22, bm3 {
    public final /* synthetic */ r12 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q12(r12 r12Var) {
        super(r12Var);
        this.e = r12Var;
    }

    @Override // p22
    public final void a(m12 m12Var) {
        this.e.onAttachFragment(m12Var);
    }

    @Override // bm3
    public final void addMenuProvider(um3 um3Var) {
        this.e.addMenuProvider(um3Var);
    }

    @Override // l54
    public final void addOnConfigurationChangedListener(n01 n01Var) {
        this.e.addOnConfigurationChangedListener(n01Var);
    }

    @Override // t54
    public final void addOnMultiWindowModeChangedListener(n01 n01Var) {
        this.e.addOnMultiWindowModeChangedListener(n01Var);
    }

    @Override // u54
    public final void addOnPictureInPictureModeChangedListener(n01 n01Var) {
        this.e.addOnPictureInPictureModeChangedListener(n01Var);
    }

    @Override // y54
    public final void addOnTrimMemoryListener(n01 n01Var) {
        this.e.addOnTrimMemoryListener(n01Var);
    }

    @Override // t12
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // t12
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // n6
    public final m6 getActivityResultRegistry() {
        return this.e.getActivityResultRegistry();
    }

    @Override // qu2
    public final iu2 getLifecycle() {
        return this.e.mFragmentLifecycleRegistry;
    }

    @Override // g54
    public final f54 getOnBackPressedDispatcher() {
        return this.e.getOnBackPressedDispatcher();
    }

    @Override // yj5
    public final wj5 getSavedStateRegistry() {
        return this.e.getSavedStateRegistry();
    }

    @Override // ww6
    public final vw6 getViewModelStore() {
        return this.e.getViewModelStore();
    }

    @Override // bm3
    public final void removeMenuProvider(um3 um3Var) {
        this.e.removeMenuProvider(um3Var);
    }

    @Override // l54
    public final void removeOnConfigurationChangedListener(n01 n01Var) {
        this.e.removeOnConfigurationChangedListener(n01Var);
    }

    @Override // t54
    public final void removeOnMultiWindowModeChangedListener(n01 n01Var) {
        this.e.removeOnMultiWindowModeChangedListener(n01Var);
    }

    @Override // u54
    public final void removeOnPictureInPictureModeChangedListener(n01 n01Var) {
        this.e.removeOnPictureInPictureModeChangedListener(n01Var);
    }

    @Override // y54
    public final void removeOnTrimMemoryListener(n01 n01Var) {
        this.e.removeOnTrimMemoryListener(n01Var);
    }
}
