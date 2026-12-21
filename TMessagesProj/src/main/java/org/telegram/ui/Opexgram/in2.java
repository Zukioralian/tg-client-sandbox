package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.RecyclerView;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

public final class in2 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ mn2 b;

    public in2(mn2 mn2Var) {
        this.b = mn2Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        mn2 mn2Var;
        View findChildView;
        RecyclerView.ViewHolder childViewHolder;
        if (!this.a || (findChildView = (mn2Var = this.b).findChildView(motionEvent)) == null || (childViewHolder = mn2Var.mRecyclerView.getChildViewHolder(findChildView)) == null || !mn2Var.mCallback.hasDragFlag(mn2Var.mRecyclerView, childViewHolder)) {
            return;
        }
        int pointerId = motionEvent.getPointerId(0);
        int i = mn2Var.mActivePointerId;
        if (pointerId == i) {
            int findPointerIndex = motionEvent.findPointerIndex(i);
            float x = motionEvent.getX(findPointerIndex);
            float y = motionEvent.getY(findPointerIndex);
            mn2Var.mInitialTouchX = x;
            mn2Var.mInitialTouchY = y;
            mn2Var.mDy = 0.0f;
            mn2Var.mDx = 0.0f;
            if (mn2Var.mCallback.isLongPressDragEnabled()) {
                mn2Var.select(childViewHolder, 2);
            }
        }
    }
}
