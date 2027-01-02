package org.telegram.ui.Opexgram;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.Premium.boosts.UserSelectorBottomSheet;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.SuggestBirthdayActionLayout;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.StatisticActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* loaded from: classes2.dex */
public final /* synthetic */ class iz5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ iz5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((StarGiftSheet) obj3).opex_lambda$show$130((TLRPC.TL_messageActionStarGift) obj2, (AlertDialog) obj, tLObject, tL_error);
                break;
            case 1:
                ((StarGiftSheet) obj3).opex_lambda$onResellPressed$35((Browser.Progress) obj2, (TL_stars.TL_starGiftUnique) obj, tLObject, tL_error);
                break;
            case 2:
                ((StarGiftSheet) obj3).opex_lambda$refreshWalletCollectibleGift$168((TL_wallet.nftItem) obj2, (String) obj, tLObject, tL_error);
                break;
            case 3:
                ((StatisticActivity.ChartCell) obj3).opex_lambda$onZoomed$1((String) obj2, (StatisticActivity.ZoomCancelable) obj, tLObject, tL_error);
                break;
            case 4:
                ((StickersAlert) obj3).opex_lambda$checkUrlAvailable$46((String) obj2, (TextView) obj, tLObject, tL_error);
                break;
            case 5:
                ((SuggestBirthdayActionLayout) obj3).opex_lambda$open$1((TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tLObject, tL_error);
                break;
            case 6:
                Theme.k((Theme.ThemeAccent) obj3, (Theme.ThemeInfo) obj2, (TLRPC.TL_theme) obj, tLObject, tL_error);
                break;
            case 7:
                ((TwoStepVerificationActivity) obj3).opex_lambda$processDone$34((byte[]) obj2, (byte[]) obj, tLObject, tL_error);
                break;
            case 8:
                ((UserSelectorBottomSheet) obj3).opex_lambda$openBirthdaySetup$28((TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tLObject, tL_error);
                break;
            case 9:
                ((VoIPService) obj3).opex_lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) obj2, (TL_phone.exportGroupCallInvite) obj, tLObject, tL_error);
                break;
            case 10:
                VoIPService.opex_lambda$startConferenceGroupCall$52((ArrayList) obj3, (ArrayList) obj2, (sy6) obj, tLObject, tL_error);
                break;
            default:
                VoIPService.opex_lambda$startConferenceGroupCall$44((ArrayList) obj3, (ArrayList) obj2, (sy6) obj, tLObject, tL_error);
                break;
        }
    }
}
