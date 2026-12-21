package org.telegram.ui.Opexgram;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

public final class tp4 extends ViewOutlineProvider {
    public final /* synthetic */ int a;

    public tp4(int i) {
        this.a = i;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.a);
    }
}
