package org.telegram.ui.Opexgram;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;

import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChannelAdminLogActivity;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ButtonSpan;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.web.BotWebViewContainer;

import org.telegram.messenger.MessageObject;
public final /* synthetic */ class q20 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q20(String str, Utilities.Callback2 callback2, AlertDialog alertDialog, GramWallet.SecretPhrase secretPhrase, GramWallet gramWallet) {
        this.a = (byte) 5;
        this.b = gramWallet;
        this.c = alertDialog;
        this.e = secretPhrase;
        this.f = callback2;
        this.d = str;
    }

    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                String str = (String) obj4;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                File file = (File) obj;
                BotWebViewContainer.E(file, str, str2, str3, (AlertDialog) obj5, (BotWebViewContainer) obj6);
                break;
            case 1:
                ((ChannelAdminLogActivity) obj6).opex_lambda$createMenu$16((ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (sb0) obj3, (TLRPC.ChannelParticipant) obj);
                break;
            case 2:
                ((ChatActivity) obj6).opex_lambda$didPressPhoneNumber$508((ChatMessageCell) obj5, (String) obj4, (TLGen_Contact) obj2, (CharacterStyle) obj3, (TLGen_User) obj);
                break;
            case 3:
                ((ChatActivity) obj6).opex_lambda$createView$42((TLRPC.TL_document) obj5, (String) obj4, this.e, (MessageObject.SendAnimationData) obj3, (Long) obj);
                break;
            case 4:
                ((DialogsActivity) obj6).opex_lambda$createGroupForThis$79((AlertDialog) obj5, (Long) obj4, (ChannelCreateActivity) obj2, (BaseFragment) obj3, (Runnable) obj);
                break;
            case 5:
                GramWallet.h((GramWallet) obj6, (AlertDialog) obj5, (GramWallet.SecretPhrase) obj2, (Utilities.Callback2) obj3, (String) obj4, (GramWallet.SecretPhrase) obj);
                break;
            default:
                StarGiftSheet.o2((StarGiftSheet) obj6, (TL_stars.StarGift) obj5, (TLGen_StarGiftAttribute) obj4, (ButtonSpan.TextViewButtons[]) obj2, (boolean[]) obj3, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ q20(NotificationCenter.NotificationCenterDelegate notificationCenterDelegate, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = notificationCenterDelegate;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
