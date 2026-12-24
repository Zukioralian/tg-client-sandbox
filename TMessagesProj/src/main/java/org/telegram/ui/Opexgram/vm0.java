package org.telegram.ui.Opexgram;

import org.telegram.ui.iv.BlockRow;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;

/* loaded from: classes4.dex */
public final /* synthetic */ class vm0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertRichLayout b;
    public final /* synthetic */ BlockRow c;

    public /* synthetic */ vm0(ChatAttachAlertRichLayout chatAttachAlertRichLayout, BlockRow blockRow, byte b) {
        this.a = b;
        this.b = chatAttachAlertRichLayout;
        this.c = blockRow;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        BlockRow blockRow = this.c;
        ChatAttachAlertRichLayout chatAttachAlertRichLayout = this.b;
        switch (b) {
            case 0:
                chatAttachAlertRichLayout.lambda$openLocationPicker$25(blockRow);
                break;
            case 1:
                chatAttachAlertRichLayout.lambda$showListMenu$14(blockRow);
                break;
            case 2:
                chatAttachAlertRichLayout.lambda$showListMenu$15(blockRow);
                break;
            case 3:
                chatAttachAlertRichLayout.lambda$showListMenu$16(blockRow);
                break;
            case 4:
                chatAttachAlertRichLayout.lambda$showListMenu$17(blockRow);
                break;
            case 5:
                chatAttachAlertRichLayout.lambda$showTextTypeMenu$8(blockRow);
                break;
            case 6:
                chatAttachAlertRichLayout.lambda$showTextTypeMenu$9(blockRow);
                break;
            case 7:
                chatAttachAlertRichLayout.lambda$showTextTypeMenu$10(blockRow);
                break;
            case 8:
                chatAttachAlertRichLayout.lambda$showTextTypeMenu$11(blockRow);
                break;
            default:
                chatAttachAlertRichLayout.lambda$showTextTypeMenu$12(blockRow);
                break;
        }
    }
}
