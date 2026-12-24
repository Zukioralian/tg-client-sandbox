package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.ui.ArticleViewer;

/* loaded from: classes3.dex */
public final /* synthetic */ class wi implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArticleViewer b;

    public /* synthetic */ wi(ArticleViewer articleViewer, byte b) {
        this.a = b;
        this.b = articleViewer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ArticleViewer articleViewer = this.b;
        switch (b) {
            case 0:
                articleViewer.lambda$setParentActivity$43(view);
                break;
            case 1:
                articleViewer.lambda$setParentActivity$44(view);
                break;
            case 2:
                articleViewer.lambda$setParentActivity$26(view);
                break;
            case 3:
                articleViewer.lambda$setParentActivity$40(view);
                break;
            case 4:
                articleViewer.lambda$setParentActivity$38(view);
                break;
            default:
                articleViewer.lambda$showPopup$4(view);
                break;
        }
    }
}
