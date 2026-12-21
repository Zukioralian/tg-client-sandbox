package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stories.recorder.KeyboardNotifier;
import org.telegram.ui.ThemePreviewActivity;
import org.telegram.ui.Wallet.WalletWordCell;

public final /* synthetic */ class b52 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b52(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d52) obj).a();
                break;
            case 1:
                ((nu1) obj).run();
                break;
            case 2:
                ((KeyboardNotifier) obj).update();
                break;
            case 3:
                LaunchActivity.W((View) obj);
                break;
            case 4:
                ThemePreviewActivity.e((ThemePreviewActivity) obj);
                break;
            default:
                ((WalletWordCell) obj).updateTooltipPosition();
                break;
        }
    }
}
