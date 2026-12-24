package org.telegram.ui.Opexgram;

import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.QuoteHighlight;

/* loaded from: classes3.dex */
public final /* synthetic */ class mq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatMessageCell b;

    public /* synthetic */ mq0(ChatMessageCell chatMessageCell, byte b) {
        this.a = b;
        this.b = chatMessageCell;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatMessageCell chatMessageCell = this.b;
        switch (b) {
            case 0:
            case 4:
                chatMessageCell.invalidateOutbounds();
                break;
            case 1:
                chatMessageCell.invalidateParentForce();
                break;
            case 2:
                chatMessageCell.scheduleUpdateRelativeDates();
                break;
            case 3:
                chatMessageCell.doUpdateRelativeDates();
                break;
            case 5:
                chatMessageCell.lambda$checkReplyTouchEvent$4();
                break;
            case 6:
                chatMessageCell.lambda$checkReplyTouchEvent$5();
                break;
            case 7:
                chatMessageCell.lambda$checkSpoilersMotionEvent$0();
                break;
            case 8:
                ChatMessageCell.lambda$checkSpoilersMotionEvent$2(chatMessageCell);
                break;
            case 9:
                chatMessageCell.lambda$drawPkPass$15();
                break;
            case 10:
                chatMessageCell.lambda$onLongPress$10();
                break;
            case 11:
                chatMessageCell.lambda$checkSpoilersMotionEvent$1();
                break;
            case 12:
                chatMessageCell.lambda$setMessageContent$8();
                break;
            case 13:
                QuoteHighlight.lambda$new$0(chatMessageCell);
                break;
            default:
                QuoteHighlight.lambda$new$1(chatMessageCell);
                break;
        }
    }
}
