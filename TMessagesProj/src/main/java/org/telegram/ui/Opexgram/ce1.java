package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.ActionBar.BaseFragment;

public final /* synthetic */ class ce1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ ce1(BaseFragment baseFragment, byte b) {
        this.a = b;
        this.b = baseFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        BaseFragment baseFragment = this.b;
        switch (b) {
            case 0:
                rq5.u(3, baseFragment);
                break;
            default:
                baseFragment.finishFragment();
                break;
        }
    }
}
