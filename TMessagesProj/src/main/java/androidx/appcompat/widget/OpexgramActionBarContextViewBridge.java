package androidx.appcompat.widget;

public final class OpexgramActionBarContextViewBridge {
    private final ActionBarContextView view;
    private final AbsActionBarView.VisibilityAnimListener listener;

    public OpexgramActionBarContextViewBridge(ActionBarContextView view) {
        this.view = view;
        this.listener = view.new VisibilityAnimListener();
    }

    public void cancel() {
        this.listener.onAnimationCancel(null);
    }

    public void start(int visibility) {
        this.listener.withFinalVisibility(this.view.mVisibilityAnim, visibility);
        this.listener.onAnimationStart(null);
    }

    public void end(int visibility) {
        this.listener.withFinalVisibility(this.view.mVisibilityAnim, visibility);
        this.listener.onAnimationEnd(null);
    }
}
