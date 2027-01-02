package org.telegram.ui.Opexgram;

import org.telegram.ui.NewsLinks;

/* loaded from: classes3.dex */
public final /* synthetic */ class w04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NewsLinks b;
    public final /* synthetic */ String c;

    public /* synthetic */ w04(NewsLinks newsLinks, String str, byte b) {
        this.a = b;
        this.b = newsLinks;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        NewsLinks newsLinks = this.b;
        switch (b) {
            case 0:
                newsLinks.opex_lambda$showPhoneMenu$46(str);
                break;
            case 1:
                newsLinks.opex_lambda$showPhoneMenu$47(str);
                break;
            case 2:
                newsLinks.opex_lambda$showPhoneMenu$41(str);
                break;
            case 3:
                newsLinks.opex_lambda$showPhoneMenu$42(str);
                break;
            case 4:
                newsLinks.opex_lambda$showTonAddressMenu$24(str);
                break;
            case 5:
                newsLinks.opex_lambda$showTonAddressMenu$26(str);
                break;
            case 6:
                newsLinks.opex_lambda$showUsernameMenu$10(str);
                break;
            default:
                newsLinks.opex_lambda$showLinkMenu$7(str);
                break;
        }
    }
}
