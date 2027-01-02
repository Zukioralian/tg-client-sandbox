package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

public final class x95 extends j3 {
    public final RecyclerView a;
    public final ax6 b = new ax6(this);

    public x95(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public final boolean a() {
        RecyclerView recyclerView = this.a;
        return recyclerView.hasPendingAdapterUpdates() || recyclerView.mState.isPreLayout();
    }

    @Override // j3
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || a()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // j3
    public final void onInitializeAccessibilityNodeInfo(View view, n3 n3Var) {
        super.onInitializeAccessibilityNodeInfo(view, n3Var);
        if (a()) {
            return;
        }
        RecyclerView recyclerView = this.a;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityNodeInfo(androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(n3Var.a));
        }
    }

    @Override // j3
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        if (a()) {
            return false;
        }
        RecyclerView recyclerView = this.a;
        if (recyclerView.getLayoutManager() != null) {
            return recyclerView.getLayoutManager().performAccessibilityAction(i, bundle);
        }
        return false;
    }
}
