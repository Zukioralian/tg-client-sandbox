package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.DialogsActivity;

public final /* synthetic */ class hh1 implements RecyclerListView.OnItemClickListenerExtended {
    public final /* synthetic */ DialogsActivity a;
    public final /* synthetic */ DialogsActivity.ViewPage b;

    public /* synthetic */ hh1(DialogsActivity dialogsActivity, DialogsActivity.ViewPage viewPage) {
        this.a = dialogsActivity;
        this.b = viewPage;
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListenerExtended
    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListenerExtended
    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListenerExtended
    public final void onItemClick(View view, int i, float f, float f2) {
        this.a.opex_lambda$createView$17(this.b, view, i, f, f2);
    }
}
