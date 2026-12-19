package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewParent;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.SeekBarView;

public final class yl4 extends SeekBarView {
    public final gm4 a;

    public yl4(gm4 gm4Var, Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, resourcesProvider);
        this.a = gm4Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ViewParent parent = getParent();
            parent.requestDisallowInterceptTouchEvent(true);
            this.a.y = true;
            if (this.a.z != null) {
                this.a.z.cancel();
                this.a.z = null;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
