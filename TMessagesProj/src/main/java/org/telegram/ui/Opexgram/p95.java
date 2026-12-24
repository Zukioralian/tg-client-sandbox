package org.telegram.ui.Opexgram;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

public interface p95 extends RecyclerView.OnItemTouchListener {
    boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);

    void onRequestDisallowInterceptTouchEvent(boolean z);

    void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);
}
