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
        ChatAttachAlertRichLayout layout = this.b;
        BlockRow row = this.c;
        switch (this.a) {
            case 0:
                layout.refreshMapRow(row);
                break;
            case 1:
            case 2:
            case 3:
            case 4:
                layout.changeListType(row, this.a - 1);
                break;
            case 5:
                layout.applyParagraph(row);
                break;
            case 6:
                layout.applyBlockquote(row);
                break;
            case 7:
                layout.applyPullquote(row);
                break;
            case 8:
                layout.applyPreformatted(row);
                break;
            default:
                layout.applyFooter(row);
                break;
        }
    }
}
