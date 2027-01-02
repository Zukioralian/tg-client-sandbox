package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.Components.SiblingRecyclerPagerLayout;
import org.telegram.ui.Components.UItem;

/* loaded from: classes3.dex */
public final /* synthetic */ class gd0 implements SiblingRecyclerPagerLayout.CommonContent, AlertDialog.OnButtonClickListener {
    public final /* synthetic */ ChannelMonetizationLayout a;

    public /* synthetic */ gd0(ChannelMonetizationLayout channelMonetizationLayout) {
        this.a = channelMonetizationLayout;
    }

    @Override // org.telegram.ui.Components.SiblingRecyclerPagerLayout.CommonContent
    public final int boundaryPosition() {
        int opex_lambda$new$20;
        opex_lambda$new$20 = this.a.opex_lambda$new$20();
        return opex_lambda$new$20;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        this.a.opex_lambda$initWithdraw$22(alertDialog, i);
    }

}
