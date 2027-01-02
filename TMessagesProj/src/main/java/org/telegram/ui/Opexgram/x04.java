package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.NewsLinks;

/* loaded from: classes3.dex */
public final /* synthetic */ class x04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ NewsLinks b;
    public final /* synthetic */ ScrimOptions c;
    public final /* synthetic */ String d;

    public /* synthetic */ x04(NewsLinks newsLinks, ScrimOptions scrimOptions, String str, byte b) {
        this.a = b;
        this.b = newsLinks;
        this.c = scrimOptions;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ScrimOptions scrimOptions = this.c;
        NewsLinks newsLinks = this.b;
        switch (b) {
            case 0:
                newsLinks.opex_lambda$showTonAddressMenu$25(scrimOptions, str);
                break;
            case 1:
                newsLinks.opex_lambda$showUsernameMenu$9(scrimOptions, str);
                break;
            case 2:
                newsLinks.opex_lambda$showCardMenu$31(scrimOptions, str);
                break;
            default:
                newsLinks.opex_lambda$showDateMenu$19(scrimOptions, str);
                break;
        }
    }
}
