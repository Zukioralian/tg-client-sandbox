package org.telegram.ui.Opexgram;

import org.telegram.ui.ArticleViewer;

/* loaded from: classes3.dex */
public final /* synthetic */ class fj implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArticleViewer b;
    public final /* synthetic */ String c;

    public /* synthetic */ fj(ArticleViewer articleViewer, String str, byte b) {
        this.a = b;
        this.b = articleViewer;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ArticleViewer articleViewer = this.b;
        switch (b) {
            case 0:
                articleViewer.opex_lambda$setParentActivity$19(str);
                break;
            default:
                articleViewer.opex_lambda$setParentActivity$35(str);
                break;
        }
    }
}
