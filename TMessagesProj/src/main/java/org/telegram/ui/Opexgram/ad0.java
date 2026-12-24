package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.ui.ChannelCreateActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class ad0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChannelCreateActivity b;

    public /* synthetic */ ad0(ChannelCreateActivity channelCreateActivity, byte b) {
        this.a = b;
        this.b = channelCreateActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ChannelCreateActivity channelCreateActivity = this.b;
        switch (b) {
            case 0:
                channelCreateActivity.lambda$loadAdminedChannels$19(view);
                break;
            case 1:
                channelCreateActivity.lambda$createView$8(view);
                break;
            case 2:
                channelCreateActivity.lambda$createView$11(view);
                break;
            default:
                channelCreateActivity.lambda$createView$12(view);
                break;
        }
    }
}
