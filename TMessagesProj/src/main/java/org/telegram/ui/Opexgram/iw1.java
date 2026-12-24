package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.FilterCreateActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class iw1 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FilterCreateActivity b;

    public /* synthetic */ iw1(FilterCreateActivity filterCreateActivity, byte b) {
        this.a = b;
        this.b = filterCreateActivity;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        FilterCreateActivity filterCreateActivity = this.b;
        switch (b) {
            case 0:
                filterCreateActivity.lambda$deleteFolder$15((Boolean) obj);
                break;
            case 1:
                filterCreateActivity.onEdit((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            default:
                filterCreateActivity.onDelete((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
