package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public abstract class i95 extends RecyclerView.ItemDecoration {
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, v95 v95Var) {
        getItemOffsets(rect, ((m95) view.getLayoutParams()).b(), recyclerView);
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, v95 v95Var) {
        onDraw(canvas, recyclerView);
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, v95 v95Var) {
        onDrawOver(canvas, recyclerView);
    }

    @Deprecated
    public void onDraw(Canvas canvas, RecyclerView recyclerView) {
    }

    @Deprecated
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
    }

    @Deprecated
    public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
        rect.set(0, 0, 0, 0);
    }
}
