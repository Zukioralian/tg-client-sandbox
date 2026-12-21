package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;

public final class ks1 extends q3 {
    public final /* synthetic */ ls1 b;

    public ks1(ls1 ls1Var) {
        this.b = ls1Var;
    }

    @Override // q3
    public final n3 a(int i) {
        return new n3(AccessibilityNodeInfo.obtain(this.b.obtainAccessibilityNodeInfo(i).a));
    }

    @Override // q3
    public final n3 b(int i) {
        ls1 ls1Var = this.b;
        int i2 = i == 2 ? ls1Var.mAccessibilityFocusedVirtualViewId : ls1Var.mKeyboardFocusedVirtualViewId;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return a(i2);
    }

    @Override // q3
    public final boolean c(int i, int i2, Bundle bundle) {
        return this.b.performAction(i, i2, bundle);
    }
}
