package org.telegram.ui.Opexgram;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.messenger.FactCheckController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.CreateGroupCallSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.TwoStepVerificationActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class nd0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nd0(StarGiftSheet starGiftSheet, Utilities.Callback callback, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 4;
        this.c = starGiftSheet;
        this.e = callback;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((ChannelMonetizationLayout) obj3).opex_lambda$initWithdraw$26((TwoStepVerificationActivity) obj, (Activity) obj2, this.b, tLObject, tL_error);
                break;
            case 1:
                ((ChatActivity) obj3).opex_lambda$didLongPressUsername$486((Browser.Progress) obj, (Utilities.Callback2) obj2, this.b, tLObject, tL_error);
                break;
            case 2:
                ((CreateGroupCallSheet) obj3).opex_lambda$createCall$6((ButtonWithCounterView) obj, this.b, (HashSet) obj2, tLObject, tL_error);
                break;
            case 3:
                ((FactCheckController) obj3).opex_lambda$applyFactCheck$16((TLRPC.TL_textWithEntities) obj, this.b, (AlertDialog) obj2, tLObject, tL_error);
                break;
            default:
                ((StarGiftSheet) obj3).opex_lambda$initTONTransfer$202((Utilities.Callback) obj2, (TwoStepVerificationActivity) obj, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ nd0(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ nd0(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
