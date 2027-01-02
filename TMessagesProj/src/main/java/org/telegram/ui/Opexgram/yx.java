package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import android.widget.TextView;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.messenger.utils.BitmapsCache;
import org.telegram.messenger.utils.ImmutableByteArrayOutputStream;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.WalletActivity;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes2.dex */
public final /* synthetic */ class yx implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object n;

    public /* synthetic */ yx(int i, File file, String str, AlertDialog alertDialog, boolean[] zArr, String str2, Utilities.Callback utilities$Callback, boolean[] zArr2) {
        this.b = i;
        this.c = file;
        this.d = str;
        this.e = alertDialog;
        this.f = zArr;
        this.h = str2;
        this.l = utilities$Callback;
        this.n = zArr2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.l;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((BitmapsCache) obj7).lambda$createCache$1((AtomicBoolean) obj6, (Bitmap) obj5, (ImmutableByteArrayOutputStream) obj4, this.b, (RandomAccessFile) obj3, (ArrayList) obj2, (CountDownLatch) obj);
                break;
            case 1:
                ExternalActionActivity.j((ExternalActionActivity) obj7, (AlertDialog) obj6, (TLObject) obj5, this.b, (TL_account.authorizationForm) obj4, (TL_account.getAuthorizationForm) obj3, (String) obj2, (String) obj);
                break;
            case 2:
                MediaController.N(this.b, (File) obj7, (String) obj6, (AlertDialog) obj5, (boolean[]) obj4, (String) obj3, (Utilities.Callback) obj2, (boolean[]) obj);
                break;
            case 3:
                PremiumPreviewFragment.B((TLObject) obj7, (BaseFragment) obj6, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj5, (PremiumPreviewFragment.SubscriptionTier) obj4, (iw) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_payments_canPurchaseStore) obj);
                break;
            default:
                WalletActivity.B0((Runnable[]) obj7, (TextView[]) obj6, this.b, (Theme.ResourcesProvider) obj5, (TL_wallet.walletTransaction) obj4, (String[]) obj3, (boolean[]) obj2, (byte[]) obj);
                break;
        }
    }

    public /* synthetic */ yx(BitmapsCache bitmapsCache, AtomicBoolean atomicBoolean, Bitmap bitmap, ImmutableByteArrayOutputStream immutableByteArrayOutputStream, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.c = bitmapsCache;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = immutableByteArrayOutputStream;
        this.b = i;
        this.h = randomAccessFile;
        this.l = arrayList;
        this.n = countDownLatch;
    }

    public /* synthetic */ yx(TLObject tLObject, BaseFragment baseFragment, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, PremiumPreviewFragment.SubscriptionTier subscriptionTier, iw iwVar, int i, TLRPC.TL_error tL_error, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = tLObject;
        this.d = baseFragment;
        this.e = tL_inputStorePaymentPremiumSubscription;
        this.f = subscriptionTier;
        this.h = iwVar;
        this.b = i;
        this.l = tL_error;
        this.n = tL_payments_canPurchaseStore;
    }

    public /* synthetic */ yx(ExternalActionActivity externalActionActivity, AlertDialog alertDialog, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2) {
        this.c = externalActionActivity;
        this.d = alertDialog;
        this.e = tLObject;
        this.b = i;
        this.f = authorizationform;
        this.h = getauthorizationform;
        this.l = str;
        this.n = str2;
    }

    public /* synthetic */ yx(Runnable[] runnableArr, TextView[] textViewArr, int i, Theme.ResourcesProvider resourcesProvider, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = resourcesProvider;
        this.f = wallettransaction;
        this.h = strArr;
        this.l = zArr;
        this.n = bArr;
    }
}
