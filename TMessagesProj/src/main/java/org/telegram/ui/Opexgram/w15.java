package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.TimezonesController;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.TermsOfServiceView;
import org.telegram.ui.Components.TranslateAlert2;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.RtmpStreamActivity;
import org.telegram.ui.SettingsActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.StatisticActivity;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.ThemeSetUrlActivity;

public final /* synthetic */ class w15 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w15(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ProfileActivity) obj2).opex_lambda$processOnClickOrPress$77((TLRPC.TL_username) obj, tLObject, tL_error);
                break;
            case 1:
                ((ProfileActivity) obj2).opex_lambda$createView$31((int[]) obj, tLObject, tL_error);
                break;
            case 2:
                ((ProfileActivity) obj2).opex_lambda$didUploadPhoto$124((String) obj, tLObject, tL_error);
                break;
            case 3:
                ProfileGiftsContainer.f((ProfileGiftsContainer) obj2, (BaseFragment) obj, tLObject, tL_error);
                break;
            case 4:
                AndroidUtilities.runOnUIThread(new wv4(obj2, (Object) tL_error, obj, (byte) 10));
                break;
            case 5:
                ResaleGiftsFragment.ResaleGiftsList.c((ResaleGiftsFragment.ResaleGiftsList) obj2, (String) obj, tLObject, tL_error);
                break;
            case 6:
                ((RtmpStreamActivity) obj2).opex_lambda$getLink$21((String) obj, tLObject, tL_error);
                break;
            case 7:
                ((RtmpStreamActivity) obj2).opex_lambda$getLink$23((TLRPC.ChatFull) obj, tLObject, tL_error);
                break;
            case 8:
                SavedMessagesController.q((ArrayList) obj, (SavedMessagesController) obj2, tLObject, tL_error);
                break;
            case 9:
                SendMessagesHelper.f((SendMessagesHelper) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 10:
                ((SettingsActivity) obj2).opex_lambda$onClick$14((TLRPC.TL_attachMenuBot) obj, tLObject, tL_error);
                break;
            case 11:
                ((SettingsActivity) obj2).opex_lambda$didUploadPhoto$19((String) obj, tLObject, tL_error);
                break;
            case 12:
                ShareAlert.I0((ShareAlert) obj2, (Context) obj, tLObject, tL_error);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                StarGiftSheet.d1((StarGiftSheet) obj2, (AlertDialog) obj, tLObject, tL_error);
                break;
            case 14:
                StarGiftSheet.p3((StarGiftSheet) obj2, (fl5) obj, tLObject, tL_error);
                break;
            case 15:
                StarGiftSheet.L3(tLObject, tL_error, (TL_stars.InputSavedStarGift) obj, (StarGiftSheet) obj2);
                break;
            case 16:
                StarsController.r((Utilities.Callback) obj, tLObject, tL_error, (StarsController) obj2);
                break;
            case 17:
                StarsController.f((StarsController) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 18:
                StatisticActivity.ChartViewData.b((StatisticActivity.ChartViewData) obj2, (Utilities.Callback0Return) obj, tLObject, tL_error);
                break;
            case 19:
                StickerMakerView.b(tLObject, tL_error, (StickerMakerView.StickerUploader) obj, (StickerMakerView) obj2);
                break;
            case 20:
                StickersAlert.F0((MediaDataController) obj, tLObject, tL_error, (StickersAlert) obj2);
                break;
            case 21:
                StickersAlert.B0(tLObject, tL_error, (TLRPC.TL_messages_getAttachedStickers) obj, (StickersAlert) obj2);
                break;
            case 22:
                StoriesController.BotPreviewsList.v((StoriesController.BotPreviewsList) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 23:
                StoriesController.StoriesCollections.b((Utilities.Callback) obj, tLObject, tL_error, (StoriesController.StoriesCollections) obj2);
                break;
            case 24:
                TermsOfServiceView.a((TermsOfServiceView) obj2, (AlertDialog) obj, tLObject, tL_error);
                break;
            case 25:
                Theme.ThemeInfo.b((Theme.ThemeInfo) obj2, (Theme.ThemeInfo) obj, tLObject, tL_error);
                break;
            case 26:
                ((ThemeSetUrlActivity) obj2).opex_lambda$checkUrl$7((String) obj, tLObject, tL_error);
                break;
            case 27:
                ((ThemeSetUrlActivity) obj2).opex_lambda$saveTheme$12((TL_account.updateTheme) obj, tLObject, tL_error);
                break;
            case 28:
                ((TimezonesController) obj2).opex_lambda$load$1((SharedPreferences) obj, tLObject, tL_error);
                break;
            default:
                TranslateAlert2.l0(tLObject, tL_error, (TLRPC.TL_textWithEntities) obj, (TranslateAlert2) obj2);
                break;
        }
    }
}
