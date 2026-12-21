package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.RecyclerView;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.BuildVars;

public class yc1 extends rv5 {
    private static final boolean DEBUG = BuildVars.DEBUG_VERSION;
    private static TimeInterpolator sDefaultInterpolator;
    private Runnable animationUpdatesListener;
    protected Interpolator translationInterpolator;
    protected ArrayList<RecyclerView.ViewHolder> mPendingRemovals = new ArrayList<>();
    protected ArrayList<RecyclerView.ViewHolder> mPendingAdditions = new ArrayList<>();
    protected ArrayList<xc1> mPendingMoves = new ArrayList<>();
    protected ArrayList<wc1> mPendingChanges = new ArrayList<>();
    protected ArrayList<ArrayList<RecyclerView.ViewHolder>> mAdditionsList = new ArrayList<>();
    protected ArrayList<ArrayList<xc1>> mMovesList = new ArrayList<>();
    protected ArrayList<ArrayList<wc1>> mChangesList = new ArrayList<>();
    protected ArrayList<xc1> currentMoves = new ArrayList<>();
    protected ArrayList<wc1> currentChanges = new ArrayList<>();
    protected ArrayList<RecyclerView.ViewHolder> mAddAnimations = new ArrayList<>();
    protected ArrayList<RecyclerView.ViewHolder> mMoveAnimations = new ArrayList<>();
    protected ArrayList<RecyclerView.ViewHolder> mRemoveAnimations = new ArrayList<>();
    protected ArrayList<RecyclerView.ViewHolder> mChangeAnimations = new ArrayList<>();
    protected boolean delayAnimations = true;
    private long delayIncrement = 0;

    @Override // rv5
    public boolean animateAdd(RecyclerView.ViewHolder qVar) {
        resetAnimation(qVar);
        qVar.itemView.setAlpha(0.0f);
        if (animateByScale(qVar.itemView) > 0.0f) {
            View view = qVar.itemView;
            view.setScaleX(1.0f - animateByScale(view));
            View view2 = qVar.itemView;
            view2.setScaleY(1.0f - animateByScale(view2));
        }
        this.mPendingAdditions.add(qVar);
        checkIsRunning();
        return true;
    }

    public void animateAddImpl(RecyclerView.ViewHolder qVar, long j) {
        View view = qVar.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.mAddAnimations.add(qVar);
        animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(getAddDuration()).setStartDelay(getAddDelay() + j).setInterpolator(getAddInterpolator());
        animate.setUpdateListener(new qc1(this, qVar, (byte) 2));
        animate.setListener(new tc1(this, qVar, view, animate)).start();
    }

    public float animateByScale(View view) {
        return 0.0f;
    }

    @Override // rv5
    public boolean animateChange(RecyclerView.ViewHolder qVar, RecyclerView.ViewHolder qVar2, h95 h95Var, int i, int i2, int i3, int i4) {
        if (qVar == qVar2) {
            return animateMove(qVar, h95Var, i, i2, i3, i4);
        }
        float translationX = qVar.itemView.getTranslationX();
        float translationY = qVar.itemView.getTranslationY();
        float alpha = qVar.itemView.getAlpha();
        resetAnimation(qVar);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        qVar.itemView.setTranslationX(translationX);
        qVar.itemView.setTranslationY(translationY);
        qVar.itemView.setAlpha(alpha);
        if (qVar2 != null) {
            resetAnimation(qVar2);
            qVar2.itemView.setTranslationX(-i5);
            qVar2.itemView.setTranslationY(-i6);
            qVar2.itemView.setAlpha(0.0f);
            if (animateByScale(qVar2.itemView) > 0.0f) {
                View view = qVar2.itemView;
                view.setScaleX(1.0f - animateByScale(view));
                View view2 = qVar2.itemView;
                view2.setScaleY(1.0f - animateByScale(view2));
            }
        }
        this.mPendingChanges.add(new wc1(qVar, qVar2, i, i2, i3, i4));
        checkIsRunning();
        return true;
    }

