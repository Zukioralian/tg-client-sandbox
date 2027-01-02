package org.telegram.ui.Opexgram;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.web.BotWebViewContainer;

public final class f44 implements Runnable {
    public final ButtonWithCounterView a;
    public final ButtonWithCounterView b;
    public final TLGen_UrlAuthResult_urlAuthResultRequest c;
    public final TLGen_InputTonConnectOauthSession[] d;
    public final TLMethod_messages_requestUrlAuth e;
    public final String[] f;
    public final TextCheckCell h;
    public final boolean[] l;
    public final boolean[] n;
    public final int[] p;
    public final boolean[] r;
    public final BottomSheet s;
    public final String t;
    public final Theme.ResourcesProvider v;
    public final boolean w;
    public final String x;
    public final BotWebViewContainer y;

    public f44(ButtonWithCounterView buttonWithCounterView, ButtonWithCounterView buttonWithCounterView2, TLGen_UrlAuthResult_urlAuthResultRequest tL_urlAuthResultRequest, TLGen_InputTonConnectOauthSession[] inputtonconnectoauthsessionArr, TLMethod_messages_requestUrlAuth tL_messages_requestUrlAuth, String[] strArr, TextCheckCell textCheckCell, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, BottomSheet bottomSheet, String str, Theme.ResourcesProvider resourcesProvider, boolean z, String str2, BotWebViewContainer botWebViewContainer) {
        this.a = buttonWithCounterView;
        this.b = buttonWithCounterView2;
        this.c = tL_urlAuthResultRequest;
        this.d = inputtonconnectoauthsessionArr;
        this.e = tL_messages_requestUrlAuth;
        this.f = strArr;
        this.h = textCheckCell;
        this.l = zArr;
        this.n = zArr2;
        this.p = iArr;
        this.r = zArr3;
        this.s = bottomSheet;
        this.t = str;
        this.v = resourcesProvider;
        this.w = z;
        this.x = str2;
        this.y = botWebViewContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OAuthSheet.z(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.l, this.n, this.p, this.r, this.s, this.t, this.v, this.w, this.x, this.y);
    }
}
