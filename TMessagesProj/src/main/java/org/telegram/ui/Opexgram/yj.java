package org.telegram.ui.Opexgram;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.IMapsProvider;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Adapters.DialogsAdapter;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.Paint.ColorPickerBottomSheet;
import org.telegram.ui.Components.ReactedUsersListView;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Gifts.SendGiftSheet;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.bots.BotWebViewSheet;
import org.telegram.ui.bots.ChatAttachAlertBotWebViewLayout;

public final /* synthetic */ class yj implements n01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yj(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ArticleViewer.PageLayout) obj2).lambda$new$1((Float) obj);
                break;
            case 1:
                BotWebViewSheet.P((BotWebViewSheet) obj2, (Float) obj);
                break;
            case 2:
                Bulletin.b((Bulletin) obj2, (Float) obj);
                break;
            case 3:
                ((ReactedUsersListView) obj2).setSeenUsers((List) obj);
                break;
            case 4:
                ChatAttachAlert.L((ChatAttachAlert) obj2, obj);
                break;
            case 5:
                ChatAttachAlertBotWebViewLayout.c((ChatAttachAlertBotWebViewLayout) obj2, (Float) obj);
                break;
            case 6:
                ((ColorPickerBottomSheet.PipetteDelegate) obj2).onColorSelected(((Integer) obj).intValue());
                break;
            case 7:
                ((DialogsAdapter) obj2).lambda$onBindViewHolder$5((Float) obj);
                break;
            case 8:
                ((LocationActivity) obj2).lambda$createView$20((IMapsProvider.IMap) obj);
                break;
            case 9:
                LoginActivity.LoginPayView.lambda$setParams$15((Utilities.Callback) obj2, (kw) obj);
                break;
            case 10:
                f54 f54Var = (f54) obj2;
                if (o40.a()) {
                    f54Var.b();
                    break;
                }
                break;
            case 11:
                ((n01) obj2).accept((Integer) obj);
                break;
            case 12:
                rl4 rl4Var = (rl4) obj2;
                int intValue = ((Integer) obj).intValue();
                ql4.c();
                int i = intValue | (-16777216);
                if (ql4.f != i) {
                    ql4.f = i;
                    ql4.b().putInt("background_color", i);
                    ql4.a();
                }
                UniversalRecyclerView universalRecyclerView = ((UniversalFragment) rl4Var).listView;
                if (universalRecyclerView != null) {
                    universalRecyclerView.adapter.update(true);
                    break;
                }
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                sn4 sn4Var = (sn4) obj2;
                int intValue2 = ((Integer) obj).intValue();
                vh4.a();
                if (vh4.e != intValue2) {
                    vh4.e = intValue2;
                    vh4.d(intValue2, "custom_color");
                }
                sn4Var.h();
                break;
            case 14:
                PaintView.O0((PaintView) obj2, (Integer) obj);
                break;
            case 15:
                PremiumPreviewFragment.lambda$buyPremium$12((h05) obj2, (kw) obj);
                break;
            case 16:
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 17:
                ((ProfileActivity) obj2).lambda$openAddMember$101((TLRPC.User) obj);
                break;
            case 18:
                ((ProxyListActivity) obj2).lambda$didReceivedNotification$6((View) obj);
                break;
            case 19:
                SendGiftSheet.w0((SendGiftSheet) obj2, (kw) obj);
                break;
            default:
                StarsController.C1((Utilities.Callback2) obj2, (kw) obj);
                break;
        }
    }
}
