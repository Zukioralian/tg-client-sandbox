package org.telegram.ui.Opexgram;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.Cells.SharedPhotoVideoCell;
import org.telegram.ui.Components.FlickerLoadingView;

public final class v73 extends RecyclerView.ItemDecoration {
    @Override
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State v95Var) {
        if ((view instanceof SharedPhotoVideoCell) || (view instanceof FlickerLoadingView)) {
            int dp = AndroidUtilities.dp(8.0f);
            rect.right = dp;
            rect.left = dp;
        }
    }
}
