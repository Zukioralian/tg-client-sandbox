package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.Wallet.GramWallet;

/* loaded from: classes4.dex */
public final /* synthetic */ class ca2 implements Utilities.Callback4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ca2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.messenger.Utilities.Callback4
    public final void run(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((GramWallet) obj6).opex_lambda$prepareDisableBackup$15((Utilities.Callback2) obj5, (TL_wallet.sendTransfer) obj, (GramWallet.SecretPhrase) obj2, (byte[]) obj3, (String) obj4);
                break;
            default:
                ((PeerStoriesView) obj6).opex_lambda$openRepostStory$37((StoryRecorder) obj5, (Long) obj, (Runnable) obj2, (Boolean) obj3, (Long) obj4);
                break;
        }
    }
}
