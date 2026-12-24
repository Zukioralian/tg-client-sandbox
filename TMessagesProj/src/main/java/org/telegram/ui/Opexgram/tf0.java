package org.telegram.ui.Opexgram;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;
import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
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
        return Predicate$CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        byte b = this.a;
        return Predicate$CC.$default$negate(this);
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        byte b = this.a;
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean lambda$applyChatLinkMessageMaybe$281;
        boolean lambda$updateParticipantMessageCounts$5;
        boolean lambda$performDelete$20;
        boolean lambda$fillItems$31;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                lambda$applyChatLinkMessageMaybe$281 = ((ChatActivity) obj2).lambda$applyChatLinkMessageMaybe$281((TLRPC.MessageEntity) obj);
                return lambda$applyChatLinkMessageMaybe$281;
            case 1:
                lambda$updateParticipantMessageCounts$5 = DeleteMessagesBottomSheet.lambda$updateParticipantMessageCounts$5((TLRPC.InputPeer) obj2, (MessageObject) obj);
                return lambda$updateParticipantMessageCounts$5;
            case 2:
                lambda$performDelete$20 = DeleteMessagesBottomSheet.lambda$performDelete$20((TLObject) obj2, (MessageObject) obj);
                return lambda$performDelete$20;
            default:
                lambda$fillItems$31 = ((GiftSheet) obj2).lambda$fillItems$31((TL_stars.StarGift) obj);
                return lambda$fillItems$31;
        }
    }
}
