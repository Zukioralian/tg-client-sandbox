package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Adapters.DialogsAdapter;
import org.telegram.ui.Cells.DialogCell;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.DialogsActivity;

public abstract class n73 {
    public static final RectF a = new RectF();
    private static final Path b = new Path();
    public static final float[] c = new float[8];

    public static void a(DialogsActivity.DialogsRecyclerView dialogsRecyclerView, Theme.ResourcesProvider resourcesProvider) {
        if (dialogsRecyclerView != null) {
            int i = 0;
            dialogsRecyclerView.setSectionsUniformRadius(false);
            dialogsRecyclerView.setSectionsGapAsSpacing(true);
            dialogsRecyclerView.setSectionsSplitGap(AndroidUtilities.dp(2.0f));
            dialogsRecyclerView.setSections(new m7((byte) 9), AndroidUtilities.dp(8.0f), AndroidUtilities.dp(24.0f), false);
            dialogsRecyclerView.skipSectionBackground = new m7((byte) 10);
            dialogsRecyclerView.sectionSwipeOffset = new bq2((byte) 23);
            dialogsRecyclerView.sectionBounds = new t00((byte) 2);
            dialogsRecyclerView.sectionBreak = new hr2(dialogsRecyclerView, (byte) 10);
            dialogsRecyclerView.sectionPresence = new bq2((byte) 24);
            int itemDecorationCount = dialogsRecyclerView.getItemDecorationCount();
            while (true) {
                if (i >= itemDecorationCount) {
                    dialogsRecyclerView.addItemDecoration(new m73(dialogsRecyclerView));
                    break;
                } else if (dialogsRecyclerView.getItemDecorationAt(i) instanceof m73) {
                    break;
                } else {
                    i++;
                }
            }
            dialogsRecyclerView.setSelectorDrawableColor(Theme.getColor(Theme.key_listSelector, resourcesProvider));
            if (dialogsRecyclerView.hasSections()) {
                dialogsRecyclerView.setBackgroundColor(b(resourcesProvider));
            }
        }
    }

    public static int b(Theme.ResourcesProvider resourcesProvider) {
        int color = Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider);
        int color2 = Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider);
        float computePerceivedBrightness = AndroidUtilities.computePerceivedBrightness(color);
        float computePerceivedBrightness2 = AndroidUtilities.computePerceivedBrightness(color2);
        float abs = 0.08f - Math.abs(computePerceivedBrightness2 - computePerceivedBrightness);
        if (abs > 0.0f) {
            boolean z = computePerceivedBrightness2 <= computePerceivedBrightness;
            float f = z ? computePerceivedBrightness2 : 1.0f - computePerceivedBrightness2;
            if (f < 0.02f) {
                boolean z2 = !z;
                if (z) {
                    computePerceivedBrightness2 = 1.0f - computePerceivedBrightness2;
                }
                if (computePerceivedBrightness2 >= 0.02f) {
                    z = z2;
                    f = computePerceivedBrightness2;
                }
            }
            return cw0.f(Math.min(1.0f, abs / f), color2, z ? -16777216 : -1);
        }
        return color2;
    }

    public static boolean c(RecyclerListView recyclerListView, int i) {
        DialogsAdapter adapter;
        int e;
        int e2;
        return (!(recyclerListView.getAdapter() instanceof DialogsAdapter) || (e = e((adapter = (DialogsAdapter) recyclerListView.getAdapter()), i)) == 0 || (e2 = e(adapter, i + 1)) == 0 || e2 == e) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(Canvas canvas, RecyclerListView recyclerListView, float f, View view) {
        int sectionsPadding;
        int i;
        DialogsAdapter adapter;
        int e;
        if (recyclerListView == null || !recyclerListView.hasSections() || !recyclerListView.splitSections() || (sectionsPadding = recyclerListView.getSectionsPadding()) <= 0) {
            return false;
        }
        if (view == null || view.getParent() != recyclerListView) {
            i = 0;
        } else {
            f = Math.max(f, (view.getY() + view.getHeight()) - recyclerListView.getPaddingTop());
            i = recyclerListView.getChildAdapterPosition(view);
        }
        float dp = AndroidUtilities.dp(24.0f);
        float lerp = (!(recyclerListView.getAdapter() instanceof DialogsAdapter) || (e = e((adapter = (DialogsAdapter) recyclerListView.getAdapter()), i)) == 0 || e(adapter, i + 1) != e || view == null) ? dp : AndroidUtilities.lerp(dp, AndroidUtilities.dp(8.0f), f(view));
        canvas.clipRect(0.0f, 0.0f, recyclerListView.getMeasuredWidth(), f);
        float f2 = sectionsPadding;
        canvas.translate(f2, 0.0f);
        float measuredWidth = recyclerListView.getMeasuredWidth() - (f2 * 2.0f);
        RectF rectF = a;
        rectF.set(0.0f, 0.0f, measuredWidth, f);
        float[] fArr = c;
        fArr[3] = dp;
        fArr[2] = dp;
        fArr[1] = dp;
        fArr[0] = dp;
        fArr[7] = lerp;
        fArr[6] = lerp;
        fArr[5] = lerp;
        fArr[4] = lerp;
        Path path = b;
        path.rewind();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.clipPath(path);
        return true;
    }

    public static int e(DialogsAdapter dialogsAdapter, int i) {
        if (i < 0 || i >= dialogsAdapter.getItemCount() || dialogsAdapter.getItemViewType(i) != 0) {
            return 0;
        }
        Object item = dialogsAdapter.getItem(i);
        if (item instanceof TLGen_Dialog) {
            return ((item instanceof TLGen_Dialog_dialogFolder) || ((TLGen_Dialog) item).isFolder || dialogsAdapter.isPinnedItem(i)) ? 1 : 2;
        }
        return 0;
    }

    public static float f(View view) {
        if (!(view instanceof DialogCell)) {
            return 1.0f;
        }
        DialogCell dialogCell = (DialogCell) view;
        if (!dialogCell.isArchivePullOnly() && !dialogCell.isHiddenArchiveCollapsed()) {
            return 1.0f;
        }
        float max = Math.max(0.0f, Math.min(1.0f, dialogCell.getArchivePullProgress() / 0.4f));
        return rq5.D(max, 2.0f, 3.0f, max * max);
    }
}
