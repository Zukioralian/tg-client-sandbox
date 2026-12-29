package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;

public final class ax6 extends j3 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public ax6(x95 x95Var) {
        this.b = x95Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:

        if (r1.getCount() <= 1) goto L10;
     */
    @Override // j3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        boolean z;
        jq4 jq4Var;
        switch (this.a) {
            case 0:
                hx6 hx6Var = (hx6) this.b;
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setClassName(hx6.class.getName());
                jq4 jq4Var2 = hx6Var.mAdapter;
                if (jq4Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (jq4Var = hx6Var.mAdapter) != null) {
                    accessibilityEvent.setItemCount(jq4Var.getCount());
                    accessibilityEvent.setFromIndex(hx6Var.mCurItem);
                    accessibilityEvent.setToIndex(hx6Var.mCurItem);
                    break;
                }
                break;
            default:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }

    @Override // j3
    public final void onInitializeAccessibilityNodeInfo(View view, n3 n3Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, n3Var);
                n3Var.i(hx6.class.getName());
                hx6 hx6Var = (hx6) obj;
                jq4 jq4Var = hx6Var.mAdapter;
                n3Var.a.setScrollable(jq4Var != null && jq4Var.getCount() > 1);
                if (hx6Var.canScrollHorizontally(1)) {
                    n3Var.a(4096);
                }
                if (hx6Var.canScrollHorizontally(-1)) {
                    n3Var.a(8192);
                    break;
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, n3Var);
                x95 x95Var = (x95) obj;
                boolean a = x95Var.a();
                RecyclerView recyclerView = x95Var.a;
                if (!a && recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(
                            recyclerView.mRecycler, recyclerView.mState, view,
                            AccessibilityNodeInfoCompat.wrap(n3Var.a));
                    break;
                }
                break;
        }
    }

    @Override // j3
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hx6 hx6Var = (hx6) obj;
                if (!super.performAccessibilityAction(view, i, bundle)) {
                    if (i != 4096) {
                        if (i != 8192 || !hx6Var.canScrollHorizontally(-1)) {
                            return false;
                        }
                        hx6Var.setCurrentItem(hx6Var.mCurItem - 1);
                    } else {
                        if (!hx6Var.canScrollHorizontally(1)) {
                            return false;
                        }
                        hx6Var.setCurrentItem(hx6Var.mCurItem + 1);
                    }
                }
                return true;
            default:
                x95 x95Var = (x95) obj;
                if (super.performAccessibilityAction(view, i, bundle)) {
                    return true;
                }
                if (x95Var.a() || x95Var.a.getLayoutManager() == null) {
                    return false;
                }
                return x95Var.a.getLayoutManager().performAccessibilityActionForItem(
                        x95Var.a.mRecycler, x95Var.a.mState, view, i, bundle);
        }
    }

    public ax6(hx6 hx6Var) {
        this.b = hx6Var;
    }
}
