package org.telegram.ui.Opexgram;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.RecyclerAnimationScrollHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.ShareTopView;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.FilteredSearchView;
import org.telegram.utils.glass.GlassEngine;

public final /* synthetic */ class lg1 implements AlertDialog.OnButtonClickListener, RecyclerListView.OnItemClickListenerExtended, RecyclerListView.OnItemLongClickListener, FilteredSearchView.Delegate, GlassEngine.GlassInvalidationListener, b54, GlassEngine.ThemedColorDelegate, ShareTopView.OnModeChangeListener, RecyclerAnimationScrollHelper.ScrollListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DialogsActivity b;

    public /* synthetic */ lg1(DialogsActivity dialogsActivity, byte b) {
        this.a = b;
        this.b = dialogsActivity;
    }

    private final void a(View view, int i, float f, float f2) {
    }

    private final void b(View view, int i, float f, float f2) {
    }

    private final void c(View view, int i, float f, float f2) {
    }

    @Override // org.telegram.ui.Components.ShareTopView.OnModeChangeListener
    public final void onModeChanged(int i, int i2) {
        this.b.opex_lambda$attachShareTopView$139(i, i2);
    }

    public final void updateFiltersView(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.opex_lambda$createSearchViewPager$164(z, arrayList, arrayList2, z2);
    }

    public final int getThemedColor() {
        int md3SurfaceColor;
        md3SurfaceColor = this.b.md3SurfaceColor();
        return md3SurfaceColor;
    }

    public final boolean hasDoubleTap(View view, int i) {
        byte b = this.a;
        return false;
    }

    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        l77 onApplyWindowInsets;
        onApplyWindowInsets = this.b.onApplyWindowInsets(view, l77Var);
        return onApplyWindowInsets;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        DialogsActivity dialogsActivity = this.b;
        switch (b) {
            case 0:
                dialogsActivity.opex_lambda$performSelectedDialogsAction$120(alertDialog, i);
                break;
            case 6:
                dialogsActivity.opex_lambda$showSuggestion$132(alertDialog, i);
                break;
            case 9:
                dialogsActivity.opex_lambda$onResume$88(alertDialog, i);
                break;
            default:
                dialogsActivity.opex_lambda$onResume$90(alertDialog, i);
                break;
        }
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
        byte b = this.a;
    }

    public final void onGlassInvalidated(int i) {
        this.b.invalidateBlurCaptures(i);
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        byte b = this.a;
        DialogsActivity dialogsActivity = this.b;
        switch (b) {
            case 1:
                dialogsActivity.opex_lambda$createSearchViewPager$158(view, i, f, f2);
                break;
            case 2:
                dialogsActivity.opex_lambda$createSearchViewPager$159(view, i, f, f2);
                break;
            default:
                dialogsActivity.opex_lambda$createSearchViewPager$163(view, i, f, f2);
                break;
        }
    }

    public final void onScroll() {
        this.b.opex_lambda$createView$18();
    }

    public final boolean onItemClick(View view, int i) {
        boolean opex_lambda$createSearchViewPager$162;
        opex_lambda$createSearchViewPager$162 = this.b.opex_lambda$createSearchViewPager$162(view, i);
        return opex_lambda$createSearchViewPager$162;
    }
}
