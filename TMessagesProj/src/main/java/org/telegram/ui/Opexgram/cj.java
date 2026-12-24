package org.telegram.ui.Opexgram;

import org.telegram.ui.ArticleViewer;

public final /* synthetic */ class cj implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArticleViewer b;
    public final /* synthetic */ int c;

    public /* synthetic */ cj(ArticleViewer articleViewer, int i, byte b) {
        this.a = b;
        this.b = articleViewer;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ArticleViewer articleViewer = this.b;
        switch (b) {
            case 0:
                ArticleViewer.a(articleViewer, i);
                break;
            default:
                ArticleViewer.v(articleViewer, i);
                break;
        }
    }
}
