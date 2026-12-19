package org.telegram.ui.Opexgram;
import android.view.MotionEvent;
import org.telegram.ui.Components.FilterTabsView;

public final class hg4 extends FilterTabsView {
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super/*android.widget.FrameLayout*/.onInterceptTouchEvent(motionEvent);
    }
}
