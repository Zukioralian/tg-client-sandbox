package org.telegram.ui.Opexgram;

import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Components.DialogsChannelsAdapter;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Stars.StarsController;

/* loaded from: classes2.dex */
public final /* synthetic */ class th1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ th1(int i, String str, VoIPService voIPService, boolean z) {
        this.a = (byte) 4;
        this.e = voIPService;
        this.b = i;
        this.d = z;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean z = this.d;
                ((DialogsBotsAdapter) obj2).lambda$searchMessages$4(this.b, (TLRPC.TL_messages_searchGlobal) obj, z, tLObject, tL_error);
                break;
            case 1:
                boolean z2 = this.d;
                ((DialogsChannelsAdapter) obj2).lambda$searchMessages$1(this.b, (TLRPC.TL_messages_searchGlobal) obj, z2, tLObject, tL_error);
                break;
            case 2:
                ((SendMessagesHelper) obj2).lambda$performSendDelayedMessage$53((SendMessagesHelper.DelayedMessage) obj, this.d, this.b, tLObject, tL_error);
                break;
            case 3:
                ((StarsController.GiftsList) obj2).lambda$load$1((int[]) obj, this.b, this.d, tLObject, tL_error);
                break;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ th1(SendMessagesHelper sendMessagesHelper, SendMessagesHelper.DelayedMessage delayedMessage, boolean z, int i) {
        this.a = (byte) 2;
        this.e = sendMessagesHelper;
        this.c = delayedMessage;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ th1(UniversalAdapter universalAdapter, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, byte b) {
        this.a = b;
        this.e = universalAdapter;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
    }

    public /* synthetic */ th1(StarsController.GiftsList giftsList, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = giftsList;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }
}
