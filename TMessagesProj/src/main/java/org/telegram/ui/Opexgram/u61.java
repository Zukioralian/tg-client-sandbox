package org.telegram.ui.Opexgram;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;

public abstract class u61 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public s61 e;
    public t61 f;
    public v61 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                s61 s61Var = this.e;
                if (s61Var != null) {
                    cursor2.unregisterContentObserver(s61Var);
                }
                t61 t61Var = this.f;
                if (t61Var != null) {
                    cursor2.unregisterDataSetObserver(t61Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                s61 s61Var2 = this.e;
                if (s61Var2 != null) {
                    cursor.registerContentObserver(s61Var2);
                }
                t61 t61Var2 = this.f;
                if (t61Var2 != null) {
                    cursor.registerDataSetObserver(t61Var2);
                }
                this.d = cursor.getColumnIndexOrThrow("_id");
                this.a = true;
                notifyDataSetChanged();
            } else {
                this.d = -1;
                this.a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.a) {
            return null;
        }
        this.c.moveToPosition(i);
        if (view == null) {
            ab6 ab6Var = (ab6) this;
            view = ab6Var.p.inflate(ab6Var.n, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        v61 v61Var = this.h;
        if (v61Var != null) {
            return v61Var;
        }
        v61 v61Var2 = new v61();
        v61Var2.a = this;
        this.h = v61Var2;
        return v61Var2;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null && cursor.moveToPosition(i)) {
            return this.c.getLong(this.d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.a) {
            le6.f("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            le6.f(rq5.o(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            ab6 ab6Var = (ab6) this;
            view = ab6Var.p.inflate(ab6Var.l, viewGroup, false);
            view.setTag(new za6(view));
            ((ImageView) view.findViewById(2131296422)).setImageResource(ab6Var.w);
        }
        a(view, this.c);
        return view;
    }
}
