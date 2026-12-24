package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.Adapters.DialogsAdapter;
import org.telegram.ui.Cells.DialogCell;
import org.telegram.ui.DialogsActivity;

public final class m73 extends RecyclerView.ItemDecoration implements Runnable {
    public final DialogsActivity.DialogsRecyclerView a;
    public final l73 b = new l73(this);
    public DialogsAdapter c;
    public boolean d;
    public int e;

    public m73(DialogsActivity.DialogsRecyclerView dialogsRecyclerView) {
        this.a = dialogsRecyclerView;
    }

    public final void a() {
        DialogsActivity.DialogsRecyclerView dialogsRecyclerView = this.a;
        if (dialogsRecyclerView.splitSections()) {
            if (!dialogsRecyclerView.isComputingLayout()) {
                dialogsRecyclerView.invalidateItemDecorations();
            } else {
                if (this.d) {
                    return;
                }
                this.d = true;
                dialogsRecyclerView.post(this);
            }
        }
    }

    @Override
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        DialogsAdapter dialogsAdapter = this.c;
        if (adapter != dialogsAdapter && (adapter instanceof DialogsAdapter)) {
            l73 l73Var = this.b;
            if (dialogsAdapter != null) {
                dialogsAdapter.unregisterAdapterDataObserver(l73Var);
            }
            this.c = (DialogsAdapter) adapter;
            adapter.registerAdapterDataObserver(l73Var);
        }
        DialogsActivity.DialogsRecyclerView dialogsRecyclerView = this.a;
        if (dialogsRecyclerView.splitSections()) {
            rect.bottom = n73.c(dialogsRecyclerView, recyclerView.getChildAdapterPosition(view)) ? AndroidUtilities.dp(8.0f) : 0;
        }
    }

    @Override
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (this.d || layoutManager == null) {
            return;
        }
        DialogsActivity.DialogsRecyclerView dialogsRecyclerView = this.a;
        if (dialogsRecyclerView.splitSections() && (recyclerView.getAdapter() instanceof DialogsAdapter)) {
            int sectionsSplitGap = dialogsRecyclerView.getSectionsSplitGap();
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if ((childAt instanceof DialogCell) && (childAdapterPosition = recyclerView.getChildAdapterPosition(childAt)) != -1) {
                    if (layoutManager.getBottomDecorationHeight(childAt) != (n73.c(dialogsRecyclerView, childAdapterPosition) ? AndroidUtilities.dp(8.0f) : 0) + sectionsSplitGap) {
                        int i2 = this.e;
                        if (i2 < 2) {
                            this.e = i2 + 1;
                            this.d = true;
                            recyclerView.post(this);
                            return;
                        }
                        return;
                    }
                }
            }
            this.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d = false;
        a();
    }
}
