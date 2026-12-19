package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextSettingsCell;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;

public abstract class th4 extends LinearLayout implements Theme.Colorable {
    public final Theme.ResourcesProvider a;
    public final TextSettingsCell b;
    public final ArrayList c;
    public final e74 d;
    public boolean e;
    public int f;
    public CharSequence h;

    public th4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.c = new ArrayList();
        this.d = new e74(this, (byte) 11);
        this.e = true;
        this.a = resourcesProvider;
        setOrientation(1);
        TextSettingsCell textSettingsCell = new TextSettingsCell(context, resourcesProvider);
        this.b = textSettingsCell;
        textSettingsCell.setBackground(Theme.getSelectorDrawable(false, resourcesProvider));
        addView((View) textSettingsCell, (ViewGroup.LayoutParams) LayoutHelper.createLinear(-1, -2));
    }

    public static void c(int i, View view) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams.leftMargin == i && layoutParams.rightMargin == i) {
            return;
        }
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        view.setLayoutParams(layoutParams);
    }

    private void setFloating(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                b();
                return;
            } else {
                c(AndroidUtilities.dp(this.e ? 12 : 21), (View) arrayList.get(i));
                i++;
            }
        }
    }

    public final void a(CharSequence charSequence, int i, CharSequence charSequence2, View.OnClickListener onClickListener, boolean z) {
        int i2 = this.f;
        TextSettingsCell textSettingsCell = this.b;
        if (i2 != i) {
            this.f = i;
            textSettingsCell.setIcon(i);
        }
        boolean equals = TextUtils.equals(this.h, charSequence);
        this.h = charSequence;
        textSettingsCell.setTextAndValue(charSequence, charSequence2, z && equals, false);
        textSettingsCell.setOnClickListener(onClickListener);
    }

    public final void addColorKeys(HashSet hashSet) {
    }

    public abstract void b();

    public final void d(RecyclerListView recyclerListView) {
        setFloating(recyclerListView != null && recyclerListView.splitSections());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        d(parent instanceof RecyclerListView ? (RecyclerListView) parent : null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AndroidUtilities.cancelRunOnUIThread(this.d);
        this.b.setPressed(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }
}
