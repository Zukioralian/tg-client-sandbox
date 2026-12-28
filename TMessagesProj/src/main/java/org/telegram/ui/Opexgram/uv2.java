package org.telegram.ui.Opexgram;

import org.telegram.ui.LinkManager;

/* loaded from: classes3.dex */
public final /* synthetic */ class uv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LinkManager b;
    public final /* synthetic */ String c;

    public /* synthetic */ uv2(LinkManager linkManager, String str, byte b) {
        this.a = b;
        this.b = linkManager;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        LinkManager linkManager = this.b;
        switch (b) {
            case 0:
                LinkManager.f(linkManager, str);
                break;
            case 1:
                LinkManager.o(linkManager, str);
                break;
            case 2:
                LinkManager.e(linkManager, str);
                break;
            default:
                LinkManager.x(linkManager, str);
                break;
        }
    }
}
