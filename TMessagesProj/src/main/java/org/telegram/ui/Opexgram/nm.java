package org.telegram.ui.Opexgram;
import java.util.function.Function;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.TranslateController;

import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Components.DeleteMessagesBottomSheet;
import org.telegram.ui.CountrySelectActivity;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.GroupCallSheet;

public final /* synthetic */ class nm implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ nm(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Function andThen(Function function) {
        byte b = this.a;
        return Function.super.andThen(function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Long opex_lambda$new$16;
        Long opex_lambda$show$3;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                return Integer.valueOf(Integer.bitCount(((Integer) obj).intValue()));
            case 1:
                return Long.valueOf(DialogObject.getPeerDialogId((TLGen_Peer) obj));
            case 2:
                return Long.valueOf(((MessageObject) obj).getFromChatId());
            case 3:
                return ConferenceCall.l((ConferenceCall.CallParticipant) obj);
            case 4:
                return Integer.valueOf(((MessageObject) obj).getId());
            case 5:
                return DeleteMessagesBottomSheet.v0((TLRPC.ChannelParticipant) obj);
            case 6:
                opex_lambda$new$16 = GroupCallActivity.opex_lambda$new$16((TLGen_GroupCallParticipant) obj);
                return opex_lambda$new$16;
            case 7:
                opex_lambda$show$3 = GroupCallSheet.opex_lambda$show$3((TLGen_GroupCallParticipant) obj);
                return opex_lambda$show$3;
            case 8:
                str = ((CountrySelectActivity.Country) obj).name;
                return str;
            case 9:
                return MessagesController.t4((String) obj);
            case 10:
                return MessagesController.U5((String) obj);
            case 11:
                return MessagesController.F6((Long) obj);
            case 12:
                return MessagesController.p5((int[]) obj);
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                str2 = ((CountrySelectActivity.Country) obj).name;
                return str2;
            default:
                return TranslateController.H((TranslateController.Language) obj);
        }
    }

    @Override // java.util.function.Function
    public final /* synthetic */ java.util.function.Function compose(java.util.function.Function function) {
        byte b = this.a;
        return Function.super.compose(function);
    }
}
