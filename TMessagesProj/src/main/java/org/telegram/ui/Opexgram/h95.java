package org.telegram.ui.Opexgram;
import android.view.View;


import androidx.recyclerview.widget.RecyclerView;
public class h95 {
    public int bottom;
    public int left;
    public int right;
    public int top;

    public h95 setFrom(RecyclerView.ViewHolder qVar, int i) {
        View view = qVar.itemView;
        this.left = view.getLeft();
        this.top = view.getTop();
        this.right = view.getRight();
        this.bottom = view.getBottom();
        return this;
    }

    public h95 setFrom(RecyclerView.ViewHolder qVar) {
        return setFrom(qVar, 0);
    }
}
