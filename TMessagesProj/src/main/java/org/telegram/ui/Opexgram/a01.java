package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.Premium.GLIcon.DiamondSurfaceView;
import org.telegram.ui.Gifts.OnchainGiftOffers;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.StoriesController;

public final /* synthetic */ class a01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ a01(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.lambda$cancelRequest$10(runnable);
                break;
            case 1:
                DiamondSurfaceView.f(runnable);
                break;
            case 2:
                FileLog.lambda$postProtocolDump$0(runnable);
                break;
            case 3:
                LaunchActivity.M(runnable);
                break;
            case 4:
                LaunchActivity.D(runnable);
                break;
            case 5:
                LoginActivity.LoginPayView.a(runnable);
                break;
            case 6:
                MessagesController.lambda$unblockPeer$121(runnable);
                break;
            case 7:
                MessagesController.lambda$deleteMessagesRange$489(runnable);
                break;
            case 8:
                OnchainGiftOffers.u(runnable);
                break;
            case 9:
                zh4.c = zh4.b;
                runnable.run();
                break;
            case 10:
                OpusDred.n(runnable);
                break;
            case 11:
                PeerStoriesView.o0(runnable);
                break;
            case 12:
                AndroidUtilities.runOnUIThread(runnable);
                break;
            default:
                StoriesController.n(runnable);
                break;
        }
    }
}
