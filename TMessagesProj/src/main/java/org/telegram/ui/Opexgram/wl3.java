package org.telegram.ui.Opexgram;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

public final class wl3 extends BaseAdapter {
    public final zl3 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public wl3(zl3 zl3Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = zl3Var;
        this.f = i;
        a();
    }

    public final void a() {
        zl3 zl3Var = this.a;
        em3 em3Var = zl3Var.v;
        if (em3Var != null) {
            zl3Var.i();
            ArrayList arrayList = zl3Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((em3) arrayList.get(i)) == em3Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final em3 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        zl3 zl3Var = this.a;
        if (z) {
            zl3Var.i();
            l = zl3Var.j;
        } else {
            l = zl3Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (em3) l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        zl3 zl3Var = this.a;
        if (z) {
            zl3Var.i();
            l = zl3Var.j;
        } else {
            l = zl3Var.l();
        }
        return this.b < 0 ? l.size() : l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        vm3 vm3Var = (vm3) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        vm3Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
