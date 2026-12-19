package org.telegram.ui.Opexgram;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.RecyclerListView;

public abstract class kh5 {
    public static ItemOptions a(ItemOptions itemOptions, RecyclerListView recyclerListView, View view, im4 im4Var) {
        Drawable background = view.getBackground();
        Drawable clipBackground = recyclerListView.getClipBackground(view, true);
        if (clipBackground != null) {
            view.setBackground(clipBackground);
        }
        return itemOptions.setRoundRadius(0, (int) recyclerListView.sectionSplitInset()).setScrimViewBackground(recyclerListView.getClipBackground(view, true)).setOnDismiss(new oh4(im4Var, view, clipBackground, background));
    }

    public static ItemOptions b(BaseFragment baseFragment, RecyclerListView recyclerListView, View view) {
        return a(ItemOptions.makeOptions(baseFragment, view), recyclerListView, view, null);
    }
}
