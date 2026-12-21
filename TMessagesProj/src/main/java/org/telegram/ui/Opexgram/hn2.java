package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.graphics.Canvas;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.AndroidUtilities;

public abstract class hn2 {
    private static final Interpolator sDragScrollInterpolator = new gn2((byte) 0);
    private static final Interpolator sDragViewScrollCapInterpolator = new gn2((byte) 1);
    private int mCachedMaxScrollSpeed = -1;

    public static int convertToRelativeDirection(int i, int i2) {
        int i3 = i & 789516;
        if (i3 == 0) {
            return i;
        }
        int i4 = i & (~i3);
        if (i2 != 0) {
            int i5 = i3 << 1;
            i4 |= (-789517) & i5;
            i3 = i5 & 789516;
        }
        return i4 | (i3 << 2);
    }

    public static int makeFlag(int i, int i2) {
        return i2 << (i << 3);
    }

    public static int makeMovementFlags(int i, int i2) {
        return makeFlag(0, i2 | i) | makeFlag(1, i2) | makeFlag(2, i);
    }

    public boolean canDropOver(RecyclerView recyclerView, RecyclerView.ViewHolder qVar, RecyclerView.ViewHolder qVar2) {
        return true;
    }

    public RecyclerView.ViewHolder chooseDropTarget(RecyclerView.ViewHolder qVar, List<RecyclerView.ViewHolder> list, int i, int i2) {
        int bottom;
        int abs;
        int top;
        int abs2;
        int left;
        int abs3;
        int right;
        int abs4;
        int width = qVar.itemView.getWidth() + i;
        int height = qVar.itemView.getHeight() + i2;
        int left2 = i - qVar.itemView.getLeft();
        int top2 = i2 - qVar.itemView.getTop();
        int size = list.size();
        RecyclerView.ViewHolder qVar2 = null;
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView.ViewHolder qVar3 = list.get(i4);
            if (left2 > 0 && (right = qVar3.itemView.getRight() - width) < 0 && qVar3.itemView.getRight() > qVar.itemView.getRight() && (abs4 = Math.abs(right)) > i3) {
                qVar2 = qVar3;
                i3 = abs4;
            }
            if (left2 < 0 && (left = qVar3.itemView.getLeft() - i) > 0 && qVar3.itemView.getLeft() < qVar.itemView.getLeft() && (abs3 = Math.abs(left)) > i3) {
                qVar2 = qVar3;
                i3 = abs3;
            }
            if (top2 < 0 && (top = qVar3.itemView.getTop() - i2) > 0 && qVar3.itemView.getTop() < qVar.itemView.getTop() && (abs2 = Math.abs(top)) > i3) {
                qVar2 = qVar3;
                i3 = abs2;
            }
            if (top2 > 0 && (bottom = qVar3.itemView.getBottom() - height) < 0 && qVar3.itemView.getBottom() > qVar.itemView.getBottom() && (abs = Math.abs(bottom)) > i3) {
                qVar2 = qVar3;
                i3 = abs;
            }
        }
        return qVar2;
    }

    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder qVar) {
        View view = qVar.itemView;
        Object tag = view.getTag();
        if (tag instanceof Float) {
            float floatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = mw6.a;
            ew6.i(view, floatValue);
        }
        view.setTag(null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public int convertToAbsoluteDirection(int i, int i2) {
        int i3 = i & 3158064;
        if (i3 == 0) {
            return i;
        }
        int i4 = i & (~i3);
        if (i2 != 0) {
            int i5 = i3 >> 1;
            i4 |= (-3158065) & i5;
            i3 = i5 & 3158064;
        }
        return i4 | (i3 >> 2);
    }

    public final int getAbsoluteMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder qVar) {
        int movementFlags = getMovementFlags(recyclerView, qVar);
        WeakHashMap weakHashMap = mw6.a;
        return convertToAbsoluteDirection(movementFlags, recyclerView.getLayoutDirection());
    }

    public long getAnimationDuration(RecyclerView recyclerView, int i, float f, float f2) {
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        return itemAnimator == null ? i == 8 ? 200L : 250L : i == 8 ? itemAnimator.getMoveDuration() : itemAnimator.getRemoveDuration();
    }

    public int getBoundingBoxMargin() {
        return 0;
    }

    public float getMoveThreshold(RecyclerView.ViewHolder qVar) {
        return 0.5f;
    }

    public abstract int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder qVar);

    public float getSwipeThreshold(RecyclerView.ViewHolder qVar) {
        return 0.5f;
    }

    public boolean hasDragFlag(RecyclerView recyclerView, RecyclerView.ViewHolder qVar) {
        return (getAbsoluteMovementFlags(recyclerView, qVar) & 16711680) != 0;
    }

    public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i, int i2, int i3, long j) {
        int i4 = this.mCachedMaxScrollSpeed;
        if (i4 == -1) {
            i4 = AndroidUtilities.dp(20.0f);
            this.mCachedMaxScrollSpeed = i4;
        }
        int interpolation = (int) (sDragScrollInterpolator.getInterpolation(j <= 500 ? j / 500.0f : 1.0f) * ((int) (sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)) * ((int) Math.signum(i2)) * i4)));
        return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
    }

    public boolean isItemViewSwipeEnabled() {
        return true;
    }

    public boolean isLongPressDragEnabled() {
        return true;
    }

    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder qVar, float f, float f2, int i, boolean z) {
        View view = qVar.itemView;
        if (z && view.getTag() == null) {
            WeakHashMap weakHashMap = mw6.a;
            Float valueOf = Float.valueOf(ew6.e(view));
            int childCount = recyclerView.getChildCount();
            float f3 = 0.0f;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = mw6.a;
                    float e = ew6.e(childAt);
                    if (e > f3) {
                        f3 = e;
                    }
                }
            }
            ew6.i(view, f3 + 1.0f);
            view.setTag(valueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder qVar, float f, float f2, int i, boolean z) {
        View view = qVar.itemView;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder qVar, List<kn2> list, int i, float f, float f2) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            kn2 kn2Var = list.get(i2);
            RecyclerView.ViewHolder qVar2 = kn2Var.e;
            float f3 = kn2Var.a;
            float f4 = kn2Var.c;
            if (f3 == f4) {
                kn2Var.n = qVar2.itemView.getTranslationX();
            } else {
                kn2Var.n = nv1.y(f4, f3, kn2Var.t, f3);
            }
            float f5 = kn2Var.b;
            float f6 = kn2Var.d;
            if (f5 == f6) {
                kn2Var.p = qVar2.itemView.getTranslationY();
            } else {
                kn2Var.p = nv1.y(f6, f5, kn2Var.t, f5);
            }
            int save = canvas.save();
            onChildDraw(canvas, recyclerView, kn2Var.e, kn2Var.n, kn2Var.p, kn2Var.f, false);
            canvas.restoreToCount(save);
        }
        if (qVar != null) {
            int save2 = canvas.save();
            onChildDraw(canvas, recyclerView, qVar, f, f2, i, true);
            canvas.restoreToCount(save2);
        }
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder qVar, List<kn2> list, int i, float f, float f2) {
        int size = list.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            kn2 kn2Var = list.get(i2);
            int save = canvas.save();
            onChildDrawOver(canvas, recyclerView, kn2Var.e, kn2Var.n, kn2Var.p, kn2Var.f, false);
            canvas.restoreToCount(save);
        }
        if (qVar != null) {
            int save2 = canvas.save();
            onChildDrawOver(canvas, recyclerView, qVar, f, f2, i, true);
            canvas.restoreToCount(save2);
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            kn2 kn2Var2 = list.get(i3);
            if (!kn2Var2.s) {
                z = true;
            } else if (!kn2Var2.l) {
                list.remove(i3);
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public abstract boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder qVar, RecyclerView.ViewHolder qVar2);

    public void onMoved(RecyclerView recyclerView, RecyclerView.ViewHolder qVar, int i, RecyclerView.ViewHolder qVar2, int i2, int i3, int i4) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            ((LinearLayoutManager) layoutManager).prepareForDrop(qVar.itemView, qVar2.itemView, i3, i4);
            return;
        }
        if (layoutManager.canScrollHorizontally()) {
            if (layoutManager.getDecoratedLeft(qVar2.itemView) <= recyclerView.getPaddingLeft()) {
                recyclerView.scrollToPosition(i2);
            }
            if (layoutManager.getDecoratedRight(qVar2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                recyclerView.scrollToPosition(i2);
            }
        }
        if (layoutManager.canScrollVertically()) {
            if (layoutManager.getDecoratedTop(qVar2.itemView) <= recyclerView.getPaddingTop()) {
                recyclerView.scrollToPosition(i2);
            }
            if (layoutManager.getDecoratedBottom(qVar2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                recyclerView.scrollToPosition(i2);
            }
        }
    }

    public abstract void onSwiped(RecyclerView.ViewHolder qVar, int i);

    public float getSwipeEscapeVelocity(float f) {
        return f;
    }

    public float getSwipeVelocityThreshold(float f) {
        return f;
    }

    public void onSelectedChanged(RecyclerView.ViewHolder qVar, int i) {
    }
}
