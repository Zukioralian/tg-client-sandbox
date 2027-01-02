package org.telegram.ui.Opexgram;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.SimpleActionBarMenuOverlay;
import org.telegram.ui.Components.ChatScrimPopupContainerLayout;
import org.telegram.ui.Components.PopupSwipeBackLayout;

public final /* synthetic */ class mr0 implements PopupSwipeBackLayout.OnSwipeBackProgressListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ mr0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.telegram.ui.Components.PopupSwipeBackLayout.OnSwipeBackProgressListener
    public final void onSwipeBackProgress(PopupSwipeBackLayout popupSwipeBackLayout, float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ((ChatScrimPopupContainerLayout) viewGroup).opex_lambda$setPopupWindowLayout$1(popupSwipeBackLayout, f, f2);
                break;
            case 1:
                ((tz1) viewGroup).f();
                break;
            default:
                ((SimpleActionBarMenuOverlay) viewGroup).opex_lambda$prepareContent$0(popupSwipeBackLayout, f, f2);
                break;
        }
    }
}
