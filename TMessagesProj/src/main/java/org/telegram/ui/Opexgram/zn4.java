package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.SeekBarView;

public final class zn4 extends SeekBarView {
    public final /* synthetic */ do4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn4(do4 do4Var, Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, resourcesProvider);
        this.a = do4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.a.v = true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
