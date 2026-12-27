package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.FilterTabsView;

public final class hg4 extends FilterTabsView {
    public hg4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, resourcesProvider);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
