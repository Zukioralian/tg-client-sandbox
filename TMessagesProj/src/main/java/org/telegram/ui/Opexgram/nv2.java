package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.ui.Components.LinkActionView;

/* loaded from: classes2.dex */
public final /* synthetic */ class nv2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LinkActionView b;

    public /* synthetic */ nv2(LinkActionView linkActionView, byte b) {
        this.a = b;
        this.b = linkActionView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        LinkActionView linkActionView = this.b;
        switch (b) {
            case 0:
                linkActionView.opex_lambda$new$1(view);
                break;
            case 1:
                linkActionView.opex_lambda$new$5(view);
                break;
            case 2:
                linkActionView.opex_lambda$new$6(view);
                break;
            default:
                linkActionView.opex_lambda$new$7(view);
                break;
        }
    }
}
