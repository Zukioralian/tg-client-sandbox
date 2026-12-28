package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.NavBottomSheet;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;

/* loaded from: classes4.dex */
public final /* synthetic */ class zm0 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ButtonWithCounterView c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Theme.ResourcesProvider e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ KeyEvent.Callback j;

    public /* synthetic */ zm0(String str, String[] strArr, ImageView imageView, Theme.ResourcesProvider resourcesProvider, boolean z, int[] iArr, ButtonWithCounterView buttonWithCounterView, HorizontalScrollView horizontalScrollView, boolean[] zArr) {
        this.a = 0;
        this.f = str;
        this.g = strArr;
        this.h = imageView;
        this.e = resourcesProvider;
        this.d = z;
        this.i = iArr;
        this.c = buttonWithCounterView;
        this.j = horizontalScrollView;
        this.b = zArr;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                ChatAttachAlertRichLayout.lambda$showEditLatexSheet$33((String) obj6, (String[]) obj5, (ImageView) obj4, this.e, this.d, (int[]) obj3, this.c, (HorizontalScrollView) callback, this.b, (Bitmap) obj, (Boolean) obj2);
                break;
            default:
                GramWalletTonConnect.w(this.b, (GramWalletTonConnect.Pending) obj6, (boolean[]) obj5, this.c, this.d, (GramWallet) obj4, (TextView) obj3, (NavBottomSheet) callback, this.e, (TL_wallet.walletTransaction) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ zm0(boolean[] zArr, GramWalletTonConnect.Pending pending, boolean[] zArr2, ButtonWithCounterView buttonWithCounterView, boolean z, GramWallet gramWallet, TextView textView, NavBottomSheet navBottomSheet, Theme.ResourcesProvider resourcesProvider) {
        this.a = 1;
        this.b = zArr;
        this.f = pending;
        this.g = zArr2;
        this.c = buttonWithCounterView;
        this.d = z;
        this.h = gramWallet;
        this.i = textView;
        this.j = navBottomSheet;
        this.e = resourcesProvider;
    }
}
