package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

public final class uw2 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ vw2 b;

    public uw2(vw2 vw2Var) {
        this.b = vw2Var;
        a();
    }

    public final void a() {
        zl3 zl3Var = this.b.c;
        em3 em3Var = zl3Var.v;
        if (em3Var != null) {
            zl3Var.i();
            ArrayList arrayList = zl3Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((em3) arrayList.get(i)) == em3Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final em3 getItem(int i) {
        zl3 zl3Var = this.b.c;
        zl3Var.i();
        ArrayList arrayList = zl3Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (em3) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        zl3 zl3Var = this.b.c;
        zl3Var.i();
        int size = zl3Var.j.size();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.b.inflate(2131492880, viewGroup, false);
        }
        ((vm3) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
