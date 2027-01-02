package org.telegram.ui.Opexgram;

import java.util.function.Predicate;
import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.DeleteMessagesBottomSheet;
import org.telegram.ui.Gifts.GiftSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class tf0 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tf0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        byte b = this.a;
        return Predicate.super.and(predicate);
    }

    public final /* synthetic */ Predicate negate() {
        byte b = this.a;
        return Predicate.super.negate();
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        byte b = this.a;
        return Predicate.super.or(predicate);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean opex_lambda$applyChatLinkMessageMaybe$281;
        boolean opex_lambda$updateParticipantMessageCounts$5;
        boolean opex_lambda$performDelete$20;
        boolean opex_lambda$fillItems$31;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                opex_lambda$applyChatLinkMessageMaybe$281 = ((ChatActivity) obj2).opex_lambda$applyChatLinkMessageMaybe$281((TLRPC.MessageEntity) obj);
                return opex_lambda$applyChatLinkMessageMaybe$281;
            case 1:
                opex_lambda$updateParticipantMessageCounts$5 = DeleteMessagesBottomSheet.z0((TLGen_InputPeer) obj2, (MessageObject) obj);
                return opex_lambda$updateParticipantMessageCounts$5;
            case 2:
                opex_lambda$performDelete$20 = DeleteMessagesBottomSheet.opex_lambda$performDelete$20((TLObject) obj2, (MessageObject) obj);
                return opex_lambda$performDelete$20;
            default:
                opex_lambda$fillItems$31 = ((GiftSheet) obj2).opex_lambda$fillItems$31((TL_stars.StarGift) obj);
                return opex_lambda$fillItems$31;
        }
    }
}
