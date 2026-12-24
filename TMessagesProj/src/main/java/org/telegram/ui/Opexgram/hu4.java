package org.telegram.ui.Opexgram;

import org.telegram.ui.Stories.PeerStoriesView;

/* loaded from: classes4.dex */
public final /* synthetic */ class hu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PeerStoriesView b;

    public /* synthetic */ hu4(PeerStoriesView peerStoriesView, byte b) {
        this.a = b;
        this.b = peerStoriesView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PeerStoriesView peerStoriesView = this.b;
        switch (b) {
            case 0:
                peerStoriesView.lambda$new$43();
                break;
            case 1:
                peerStoriesView.lambda$new$51();
                break;
            case 2:
                peerStoriesView.lambda$updatePosition$49();
                break;
            case 3:
                peerStoriesView.lambda$updatePosition$50();
                break;
            case 4:
                peerStoriesView.openChat();
                break;
            case 5:
                peerStoriesView.lambda$needEnterText$54();
                break;
            case 6:
                peerStoriesView.lambda$updatePosition$46();
                break;
            case 7:
                peerStoriesView.lambda$updatePosition$47();
                break;
            case 8:
                peerStoriesView.openRepostStory();
                break;
            case 9:
                peerStoriesView.lambda$new$9();
                break;
            case 10:
                peerStoriesView.lambda$new$3();
                break;
            case 11:
                peerStoriesView.lambda$showPremiumBlockedToast$24();
                break;
            default:
                peerStoriesView.lambda$openRepostStory$33();
                break;
        }
    }
}
