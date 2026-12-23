package org.telegram.ui.Opexgram;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.AndroidUtilities;

public final class u73 extends ViewOutlineProvider {
    public u73(byte discriminator) {
        this.a = discriminator;
    }

    public final /* synthetic */ byte a;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), AndroidUtilities.dp(4.0f));
                break;
            default:
                int width = view.getWidth();
                int height = view.getHeight();
                int dp = AndroidUtilities.dp(14.0f);
                aa4 aa4Var = eh5.a;
                outline.setRoundRect(0, 0, width, height, xl4.a(1, dp));
                break;
        }
    }
}
