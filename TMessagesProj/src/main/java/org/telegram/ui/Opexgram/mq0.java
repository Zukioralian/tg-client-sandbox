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
                ChatMessageCell.j(chatMessageCell);
                break;
            case 3:
                ChatMessageCell.w(chatMessageCell);
                break;
            case 5:
                ChatMessageCell.u(chatMessageCell);
                break;
            case 6:
                ChatMessageCell.h(chatMessageCell);
                break;
            case 7:
                ChatMessageCell.p(chatMessageCell);
                break;
            case 8:
                ChatMessageCell.r(chatMessageCell);
                break;
            case 9:
                ChatMessageCell.q(chatMessageCell);
                break;
            case 10:
                ChatMessageCell.o(chatMessageCell);
                break;
            case 11:
                ChatMessageCell.s(chatMessageCell);
                break;
            case 12:
                ChatMessageCell.k(chatMessageCell);
                break;
            case 13:
                QuoteHighlight.a(chatMessageCell);
                break;
            default:
                QuoteHighlight.b(chatMessageCell);
                break;
        }
    }
}
