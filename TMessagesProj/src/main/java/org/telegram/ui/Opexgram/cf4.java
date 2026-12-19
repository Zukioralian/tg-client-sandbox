package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class cf4 extends pp4 {
    public static final int[] l = {R.string.OpexgramChatBoxStyleTelegram, R.string.OpexgramChatBoxStyleExpressive, R.string.OpexgramChatBoxStyleButtons};
    public final bf4[] e;
    public int f;
    public Utilities.Callback h;

    public cf4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, 10, 0);
        this.e = new bf4[3];
        this.f = -1;
        setOrientation(0);
        int i = 0;
        while (true) {
            bf4[] bf4VarArr = this.e;
            if (i >= bf4VarArr.length) {
                return;
            }
            bf4VarArr[i] = new bf4(context, resourcesProvider, i);
            addView(this.e[i], LayoutHelper.createLinear(-1, -1, 1.0f, i == 0 ? 0 : 8, 0, 0, 0));
            this.e[i].setOnClickListener(new e7(this, i, (byte) 17));
            i++;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        for (View view : this.e) {
            view.invalidate();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(78.0f), 1073741824));
    }

    public final void updateColors() {
        for (bf4 bf4Var : this.e) {
            bf4Var.b();
        }
    }
}
