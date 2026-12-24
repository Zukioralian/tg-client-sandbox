package org.telegram.ui.Opexgram;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public interface n95 extends RecyclerView.OnChildAttachStateChangeListener {
    void onChildViewAttachedToWindow(View view);

    void onChildViewDetachedFromWindow(View view);
}
