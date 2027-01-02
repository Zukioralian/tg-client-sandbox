package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;



import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Components.JoinCallAlert;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stars.BotStarsController;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsReactionsSheet;
import org.telegram.utils.twidget.WidgetMedia;
import org.telegram.utils.twidget.WidgetSandboxMessage;

public final /* synthetic */ class z10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z10(long j, MessagesController messagesController, TLObject tLObject, TLRPC.TL_error tL_error, StarsController.PendingPaidReactions pendingPaidReactions) {
        this.a = (byte) 20;
        this.d = pendingPaidReactions;
        this.c = tLObject;
        this.e = messagesController;
        this.f = tL_error;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                BotStarsController.a((BotStarsController) obj4, (AlertDialog) obj3, (TLObject) obj, this.b, (Utilities.Callback) obj2);
                break;
            case 1:
                ChatUsersActivity.K((ChatUsersActivity) obj4, this.b, (TLRPC.TL_chatBannedRights) obj3, (String) obj2, (TLObject) obj);
                break;
            case 2:
                ChatUsersActivity.m((ChatUsersActivity) obj4, this.b, (TLRPC.TL_chatAdminRights) obj3, (String) obj2, (TLObject) obj);
                break;
            case 3:
                long j = this.b;
                ConferenceCall.j(j, (Runnable) obj2, (ConferenceCall) obj4, (TLObject) obj, (TLRPC.TL_error) obj3);
                break;
            case 4:
                DialogsBotsAdapter.PopularBots.f((DialogsBotsAdapter.PopularBots) obj4, (MessagesStorage) obj3, (ArrayList) obj, this.b, (String) obj2);
                break;
            case 5:
                DialogsBotsAdapter.PopularBots.d((DialogsBotsAdapter.PopularBots) obj4, (ArrayList) obj3, this.b, (String) obj, (Runnable) obj2);
                break;
            case 6:
                Context context = (Context) obj;
                GiftSheet.J0((GiftSheet) obj4, (StarsController.GiftsList) obj3, this.b, (Utilities.Callback) obj2, context);
                break;
            case 7:
                JoinCallAlert.o0((AlertDialog) obj3, (TLObject) obj, this.b, (AccountInstance) obj4, (MessagesStorage.BooleanCallback) obj2);
                break;
            case 8:
                ((MessagesController) obj4).opex_lambda$getSponsoredMessages$463((ArrayList) obj3, this.b, (MessagesController.SponsoredMessagesInfo) obj, (Integer) obj2);
                break;
            case 9:
                ((MessagesController) obj4).opex_lambda$addUserToChat$321((TLGen_Updates) obj3, (Utilities.Callback) obj2, (TLGen_messages_InvitedUsers) obj, this.b);
                break;
            case 10:
                ((MessagesController) obj4).opex_lambda$getSavedReactionTags$509((TLObject) obj, this.b, (TLGen_messages_SavedReactionTags) obj3, (TLMethod_messages_getSavedReactionTags) obj2);
                break;
            case 11:
                ((MessagesController) obj4).opex_lambda$reportNotSpam$87((TLRPC.TL_error) obj3, (TLObject) obj, this.b, (Utilities.Callback2) obj2);
                break;
            case 12:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                long j2 = this.b;
                PhotoViewer.X1(j2, bitmap, str, (MediaController.PhotoEntry) obj3, (PhotoViewer) obj4);
                break;
            case 13:
                ProfileActivity.q1((ProfileActivity) obj4, (boolean[]) obj3, (ArrayList) obj, (boolean[]) obj2, this.b);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((SendMessagesHelper) obj4).opex_lambda$prepareImportHistory$115((ArrayList) obj3, this.b, (Uri) obj, (MessagesStorage.LongCallback) obj2);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((SendMessagesHelper) obj4).opex_lambda$prepareImportHistory$114((HashMap) obj3, this.b, (SendMessagesHelper.ImportingHistory) obj, (MessagesStorage.LongCallback) obj2);
                break;
            case 16:
                long j3 = this.b;
                StarGiftSheet.Q1(j3, (Browser.Progress) obj3, (TLObject) obj, (TLRPC.TL_error) obj2, (StarGiftSheet) obj4);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                StarsController.D((StarsController) obj4, (TLObject) obj, (MessageObject) obj3, this.b, (Runnable) obj2);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                StarsController.h((StarsController) obj4, (Utilities.Callback2) obj3, this.b, this.c, (TLRPC.TL_textWithEntities) obj2);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                StarsController.e1((ProfileActivity) obj4, (TL_stars.StarGift) obj3, (SpannableStringBuilder) obj, this.b, (String) obj2);
                break;
            case 20:
                MessagesController messagesController = (MessagesController) obj3;
                long j4 = this.b;
                StarsController.PendingPaidReactions.b(j4, messagesController, (TLObject) obj, (TLRPC.TL_error) obj2, (StarsController.PendingPaidReactions) obj4);
                break;
            case 21:
                StarsReactionsSheet.m0((StarsReactionsSheet) obj4, this.b, (StarsController) obj3, (MessageObject) obj, (ChatActivity) obj2);
                break;
            default:
                WidgetMedia.f((boolean[]) obj4, (ConnectionsManager) obj3, (int[]) obj, (WidgetSandboxMessage) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ z10(long j, Runnable runnable, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = conferenceCall;
        this.b = j;
        this.c = tLObject;
        this.e = tL_error;
        this.f = runnable;
    }

    public /* synthetic */ z10(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ z10(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ z10(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }

    public /* synthetic */ z10(MessagesController messagesController, TLObject tLObject, long j, TLGen_messages_SavedReactionTags messages_savedreactiontags, TLMethod_messages_getSavedReactionTags tLRPC$TL_messages_getSavedReactionTags) {
        this.a = (byte) 10;
        this.d = messagesController;
        this.c = tLObject;
        this.b = j;
        this.e = messages_savedreactiontags;
        this.f = tLRPC$TL_messages_getSavedReactionTags;
    }

    public /* synthetic */ z10(MessagesController messagesController, TLGen_Updates updates, Utilities.Callback callback, TLGen_messages_InvitedUsers tLRPC$TL_messages_invitedUsers, long j) {
        this.a = (byte) 9;
        this.d = messagesController;
        this.e = updates;
        this.f = callback;
        this.c = tLRPC$TL_messages_invitedUsers;
        this.b = j;
    }

    public /* synthetic */ z10(AlertDialog alertDialog, TLObject tLObject, long j, AccountInstance accountInstance, MessagesStorage.BooleanCallback booleanCallback) {
        this.a = (byte) 7;
        this.e = alertDialog;
        this.c = tLObject;
        this.b = j;
        this.d = accountInstance;
        this.f = booleanCallback;
    }

    public /* synthetic */ z10(ChatUsersActivity chatUsersActivity, long j, TLObject tLObject, String str, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = chatUsersActivity;
        this.b = j;
        this.e = tLObject;
        this.f = str;
        this.c = tLObject2;
    }

    public /* synthetic */ z10(GiftSheet giftSheet, StarsController.GiftsList giftsList, long j, Utilities.Callback callback, Context context) {
        this.a = (byte) 6;
        this.d = giftSheet;
        this.e = giftsList;
        this.b = j;
        this.f = callback;
        this.c = context;
    }

    public /* synthetic */ z10(StarsController starsController, TLObject tLObject, MessageObject messageObject, long j, Runnable runnable) {
        this.a = (byte) 17;
        this.d = starsController;
        this.c = tLObject;
        this.e = messageObject;
        this.b = j;
        this.f = runnable;
    }

    public /* synthetic */ z10(StarsReactionsSheet starsReactionsSheet, long j, StarsController starsController, MessageObject messageObject, ChatActivity chatActivity) {
        this.a = (byte) 21;
        this.d = starsReactionsSheet;
        this.b = j;
        this.e = starsController;
        this.c = messageObject;
        this.f = chatActivity;
    }
}
