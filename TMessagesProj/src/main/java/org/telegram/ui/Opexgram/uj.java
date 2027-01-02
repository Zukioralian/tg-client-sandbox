package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.StickersDialogs;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.GramWalletWidget;

public final /* synthetic */ class uj implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;

    public /* synthetic */ uj(int i, kw kwVar, String str, String str2, String str3, List list, LoginActivity.LoginPayView loginPayView) {
        this.a = (byte) 10;
        this.d = loginPayView;
        this.f = str;
        this.e = kwVar;
        this.b = list;
        this.h = str2;
        this.l = str3;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.b;
        Object obj3 = this.l;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                ((ArticleViewer) obj6).opex_lambda$openWebpageUrlInternal$11(this.c, (Browser.Progress) obj5, (TLObject) obj2, (String) obj4, (Utilities.Callback0Return) obj, (TLRPC.TL_messages_getWebPage) obj3);
                break;
            case 1:
                CallLogActivity.opex_lambda$createCallLink$30((TLObject) obj2, (AlertDialog) obj6, (Context) obj5, this.c, (TL_phone.exportGroupCallInvite) obj4, (Theme.ResourcesProvider) obj, (Runnable) obj3);
                break;
            case 2:
                CallLogActivity.opex_lambda$showCallLinkSheet$24((TLRPC.InputGroupCall) obj6, this.c, (String[]) obj5, (FrameLayout) obj2, (LinkSpanDrawable.LinksTextView) obj4, (BottomSheet) obj, (Theme.ResourcesProvider) obj3);
                break;
            case 3:
                ChatUsersActivity.opex_lambda$loadChatParticipants$32((TLRPC.TL_error) obj6, (TLObject) obj2, (ArrayList) obj5, this.c, (AtomicInteger) obj4, (ArrayList) obj, (Runnable) obj3);
                break;
            case 4:
                GramWalletTonConnect.O((GramWalletTonConnect) obj6, (GramWalletTonConnect.Pending) obj5, this.c, this.b, (String) obj4, (GramWallet.SecretPhrase) obj, (Utilities.Callback) obj3);
                break;
            case 5:
                GramWalletWidget.f((boolean[]) obj6, (Context) obj5, this.c, (TLRPC.User) obj2, (JSONObject) obj4, (Theme.ResourcesProvider) obj, (GramWalletWidget.Delegate) obj3);
                break;
            case 6:
                ((LaunchActivity) obj6).opex_lambda$runLinkRequest$91((TLRPC.TL_error) obj5, (TLObject) obj2, this.c, (AlertDialog) obj, (Runnable) obj3, (String) obj4);
                break;
            case 7:
                ((LaunchActivity) obj6).opex_lambda$openNoPaidMessagesContactLink$44((TLObject) obj2, (Browser.Progress) obj5, (TLRPC.TL_error) obj, (MessagesController) obj3, this.c, (String) obj4);
                break;
            case 8:
                ((LaunchActivity) obj6).opex_lambda$processAttachMenuBot$133((TLObject) obj2, this.c, (DialogsActivity) obj5, (BaseFragment) obj, (TLRPC.User) obj3, (String) obj4);
                break;
            case 9:
                ((LaunchActivity) obj6).opex_lambda$runLinkRequest$63((TLRPC.TL_error) obj5, (TLObject) obj2, (TLRPC.TL_inputInvoiceSlug) obj, (Runnable) obj3, this.c, (String) obj4);
                break;
            case 10:
                ((LoginActivity.LoginPayView) obj6).opex_lambda$setParams$28((String) obj4, (kw) obj5, (List) obj2, (String) obj, (String) obj3, this.c);
                break;
            case 11:
                ((ProfileActivity) obj6).opex_lambda$processOnClickOrPress$88((View) obj5, (String) obj4, this.c, (boolean[]) obj2, (String[]) obj, (String) obj3);
                break;
            case 12:
                ProfileGiftsContainer.m((ProfileGiftsContainer) obj6, this.c, (String) obj4, (TL_stars.TL_starGiftCollection) obj5, (Context) obj2, (Theme.ResourcesProvider) obj, (BaseFragment) obj3);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                SendMessagesHelper.o0((SendMessagesHelper) obj6, (TLObject) obj2, (TLRPC.InputFile) obj5, (TLRPC.InputMedia) obj, (SendMessagesHelper.DelayedMessage) obj3, this.c, (String) obj4);
                break;
            default:
                int i = this.c;
                StickersDialogs.d((AlertDialog) obj6, i, (TLRPC.Document) obj5, this.h, (TLRPC.TL_stickers_addStickerToSet) obj3, (TLObject) obj2, (TLRPC.TL_error) obj4);
                break;
        }
    }

    public /* synthetic */ uj(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
        this.h = obj5;
        this.l = obj6;
    }

    public /* synthetic */ uj(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.b = obj3;
        this.f = obj4;
        this.h = obj5;
        this.l = obj6;
    }

    public /* synthetic */ uj(NotificationCenter.NotificationCenterDelegate notificationCenterDelegate, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.d = notificationCenterDelegate;
        this.b = tLObject;
        this.e = obj;
        this.h = tLObject2;
        this.l = obj2;
        this.c = i;
        this.f = str;
    }

    public /* synthetic */ uj(TLObject tLObject, AlertDialog alertDialog, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, Theme.ResourcesProvider resourcesProvider, Runnable runnable) {
        this.a = (byte) 1;
        this.b = tLObject;
        this.d = alertDialog;
        this.e = context;
        this.c = i;
        this.f = exportgroupcallinvite;
        this.h = resourcesProvider;
        this.l = runnable;
    }

    public /* synthetic */ uj(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, Runnable runnable) {
        this.a = (byte) 3;
        this.d = tL_error;
        this.b = tLObject;
        this.e = arrayList;
        this.c = i;
        this.f = atomicInteger;
        this.h = arrayList2;
        this.l = runnable;
    }

    public /* synthetic */ uj(AlertDialog alertDialog, int i, TLRPC.Document document, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 14;
        this.d = alertDialog;
        this.b = tLObject;
        this.c = i;
        this.e = document;
        this.f = tL_error;
        this.h = obj;
        this.l = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ uj(ProfileGiftsContainer profileGiftsContainer, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, Theme.ResourcesProvider resourcesProvider, BaseFragment baseFragment) {
        this.a = (byte) 12;
        this.d = profileGiftsContainer;
        this.c = i;
        this.f = str;
        this.e = tL_starGiftCollection;
        this.b = context;
        this.h = resourcesProvider;
        this.l = baseFragment;
    }

    public /* synthetic */ uj(LaunchActivity launchActivity, TLObject tLObject, int i, DialogsActivity dialogsActivity, BaseFragment baseFragment, TLRPC.User user, String str) {
        this.a = (byte) 8;
        this.d = launchActivity;
        this.b = tLObject;
        this.c = i;
        this.e = dialogsActivity;
        this.h = baseFragment;
        this.l = user;
        this.f = str;
    }

    public /* synthetic */ uj(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, AlertDialog alertDialog, Runnable runnable, String str) {
        this.a = (byte) 6;
        this.d = launchActivity;
        this.e = tL_error;
        this.b = tLObject;
        this.c = i;
        this.h = alertDialog;
        this.l = runnable;
        this.f = str;
    }

    public /* synthetic */ uj(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, Runnable runnable, int i, String str) {
        this.a = (byte) 9;
        this.d = launchActivity;
        this.e = tL_error;
        this.b = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.l = runnable;
        this.c = i;
        this.f = str;
    }

    public /* synthetic */ uj(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
        this.a = (byte) 11;
        this.d = profileActivity;
        this.e = view;
        this.f = str;
        this.c = i;
        this.b = zArr;
        this.h = strArr;
        this.l = str2;
    }
}
