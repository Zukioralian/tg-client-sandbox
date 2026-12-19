package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.iv.RichTextCell;

public final /* synthetic */ class gp4 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ gp4(byte b) {
        this.a = b;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean lambda$updateLanguageButton$5;
        switch (this.a) {
            case 0:
                return true;
            default:
                lambda$updateLanguageButton$5 = RichTextCell.lambda$updateLanguageButton$5(view);
                return lambda$updateLanguageButton$5;
        }
    }
}
