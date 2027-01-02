package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.web.BrowserHistory;

/* loaded from: classes3.dex */
public final /* synthetic */ class vi implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArticleViewer b;

    public /* synthetic */ vi(ArticleViewer articleViewer, byte b) {
        this.a = b;
        this.b = articleViewer;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        ArticleViewer articleViewer = this.b;
        switch (b) {
            case 0:
                articleViewer.opex_lambda$setParentActivity$42((Integer) obj);
                break;
            case 1:
                articleViewer.opex_lambda$setParentActivity$21((String) obj);
                break;
            case 2:
                articleViewer.openBookmark((String) obj);
                break;
            default:
                articleViewer.openHistoryEntry((BrowserHistory.Entry) obj);
                break;
        }
    }
}
