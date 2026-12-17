package org.telegram.ui.Opexgram;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

import androidx.core.content.ContextCompat;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;

import java.util.ArrayList;

public class OpexgramSwipeOverlay extends View {

    private final ArrayList<OpexgramSwipeActions.Action> actions = new ArrayList<>();
    private final Paint bgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint activePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();
    private int selectedIndex = -1;
    private boolean showing = false;
    private float anchorX;
    private float anchorY;

    public OpexgramSwipeOverlay(Context context) {
        super(context);
        setVisibility(GONE);
    }

    public boolean isShowing() {
        return showing;
    }

    public void show(ArrayList<OpexgramSwipeActions.Action> list, float x, float y) {
        actions.clear();
        actions.addAll(list);
        if (actions.size() < 2) {
            hide();
            return;
        }
        anchorX = x;
        anchorY = y;
        selectedIndex = 0;
        showing = true;
        setVisibility(VISIBLE);
        invalidate();
    }

    public void updateTouchY(float y) {
        if (!showing || actions.isEmpty()) {
            return;
        }
        int itemH = dp(40);
        float totalH = actions.size() * itemH;
        float top = Math.max(dp(16), anchorY - totalH / 2f);
        int idx = (int) ((y - top) / itemH);
        idx = Math.max(0, Math.min(actions.size() - 1, idx));
        if (idx != selectedIndex) {
            selectedIndex = idx;
            OpexgramHaptics.perform(this, OpexgramHapticEffect.SELECTION);
            invalidate();
        }
    }

    public OpexgramSwipeActions.Action finishAndGetSelected() {
        OpexgramSwipeActions.Action result = (showing && selectedIndex >= 0 && selectedIndex < actions.size())
                ? actions.get(selectedIndex)
                : null;
        hide();
        return result;
    }

    public void hide() {
        showing = false;
        selectedIndex = -1;
        setVisibility(GONE);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (!showing || actions.isEmpty()) {
            return;
        }
        int itemW = dp(48);
        int itemH = dp(40);
        float totalH = actions.size() * itemH;
        float left = Math.max(dp(8), Math.min(getWidth() - itemW - dp(8), anchorX - itemW - dp(12)));
        float top = Math.max(dp(16), Math.min(getHeight() - totalH - dp(16), anchorY - totalH / 2f));

        bgPaint.setColor(Theme.getColor(Theme.key_actionBarDefaultSubmenuBackground));
        activePaint.setColor(Theme.getColor(Theme.key_featuredStickers_addButton));

        rect.set(left, top, left + itemW, top + totalH);
        canvas.drawRoundRect(rect, dp(14), dp(14), bgPaint);

        for (int i = 0; i < actions.size(); i++) {
            float itemTop = top + i * itemH;
            if (i == selectedIndex) {
                rect.set(left + dp(4), itemTop + dp(3), left + itemW - dp(4), itemTop + itemH - dp(3));
                canvas.drawRoundRect(rect, dp(10), dp(10), activePaint);
            }
            Drawable d = ContextCompat.getDrawable(getContext(), actions.get(i).iconRes);
            if (d != null) {
                int iconSize = dp(22);
                int cx = (int) (left + itemW / 2f);
                int cy = (int) (itemTop + itemH / 2f);
                d.setBounds(cx - iconSize / 2, cy - iconSize / 2, cx + iconSize / 2, cy + iconSize / 2);
                d.setTint(i == selectedIndex ? 0xFFFFFFFF : Theme.getColor(Theme.key_actionBarDefaultSubmenuItemIcon));
                d.draw(canvas);
            }
        }
    }
}
