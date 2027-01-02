package org.telegram.ui.Opexgram;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.GroupCallSheet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TON.GramEarningsWithdraw;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.bots.BotShareSheet;

/* loaded from: classes4.dex */
public final /* synthetic */ class j10 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object n;

    public /* synthetic */ j10(int i, TLRPC.TL_error tL_error, Utilities.Callback2 callback2, TLGen_InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, Runnable runnable, BaseFragment baseFragment, long j) {
        this.f = i;
        this.b = tL_error;
        this.d = callback2;
        this.h = inputCheckPasswordSRP;
        this.l = twoStepVerificationActivity;
        this.e = runnable;
        this.n = baseFragment;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.n;
        Object obj4 = this.l;
        Object obj5 = this.h;
        switch (b) {
            case 0:
                BotShareSheet.opex_lambda$share$5(this.b, this.f, (AlertDialog) obj5, (Context) obj4, this.c, (Theme.ResourcesProvider) obj3, (Runnable) obj2, (Utilities.Callback2) obj);
                break;
            case 1:
                int i = this.f;
                TLObject tLObject = this.b;
                GramEarningsWithdraw.opex_lambda$doWithdraw$14((TLRPC.TL_error) obj5, tLObject, (TwoStepVerificationActivity) obj4, (BaseFragment) obj3, this.c, (Utilities.Callback2) obj, (Runnable) obj2, i);
                break;
            case 2:
                long j = this.c;
                GramEarningsWithdraw.opex_lambda$doWithdraw$17(this.f, (TLRPC.TL_error) this.b, (Utilities.Callback2) obj, (TLGen_InputCheckPasswordSRP) obj5, (TwoStepVerificationActivity) obj4, (Runnable) obj2, (BaseFragment) obj3, j);
                break;
            case 3:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                int i2 = this.f;
                long j2 = this.c;
                GroupCallSheet.opex_lambda$show$0((AlertDialog) obj5, (Browser.Progress) obj3, this.b, i2, (Context) obj4, j2, (TLGen_InputGroupCall) obj2, tL_error);
                break;
            default:
                long j3 = this.c;
                ((LaunchActivity) obj5).opex_lambda$processAttachMenuBot$136(this.b, this.f, (String) obj4, (String) obj3, (TLGen_User) obj2, (String) obj, j3);
                break;
        }
    }

    public /* synthetic */ j10(TLObject tLObject, int i, AlertDialog alertDialog, Context context, long j, Theme.ResourcesProvider resourcesProvider, Runnable runnable, Utilities.Callback2 callback2) {
        this.b = tLObject;
        this.f = i;
        this.h = alertDialog;
        this.l = context;
        this.c = j;
        this.n = resourcesProvider;
        this.e = runnable;
        this.d = callback2;
    }

    public /* synthetic */ j10(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, BaseFragment baseFragment, long j, Utilities.Callback2 callback2, Runnable runnable, int i) {
        this.h = tL_error;
        this.b = tLObject;
        this.l = twoStepVerificationActivity;
        this.n = baseFragment;
        this.c = j;
        this.d = callback2;
        this.e = runnable;
        this.f = i;
    }

    public /* synthetic */ j10(AlertDialog alertDialog, Browser.Progress progress, int i, Context context, long j, TLGen_InputGroupCall inputGroupCall, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.h = alertDialog;
        this.n = progress;
        this.b = tLObject;
        this.f = i;
        this.l = context;
        this.c = j;
        this.e = inputGroupCall;
        this.d = tL_error;
    }

    public /* synthetic */ j10(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, TLGen_User user, String str3, long j) {
        this.h = launchActivity;
        this.b = tLObject;
        this.f = i;
        this.l = str;
        this.n = str2;
        this.e = user;
        this.d = str3;
        this.c = j;
    }
}
