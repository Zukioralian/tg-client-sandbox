package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;
import java.lang.reflect.Field;

public final class i4 extends Drawable {
    public final ActionBarContainer a;

    public i4(ActionBarContainer actionBarContainer) {
        this.a = actionBarContainer;
    }

    private static boolean mIsSplit(ActionBarContainer c) {
        try {
            Field f = ActionBarContainer.class.getDeclaredField("mIsSplit");
            f.setAccessible(true);
            return f.getBoolean(c);
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean mIsStacked(ActionBarContainer c) {
        try {
            Field f = ActionBarContainer.class.getDeclaredField("mIsStacked");
            f.setAccessible(true);
            return f.getBoolean(c);
        } catch (Exception e) {
            return false;
        }
    }

    private static Drawable mBackground(ActionBarContainer c) {
        try {
            Field f = ActionBarContainer.class.getDeclaredField("mBackground");
            f.setAccessible(true);
            return (Drawable) f.get(c);
        } catch (Exception e) {
            return null;
        }
    }

    private static Drawable mStackedBackground(ActionBarContainer c) {
        try {
            Field f = ActionBarContainer.class.getDeclaredField("mStackedBackground");
            f.setAccessible(true);
            return (Drawable) f.get(c);
        } catch (Exception e) {
            return null;
        }
    }

    private static Drawable mSplitBackground(ActionBarContainer c) {
        try {
            Field f = ActionBarContainer.class.getDeclaredField("mSplitBackground");
            f.setAccessible(true);
            return (Drawable) f.get(c);
        } catch (Exception e) {
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.a;
        if (mIsSplit(actionBarContainer)) {
            Drawable drawable = mSplitBackground(actionBarContainer);
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = mBackground(actionBarContainer);
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Drawable drawable3 = mStackedBackground(actionBarContainer);
        if (drawable3 == null || !mIsStacked(actionBarContainer)) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.a;
        if (mIsSplit(actionBarContainer)) {
            if (mSplitBackground(actionBarContainer) != null) {
                mBackground(actionBarContainer).getOutline(outline);
            }
        } else {
            Drawable drawable = mBackground(actionBarContainer);
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
