package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.ViewParent;
import android.widget.LinearLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;

import java.util.HashSet;

public abstract class pp4 extends LinearLayout implements Theme.Colorable {
    public static final /* synthetic */ int d = 0;
    public final byte a;
    public final byte b;
    public boolean c;

    public pp4(Context context, int i, int i2) {
        super(context);
        this.c = true;
        this.a = (byte) i;
        this.b = (byte) i2;
        a();
    }

    public final void a() {
        int i = this.c ? 12 : 21;
        setPadding(
                AndroidUtilities.dp(i),
                AndroidUtilities.dp(this.a),
                AndroidUtilities.dp(this.c ? 12 : 21),
                AndroidUtilities.dp(this.b)
        );
    }

    @Override
    public final void addColorKeys(HashSet<Integer> hashSet) {
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        RecyclerListView recyclerListView = parent instanceof RecyclerListView ? (RecyclerListView) parent : null;
        setFloating(recyclerListView != null && recyclerListView.splitSections());
    }

    @Override
    public void setBackgroundColor(int i) {
    }

    public void setFloating(boolean z) {
        if (this.c != z) {
            this.c = z;
            a();
        }
    }
}
