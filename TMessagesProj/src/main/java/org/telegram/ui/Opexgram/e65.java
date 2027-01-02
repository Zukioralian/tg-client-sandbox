package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.Components.ReportAlert;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.QrShare.QrEmojiPanel;
import org.telegram.ui.Stars.StarGiftPreviewSheet;
import org.telegram.ui.StatisticActivity;
import org.telegram.ui.Wallet.WalletWordCell;
import org.telegram.ui.iv.RichEditor;

public final /* synthetic */ class e65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e65(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                QrEmojiPanel.Tabs.a((QrEmojiPanel.Tabs) obj, i, view);
                break;
            case 1:
                i75 i75Var = (i75) obj;
                ql4.f(i);
                i75Var.v0();
                if ((i & 60) == 0) {
                    if (i75Var.U) {
                        i75Var.t0(0L);
                        break;
                    }
                } else {
                    i75Var.s0();
                    break;
                }
                break;
            case 2:
                ReportAlert.l0((ReportAlert) obj, i, view);
                break;
            case 3:
                RichEditor.Q((RichEditor) obj, i, view);
                break;
            case 4:
                ScrollSlidingTextTabStrip.c((ScrollSlidingTextTabStrip) obj, i, view);
                break;
            case 5:
                SharedMediaLayout.H0((SharedMediaLayout) obj, i, view);
                break;
            case 6:
                StarGiftPreviewSheet.u0((StarGiftPreviewSheet) obj, i, view);
                break;
            case 7:
                ((StatisticActivity) obj).opex_lambda$createView$6(i, view);
                break;
            default:
                WalletWordCell.d((WalletWordCell) obj, i, view);
                break;
        }
    }
}
