package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Cells.GraySectionCell;

public final class w73 extends RecyclerView.ItemDecoration implements RecyclerView.OnChildAttachStateChangeListener {
    @Override
    public final void onChildViewAttachedToWindow(View view) {
        if (view instanceof GraySectionCell) {
            y73.d((GraySectionCell) view, null);
        }
    }

    @Override
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State v95Var) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt.getAlpha() < 1.0f && childAt.getVisibility() == 0 && y73.c(childAt)) {
                recyclerView.postInvalidateOnAnimation();
                return;
            }
        }
    }

    @Override
    public final void onChildViewDetachedFromWindow(View view) {
    }
}
