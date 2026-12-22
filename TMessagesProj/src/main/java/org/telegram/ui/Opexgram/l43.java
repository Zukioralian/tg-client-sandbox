package org.telegram.ui.Opexgram;
import org.telegram.ui.Components.Bulletin;

public final class l43 implements Bulletin.Delegate {
    public final /* synthetic */ m43 a;

    public l43(m43 m43Var) {
        this.a = m43Var;
    }

    @Override // org.telegram.ui.Components.Bulletin.Delegate
    public final boolean allowLayoutChanges() {
        return true;
    }

    @Override // org.telegram.ui.Components.Bulletin.Delegate
    public final boolean bottomOffsetAnimated() {
        return true;
    }

    @Override // org.telegram.ui.Components.Bulletin.Delegate
    public final boolean clipWithGradient(int i) {
        return false;
    }

    @Override // org.telegram.ui.Components.Bulletin.Delegate
    public final int getBottomOffset(int i) {
        m43 m43Var = this.a;
        return Math.max(0, m43Var.getMeasuredHeight() - Math.min(m43Var.y, m43Var.getMeasuredHeight()));
    }

    @Override // org.telegram.ui.Components.Bulletin.Delegate
    public final int getTopOffset(int i) {
        return 0;
    }

    @Override // org.telegram.ui.Components.Bulletin.Delegate
    public final void onBottomOffsetChange(float f) {
    }

    @Override // org.telegram.ui.Components.Bulletin.Delegate
    public final void onHide(Bulletin bulletin) {
    }

    @Override // org.telegram.ui.Components.Bulletin.Delegate
    public final void onShow(Bulletin bulletin) {
    }
}
