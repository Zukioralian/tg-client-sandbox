package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.JoinCallAlert;
import org.telegram.ui.FilterCreateActivity;
import org.telegram.ui.Stars.BotStarsController;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;

/* loaded from: classes.dex */
public final /* synthetic */ class d20 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d20(AlertDialog alertDialog, long j, AccountInstance accountInstance, MessagesStorage.BooleanCallback booleanCallback) {
        this.a = (byte) 2;
        this.d = alertDialog;
        this.b = j;
        this.c = accountInstance;
        this.e = booleanCallback;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((BotStarsController) obj3).opex_lambda$getConnectedBot$11((AlertDialog) obj2, this.b, (Utilities.Callback) obj, tLObject, tL_error);
                break;
            case 1:
                FilterCreateActivity.FilterInvitesBottomSheet.q0((BaseFragment) obj3, (MessagesController.DialogFilter) obj2, (Runnable) obj, this.b, tLObject, tL_error);
                break;
            case 2:
                JoinCallAlert.opex_lambda$checkFewUsers$1((AlertDialog) obj2, this.b, (AccountInstance) obj3, (MessagesStorage.BooleanCallback) obj, tLObject, tL_error);
                break;
            case 3:
                ((MessagesController) obj3).opex_lambda$addUsersToChannel$288((BaseFragment) obj2, (TLRPC.TL_channels_inviteToChannel) obj, this.b, tLObject, tL_error);
                break;
            case 4:
                ((MessagesController) obj3).opex_lambda$getSavedReactionTags$510(this.b, (TLRPC.messages_SavedReactionTags) obj2, (TLRPC.TL_messages_getSavedReactionTags) obj, tLObject, tL_error);
                break;
            case 5:
                ((MessagesController) obj3).opex_lambda$deleteSavedDialog$154(this.b, (int[]) obj2, (TLRPC.InputPeer) obj, tLObject, tL_error);
                break;
            case 6:
                ((StarGiftSheet) obj3).opex_lambda$doUpgrade$152((String) obj2, (TL_stars.InputSavedStarGift) obj, this.b, tLObject, tL_error);
                break;
            case 7:
                StarsController.B0((StarsController) obj3, (MessageObject) obj2, this.b, (Runnable) obj, tLObject, tL_error);
                break;
            default:
                ((TopicsController) obj3).opex_lambda$pinTopic$24((BaseFragment) obj2, this.b, (ArrayList) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ d20(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ d20(MessagesController messagesController, long j, Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.c = messagesController;
        this.b = j;
        this.d = obj;
        this.e = tLObject;
    }

    public /* synthetic */ d20(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }
}
