package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.RecyclerView;

public abstract class c95 extends RecyclerView.AdapterDataObserver {
    public abstract void onChanged();

    public void onItemRangeChanged(int i, int i2, Object obj) {
        onItemRangeChanged(i, i2);
    }

    public abstract void onItemRangeInserted(int i, int i2);

    public abstract void onItemRangeRemoved(int i, int i2);

    public void onItemRangeChanged(int i, int i2) {
    }

    public void onItemRangeMoved(int i, int i2, int i3) {
    }
}
