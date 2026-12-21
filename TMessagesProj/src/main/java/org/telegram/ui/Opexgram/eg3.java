package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;

public final class eg3 extends RecyclerView.Adapter {
    public final ArrayList a = new ArrayList();
    public final LayoutInflater b;
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final Drawable f;
    public final /* synthetic */ fg3 h;

    public eg3(fg3 fg3Var) {
        this.h = fg3Var;
        Context context = fg3Var.h;
        this.b = LayoutInflater.from(context);
        this.c = pv8.d(context, 2130968868);
        this.d = pv8.d(context, 2130968877);
        this.e = pv8.d(context, 2130968874);
        this.f = pv8.d(context, 2130968873);
        a();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        fg3 fg3Var = this.h;
        arrayList.add(new bg3(fg3Var.h.getString(2131689637)));
        ArrayList arrayList2 = fg3Var.n;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new bg3((ch3) obj));
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.i
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.i
    public final int getItemViewType(int i) {
        return ((bg3) this.a.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:

        if (r1 != null) goto L25;
     */
    @Override // androidx.recyclerview.widget.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(RecyclerView.ViewHolder qVar, int i) {
        Drawable createFromStream;
        int itemViewType = getItemViewType(i);
        bg3 bg3Var = (bg3) this.a.get(i);
        if (itemViewType == 1) {
            ag3 ag3Var = (ag3) qVar;
            ag3Var.getClass();
            ag3Var.a.setText(bg3Var.a.toString());
            return;
        }
        if (itemViewType != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        dg3 dg3Var = (dg3) qVar;
        dg3Var.getClass();
        ch3 ch3Var = (ch3) bg3Var.a;
        View view = dg3Var.a;
        view.setVisibility(0);
        dg3Var.c.setVisibility(4);
        view.setOnClickListener(new cg3(dg3Var, ch3Var));
        dg3Var.d.setText(ch3Var.d);
        ImageView imageView = dg3Var.b;
        eg3 eg3Var = dg3Var.e;
        Uri uri = ch3Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(eg3Var.h.h.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = ch3Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? ch3Var.e() ? eg3Var.f : eg3Var.c : eg3Var.e : eg3Var.d;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // androidx.recyclerview.widget.i
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.b;
        if (i != 1) {
            if (i == 2) {
                return new dg3(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            le6.d();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ag3 ag3Var = new ag3(inflate);
        ag3Var.a = (TextView) inflate.findViewById(2131296568);
        return ag3Var;
    }
}
