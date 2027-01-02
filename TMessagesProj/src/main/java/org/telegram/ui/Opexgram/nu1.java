package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.util.Pair;
import android.widget.OverScroller;
import android.widget.ScrollView;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.FileLoadOperation;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLoaderPriorityQueue;
import org.telegram.messenger.FilePathDatabase;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Business.GreetMessagesActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.FilterGLThread;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.ImageUpdater;
import org.telegram.ui.Components.InviteLinkBottomSheet;
import org.telegram.ui.Components.InviteMembersBottomSheet;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.voip.GroupCallMiniTextureView;
import org.telegram.ui.Components.voip.GroupCallRenderersContainer;
import org.telegram.ui.FilterCreateActivity;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.GroupCreateActivity;
import org.telegram.ui.IntroActivity;
import org.telegram.ui.InviteContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.HintView2;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.GramWalletWidget;

public final /* synthetic */ class nu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nu1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                FileLoader.k((FileLoader) obj3, (TLRPC.Document) obj2, obj);
                break;
            case 1:
                FileLoader.m((FileLoader) obj3, (TLRPC.FileLocation) obj2, (String) obj);
                break;
            case 2:
                FileLoader.i((FileLoadOperation) obj, (FileLoader) obj3, (FileLoaderPriorityQueue) obj2);
                break;
            case 3:
                FilePathDatabase.h((FilePathDatabase) obj3, (File) obj2, (FilePathDatabase.FileMeta) obj);
                break;
            case 4:
                ((FilterCreateActivity) obj3).opex_lambda$onClickCreateLink$11((TLRPC.TL_error) obj2, (TLObject) obj);
                break;
            case 5:
                FilterCreateActivity.FilterInvitesBottomSheet.p0((TLObject) obj, (TLRPC.TL_error) obj2, (FilterCreateActivity.FilterInvitesBottomSheet) obj3);
                break;
            case 6:
                FilterGLThread.h((FilterGLThread) obj3, (Bitmap[]) obj2, (CountDownLatch) obj);
                break;
            case 7:
                ArrayList arrayList = (ArrayList) obj;
                FolderBottomSheet.m0(arrayList, (BaseFragment) obj2, (FolderBottomSheet) obj3);
                break;
            case 8:
                FolderBottomSheet.D0((FolderBottomSheet) obj3, (TLObject) obj2, (Pair) obj);
                break;
            case 9:
                GiftRecipientSheet.B0((GiftRecipientSheet) obj3, (String) obj2, (TLObject) obj);
                break;
            case 10:
                GiftSheet.H0((GiftSheet) obj3, (ResaleGiftsFragment.BalancePill) obj2, (ItemOptions) obj);
                break;
            case 11:
                GramWallet.t((GramWallet) obj3, (String) obj2, (GramWallet.AddressInfo) obj);
                break;
            case 12:
                GramWalletTonConnect.d0((GramWalletTonConnect.ConnectRequest) obj3, (Utilities.Callback) obj2, (String) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                GramWalletTonConnect.R((GramWalletTonConnect) obj3, (TL_wallet.tonConnectSession) obj2, (Utilities.Callback) obj);
                break;
            case 14:
                GramWalletTonConnect.y((Utilities.Callback2) obj3, (TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                break;
            case 15:
                GramWalletTonConnect.A((ScrollView) obj3, (GramWalletTonConnect.Pending) obj2, (ButtonWithCounterView) obj);
                break;
            case 16:
                GramWalletTonConnect.w0((GramWalletTonConnect) obj3, (gj) obj2, (TL_wallet.tonConnectSession) obj);
                break;
            case 17:
                GramWalletTonConnect.z0((GramWalletTonConnect) obj3, (GramWalletTonConnect.ConnectRequest) obj2, (Utilities.Callback) obj);
                break;
            case 18:
                GramWalletWidget.h((uj) obj3, (boolean[]) obj2, (GramWalletWidget.Delegate) obj);
                break;
            case 19:
                ((GreetMessagesActivity) obj3).opex_lambda$processDone$1((TLRPC.TL_error) obj2, (TLObject) obj);
                break;
            case 20:
                GroupCallRenderersContainer.d((GroupCallRenderersContainer) obj3, (GroupCallMiniTextureView) obj2, (GroupCallMiniTextureView) obj);
                break;
            case 21:
                GroupCreateActivity.GroupCreateAdapter.f((GroupCreateActivity.GroupCreateAdapter) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 22:
                HintView2.a((HintView2) obj3, (LinkSpanDrawable) obj2, (ClickableSpan) obj);
                break;
            case 23:
                ImageUpdater.a((ImageUpdater) obj3, (String) obj2, (Uri) obj);
                break;
            case 24:
                ((IntroActivity) obj3).opex_lambda$checkContinueText$3((TLRPC.TL_langPackString) obj2, (String) obj);
                break;
            case 25:
                InviteContactsActivity.InviteAdapter.a((InviteContactsActivity.InviteAdapter) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 26:
                InviteLinkBottomSheet.k0((InviteLinkBottomSheet) obj3, (TLRPC.User) obj2, (BaseFragment) obj);
                break;
            case 27:
                TLObject tLObject = (TLObject) obj;
                InviteMembersBottomSheet.o0(tLObject, (TLRPC.TL_error) obj2, (InviteMembersBottomSheet) obj3);
                break;
            case 28:
                ItemOptions.p((ItemOptions) obj3, (OverScroller) obj2, (Runnable[]) obj);
                break;
            default:
                LaunchActivity.opex_lambda$openNoPaidMessagesChat$47((TLRPC.TL_error) obj3, (ChatActivity) obj2, (TLRPC.User) obj);
                break;
        }
    }
}
