package org.telegram.ui.Opexgram;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;

public final class dn2 implements p95 {
    public final /* synthetic */ mn2 a;

    public dn2(mn2 mn2Var) {
        this.a = mn2Var;
    }

    @Override // p95
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int findPointerIndex;
        kn2 findAnimation;
        mn2 mn2Var = this.a;
        mn2Var.mGestureDetector.a.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            mn2Var.mActivePointerId = motionEvent.getPointerId(0);
            mn2Var.mInitialTouchX = motionEvent.getX();
            mn2Var.mInitialTouchY = motionEvent.getY();
            mn2Var.obtainVelocityTracker();
            if (mn2Var.mSelected == null && (findAnimation = mn2Var.findAnimation(motionEvent)) != null) {
                RecyclerView.ViewHolder qVar = findAnimation.e;
                mn2Var.mInitialTouchX -= findAnimation.n;
                mn2Var.mInitialTouchY -= findAnimation.p;
                mn2Var.endRecoverAnimation(qVar, true);
                if (mn2Var.mPendingCleanup.remove(qVar.itemView)) {
                    mn2Var.mCallback.clearView(mn2Var.mRecyclerView, qVar);
                }
                mn2Var.select(qVar, findAnimation.f);
                mn2Var.updateDxDy(motionEvent, mn2Var.mSelectedFlags, 0);
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            mn2Var.mActivePointerId = -1;
            mn2Var.select(null, 0);
        } else {
            int i = mn2Var.mActivePointerId;
            if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                mn2Var.checkSelectForSwipe(actionMasked, motionEvent, findPointerIndex);
            }
        }
        VelocityTracker velocityTracker = mn2Var.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return mn2Var.mSelected != null;
    }

    @Override // p95
    public final void onRequestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            this.a.select(null, 0);
        }
    }

    @Override // p95
    public final void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        mn2 mn2Var = this.a;
        mn2Var.mGestureDetector.a.onTouchEvent(motionEvent);
        VelocityTracker velocityTracker = mn2Var.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (mn2Var.mActivePointerId != -1) {
            int actionMasked = motionEvent.getActionMasked();
            int findPointerIndex = motionEvent.findPointerIndex(mn2Var.mActivePointerId);
            if (findPointerIndex >= 0) {
                mn2Var.checkSelectForSwipe(actionMasked, motionEvent, findPointerIndex);
            }
            RecyclerView.ViewHolder qVar = mn2Var.mSelected;
            if (qVar != null) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        if (findPointerIndex >= 0) {
                            mn2Var.updateDxDy(motionEvent, mn2Var.mSelectedFlags, findPointerIndex);
                            mn2Var.moveIfNecessary(qVar);
                            mn2Var.mRecyclerView.removeCallbacks(mn2Var.mScrollRunnable);
                            mn2Var.mScrollRunnable.run();
                            mn2Var.mRecyclerView.invalidate();
                            return;
                        }
                        return;
                    }
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            int actionIndex = motionEvent.getActionIndex();
                            if (motionEvent.getPointerId(actionIndex) == mn2Var.mActivePointerId) {
                                mn2Var.mActivePointerId = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                mn2Var.updateDxDy(motionEvent, mn2Var.mSelectedFlags, actionIndex);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker2 = mn2Var.mVelocityTracker;
                    if (velocityTracker2 != null) {
                        velocityTracker2.clear();
                    }
                }
                mn2Var.select(null, 0);
                mn2Var.mActivePointerId = -1;
            }
        }
    }
}
