package org.telegram.ui.Opexgram;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

public final class wg implements AdapterView.OnItemClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wg(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yg ygVar = (yg) obj;
                bh bhVar = ygVar.S;
                bhVar.setSelection(i);
                if (bhVar.getOnItemClickListener() != null) {
                    bhVar.performItemClick(view, i, ygVar.P.getItemId(i));
                }
                ygVar.dismiss();
                break;
            default:
                ((SearchView) obj).m(i);
                break;
        }
    }
}
