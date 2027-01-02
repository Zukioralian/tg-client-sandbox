package org.telegram.ui.Opexgram;

import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Stars.StarGiftSheet;

/* loaded from: classes.dex */
public final /* synthetic */ class wa3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wa3(MediaDataController mediaDataController, long j, long j2, TLMethod_channels_getMessages tL_channels_getMessages) {
        this.a = (byte) 1;
        this.b = mediaDataController;
        this.c = j;
        this.d = j2;
        this.e = tL_channels_getMessages;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                MediaDataController.z1((MediaDataController) obj2, (int[]) obj, this.c, this.d, tLObject, tL_error);
                break;
            case 1:
                ((MediaDataController) obj2).opex_lambda$loadPinnedMessageInternal$164(this.c, this.d, (TLMethod_channels_getMessages) obj, tLObject, tL_error);
                break;
            case 2:
                ((MessagesController) obj2).opex_lambda$requestContactToken$500((Utilities.Callback) obj, this.c, this.d, tLObject, tL_error);
                break;
            case 3:
                ((StarGiftSheet) obj2).opex_lambda$doTransfer$208((Utilities.Callback) obj, this.c, this.d, tLObject, tL_error);
                break;
            default:
                ((TopicsController) obj2).opex_lambda$getTopicRepliesCount$34((TLRPC.TL_forumTopic) obj, this.c, this.d, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ wa3(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = j2;
    }
}
