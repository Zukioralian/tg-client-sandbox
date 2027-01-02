package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.car.app.IOnDoneCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.broadcast.RtmpStreamPlayer;
import org.telegram.messenger.ringtone.RingtoneUploader;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatAvatarContainer;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PollItemMenu;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.QrShare.QrBackdrops;
import org.telegram.ui.QrShare.QrShareActivity;
import org.telegram.ui.RevenueSharingAdsInfoBottomSheet;
import org.telegram.ui.RtmpStreamActivity;
import org.telegram.ui.Wallet.ProfileWalletCardDialog;
import org.telegram.ui.iv.BlockRow;
import org.telegram.ui.iv.RichEditorListView;
import org.telegram.ui.iv.RichTableCell;

public final /* synthetic */ class wv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wv4(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((PhotoViewer) obj3).onFaceDetected((ImageReceiver.BitmapHolder) obj2, (String) obj);
                break;
            case 1:
                ((PhotoViewer) obj3).startPipAnimationOnce((boolean[]) obj2, (Runnable) obj);
                break;
            case 2:
                ((PollItemMenu) obj3).quotePollAnswer((ChatActivity) obj2, (TLRPC.PollAnswer) obj);
                break;
            case 3:
                ((PremiumPreviewFragment) obj3).onPremiumContactSettingUpdated((TLRPC.TL_error) obj2, (TLObject) obj);
                break;
            case 4:
                ((ProfileActivity) obj3).onMembersAdded((ArrayList) obj2, (HashSet) obj);
                break;
            case 5:
                ((ProfileActivity) obj3).copyProfileValue((String) obj, (String) obj2);
                break;
            case 6:
                ((ProfileActivity) obj3).restoreAvatarTransitionPosition((ChatAvatarContainer) obj2, (BaseFragment) obj);
                break;
            case 7:
                ((ProfileGiftsContainer) obj3).onGiftSettingsUpdated((TLRPC.TL_error) obj2, (BaseFragment) obj);
                break;
            case 8:
                ((ProfileGiftsContainer.Page) obj3).toggleGiftSaved((TL_stars.SavedStarGift) obj2, (GiftSheet.GiftCell) obj);
                break;
            case 9:
                ((ProfileGiftsContainer.Page) obj3).removeGiftFromCollection((TL_stars.SavedStarGift) obj2, (ItemOptions) obj);
                break;
            case 10:
                n35 n35Var = (n35) obj3;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    n35Var.k++;
                    n35Var.h.add(Long.valueOf(document.id));
                    MessagesController.getInstance(n35Var.c).getSavedMusicIds().update(document.id, false);
                } else {
                    n35Var.l++;
                }
                n35Var.c();
                n35Var.b();
                break;
            case 11:
                ((ProfileWalletCardDialog) obj3).onSendToProfileWallet((BaseFragment) obj2, (TL_wallet.card) obj);
                break;
            case 12:
                ((QrShareActivity) obj3).onBackdropPaletteLoaded((QrBackdrops) obj2, (List) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                Bitmap bitmap = (Bitmap) obj2;
                File f = a75.f(bitmap);
                bitmap.recycle();
                AndroidUtilities.runOnUIThread(new wv4(obj3, (Object) f, obj, (byte) 14));
                break;
            case 14:
                ((i75) obj3).r0((File) obj2, (z65) obj);
                break;
            case 15:
                i75 i75Var = (i75) obj3;
                File file = (File) obj2;
                Utilities.Callback callback = (Utilities.Callback) obj;
                if (file != null) {
                    callback.run(file);
                    break;
                } else {
                    i75Var.n0();
                    break;
                }
            case 16:
                iu2 lifecycle = (iu2) obj3;
                wb5 wb5Var = (wb5) obj2;
                String str = (String) obj;
                if (lifecycle != null) {
                    try { if (false) OpexgramThrow.declare(r50.class);
                        if (((su2) lifecycle).b.compareTo(hu2.c) >= 0) {
                            wb5Var.a();
                            break;
                        }
                    } catch (r50 e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str), e);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + wb5Var);
                return;
            case 17:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) obj3;
                String str2 = (String) obj;
                try { if (false) OpexgramThrow.declare(r50.class);
                    String callName = str2.concat(" onSuccess");
                    if (Log.isLoggable("CarApp", Log.DEBUG)) {
                        Log.d("CarApp", "Dispatching call " + callName + " to host");
                    }
                    new pi1(iOnDoneCallback, ((wb5) obj2).a(), str2, (byte) 20).mo71call();
                    break;
                } catch (RuntimeException e2) {
                    new pi1(iOnDoneCallback, e2, str2, (byte) 21).mo71call();
                    le6.i(e2);
                    return;
                } catch (r50 e3) {
                    new pi1(iOnDoneCallback, e3, str2, (byte) 21).mo71call();
                    return;
                }
            case 18:
                ((ResaleGiftsFragment) obj3).showBalancePillMenu((ResaleGiftsFragment.BalancePill) obj2, (ItemOptions) obj);
                break;
            case 19:
                ((ResaleGiftsFragment.ResaleGiftsList) obj3).onResaleGiftsLoaded((TLObject) obj2, (String) obj);
                break;
            case 20:
                ((RevenueSharingAdsInfoBottomSheet) obj3).updateButtonFade((float[]) obj2, (FrameLayout) obj);
                break;
            case 21:
                ((RichEditorListView) obj3).onTableCellMenuDismissed((ItemOptions) obj2, (RichTableCell) obj);
                break;
            case 22:
                ((RichEditorListView) obj3).restoreQuotedRowSelection((BlockRow) obj2, (BlockRow) obj);
                break;
            case 23:
                ((RichEditorListView) obj3).onCodeLanguageSelected((BlockRow) obj2, (String) obj);
                break;
            case 24:
                ((RingtoneUploader) obj3).onRingtoneUploaded((TLObject) obj2, (TLRPC.TL_error) obj);
                break;
            case 25:
                View view = (View) obj3;
                Drawable drawable = (Drawable) obj;
                if (view.getBackground() == ((Drawable) obj2)) {
                    view.setBackground(drawable);
                    break;
                }
                break;
            case 26:
                ((RtmpStreamActivity) obj3).onGroupCallInviteExported((TLObject) obj2, (String) obj);
                break;
            case 27:
                ((RtmpStreamActivity) obj3).onChatInviteExported((TLObject) obj2, (TLRPC.ChatFull) obj);
                break;
            case 28:
                ((RtmpStreamPlayer) obj3).applyVideoOutput((RtmpStreamPlayer.VideoOutput) obj2, (Runnable) obj);
                break;
            default:
                ((SavedMessagesController) obj3).saveDialogsCache((MessagesStorage) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ wv4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
