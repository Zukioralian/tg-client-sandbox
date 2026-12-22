package org.telegram.ui.Opexgram;
import org.telegram.ui.Stories.StoryViewer;

public final /* synthetic */ class y86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StoryViewer b;

    public /* synthetic */ y86(StoryViewer storyViewer, byte b) {
        this.a = b;
        this.b = storyViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        StoryViewer storyViewer = this.b;
        switch (b) {
            case 0:
                storyViewer.lambda$openViews$11();
                break;
            case 1:
                storyViewer.lambda$startCloseAnimation$10();
                break;
            case 2:
                storyViewer.lambda$listenToAttachedSheet$5();
                break;
            case 3:
                storyViewer.lambda$new$0();
                break;
            case 4:
                storyViewer.lambda$layoutAndFindView$7();
                break;
            case 5:
                storyViewer.lambda$open$2();
                break;
            default:
                storyViewer.cancelSwipeToReply();
                break;
        }
    }
}
