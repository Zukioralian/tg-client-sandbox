package org.telegram.ui.Opexgram;
import android.content.Context;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.telegram.messenger.TranslateController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.TranslateButton;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;

public final /* synthetic */ class ta2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object p;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ta2(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, BottomSheet bottomSheet, BottomSheet[] bottomSheetArr, Context context, int[] iArr, Theme.ResourcesProvider resourcesProvider, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, fa faVar) {
        this.a = (byte) 2;
        this.l = tL_urlAuthResultRequest;
        this.b = bottomSheet;
        this.c = bottomSheetArr;
        this.d = context;
        this.e = iArr;
        this.f = resourcesProvider;
        this.h = zArr;
        this.n = inputtonconnectoauthsessionArr;
        this.p = faVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.p;
        Object obj2 = this.n;
        Object obj3 = this.l;
        Object obj4 = this.h;
        Object obj5 = this.f;
        Object obj6 = this.d;
        Object obj7 = this.e;
        Object obj8 = this.c;
        Object obj9 = this.b;
        switch (b) {
            case 0:
                GramWalletTonConnect.V((GramWalletTonConnect) obj9, (GramWallet.SecretPhrase) obj8, (TL_wallet.tonConnectSession) obj6, (String) obj7, (byte[]) obj5, (JSONArray) obj4, (TLRPC.TL_urlAuthResultRequest) obj3, (TL_wallet.tonConnectChallenge) obj2, (Utilities.Callback2) obj);
                break;
            case 1:
                ((NotificationsCustomSettingsActivity) obj9).opex_lambda$loadExceptions$19((ArrayList) obj8, (ArrayList) obj6, (ArrayList) obj7, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 2:
                OAuthSheet.opex_lambda$handle$21((TLRPC.TL_urlAuthResultRequest) obj3, (BottomSheet) obj9, (BottomSheet[]) obj8, (Context) obj6, (int[]) obj7, (Theme.ResourcesProvider) obj5, (boolean[]) obj4, (TL_wallet.inputTonConnectOauthSession[]) obj2, (fa) obj);
                break;
            default:
                TranslateButton.k((TranslateButton) obj9, (boolean[]) obj8, (String) obj7, (LinearLayout) obj6, (ArrayList) obj5, (String) obj4, (TranslateController) obj3, (ActionBarPopupWindow) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ ta2(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = serializable;
        this.f = obj4;
        this.h = obj5;
        this.l = obj6;
        this.n = obj7;
        this.p = obj8;
    }

    public /* synthetic */ ta2(TranslateButton translateButton, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, TranslateController translateController, ActionBarPopupWindow actionBarPopupWindow, ArrayList arrayList2) {
        this.a = (byte) 3;
        this.b = translateButton;
        this.c = zArr;
        this.e = str;
        this.d = linearLayout;
        this.f = arrayList;
        this.h = str2;
        this.l = translateController;
        this.n = actionBarPopupWindow;
        this.p = arrayList2;
    }
}