    public void animateChangeImpl(final wc1 wc1Var, long j) {
        RecyclerView.ViewHolder qVar = wc1Var.a;
        View view = qVar == null ? null : qVar.itemView;
        RecyclerView.ViewHolder qVar2 = wc1Var.b;
        View view2 = qVar2 != null ? qVar2.itemView : null;
        beforeAnimateChangeImpl(qVar, qVar2);
        if (view != null) {
            ViewPropertyAnimator startDelay = view.animate().setDuration(getChangeRemoveDuration()).setStartDelay(getChangeDelay());
            this.mChangeAnimations.add(wc1Var.a);
            startDelay.translationX(wc1Var.e - wc1Var.c);
            startDelay.translationY(wc1Var.f - wc1Var.d);
            startDelay.alpha(0.0f);
            if (animateByScale(view) > 0.0f) {
                startDelay.scaleX(1.0f - animateByScale(view)).scaleY(1.0f - animateByScale(view));
            }
            final byte b = 0;
            startDelay.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rc1
                public final /* synthetic */ yc1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    wc1 wc1Var2 = wc1Var;
                    yc1 yc1Var = this.b;
                    switch (b2) {
                        case 0:
                            yc1Var.d(wc1Var2);
                            break;
                        default:
                            yc1Var.e(wc1Var2);
                            break;
                    }
                }
            });
            startDelay.setStartDelay(j).setInterpolator(getChangeInterpolator()).setListener(new vc1(this, wc1Var, startDelay, view, (byte) 0)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            this.mChangeAnimations.add(wc1Var.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(getChangeAddDuration()).setStartDelay((getChangeDuration() - getChangeAddDuration()) + getChangeDelay() + j).setInterpolator(getChangeInterpolator()).alpha(1.0f);
            if (animateByScale(view2) > 0.0f) {
                animate.scaleX(1.0f).scaleY(1.0f);
            }
            final byte b2 = 1;
            animate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rc1
                public final /* synthetic */ yc1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b22 = b2;
                    wc1 wc1Var2 = wc1Var;
                    yc1 yc1Var = this.b;
                    switch (b22) {
                        case 0:
                            yc1Var.d(wc1Var2);
                            break;
                        default:
                            yc1Var.e(wc1Var2);
                            break;
                    }
                }
            });
            animate.setListener(new vc1(this, wc1Var, animate, view2, (byte) 1)).start();
        }
    }

    @Override // rv5
    public boolean animateMove(RecyclerView.ViewHolder qVar, h95 h95Var, int i, int i2, int i3, int i4) {
        View view = qVar.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) qVar.itemView.getTranslationY());
        resetAnimation(qVar);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r10);
        } else if (i5 == 0) {
            dispatchMoveFinished(qVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.mPendingMoves.add(new xc1(qVar, translationX, translationY, i3, i4));
        checkIsRunning();
        return true;
    }

    public void animateMoveImpl(RecyclerView.ViewHolder qVar, xc1 xc1Var, long j) {
        int i = xc1Var.fromX;
        int i2 = xc1Var.fromY;
        int i3 = xc1Var.toX;
        int i4 = xc1Var.toY;
        View view = qVar.itemView;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.mMoveAnimations.add(qVar);
        animate.setUpdateListener(new qc1(this, qVar, (byte) 1));
        Interpolator interpolator = this.translationInterpolator;
        if (interpolator != null) {
            animate.setInterpolator(interpolator);
        } else {
            animate.setInterpolator(getMoveInterpolator());
        }
        beforeAnimateMoveImpl(qVar);
        animate.setDuration(getMoveDuration()).setStartDelay(getMoveDelay() + j).setListener(new uc1(this, qVar, i5, view, i6, animate)).start();
    }

    @Override // rv5
    public boolean animateRemove(RecyclerView.ViewHolder qVar, h95 h95Var) {
        resetAnimation(qVar);
        this.mPendingRemovals.add(qVar);
        checkIsRunning();
        return true;
    }

    public void animateRemoveImpl(RecyclerView.ViewHolder qVar, long j) {
        View view = qVar.itemView;
        ViewPropertyAnimator animate = view.animate();
        this.mRemoveAnimations.add(qVar);
        if (getRemoveDelay() > 0) {
            view.bringToFront();
        }
        animate.setDuration(getRemoveDuration()).setStartDelay(getRemoveDelay() + j).setInterpolator(getRemoveInterpolator()).alpha(0.0f).scaleX(1.0f - animateByScale(view)).scaleY(1.0f - animateByScale(view));
        animate.setUpdateListener(new qc1(this, qVar, (byte) 0));
        animate.setListener(new tc1(this, qVar, animate, view)).start();
    }

    public final /* synthetic */ void c(RecyclerView.ViewHolder qVar) {
        onAddAnimationUpdate(qVar);
        Runnable runnable = this.animationUpdatesListener;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // androidx.recyclerview.widget.j
    public boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder qVar, List<Object> list) {
        return !list.isEmpty() || canReuseUpdatedViewHolder(qVar);
    }

    public void cancelAll(List<RecyclerView.ViewHolder> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    public final /* synthetic */ void d(wc1 wc1Var) {
        onChangeAnimationUpdate(wc1Var.a);
        Runnable runnable = this.animationUpdatesListener;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
        onAllAnimationsDone();
        this.currentMoves.clear();
        this.currentChanges.clear();
    }

    public final /* synthetic */ void e(wc1 wc1Var) {
        onChangeAnimationUpdate(wc1Var.b);
        Runnable runnable = this.animationUpdatesListener;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // androidx.recyclerview.widget.j
    public void endAnimation(RecyclerView.ViewHolder qVar) {
        View view = qVar.itemView;
        view.animate().cancel();
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.mPendingMoves.get(size).holder == qVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(qVar);
                this.mPendingMoves.remove(size);
            }
        }
        endChangeAnimation(this.mPendingChanges, qVar);
        if (this.mPendingRemovals.remove(qVar)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            dispatchRemoveFinished(qVar);
        }
        if (this.mPendingAdditions.remove(qVar)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            dispatchAddFinished(qVar);
        }
        for (int size2 = this.mChangesList.size() - 1; size2 >= 0; size2--) {
            ArrayList<wc1> arrayList = this.mChangesList.get(size2);
            endChangeAnimation(arrayList, qVar);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size2);
            }
        }
        for (int size3 = this.mMovesList.size() - 1; size3 >= 0; size3--) {
            ArrayList<xc1> arrayList2 = this.mMovesList.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).holder == qVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(qVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.mMovesList.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.mAdditionsList.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.ViewHolder> arrayList3 = this.mAdditionsList.get(size5);
            if (arrayList3.remove(qVar)) {
                view.setAlpha(1.0f);
                if (animateByScale(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                dispatchAddFinished(qVar);
                if (arrayList3.isEmpty()) {
                    this.mAdditionsList.remove(size5);
                }
            }
        }
        if (this.mRemoveAnimations.remove(qVar) && BuildVars.DEBUG_VERSION) {
            le6.f("after animation is cancelled, item should not be in mRemoveAnimations list");
            return;
        }
        if (this.mAddAnimations.remove(qVar) && BuildVars.DEBUG_VERSION) {
            le6.f("after animation is cancelled, item should not be in mAddAnimations list");
            return;
        }
        if (this.mChangeAnimations.remove(qVar) && BuildVars.DEBUG_VERSION) {
            le6.f("after animation is cancelled, item should not be in mChangeAnimations list");
        } else if (this.mMoveAnimations.remove(qVar) && BuildVars.DEBUG_VERSION) {
            le6.f("after animation is cancelled, item should not be in mMoveAnimations list");
        } else {
            dispatchFinishedWhenDone();
        }
    }

    @Override // androidx.recyclerview.widget.j
    public void endAnimations() {
        ArrayList<wc1> arrayList;
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            xc1 xc1Var = this.mPendingMoves.get(size);
            View view = xc1Var.holder.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(xc1Var.holder);
            this.mPendingMoves.remove(size);
        }
        for (int size2 = this.mPendingRemovals.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished(this.mPendingRemovals.get(size2));
            this.mPendingRemovals.remove(size2);
        }
        int size3 = this.mPendingAdditions.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder qVar = this.mPendingAdditions.get(size3);
            qVar.itemView.setAlpha(1.0f);
            if (animateByScale(qVar.itemView) > 0.0f) {
                qVar.itemView.setScaleX(1.0f);
                qVar.itemView.setScaleY(1.0f);
            }
            dispatchAddFinished(qVar);
            this.mPendingAdditions.remove(size3);
        }
        int size4 = this.mPendingChanges.size();
        while (true) {
            size4--;
            arrayList = this.mPendingChanges;
            if (size4 < 0) {
                break;
            } else {
                endChangeAnimationIfNecessary(arrayList.get(size4));
            }
        }
        arrayList.clear();
        if (isRunning()) {
            for (int size5 = this.mMovesList.size() - 1; size5 >= 0; size5--) {
                ArrayList<xc1> arrayList2 = this.mMovesList.get(size5);
                for (int size6 = arrayList2.size() - 1; size6 >= 0; size6--) {
                    xc1 xc1Var2 = arrayList2.get(size6);
                    View view2 = xc1Var2.holder.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(xc1Var2.holder);
                    arrayList2.remove(size6);
                    if (arrayList2.isEmpty()) {
                        this.mMovesList.remove(arrayList2);
                    }
                }
            }
            for (int size7 = this.mAdditionsList.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.ViewHolder> arrayList3 = this.mAdditionsList.get(size7);
                for (int size8 = arrayList3.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.ViewHolder qVar2 = arrayList3.get(size8);
                    View view3 = qVar2.itemView;
                    view3.setAlpha(1.0f);
                    if (animateByScale(view3) > 0.0f) {
                        view3.setScaleX(1.0f);
                        view3.setScaleY(1.0f);
                    }
                    dispatchAddFinished(qVar2);
                    arrayList3.remove(size8);
                    if (arrayList3.isEmpty()) {
                        this.mAdditionsList.remove(arrayList3);
                    }
                }
            }
            for (int size9 = this.mChangesList.size() - 1; size9 >= 0; size9--) {
                ArrayList<wc1> arrayList4 = this.mChangesList.get(size9);
                for (int size10 = arrayList4.size() - 1; size10 >= 0; size10--) {
                    endChangeAnimationIfNecessary(arrayList4.get(size10));
                    if (arrayList4.isEmpty()) {
                        this.mChangesList.remove(arrayList4);
                    }
                }
            }
            cancelAll(this.mRemoveAnimations);
            cancelAll(this.mMoveAnimations);
            cancelAll(this.mAddAnimations);
            cancelAll(this.mChangeAnimations);
            dispatchAnimationsFinished();
        }
    }

    public final void endChangeAnimation(List list, RecyclerView.ViewHolder qVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            wc1 wc1Var = (wc1) list.get(size);
            if (endChangeAnimationIfNecessary(wc1Var, qVar) && wc1Var.a == null && wc1Var.b == null) {
                list.remove(wc1Var);
            }
        }
    }

    public boolean endChangeAnimationIfNecessary(wc1 wc1Var, RecyclerView.ViewHolder qVar) {
        boolean z = false;
        if (wc1Var.b == qVar) {
            wc1Var.b = null;
        } else {
            if (wc1Var.a != qVar) {
                return false;
            }
            wc1Var.a = null;
            z = true;
        }
        qVar.itemView.setAlpha(1.0f);
        if (animateByScale(qVar.itemView) > 0.0f) {
            qVar.itemView.setScaleX(1.0f);
            qVar.itemView.setScaleY(1.0f);
        }
        qVar.itemView.setTranslationX(0.0f);
        qVar.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(qVar, z);
        return true;
    }

    public final /* synthetic */ void f(RecyclerView.ViewHolder qVar) {
        onMoveAnimationUpdate(qVar);
        Runnable runnable = this.animationUpdatesListener;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final /* synthetic */ void g(RecyclerView.ViewHolder qVar) {
        onRemoveAnimationUpdate(qVar);
        Runnable runnable = this.animationUpdatesListener;
        if (runnable != null) {
            runnable.run();
        }
    }

    public long getAddAnimationDelay(long j, long j2, long j3) {
        return Math.max(j2, j3) + j;
    }

    public long getMoveAnimationDelay() {
        return getRemoveDuration();
    }

    @Override // androidx.recyclerview.widget.j
    public boolean isRunning() {
        return (this.mPendingAdditions.isEmpty() && this.mPendingChanges.isEmpty() && this.mPendingMoves.isEmpty() && this.mPendingRemovals.isEmpty() && this.mMoveAnimations.isEmpty() && this.mRemoveAnimations.isEmpty() && this.mAddAnimations.isEmpty() && this.mChangeAnimations.isEmpty() && this.mMovesList.isEmpty() && this.mAdditionsList.isEmpty() && this.mChangesList.isEmpty()) ? false : true;
    }

    public void resetAnimation(RecyclerView.ViewHolder qVar) {
        if (sDefaultInterpolator == null) {
            sDefaultInterpolator = new ValueAnimator().getInterpolator();
        }
        qVar.itemView.animate().setInterpolator(sDefaultInterpolator);
        endAnimation(qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.j
    public void runPendingAnimations() {
        boolean isEmpty = this.mPendingRemovals.isEmpty();
        boolean isEmpty2 = this.mPendingMoves.isEmpty();
        boolean isEmpty3 = this.mPendingChanges.isEmpty();
        boolean isEmpty4 = this.mPendingAdditions.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        ArrayList<RecyclerView.ViewHolder> arrayList = this.mPendingRemovals;
        int size = arrayList.size();
        byte b = 0;
        Object[] objArr = 0;
        int i = 0;
        while (i < size) {
            RecyclerView.ViewHolder qVar = arrayList.get(i);
            i++;
            animateRemoveImpl(qVar);
        }
        this.mPendingRemovals.clear();
        if (!isEmpty2) {
            ArrayList<xc1> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.mPendingMoves);
            this.mMovesList.add(arrayList2);
            this.mPendingMoves.clear();
            sc1 sc1Var = new sc1(this, arrayList2, b);
            if (!this.delayAnimations || isEmpty) {
                sc1Var.run();
            } else {
                View view = arrayList2.get(0).holder.itemView;
                long moveAnimationDelay = getMoveAnimationDelay();
                WeakHashMap weakHashMap = mw6.a;
                view.postOnAnimationDelayed(sc1Var, moveAnimationDelay);
            }
        }
        byte b2 = 1;
        if (!isEmpty3) {
            ArrayList<wc1> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.mPendingChanges);
            this.mChangesList.add(arrayList3);
            this.mPendingChanges.clear();
            gv7 gv7Var = new gv7((Object) this, (Object) arrayList3, (boolean) (objArr == true ? 1 : 0), b2);
            if (!this.delayAnimations || isEmpty) {
                gv7Var.run();
            } else {
                View view2 = arrayList3.get(0).a.itemView;
                long removeDuration = getRemoveDuration();
                WeakHashMap weakHashMap2 = mw6.a;
                view2.postOnAnimationDelayed(gv7Var, removeDuration);
            }
        }
        if (isEmpty4) {
            return;
        }
        ArrayList<RecyclerView.ViewHolder> arrayList4 = new ArrayList<>();
        arrayList4.addAll(this.mPendingAdditions);
        this.mAdditionsList.add(arrayList4);
        this.mPendingAdditions.clear();
        sc1 sc1Var2 = new sc1(this, arrayList4, b2);
        if (!this.delayAnimations || (isEmpty && isEmpty2 && isEmpty3)) {
            sc1Var2.run();
            return;
        }
        long addAnimationDelay = getAddAnimationDelay(!isEmpty ? getRemoveDuration() : 0L, !isEmpty2 ? getMoveDuration() : 0L, isEmpty3 ? 0L : getChangeDuration());
        View view3 = arrayList4.get(0).itemView;
        WeakHashMap weakHashMap3 = mw6.a;
        view3.postOnAnimationDelayed(sc1Var2, addAnimationDelay);
    }

    public void setDelayAnimations(boolean z) {
        this.delayAnimations = z;
    }

    public void setDelayIncrement(long j) {
        this.delayIncrement = j;
    }

    public void setTranslationInterpolator(Interpolator interpolator) {
        this.translationInterpolator = interpolator;
    }

    public void checkIsRunning() {
    }

    public void onAllAnimationsDone() {
    }

    public void afterAnimateMoveImpl(RecyclerView.ViewHolder qVar) {
    }

    public void beforeAnimateMoveImpl(RecyclerView.ViewHolder qVar) {
    }

    public void onAddAnimationUpdate(RecyclerView.ViewHolder qVar) {
    }

    public void onChangeAnimationUpdate(RecyclerView.ViewHolder qVar) {
    }

    public void onMoveAnimationUpdate(RecyclerView.ViewHolder qVar) {
    }

    public void onRemoveAnimationUpdate(RecyclerView.ViewHolder qVar) {
    }

    public void afterAnimateChangeImpl(RecyclerView.ViewHolder qVar, RecyclerView.ViewHolder qVar2) {
    }

    public void beforeAnimateChangeImpl(RecyclerView.ViewHolder qVar, RecyclerView.ViewHolder qVar2) {
    }

    public void endChangeAnimationIfNecessary(wc1 wc1Var) {
        RecyclerView.ViewHolder qVar = wc1Var.a;
        if (qVar != null) {
            endChangeAnimationIfNecessary(wc1Var, qVar);
        }
        RecyclerView.ViewHolder qVar2 = wc1Var.b;
        if (qVar2 != null) {
            endChangeAnimationIfNecessary(wc1Var, qVar2);
        }
    }

    public void animateRemoveImpl(RecyclerView.ViewHolder qVar) {
        animateRemoveImpl(qVar, 0L);
    }

    public void animateMoveImpl(RecyclerView.ViewHolder qVar, xc1 xc1Var) {
        animateMoveImpl(qVar, xc1Var, 0L);
    }

    public void animateChangeImpl(wc1 wc1Var) {
        animateChangeImpl(wc1Var, 0L);
    }
}
