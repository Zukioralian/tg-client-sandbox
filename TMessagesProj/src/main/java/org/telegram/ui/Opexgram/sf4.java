package org.telegram.ui.Opexgram;
import org.telegram.ui.Stars.ExplainStarsSheet;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Stars.ExplainStarsSheet.FeatureCell;

public abstract class sf4 {
    public static void a(LinearLayout linearLayout, Context context, Theme.ResourcesProvider resourcesProvider, int i, String str, String str2) {
        ExplainStarsSheet.FeatureCell explainStarsSheet$FeatureCell = new ExplainStarsSheet.FeatureCell(context, 1, resourcesProvider);
        explainStarsSheet$FeatureCell.set(i, str, str2);
        explainStarsSheet$FeatureCell.imageView.setColorFilter(new PorterDuffColorFilter(-3696085, PorterDuff.Mode.SRC_IN));
        linearLayout.addView(explainStarsSheet$FeatureCell, LayoutHelper.createLinear(-1, -2, 0.0f, 0.0f, 0.0f, 6.0f));
    }
}
