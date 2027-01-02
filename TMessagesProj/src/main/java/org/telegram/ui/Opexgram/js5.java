package org.telegram.ui.Opexgram;
import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UnconfirmedAuthController;
import org.telegram.messenger.UserNameResolver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import org.telegram.tgnet.tl.TL_stars;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Charts.data.ChartData;
import org.telegram.ui.Components.ButtonSpan;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.TermsOfServiceView;
import org.telegram.ui.Components.TopicsTabsView;
import org.telegram.ui.Components.TranslateAlert2;
import org.telegram.ui.SettingsActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.StatisticActivity;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.TwoStepVerificationSetupActivity;
import org.telegram.ui.bots.SetupEmojiStatusSheet;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class js5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ js5(TermsOfServiceView termsOfServiceView, AlertDialog alertDialog, TLObject tLObject, TLRPC.TL_error tLRPC$TL_error) {
        this.a = (byte) 20;
        this.c = termsOfServiceView;
        this.e = alertDialog;
        this.b = tLObject;
        this.d = tLRPC$TL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                SettingsActivity.r(str, tLObject, (TLRPC.TL_error) obj3, (SettingsActivity) obj4);
                break;
            case 1:
                SetupEmojiStatusSheet.opex_lambda$askPermission$10((TLObject) obj2, (boolean[]) obj4, (Utilities.Callback2) obj3, (TLGen_UserFull) obj);
                break;
            case 2:
                ShareAlert.C0((ShareAlert) obj4, (AtomicReference) obj3, (NotificationCenter.NotificationCenterDelegate) obj2, (TLGen_Dialog) obj);
                break;
            case 3:
                ((StarGiftSheet) obj4).opex_lambda$addAttributeRow$47((boolean[]) obj3, (TLGen_StarGiftAttribute) obj2, (ButtonSpan.TextViewButtons[]) obj);
                break;
            case 4:
                ((StarGiftSheet) obj4).opex_lambda$refreshWalletCollectibleGift$167((TLObject) obj2, (TL_wallet.nftItem) obj3, (String) obj);
                break;
            case 5:
                ((StarGiftSheet) obj4).opex_lambda$openTransfer$161((TLObject) obj2, (Runnable) obj, (TLRPC.TL_error) obj3);
                break;
            case 6:
                ((StarGiftSheet) obj4).opex_lambda$openCrafting$4((MessageObject) obj3, (ArrayList) obj2, (TL_stars.StarGift) obj);
                break;
            case 7:
                ((StarGiftSheet) obj4).opex_lambda$doUpgrade$141((TLRPC.TL_error) obj3, (TLObject) obj2, (TLGen_InputSavedStarGift) obj);
                break;
            case 8:
                ((StarGiftSheet) obj4).opex_lambda$openTONTransferPassword$197((Runnable) obj3, (Browser.Progress) obj2, (TwoStepVerificationActivity) obj);
                break;
            case 9:
                StarGiftSheet.CraftTopView.c((Runnable) obj, (ArrayList) obj2, (TL_stars.StarGift) obj3, (StarGiftSheet.CraftTopView) obj4);
                break;
            case 10:
                StarsController.n1((Utilities.Callback) obj, (TLObject) obj2, (TLRPC.TL_error) obj3, (StarsController) obj4);
                break;
            case 11:
                StatisticActivity.ChartCell.h((StatisticActivity.ChartCell) obj4, (ChartData) obj3, (String) obj, (StatisticActivity.ZoomCancelable) obj2);
                break;
            case 12:
                StatisticActivity.ChartViewData.a((StatisticActivity.ChartViewData) obj4, (ChartData) obj3, (String) obj, (Utilities.Callback0Return) obj2);
                break;
            case 13:
                TLRPC.TL_error tLRPC$TL_error = (TLRPC.TL_error) obj3;
                StickerMakerView.s((TLObject) obj2, tLRPC$TL_error, (StickerMakerView.StickerUploader) obj, (StickerMakerView) obj4);
                break;
            case 14:
                StickerMakerView.B((StickerMakerView) obj4, (ArrayList) obj3, (Utilities.Callback) obj2, (StickerMakerView.SegmentedObject) obj);
                break;
            case 15:
                TLObject tLObject2 = (TLObject) obj2;
                StickersAlert.E0(tLObject2, (TLRPC.TL_error) obj3, (TLMethod_messages_getAttachedStickers) obj, (StickersAlert) obj4);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                TLObject tLObject3 = (TLObject) obj2;
                MediaDataController mediaDataController = (MediaDataController) obj;
                StickersAlert.K0(mediaDataController, tLObject3, (TLRPC.TL_error) obj3, (StickersAlert) obj4);
                break;
            case 17:
                StoriesController.StoriesCollections.d((Utilities.Callback) obj, (TLObject) obj2, (TLRPC.TL_error) obj3, (StoriesController.StoriesCollections) obj4);
                break;
            case 18:
                StoriesController.StoriesList.b((StoriesController.StoriesList) obj4, (ArrayList) obj3, (MessagesStorage) obj2, (ArrayList) obj);
                break;
            case 19:
                ((StoryEntry) obj4).opex_lambda$getVideoEditedInfo$9((String) obj, (int[][]) obj3, (Utilities.Callback) obj2);
                break;
            case 20:
                TermsOfServiceView.f((TermsOfServiceView) obj4, (AlertDialog) obj, (TLObject) obj2, (TLRPC.TL_error) obj3);
                break;
            case 21:
                Theme.i((TLObject) obj2, (Theme.ThemeAccent) obj4, (Theme.ThemeInfo) obj3, (TLRPC.TL_theme) obj);
                break;
            case 22:
                Theme.j((Utilities.Callback) obj4, (File) obj3, (String) obj, (String[]) obj2);
                break;
            case 23:
                TopicsTabsView.i((TopicsTabsView) obj4, (ItemOptions) obj3, (MessagesController) obj2, (TLRPC.TL_forumTopic) obj);
                break;
            case 24:
                TLObject tLObject4 = (TLObject) obj2;
                TranslateAlert2.o0(tLObject4, (TLRPC.TL_error) obj3, (TLRPC.TL_textWithEntities) obj, (TranslateAlert2) obj4);
                break;
            case 25:
                TwoStepVerificationActivity.h((TwoStepVerificationActivity) obj4, (byte[]) obj3, (TLObject) obj2, (byte[]) obj);
                break;
            case 26:
                String str2 = (String) obj;
                TwoStepVerificationSetupActivity.y(str2, (TLObject) obj2, (TLRPC.TL_error) obj3, (TwoStepVerificationSetupActivity) obj4);
                break;
            case 27:
                UnconfirmedAuthController.e((UnconfirmedAuthController) obj4, (ArrayList) obj3, (HashSet) obj2, (ArrayList) obj);
                break;
            case 28:
                UserNameResolver.b((String) obj, (UserNameResolver) obj4, (TLObject) obj2, (TLRPC.TL_error) obj3);
                break;
            default:
                VideoAds.q((Context) obj3, (VideoAds) obj4, (TLGen_SponsoredMessage) obj2, (ItemOptions) obj);
                break;
        }
    }

    public /* synthetic */ js5(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = str;
        this.b = obj3;
    }

    public /* synthetic */ js5(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.e = str;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ js5(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tLRPC$TL_error, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tLObject;
        this.e = obj2;
        this.d = tLRPC$TL_error;
    }

    public /* synthetic */ js5(Object obj, TLObject tLObject, TLObject tLObject2, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tLObject;
        this.d = tLObject2;
        this.e = obj2;
    }

    public /* synthetic */ js5(TLObject tLObject, Object obj, Object obj2, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = obj;
        this.d = obj2;
        this.e = tLObject2;
    }

    public /* synthetic */ js5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
