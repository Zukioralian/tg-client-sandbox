package org.telegram.ui.Opexgram;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;


import androidx.recyclerview.widget.RecyclerView;
public final class dg3 extends RecyclerView.ViewHolder {
    public final View a;
    public final ImageView b;
    public final ProgressBar c;
    public final TextView d;
    public final /* synthetic */ eg3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg3(eg3 eg3Var, View view) {
        super(view);
        this.e = eg3Var;
        this.a = view;
        this.b = (ImageView) view.findViewById(2131296570);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296572);
        this.c = progressBar;
        this.d = (TextView) view.findViewById(2131296571);
        pv8.i(eg3Var.h.h, progressBar);
    }
}
