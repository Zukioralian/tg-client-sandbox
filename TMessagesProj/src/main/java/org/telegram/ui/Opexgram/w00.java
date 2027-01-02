package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ChannelBoostsController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Cells.UnconfirmedAuthHintCell;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.GroupColorActivity;
import org.telegram.ui.Stories.recorder.MultipleStoriesSelector;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletSendSelectSender;
import org.telegram.ui.bots.BotInvite;

public final /* synthetic */ class w00 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w00(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public final void run(Object obj) {
        byte b = this.a;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                BotInvite.a(i, (TLGen_User) obj2, (ArrayList) obj);
                break;
            case 1:
                ChatAttachAlertLocationLayout.F((ChatAttachAlertLocationLayout) obj2, i, (Long) obj);
                break;
            case 2:
                GroupColorActivity.V((GroupColorActivity) obj2, i, (ChannelBoostsController.CanApplyBoost) obj);
                break;
            case 3:
                MultipleStoriesSelector.c((MultipleStoriesSelector) obj2, i, (View) obj);
                break;
            case 4:
                oj4 oj4Var = (oj4) obj2;
                if (oj4Var.b(i, (TLRPC.TL_messages_stickerSet) obj)) {
                    oj4Var.d();
                    break;
                }
                break;
            case 5:
                lm4 lm4Var = (lm4) obj2;
                int intValue = ((Integer) obj).intValue();
                int[] iArr = xl4.k;
                xl4.h();
                if (i >= 0 && i < 6) {
                    int e = xl4.e(intValue);
                    boolean[] zArr = xl4.j;
                    if (zArr[i] || iArr[i] != e) {
                        zArr[i] = false;
                        iArr[i] = e;
                        SharedPreferences.Editor g = xl4.g();
                        g.putBoolean("cat_follow_" + i, false);
                        g.putInt("cat_value_" + i, e);
                        xl4.d();
                    }
                }
                lm4Var.i();
                break;
            case 6:
                UnconfirmedAuthHintCell.e((UnconfirmedAuthHintCell) obj2, i, (ArrayList) obj);
                break;
            case 7:
                WalletActivity.v(i, (Utilities.Callback) obj2, (Long) obj);
                break;
            default:
                WalletSendSelectSender.x(i, (String) obj, (WalletSendSelectSender) obj2);
                break;
        }
    }

    public /* synthetic */ w00(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
