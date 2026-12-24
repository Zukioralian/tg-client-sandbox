package org.telegram.ui.Opexgram;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;



public abstract class rv5 extends RecyclerView.ItemAnimator {
    protected boolean alwaysCreateMoveAnimationIfPossible;
    protected boolean disabledMoveAnimations;
    boolean mSupportsChangeAnimations = true;

    public abstract boolean animateAdd(RecyclerView.ViewHolder qVar);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animateAppearance(RecyclerView.ViewHolder qVar, RecyclerView.ItemAnimator.ItemHolderInfo h95Var, RecyclerView.ItemAnimator.ItemHolderInfo h95Var2) {
        int i;
        int i2;
        return (this.disabledMoveAnimations || h95Var == null || ((i = h95Var.left) == (i2 = h95Var2.left) && h95Var.top == h95Var2.top && !this.alwaysCreateMoveAnimationIfPossible)) ? animateAdd(qVar) : animateMove(qVar, h95Var, i, h95Var.top, i2, h95Var2.top);
    }

    public abstract boolean animateChange(RecyclerView.ViewHolder qVar, RecyclerView.ViewHolder qVar2, RecyclerView.ItemAnimator.ItemHolderInfo h95Var, int i, int i2, int i3, int i4);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animateChange(RecyclerView.ViewHolder qVar, RecyclerView.ViewHolder qVar2, RecyclerView.ItemAnimator.ItemHolderInfo h95Var, RecyclerView.ItemAnimator.ItemHolderInfo h95Var2) {
        int i;
        int i2 = h95Var.left;
        int i3 = h95Var.top;
        if (qVar2.shouldIgnore()) {
            i = h95Var.left;
            h95Var2 = h95Var;
        } else {
            i = h95Var2.left;
        }
        return animateChange(qVar, qVar2, h95Var, i2, i3, i, h95Var2.top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animateDisappearance(RecyclerView recyclerView, RecyclerView.ViewHolder qVar, RecyclerView.ItemAnimator.ItemHolderInfo h95Var, RecyclerView.ItemAnimator.ItemHolderInfo h95Var2) {
        int i;
        int i2;
        RecyclerView.ViewHolder childViewHolder;
        int i3;
        int i4 = h95Var.left;
        int i5 = h95Var.top;
        View view = qVar.itemView;
        if (h95Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = h95Var2.left;
            i = h95Var2.top;
            i2 = i6;
        }
        if (!this.disabledMoveAnimations && !qVar.isRemoved() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            return animateMove(qVar, h95Var, i4, i5, i2, i);
        }
        int i7 = qVar.mOldOldPosition;
        int i8 = -1;
        if (recyclerView != null && i7 != -1) {
            for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                View childAt = recyclerView.getChildAt(i9);
                if (childAt != null && (childViewHolder = recyclerView.getChildViewHolder(childAt)) != null && !childViewHolder.isRemoved() && (i3 = childViewHolder.mOldOldPosition) >= 0 && i3 < i7 && i3 > i8) {
                    i8 = i3;
                }
            }
        }
        qVar.mOldCompoundPosition = (qVar.mOldOldPosition - i8) + (i8 * 1000);
        return animateRemove(qVar, h95Var);
    }

    public abstract boolean animateMove(RecyclerView.ViewHolder qVar, RecyclerView.ItemAnimator.ItemHolderInfo h95Var, int i, int i2, int i3, int i4);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean animatePersistence(RecyclerView.ViewHolder qVar, RecyclerView.ItemAnimator.ItemHolderInfo h95Var, RecyclerView.ItemAnimator.ItemHolderInfo h95Var2) {
        int i;
        int i2;
        if (!this.disabledMoveAnimations && ((i = h95Var.left) != (i2 = h95Var2.left) || h95Var.top != h95Var2.top)) {
            return animateMove(qVar, h95Var, i, h95Var.top, i2, h95Var2.top);
        }
        dispatchMoveFinished(qVar);
        return false;
    }

    public abstract boolean animateRemove(RecyclerView.ViewHolder qVar, RecyclerView.ItemAnimator.ItemHolderInfo h95Var);

    public boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder qVar) {
        return !this.mSupportsChangeAnimations || qVar.isInvalid();
    }

    public final void dispatchAddFinished(RecyclerView.ViewHolder qVar) {
        onAddFinished(qVar);
        dispatchAnimationFinished(qVar);
    }

    public final void dispatchAddStarting(RecyclerView.ViewHolder qVar) {
        onAddStarting(qVar);
    }

    public final void dispatchChangeFinished(RecyclerView.ViewHolder qVar, boolean z) {
        onChangeFinished(qVar, z);
        dispatchAnimationFinished(qVar);
    }

    public final void dispatchChangeStarting(RecyclerView.ViewHolder qVar, boolean z) {
        onChangeStarting(qVar, z);
    }

    public final void dispatchMoveFinished(RecyclerView.ViewHolder qVar) {
        onMoveFinished(qVar);
        dispatchAnimationFinished(qVar);
    }

    public final void dispatchMoveStarting(RecyclerView.ViewHolder qVar) {
        onMoveStarting(qVar);
    }

    public final void dispatchRemoveFinished(RecyclerView.ViewHolder qVar) {
        onRemoveFinished(qVar);
        dispatchAnimationFinished(qVar);
    }

    public final void dispatchRemoveStarting(RecyclerView.ViewHolder qVar) {
        onRemoveStarting(qVar);
    }

    public void setSupportsChangeAnimations(boolean z) {
        this.mSupportsChangeAnimations = z;
    }

    public void onAddFinished(RecyclerView.ViewHolder qVar) {
    }

    public void onAddStarting(RecyclerView.ViewHolder qVar) {
    }

    public void onMoveFinished(RecyclerView.ViewHolder qVar) {
    }

    public void onMoveStarting(RecyclerView.ViewHolder qVar) {
    }

    public void onRemoveFinished(RecyclerView.ViewHolder qVar) {
    }

    public void onRemoveStarting(RecyclerView.ViewHolder qVar) {
    }

    public void onChangeFinished(RecyclerView.ViewHolder qVar, boolean z) {
    }

    public void onChangeStarting(RecyclerView.ViewHolder qVar, boolean z) {
    }
}
