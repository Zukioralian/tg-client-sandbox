package org.telegram.ui.Opexgram;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ContextLinkCell;
import org.telegram.ui.Cells.DialogCell;
import org.telegram.ui.Cells.GraySectionCell;
import org.telegram.ui.Cells.HashtagSearchCell;
import org.telegram.ui.Cells.ProfileSearchCell;
import org.telegram.ui.Cells.SharedAudioCell;
import org.telegram.ui.Cells.SharedDocumentCell;
import org.telegram.ui.Cells.SharedLinkCell;
import org.telegram.ui.Cells.TopicSearchCell;
import org.telegram.ui.Components.FlickerLoadingView;
import org.telegram.ui.Components.RecyclerListView;

public abstract class y73 {
    public static final u73 a = new u73((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(RecyclerListView recyclerListView) {
        if (recyclerListView != null) {
            recyclerListView.setSectionsUniformRadius(false);
            recyclerListView.setSectionsGapAsSpacing(true);
            recyclerListView.setSectionsSplitGap(AndroidUtilities.dp(2.0f));
            recyclerListView.setSections(new m7((byte) 11), AndroidUtilities.dp(8.0f), AndroidUtilities.dp(24.0f), false);
            recyclerListView.setSelectorDrawableColor(Theme.getColor(Theme.key_listSelector, (Theme.ResourcesProvider) null));
            recyclerListView.setBackgroundColor(n73.b(null));
            int itemDecorationCount = recyclerListView.getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                if (recyclerListView.getItemDecorationAt(i) instanceof w73) {
                    return;
                }
            }
            w73 w73Var = new w73();
            recyclerListView.addItemDecoration(w73Var);
            recyclerListView.addOnChildAttachStateChangeListener(w73Var);
        }
    }

    public static void b(View view, RecyclerListView recyclerListView) {
        if (view != null) {
            view.setBackgroundColor(n73.b(null));
        }
        a(recyclerListView);
        if (recyclerListView != null) {
            int itemDecorationCount = recyclerListView.getItemDecorationCount();
            for (int i = 0; i < itemDecorationCount; i++) {
                if (recyclerListView.getItemDecorationAt(i) instanceof v73) {
                    return;
                }
            }
            recyclerListView.addItemDecoration(new v73());
        }
    }

    public static boolean c(View view) {
        if ((view instanceof DialogCell) || (view instanceof ProfileSearchCell) || (view instanceof TopicSearchCell) || (view instanceof HashtagSearchCell) || (view instanceof SharedLinkCell) || (view instanceof SharedDocumentCell) || (view instanceof SharedAudioCell) || (view instanceof ContextLinkCell)) {
            return true;
        }
        if ((view instanceof FrameLayout) && !(view instanceof FlickerLoadingView)) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() != 0) {
                View childAt = frameLayout.getChildAt(0);
                if ((childAt instanceof SharedDocumentCell) || (childAt instanceof SharedAudioCell)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void d(GraySectionCell graySectionCell, Theme.ResourcesProvider resourcesProvider) {
        if (!graySectionCell.md3Subheader) {
            graySectionCell.md3Subheader = true;
            graySectionCell.setLayerHeight(40);
            graySectionCell.setPadding(0, AndroidUtilities.dp(8.0f), 0, 0);
            int childCount = graySectionCell.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = graySectionCell.getChildAt(i);
                if (childAt.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    int dp = AndroidUtilities.dp(24.0f);
                    layoutParams.rightMargin = dp;
                    layoutParams.leftMargin = dp;
                    childAt.setLayoutParams(layoutParams);
                }
            }
        }
        graySectionCell.setBackgroundColor(n73.b(resourcesProvider));
        graySectionCell.setTextColor(Theme.key_windowBackgroundWhiteBlueHeader);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(RecyclerListView recyclerListView) {
        if (recyclerListView == null || !recyclerListView.hasSections()) {
            return;
        }
        recyclerListView.setBackgroundColor(n73.b(null));
        if (!(recyclerListView.getParent() instanceof View) || ((View) recyclerListView.getParent()).getBackground() == null) {
            return;
        }
        ((View) recyclerListView.getParent()).setBackgroundColor(n73.b(null));
    }
}
