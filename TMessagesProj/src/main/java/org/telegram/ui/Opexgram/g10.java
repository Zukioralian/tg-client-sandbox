package org.telegram.ui.Opexgram;

import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ReportBottomSheet;
import org.telegram.ui.TON.GramEarningsWithdraw;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.bots.BotShareSheet;

/* loaded from: classes3.dex */
public final /* synthetic */ class g10 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ g10(int i, Utilities.Callback2 callback2, TLGen_InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, Runnable runnable, BaseFragment baseFragment, long j) {
        this.b = i;
        this.c = callback2;
        this.f = inputCheckPasswordSRP;
        this.g = twoStepVerificationActivity;
        this.d = runnable;
        this.h = baseFragment;
        this.e = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                BotShareSheet.opex_lambda$share$6(this.b, (AlertDialog) obj3, (Context) obj5, this.e, (Theme.ResourcesProvider) obj4, (Runnable) obj2, (Utilities.Callback2) obj, tLObject, tL_error);
                break;
            case 1:
                long j = this.e;
                GramEarningsWithdraw.opex_lambda$doWithdraw$18(this.b, (Utilities.Callback2) obj, (TLGen_InputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj5, (Runnable) obj2, (BaseFragment) obj4, j, tLObject, tL_error);
                break;
            case 2:
                ((GroupCallActivity) obj3).opex_lambda$new$22(this.e, (HashSet) obj5, (AtomicInteger) obj4, this.b, (ChatObject.Call) obj2, (String) obj, tLObject, tL_error);
                break;
            case 3:
                long j2 = this.e;
                ((LaunchActivity) obj3).opex_lambda$processAttachMenuBot$137(this.b, (String) obj5, (String) obj4, (TLGen_User) obj2, (String) obj, j2, tLObject, tL_error);
                break;
            default:
                int i = this.b;
                ReportBottomSheet.opex_lambda$openSponsored$15((Context) obj5, (Theme.ResourcesProvider) obj4, this.e, (byte[]) obj3, (ChatActivity) obj2, (MessageObject) obj, i, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ g10(int i, AlertDialog alertDialog, Context context, long j, Theme.ResourcesProvider resourcesProvider, Runnable runnable, Utilities.Callback2 callback2) {
        this.b = i;
        this.f = alertDialog;
        this.g = context;
        this.e = j;
        this.h = resourcesProvider;
        this.d = runnable;
        this.c = callback2;
    }

    public /* synthetic */ g10(Context context, Theme.ResourcesProvider resourcesProvider, long j, byte[] bArr, ChatActivity chatActivity, MessageObject messageObject, int i) {
        this.g = context;
        this.h = resourcesProvider;
        this.e = j;
        this.f = bArr;
        this.d = chatActivity;
        this.c = messageObject;
        this.b = i;
    }

    public /* synthetic */ g10(GroupCallActivity groupCallActivity, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, ChatObject.Call call, String str) {
        this.f = groupCallActivity;
        this.e = j;
        this.g = hashSet;
        this.h = atomicInteger;
        this.b = i;
        this.d = call;
        this.c = str;
    }

    public /* synthetic */ g10(LaunchActivity launchActivity, int i, String str, String str2, TLGen_User user, String str3, long j) {
        this.f = launchActivity;
        this.b = i;
        this.g = str;
        this.h = str2;
        this.d = user;
        this.c = str3;
        this.e = j;
    }
}
