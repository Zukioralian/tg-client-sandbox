package org.telegram.ui.Opexgram;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.Cells.TextSettingsCell;

public final class ve4 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ViewTreeObserver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ we4 c;

    public ve4(we4 we4Var, ViewTreeObserver viewTreeObserver, int i) {
        this.c = we4Var;
        this.a = viewTreeObserver;
        this.b = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewTreeObserver viewTreeObserver = this.a;
        boolean isAlive = viewTreeObserver.isAlive();
        we4 we4Var = this.c;
        if (isAlive) {
            viewTreeObserver.removeOnPreDrawListener(this);
        } else {
            we4Var.listView.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        int i = this.b;
        View i2 = we4Var.i(i);
        if (!(i2 instanceof th4)) {
            we4Var.listView.highlightRow(new yb(this, i, (byte) 18));
            return true;
        }
        th4 th4Var = (th4) i2;
        e74 e74Var = th4Var.d;
        AndroidUtilities.cancelRunOnUIThread(e74Var);
        TextSettingsCell textSettingsCell = th4Var.b;
        Drawable background = textSettingsCell.getBackground();
        if (background != null) {
            background.setHotspot(textSettingsCell.getWidth() / 2.0f, textSettingsCell.getHeight() / 2.0f);
        }
        textSettingsCell.setPressed(true);
        AndroidUtilities.runOnUIThread(e74Var, 700L);
        return true;
    }
}
