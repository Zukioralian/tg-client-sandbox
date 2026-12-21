package org.telegram.ui.Opexgram;
import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

public final class u7 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ y7 a;
    public final /* synthetic */ v7 b;

    public u7(v7 v7Var, y7 y7Var) {
        this.b = v7Var;
        this.a = y7Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        v7 v7Var = this.b;
        DialogInterface.OnClickListener onClickListener = v7Var.j;
        y7 y7Var = this.a;
        onClickListener.onClick(y7Var.b, i);
        if (v7Var.l) {
            return;
        }
        y7Var.b.dismiss();
    }
}
