package org.telegram.ui.Opexgram;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.Components.ChatAvatarContainer;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxySettingsActivity;
import org.telegram.ui.QrShare.QrCodeLayer;
import org.telegram.ui.QrShare.QrEmojiPanel;
import org.telegram.ui.QrShare.QrScanOverlay;
import org.telegram.ui.QrShare.QrShareActivity;
import org.telegram.ui.QrShare.QrShareView;
import org.telegram.ui.Stories.recorder.QRScanner;
import org.telegram.utils.proxy.ProxySettings;

public final /* synthetic */ class y15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y15(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ProfileActivity) obj2).opex_lambda$editRow$162((TLRPC.Chat) obj);
                break;
            case 1:
                ((ProfileActivity) obj2).opex_lambda$createView$29((View) obj);
                break;
            case 2:
                ((ProfileActivity) obj2).opex_lambda$processOnClickOrPress$72((TL_fragment.TL_collectibleInfo) obj);
                break;
            case 3:
                ((ProfileActivity) obj2).opex_lambda$onCustomTransitionAnimation$110((ChatAvatarContainer) obj);
                break;
            case 4:
                ((ProfileActivity) obj2).opex_lambda$onFragmentCreate$1((CountDownLatch) obj);
                break;
            case 5:
                ((ProfileActivity) obj2).opex_lambda$createView$11((boolean[]) obj);
                break;
            case 6:
                ((ProfileActivity) obj2).opex_lambda$didReceivedNotification$104((Object[]) obj);
                break;
            case 7:
                ((ProfileActivity) obj2).opex_lambda$createView$36((TLObject) obj);
                break;
            case 8:
                ProfileActivity.SearchAdapter.opex_lambda$onCreateSearchArray$1((BaseFragment) obj2, (Theme.ResourcesProvider) obj);
                break;
            case 9:
                ((ProfileActivity.SearchAdapter) obj2).opex_lambda$search$154((String) obj);
                break;
            case 10:
                ((ProfileActivity.SearchAdapter) obj2).opex_lambda$loadFaqWebPage$151((ArrayList) obj);
                break;
            case 11:
                ProfileGiftsContainer.j((ProfileGiftsContainer) obj2, (TL_stars.TL_starGiftCollection) obj);
                break;
            case 12:
                throw new UnsupportedOperationException();
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                n35 n35Var = (n35) obj2;
                TLObject tL_savedMusic = (TLObject) obj;
                ArrayList arrayList = n35Var.f;
                if (tL_savedMusic instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic2 = (TLRPC.TL_savedMusic) tL_savedMusic;
                    for (int i = 0; i < ((TLRPC.SavedMusic) tL_savedMusic2).documents.size(); i++) {
                        TLRPC.Document document = (TLRPC.Document) ((TLRPC.SavedMusic) tL_savedMusic2).documents.get(i);
                        if (document != null && !n35Var.g.contains(Long.valueOf(document.id))) {
                            arrayList.add(document);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        n35Var.a();
                        break;
                    } else {
                        n35Var.j = Math.max(n35Var.j, arrayList.size() + n35Var.k + n35Var.l);
                        n35Var.c();
                        n35Var.b();
                        break;
                    }
                } else {
                    n35Var.m = true;
                    n35Var.a();
                    break;
                }
            case 14:
                ((i45) obj2).B((lm5) obj);
                break;
            case 15:
                ((ProxySettingsActivity) obj2).opex_lambda$createView$2((ProxySettings.Type) obj);
                break;
            case 16:
                QRScanner.c((QRScanner) obj2, (Context) obj);
                break;
            case 17:
                QRScanner.b((QRScanner) obj2, (QRScanner.Detected) obj);
                break;
            case 18:
                QrEmojiPanel.e((QrEmojiPanel) obj2, (TLRPC.Document) obj);
                break;
            case 19:
                QrShareActivity.t((QrShareActivity) obj2, (AnimatorSet) obj);
                break;
            case 20:
                QrShareActivity.h((QrShareActivity) obj2, (Bitmap) obj);
                break;
            case 21:
                QrShareActivity.o((QrShareActivity) obj2, (QrScanOverlay) obj);
                break;
            case 22:
                QrShareActivity.m((QrShareActivity) obj2, (File) obj);
                break;
            case 23:
                QrShareView.j((QrShareView) obj2, (QrCodeLayer.Code) obj);
                break;
            case 24:
                QrShareView.c((Utilities.Callback) obj2, (QrCodeLayer.Code) obj);
                break;
            case 25:
                ((QuickRepliesController) obj2).opex_lambda$processUpdate$19((TL_update.TL_updateNewQuickReply) obj);
                break;
            case 26:
                ((QuickRepliesController) obj2).opex_lambda$processUpdate$21((TL_update.TL_updateDeleteQuickReply) obj);
                break;
            case 27:
                ((QuickRepliesController) obj2).opex_lambda$processUpdate$22((TL_update.TL_updateDeleteQuickReplyMessages) obj);
                break;
            case 28:
                QuickRepliesController.opex_lambda$addReply$5((MessagesStorage) obj2, (QuickRepliesController.QuickReply) obj);
                break;
            default:
                ((QuickRepliesController) obj2).opex_lambda$load$2((TLObject) obj);
                break;
        }
    }
}
