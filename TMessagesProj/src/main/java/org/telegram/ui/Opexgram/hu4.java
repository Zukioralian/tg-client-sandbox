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
                PeerStoriesView.R(peerStoriesView);
                break;
            case 1:
                PeerStoriesView.l0(peerStoriesView);
                break;
            case 2:
                PeerStoriesView.K(peerStoriesView);
                break;
            case 3:
                PeerStoriesView.C0(peerStoriesView);
                break;
            case 4:
                PeerStoriesView.G(peerStoriesView);
                break;
            case 5:
                PeerStoriesView.F0(peerStoriesView);
                break;
            case 6:
                PeerStoriesView.O(peerStoriesView);
                break;
            case 7:
                PeerStoriesView.X(peerStoriesView);
                break;
            case 8:
                PeerStoriesView.w0(peerStoriesView);
                break;
            case 9:
                PeerStoriesView.P(peerStoriesView);
                break;
            case 10:
                PeerStoriesView.Z(peerStoriesView);
                break;
            case 11:
                PeerStoriesView.z0(peerStoriesView);
                break;
            default:
                PeerStoriesView.E0(peerStoriesView);
                break;
        }
    }
}
