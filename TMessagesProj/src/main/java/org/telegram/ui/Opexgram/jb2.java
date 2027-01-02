package org.telegram.ui.Opexgram;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import org.telegram.messenger.ChannelBoostsController;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.NavBottomSheet;
import org.telegram.ui.Wallet.NewBottomSheet;

public final /* synthetic */ class jb2 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ jb2(LaunchActivity launchActivity, Browser.Progress progress, Runnable runnable, ChannelBoostsController channelBoostsController, Long l, ChatMessageCell chatMessageCell) {
        this.a = (byte) 2;
        this.b = launchActivity;
        this.c = progress;
        this.e = runnable;
        this.f = channelBoostsController;
        this.g = l;
        this.d = chatMessageCell;
    }

    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                GramWalletTonConnect.g0((ButtonWithCounterView) obj7, (ButtonWithCounterView) obj6, (ImageView) obj5, (NewBottomSheet) obj4, (Theme.ResourcesProvider) obj3, (Runnable) obj2, (String) obj);
                break;
            case 1:
                GramWalletTonConnect.h((ButtonWithCounterView) obj7, (ButtonWithCounterView) obj6, (NavBottomSheet) obj5, (Theme.ResourcesProvider) obj3, (Runnable) obj2, (GramWalletTonConnect.Pending) obj4, (String) obj);
                break;
            case 2:
                ((LaunchActivity) obj7).opex_lambda$processBoostDialog$130((Browser.Progress) obj6, (Runnable) obj2, (ChannelBoostsController) obj5, (Long) obj4, (ChatMessageCell) obj3, (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 3:
                ((LaunchActivity) obj7).opex_lambda$processBoostDialog$129((Browser.Progress) obj6, (Long) obj5, (TL_stories.TL_premium_boostsStatus) obj4, (ChatMessageCell) obj3, (Runnable) obj2, (ChannelBoostsController.CanApplyBoost) obj);
                break;
            case 4:
                ((NewsLinks) obj7).opex_lambda$showPhoneMenu$49((LinkSpanDrawable.LinksTextView) obj6, (String) obj5, (TLRPC.TL_contact) obj4, (ContactsController) obj3, (CharacterStyle) obj2, (TLRPC.User) obj);
                break;
            default:
                OAuthSheet.opex_lambda$handle$19((BottomSheet[]) obj7, (boolean[]) obj6, (TL_wallet.inputTonConnectOauthSession[]) obj5, (TLRPC.TL_urlAuthResultRequest) obj4, (BottomSheet) obj3, (Runnable) obj2, (TL_wallet.inputTonConnectOauthSession) obj);
                break;
        }
    }

    public /* synthetic */ jb2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.f = obj3;
        this.g = obj4;
        this.d = obj5;
        this.e = obj6;
    }

    public /* synthetic */ jb2(ButtonWithCounterView buttonWithCounterView, ButtonWithCounterView buttonWithCounterView2, NavBottomSheet navBottomSheet, Theme.ResourcesProvider resourcesProvider, Runnable runnable, GramWalletTonConnect.Pending pending) {
        this.a = (byte) 1;
        this.b = buttonWithCounterView;
        this.c = buttonWithCounterView2;
        this.f = navBottomSheet;
        this.d = resourcesProvider;
        this.e = runnable;
        this.g = pending;
    }
}
