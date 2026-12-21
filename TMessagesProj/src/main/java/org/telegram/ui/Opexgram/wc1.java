package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.RecyclerView;

public final class wc1 {
    public RecyclerView.ViewHolder a;
    public RecyclerView.ViewHolder b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public wc1(RecyclerView.ViewHolder qVar, RecyclerView.ViewHolder qVar2, int i, int i2, int i3, int i4) {
        this.a = qVar;
        this.b = qVar2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public final String toString() {
        return "ChangeInfo{oldHolder=" + this.a + ", newHolder=" + this.b + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
    }
}
