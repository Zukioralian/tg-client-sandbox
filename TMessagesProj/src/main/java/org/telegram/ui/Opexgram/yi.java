package org.telegram.ui.Opexgram;

import org.telegram.ui.ArticleViewer;

/* loaded from: classes3.dex */
public final /* synthetic */ class yi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArticleViewer b;

    public /* synthetic */ yi(ArticleViewer articleViewer, byte b) {
        this.a = b;
        this.b = articleViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArticleViewer articleViewer = this.b;
        switch (b) {
            case 0:
                articleViewer.opex_lambda$setParentActivity$25();
                break;
            case 1:
                articleViewer.opex_lambda$new$67();
                break;
            case 2:
                articleViewer.opex_lambda$new$68();
                break;
            case 3:
                articleViewer.opex_lambda$setParentActivity$33();
                break;
            case 4:
                articleViewer.opex_lambda$setParentActivity$34();
                break;
            case 5:
                articleViewer.opex_lambda$close$57();
                break;
            case 6:
                articleViewer.showRestrictedWebsiteToast();
                break;
            case 7:
                articleViewer.updateSearchButtons();
                break;
            case 8:
                articleViewer.openWebSettings();
                break;
            case 9:
                articleViewer.opex_lambda$open$55();
                break;
            case 10:
                articleViewer.updatePages();
                break;
            default:
                articleViewer.opex_lambda$onClosed$58();
                break;
        }
    }
}
