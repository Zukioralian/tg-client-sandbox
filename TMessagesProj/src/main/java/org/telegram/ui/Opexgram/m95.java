package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

public class m95 extends ViewGroup.MarginLayoutParams {
    public ViewHolder a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public m95(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        ViewHolder qVar = this.a;
        if (qVar == null) {
            return -1;
        }
        return qVar.getAdapterPosition();
    }

    public final int b() {
        ViewHolder qVar = this.a;
        if (qVar == null) {
            return -1;
        }
        return qVar.getLayoutPosition();
    }

    public m95(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public m95(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public m95(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public m95(m95 m95Var) {
        super((ViewGroup.LayoutParams) m95Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
