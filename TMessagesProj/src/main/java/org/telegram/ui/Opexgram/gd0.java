package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.Components.SiblingRecyclerPagerLayout;
import org.telegram.ui.Components.UItem;

/* loaded from: classes3.dex */
public final /* synthetic */ class gd0 implements SiblingRecyclerPagerLayout.CommonContent, AlertDialog.OnButtonClickListener, Utilities.Callback5, Utilities.Callback5Return {
    public final /* synthetic */ ChannelMonetizationLayout a;

    public /* synthetic */ gd0(ChannelMonetizationLayout channelMonetizationLayout) {
        this.a = channelMonetizationLayout;
    }

    @Override // org.telegram.ui.Components.SiblingRecyclerPagerLayout.CommonContent
    public final int boundaryPosition() {
        int lambda$new$20;
        lambda$new$20 = this.a.lambda$new$20();
        return lambda$new$20;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        this.a.lambda$initWithdraw$22(alertDialog, i);
    }

    @Override // org.telegram.messenger.Utilities.Callback5Return
    public final Object run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean onLongClick;
        int intValue = ((Integer) obj3).intValue();
        float floatValue = ((Float) obj4).floatValue();
        float floatValue2 = ((Float) obj5).floatValue();
        onLongClick = this.a.onLongClick((UItem) obj, (View) obj2, intValue, floatValue, floatValue2);
        return Boolean.valueOf(onLongClick);
    }

    @Override // org.telegram.messenger.Utilities.Callback5
    /* renamed from: run */
    public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int intValue = ((Integer) obj3).intValue();
        float floatValue = ((Float) obj4).floatValue();
        float floatValue2 = ((Float) obj5).floatValue();
        this.a.onClick((UItem) obj, (View) obj2, intValue, floatValue, floatValue2);
    }
}
