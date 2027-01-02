package org.telegram.ui.Opexgram;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.ChatNotificationsPopupWrapper;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Gifts.OnchainGiftSale;

import org.telegram.messenger.Utilities;
public final /* synthetic */ class sq0 implements Utilities.Callback {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ sq0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, long j2, Runnable runnable, String str) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = runnable;
        this.b = i;
        this.c = j;
        this.d = j2;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ChatNotificationsPopupWrapper.opex_lambda$addAsItemOptions$12((ItemOptions) obj4, this.b, this.c, this.d, (BaseFragment) obj3, (Theme.ResourcesProvider) obj2, (Integer) obj);
                break;
            default:
                OnchainGiftSale.E((TL_stars.TL_starGiftUnique) obj4, (String) obj3, (Runnable) obj2, this.b, this.c, this.d, (Boolean) obj);
                break;
        }
    }

    public /* synthetic */ sq0(ItemOptions itemOptions, int i, long j, long j2, BaseFragment baseFragment, Theme.ResourcesProvider resourcesProvider) {
        this.e = itemOptions;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = baseFragment;
        this.g = resourcesProvider;
    }
}
