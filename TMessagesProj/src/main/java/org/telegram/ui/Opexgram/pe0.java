package org.telegram.ui.Opexgram;
import org.telegram.ui.Cells.ChatActionCell;

public final /* synthetic */ class pe0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActionCell b;

    public /* synthetic */ pe0(ChatActionCell chatActionCell, byte b) {
        this.a = b;
        this.b = chatActionCell;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatActionCell chatActionCell = this.b;
        switch (b) {
            case 0:
                chatActionCell.opex_lambda$openGramTransaction$6();
                break;
            case 1:
                chatActionCell.openGramTransaction();
                break;
            case 2:
                chatActionCell.invalidateOutbounds();
                break;
            case 3:
                chatActionCell.opex_lambda$setMessageObject$1();
                break;
            case 4:
                chatActionCell.opex_lambda$onTouchEvent$3();
                break;
            case 5:
                chatActionCell.requestLayout();
                break;
            default:
                chatActionCell.resetGiftSpoilers();
                break;
        }
    }
}
