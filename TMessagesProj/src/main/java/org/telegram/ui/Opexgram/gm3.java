package org.telegram.ui.Opexgram;
import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

public final class gm3 extends FrameLayout implements lv0 {
    public final CollapsibleActionView a;

    /* JADX WARN: Multi-variable type inference failed */
    public gm3(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // lv0
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override // lv0
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
