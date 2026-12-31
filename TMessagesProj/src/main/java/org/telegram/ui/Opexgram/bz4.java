package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.PostsSearchContainer;

/* loaded from: classes2.dex */
public final /* synthetic */ class bz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PostsSearchContainer b;

    public /* synthetic */ bz4(PostsSearchContainer postsSearchContainer, byte b) {
        this.a = b;
        this.b = postsSearchContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PostsSearchContainer postsSearchContainer = this.b;
        switch (b) {
            case 0:
                PostsSearchContainer.h(postsSearchContainer);
                break;
            default:
                PostsSearchContainer.b(postsSearchContainer);
                break;
        }
    }
}
