package org.telegram.ui.Opexgram;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LoginActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class v70 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ v70(TLGen_InputGroupCall inputGroupCall, int i, String[] strArr, FrameLayout frameLayout, LinkSpanDrawable.LinksTextView linksTextView, BottomSheet bottomSheet, Theme.ResourcesProvider resourcesProvider) {
        this.a = (byte) 0;
        this.b = i;
        this.c = inputGroupCall;
        this.d = strArr;
        this.e = frameLayout;
        this.f = linksTextView;
        this.g = bottomSheet;
        this.h = resourcesProvider;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                CallLogActivity.opex_lambda$showCallLinkSheet$23(this.b, (TLGen_InputGroupCall) obj6, (String[]) obj5, (FrameLayout) obj4, (LinkSpanDrawable.LinksTextView) obj3, (BottomSheet) obj2, (Theme.ResourcesProvider) obj, tLObject, tL_error);
                break;
            case 1:
                ((ExternalActionActivity) obj6).opex_lambda$handleIntent$10((int[]) obj5, this.b, (AlertDialog) obj4, (TLMethod_account_getAuthorizationForm) obj3, (String) obj2, (String) obj, tLObject, tL_error);
                break;
            case 2:
                ((ExternalActionActivity) obj6).opex_lambda$handleIntent$7((AlertDialog) obj5, this.b, (TLGen_account_AuthorizationForm) obj4, (TLMethod_account_getAuthorizationForm) obj3, (String) obj2, (String) obj, tLObject, tL_error);
                break;
            default:
                ((LoginActivity.LoginPayView) obj6).opex_lambda$setParams$27((k15) obj5, this.b, (n15) obj4, (TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode) obj3, (String) obj2, (TLMethod_payments_canPurchaseStore) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ v70(KeyEvent.Callback callback, Object obj, int i, Object obj2, TLObject tLObject, String str, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = tLObject;
        this.g = str;
        this.h = obj3;
    }
}
