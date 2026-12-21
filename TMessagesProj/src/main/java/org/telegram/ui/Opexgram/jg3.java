package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.og3;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

public final class jg3 extends RecyclerView.ViewHolder {
    public final View a;
    public final ImageView b;
    public final ProgressBar c;
    public final TextView d;
    public final float e;
    public ch3 f;
    public final /* synthetic */ og3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg3(og3 og3Var, View view) {
        super(view);
        this.g = og3Var;
        this.a = view;
        this.b = (ImageView) view.findViewById(2131296522);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296524);
        this.c = progressBar;
        this.d = (TextView) view.findViewById(2131296523);
        qg3 qg3Var = og3Var.p;
        this.e = pv8.c(qg3Var.t);
        pv8.i(qg3Var.t, progressBar);
    }
}
