package org.telegram.ui.Opexgram;

import android.content.Context;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.FactCheckController;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChatLinkActivity;
import org.telegram.ui.ChatRightsEditActivity;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ReportBottomSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.Stories.recorder.StoryPrivacyBottomSheet;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.web.BotWebViewContainer;

/* loaded from: classes3.dex */
public final /* synthetic */ class n20 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n20(LoginActivity loginActivity, String str, String str2, String str3) {
        this.a = (byte) 6;
        this.b = loginActivity;
        this.d = str;
        this.e = str2;
        this.c = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((BotWebViewContainer) obj4).opex_lambda$onWebEventReceived$6((TLMethod_messages_requestUrlAuth) obj, (String) obj3, (String) obj2, tLObject, tL_error);
                break;
            case 1:
                ((ChatLinkActivity) obj4).opex_lambda$linkChat$13((AlertDialog[]) obj, (TLGen_Chat) obj3, (BaseFragment) obj2, tLObject, tL_error);
                break;
            case 2:
                ((ChatRightsEditActivity) obj4).opex_lambda$initTransfer$20((TLGen_InputCheckPasswordSRP) obj, (TwoStepVerificationActivity) obj3, (TLMethod_channels_editCreator_layer222) obj2, tLObject, tL_error);
                break;
            case 3:
                ((FactCheckController) obj4).opex_lambda$loadMissing$2((TLMethod_messages_getFactCheck) obj, (ArrayList) obj3, (HashMap) obj2, tLObject, tL_error);
                break;
            case 4:
                ((GiftSheet) obj4).opex_lambda$new$18((AlertDialog) obj, (r9) obj3, (Utilities.Callback) obj2, tLObject, tL_error);
                break;
            case 5:
                ((LocationController) obj4).opex_lambda$broadcastLastKnownLocation$7((LocationController.SharingLocationInfo) obj, (int[]) obj3, (TLMethod_messages_editMessage) obj2, tLObject, tL_error);
                break;
            case 6:
                ((LoginActivity) obj4).opex_lambda$tryResetAccount$33((String) obj3, (String) obj2, (String) obj, tLObject, tL_error);
                break;
            case 7:
                ((MessagesController) obj4).opex_lambda$didReceivedNotification$51((Theme.OverrideWallpaperInfo) obj, (TLGen_WallPaperSettings_wallPaperSettings) obj2, (String) obj3, tLObject, tL_error);
                break;
            case 8:
                ((MessagesController) obj4).opex_lambda$deleteUserChannelHistory$144((TLGen_Chat) obj, (TLGen_User) obj3, (TLGen_Chat) obj2, tLObject, tL_error);
                break;
            case 9:
                ((PeerStoriesView) obj4).opex_lambda$editPrivacy$56((Runnable) obj, (TL_stories.StoryItem) obj3, (StoryPrivacyBottomSheet.StoryPrivacy) obj2, tLObject, tL_error);
                break;
            case 10:
                ((PrivacyControlActivity) obj4).opex_lambda$applyCurrentPrivacySettings$17((boolean[]) obj, (TLGen_GlobalPrivacySettings) obj3, (TLMethod_account_setGlobalPrivacySettings) obj2, tLObject, tL_error);
                break;
            case 11:
                ((ReportBottomSheet) obj4).opex_lambda$submitOption$4((CharSequence) obj, (byte[]) obj2, (String) obj3, tLObject, tL_error);
                break;
            case 12:
                ((SecretChatHelper) obj4).opex_lambda$startSecretChat$30((Context) obj, (AlertDialog) obj3, (TLGen_User) obj2, tLObject, tL_error);
                break;
            case 13:
                ((SendMessagesHelper) obj4).opex_lambda$sendVote$35((MessageObject) obj, (String) obj3, (Runnable) obj2, tLObject, tL_error);
                break;
            case 14:
                ((StarGiftSheet) obj4).opex_lambda$openTransfer$164((GiftRecipientSheet[]) obj, (Long) obj3, (fl5) obj2, tLObject, tL_error);
                break;
            case 15:
                ((StarGiftSheet) obj4).opex_lambda$showDeleteDescriptionAlert$84((CharSequence) obj, (TL_stars.TL_starGiftUnique) obj3, (TLGen_InputInvoice_inputInvoiceStarGiftDropOriginalDetails) obj2, tLObject, tL_error);
                break;
            case 16:
                StarsController.y1((StarsController) obj4, (AlertDialog) obj, (TLGen_InputSavedStarGift) obj3, (Utilities.Callback) obj2, tLObject, tL_error);
                break;
            case 17:
                StarsController.W((StarsController) obj4, (MessageObject) obj, (TLGen_InputInvoice_inputInvoiceMessage) obj3, (Runnable) obj2, tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                StarsController.GiftsCollections.d((Utilities.Callback) obj2, tLObject, tL_error, (TLGen_StarGiftCollection) obj, (StarsController.GiftsCollections) obj4, (StarsController.GiftsList) obj3);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((StickersAlert) obj4).opex_lambda$new$4(this.c, (TLMethod_messages_getAttachedStickers) obj3, (w15) obj2, tLObject, tL_error);
                break;
            default:
                ((StoryEntry) obj4).opex_lambda$checkStickers$16((TL_stories.StoryItem) obj, (TLMethod_messages_getAttachedStickers) obj3, (w66) obj2, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ n20(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = str;
    }

    public /* synthetic */ n20(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
