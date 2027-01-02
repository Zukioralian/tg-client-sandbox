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
        boolean opex_lambda$updateLanguageButton$5;
        switch (this.a) {
            case 0:
                return true;
            default:
                opex_lambda$updateLanguageButton$5 = RichTextCell.opex_lambda$updateLanguageButton$5(view);
                return opex_lambda$updateLanguageButton$5;
        }
    }
}
