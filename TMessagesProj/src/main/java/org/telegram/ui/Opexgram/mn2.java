package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.AndroidUtilities;

public class mn2 extends i95 implements n95 {
    hn2 mCallback;
    private List<Integer> mDistances;
    private long mDragScrollStartTimeInMs;
    float mDx;
    float mDy;
    a62 mGestureDetector;
    float mInitialTouchX;
    float mInitialTouchY;
    private in2 mItemTouchHelperGestureListener;
    private float mMaxSwipeVelocity;
    RecyclerView mRecyclerView;
    int mSelectedFlags;
    private float mSelectedStartX;
    private float mSelectedStartY;
    private int mSlop;
    private List<RecyclerView.ViewHolder> mSwapTargets;
    private float mSwipeEscapeVelocity;
    private Rect mTmpRect;
    VelocityTracker mVelocityTracker;
    final List<View> mPendingCleanup = new ArrayList();
    private final float[] mTmpPosition = new float[2];
    RecyclerView.ViewHolder mSelected = null;
    int mActivePointerId = -1;
    private int mActionState = 0;
    List<kn2> mRecoverAnimations = new ArrayList();
    final Runnable mScrollRunnable = new cn2(this, (byte) 0);
    View mOverdrawChild = null;
    int mOverdrawChildPosition = -1;
    private final p95 mOnItemTouchListener = new dn2(this);

    public mn2(hn2 hn2Var) {
        this.mCallback = hn2Var;
    }

    public static boolean c(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    public final int a(RecyclerView.ViewHolder qVar, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.mDy > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null && this.mActivePointerId > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.mCallback.getSwipeVelocityThreshold(this.mMaxSwipeVelocity));
            float xVelocity = this.mVelocityTracker.getXVelocity(this.mActivePointerId);
            float yVelocity = this.mVelocityTracker.getYVelocity(this.mActivePointerId);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float abs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && abs >= this.mCallback.getSwipeEscapeVelocity(this.mSwipeEscapeVelocity) && abs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float swipeThreshold = this.mCallback.getSwipeThreshold(qVar) * this.mRecyclerView.getHeight();
        if ((i & i2) == 0 || Math.abs(this.mDy) <= swipeThreshold) {
            return 0;
        }
        return i2;
    }

    public void attachToRecyclerView(RecyclerView recyclerView) {
        List<kn2> list;
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this);
                this.mRecyclerView.removeOnItemTouchListener(this.mOnItemTouchListener);
                this.mRecyclerView.removeOnChildAttachStateChangeListener(this);
                int size = this.mRecoverAnimations.size();
                while (true) {
                    size--;
                    list = this.mRecoverAnimations;
                    if (size < 0) {
                        break;
                    }
                    this.mCallback.clearView(this.mRecyclerView, list.get(0).e);
                }
                list.clear();
                this.mOverdrawChild = null;
                this.mOverdrawChildPosition = -1;
                VelocityTracker velocityTracker = this.mVelocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.mVelocityTracker = null;
                }
                in2 in2Var = this.mItemTouchHelperGestureListener;
                if (in2Var != null) {
                    in2Var.a = false;
                    this.mItemTouchHelperGestureListener = null;
                }
                if (this.mGestureDetector != null) {
                    this.mGestureDetector = null;
                }
            }
            this.mRecyclerView = recyclerView;
            if (recyclerView != null) {
                recyclerView.getResources();
                this.mSwipeEscapeVelocity = AndroidUtilities.dp(120.0f);
                this.mMaxSwipeVelocity = AndroidUtilities.dp(800.0f);
                this.mSlop = ViewConfiguration.get(this.mRecyclerView.getContext()).getScaledTouchSlop();
                this.mRecyclerView.addItemDecoration(this);
                this.mRecyclerView.addOnItemTouchListener(this.mOnItemTouchListener);
                this.mRecyclerView.addOnChildAttachStateChangeListener(this);
                this.mItemTouchHelperGestureListener = new in2(this);
                this.mGestureDetector = new a62(this.mRecyclerView.getContext(), this.mItemTouchHelperGestureListener);
            }
        }
    }

    public final void b(float[] fArr) {
        if ((this.mSelectedFlags & 12) != 0) {
            fArr[0] = (this.mSelectedStartX + this.mDx) - this.mSelected.itemView.getLeft();
        } else {
            fArr[0] = this.mSelected.itemView.getTranslationX();
        }
        if ((this.mSelectedFlags & 3) != 0) {
            fArr[1] = (this.mSelectedStartY + this.mDy) - this.mSelected.itemView.getTop();
        } else {
            fArr[1] = this.mSelected.itemView.getTranslationY();
        }
    }

    public int checkHorizontalSwipe(RecyclerView.ViewHolder qVar, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.mDx > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null && this.mActivePointerId > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.mCallback.getSwipeVelocityThreshold(this.mMaxSwipeVelocity));
            float xVelocity = this.mVelocityTracker.getXVelocity(this.mActivePointerId);
            float yVelocity = this.mVelocityTracker.getYVelocity(this.mActivePointerId);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float abs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && abs >= this.mCallback.getSwipeEscapeVelocity(this.mSwipeEscapeVelocity) && abs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float swipeThreshold = this.mCallback.getSwipeThreshold(qVar) * this.mRecyclerView.getWidth();
        if ((i & i2) == 0 || Math.abs(this.mDx) <= swipeThreshold) {
            return 0;
        }
        return i2;
    }

    public void checkSelectForSwipe(int i, MotionEvent motionEvent, int i2) {
        int absoluteMovementFlags;
        View findChildView;
        if (this.mSelected == null && i == 2 && this.mActionState != 2 && this.mCallback.isItemViewSwipeEnabled() && this.mRecyclerView.getScrollState() != 1) {
            RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
            int i3 = this.mActivePointerId;
            RecyclerView.ViewHolder qVar = null;
            if (i3 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i3);
                float x = motionEvent.getX(findPointerIndex) - this.mInitialTouchX;
                float y = motionEvent.getY(findPointerIndex) - this.mInitialTouchY;
                float abs = Math.abs(x);
                float abs2 = Math.abs(y);
                float f = this.mSlop;
                if ((abs >= f || abs2 >= f) && ((abs <= abs2 || !layoutManager.canScrollHorizontally()) && ((abs2 <= abs || !layoutManager.canScrollVertically()) && (findChildView = findChildView(motionEvent)) != null))) {
                    qVar = this.mRecyclerView.getChildViewHolder(findChildView);
                }
            }
            if (qVar == null || (absoluteMovementFlags = (this.mCallback.getAbsoluteMovementFlags(this.mRecyclerView, qVar) & 65280) >> 8) == 0) {
                return;
            }
            float x2 = motionEvent.getX(i2);
            float y2 = motionEvent.getY(i2);
            float f2 = x2 - this.mInitialTouchX;
            float f3 = y2 - this.mInitialTouchY;
            float abs3 = Math.abs(f2);
            float abs4 = Math.abs(f3);
            int i4 = this.mSlop;
            if (abs3 >= i4 || abs4 >= i4) {
                if (abs3 > abs4) {
                    if (f2 < 0.0f && (absoluteMovementFlags & 4) == 0) {
                        return;
                    }
                    if (f2 > 0.0f && (absoluteMovementFlags & 8) == 0) {
                        return;
                    }
                } else {
                    if (f3 < 0.0f && (absoluteMovementFlags & 1) == 0) {
                        return;
                    }
                    if (f3 > 0.0f && (absoluteMovementFlags & 2) == 0) {
                        return;
                    }
                }
                this.mDy = 0.0f;
                this.mDx = 0.0f;
                this.mActivePointerId = motionEvent.getPointerId(0);
                select(qVar, 1);
            }
        }
    }

    public void clearRecoverAnimations() {
        this.mRecoverAnimations.clear();
    }

    public void endRecoverAnimation(RecyclerView.ViewHolder qVar, boolean z) {
        for (int size = this.mRecoverAnimations.size() - 1; size >= 0; size--) {
            kn2 kn2Var = this.mRecoverAnimations.get(size);
            if (kn2Var.e == qVar) {
                kn2Var.r |= z;
                if (!kn2Var.s) {
                    kn2Var.h.cancel();
                }
                this.mRecoverAnimations.remove(size);
                return;
            }
        }
    }

    public kn2 findAnimation(MotionEvent motionEvent) {
        if (this.mRecoverAnimations.isEmpty()) {
            return null;
        }
        View findChildView = findChildView(motionEvent);
        for (int size = this.mRecoverAnimations.size() - 1; size >= 0; size--) {
            kn2 kn2Var = this.mRecoverAnimations.get(size);
            if (kn2Var.e.itemView == findChildView) {
                return kn2Var;
            }
        }
        return null;
    }

    public View findChildView(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.ViewHolder qVar = this.mSelected;
        if (qVar != null) {
            View view = qVar.itemView;
            if (c(view, x, y, this.mSelectedStartX + this.mDx, this.mSelectedStartY + this.mDy)) {
                return view;
            }
        }
        for (int size = this.mRecoverAnimations.size() - 1; size >= 0; size--) {
            kn2 kn2Var = this.mRecoverAnimations.get(size);
            View view2 = kn2Var.e.itemView;
            if (c(view2, x, y, kn2Var.n, kn2Var.p)) {
                return view2;
            }
        }
        return this.mRecyclerView.findChildViewUnder(x, y);
    }

    @Override // i95
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, v95 v95Var) {
        rect.setEmpty();
    }

    public boolean hasRunningRecoverAnim() {
        int size = this.mRecoverAnimations.size();
        for (int i = 0; i < size; i++) {
            if (!this.mRecoverAnimations.get(i).s) {
                return true;
            }
        }
        return false;
    }

    public boolean isIdle() {
        return this.mActionState == 0;
    }

    public void moveIfNecessary(RecyclerView.ViewHolder qVar) {
        int i;
        int i2;
        if (this.mRecyclerView.isLayoutRequested()) {
            return;
        }
        char c = 2;
        if (this.mActionState == 2) {
            float moveThreshold = this.mCallback.getMoveThreshold(qVar);
            int i3 = (int) (this.mSelectedStartX + this.mDx);
            int i4 = (int) (this.mSelectedStartY + this.mDy);
            if (Math.abs(i4 - qVar.itemView.getTop()) >= qVar.itemView.getHeight() * moveThreshold || Math.abs(i3 - qVar.itemView.getLeft()) >= qVar.itemView.getWidth() * moveThreshold) {
                List<RecyclerView.ViewHolder> list = this.mSwapTargets;
                if (list == null) {
                    this.mSwapTargets = new ArrayList();
                    this.mDistances = new ArrayList();
                } else {
                    list.clear();
                    this.mDistances.clear();
                }
                int boundingBoxMargin = this.mCallback.getBoundingBoxMargin();
                int round = Math.round(this.mSelectedStartX + this.mDx) - boundingBoxMargin;
                int round2 = Math.round(this.mSelectedStartY + this.mDy) - boundingBoxMargin;
                int i5 = boundingBoxMargin << 1;
                int width = qVar.itemView.getWidth() + round + i5;
                int height = qVar.itemView.getHeight() + round2 + i5;
                int i6 = (round + width) / 2;
                int i7 = (round2 + height) / 2;
                RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
                int childCount = layoutManager.getChildCount();
                int i8 = 0;
                while (i8 < childCount) {
                    View childAt = layoutManager.getChildAt(i8);
                    char c2 = c;
                    if (childAt == qVar.itemView || childAt.getBottom() < round2 || childAt.getTop() > height || childAt.getRight() < round || childAt.getLeft() > width) {
                        i = i6;
                        i2 = round;
                    } else {
                        RecyclerView.ViewHolder childViewHolder = this.mRecyclerView.getChildViewHolder(childAt);
                        i = i6;
                        i2 = round;
                        if (this.mCallback.canDropOver(this.mRecyclerView, this.mSelected, childViewHolder)) {
                            int abs = Math.abs(i - ((childAt.getRight() + childAt.getLeft()) / 2));
                            int abs2 = Math.abs(i7 - ((childAt.getBottom() + childAt.getTop()) / 2));
                            int i9 = (abs2 * abs2) + (abs * abs);
                            int size = this.mSwapTargets.size();
                            int i10 = 0;
                            int i11 = 0;
                            while (i10 < size) {
                                int i12 = size;
                                if (i9 <= this.mDistances.get(i10).intValue()) {
                                    break;
                                }
                                i11++;
                                i10++;
                                size = i12;
                            }
                            this.mSwapTargets.add(i11, childViewHolder);
                            this.mDistances.add(i11, Integer.valueOf(i9));
                        }
                    }
                    i8++;
                    c = c2;
                    i6 = i;
                    round = i2;
                }
                List<RecyclerView.ViewHolder> list2 = this.mSwapTargets;
                if (list2.size() != 0) {
                    RecyclerView.ViewHolder chooseDropTarget = this.mCallback.chooseDropTarget(qVar, list2, i3, i4);
                    if (chooseDropTarget == null) {
                        this.mSwapTargets.clear();
                        this.mDistances.clear();
                        return;
                    }
                    int adapterPosition = chooseDropTarget.getAdapterPosition();
                    int adapterPosition2 = qVar.getAdapterPosition();
                    if (this.mCallback.onMove(this.mRecyclerView, qVar, chooseDropTarget)) {
                        this.mCallback.onMoved(this.mRecyclerView, qVar, adapterPosition2, chooseDropTarget, adapterPosition, i3, i4);
                    }
                }
            }
        }
    }

    public void obtainVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.mVelocityTracker = VelocityTracker.obtain();
    }

    @Override // n95
    public void onChildViewDetachedFromWindow(View view) {
        removeChildDrawingOrderCallbackIfNecessary(view);
        RecyclerView.ViewHolder childViewHolder = this.mRecyclerView.getChildViewHolder(view);
        if (childViewHolder != null) {
            RecyclerView.ViewHolder qVar = this.mSelected;
            if (qVar != null && childViewHolder == qVar) {
                select(null, 0);
                return;
            }
            endRecoverAnimation(childViewHolder, false);
            if (this.mPendingCleanup.remove(childViewHolder.itemView)) {
                this.mCallback.clearView(this.mRecyclerView, childViewHolder);
            }
        }
    }

    @Override // i95
    public void onDraw(Canvas canvas, RecyclerView recyclerView, v95 v95Var) {
        float f;
        float f2;
        this.mOverdrawChildPosition = -1;
        if (this.mSelected != null) {
            b(this.mTmpPosition);
            float[] fArr = this.mTmpPosition;
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.mCallback.onDraw(canvas, recyclerView, this.mSelected, this.mRecoverAnimations, this.mActionState, f, f2);
    }

    @Override // i95
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, v95 v95Var) {
        float f;
        float f2;
        if (this.mSelected != null) {
            b(this.mTmpPosition);
            float[] fArr = this.mTmpPosition;
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.mCallback.onDrawOver(canvas, recyclerView, this.mSelected, this.mRecoverAnimations, this.mActionState, f, f2);
    }

    public void postDispatchSwipe(kn2 kn2Var, int i) {
        this.mRecyclerView.post(new fn2(this, kn2Var, i));
    }

    public void removeChildDrawingOrderCallbackIfNecessary(View view) {
        if (view == this.mOverdrawChild) {
            this.mOverdrawChild = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0099, code lost:

        if (r6 < 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bb, code lost:

        if (r6 > 0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean scrollIfNecessary() {
        int i;
        int i2;
        int i3;
        if (this.mSelected == null) {
            this.mDragScrollStartTimeInMs = Long.MIN_VALUE;
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.mDragScrollStartTimeInMs;
        long j2 = j == Long.MIN_VALUE ? 0L : currentTimeMillis - j;
        RecyclerView.LayoutManager layoutManager = this.mRecyclerView.getLayoutManager();
        Rect rect = this.mTmpRect;
        if (rect == null) {
            rect = new Rect();
            this.mTmpRect = rect;
        }
        layoutManager.calculateItemDecorationsForChild(this.mSelected.itemView, rect);
        if (layoutManager.canScrollHorizontally()) {
            int i4 = (int) (this.mSelectedStartX + this.mDx);
            int paddingLeft = (i4 - this.mTmpRect.left) - this.mRecyclerView.getPaddingLeft();
            float f = this.mDx;
            if ((f < 0.0f && paddingLeft < 0) || (f > 0.0f && (paddingLeft = ((this.mSelected.itemView.getWidth() + i4) + this.mTmpRect.right) - (this.mRecyclerView.getWidth() - this.mRecyclerView.getPaddingRight())) > 0)) {
                i = paddingLeft;
                if (layoutManager.canScrollVertically()) {
                    int i5 = (int) (this.mSelectedStartY + this.mDy);
                    i2 = (i5 - this.mTmpRect.top) - this.mRecyclerView.getPaddingTop();
                    float f2 = this.mDy;
                    if (f2 < 0.0f) {
                    }
                    if (f2 > 0.0f) {
                        i2 = ((this.mSelected.itemView.getHeight() + i5) + this.mTmpRect.bottom) - (this.mRecyclerView.getHeight() - this.mRecyclerView.getPaddingBottom());
                    }
                }
                i2 = 0;
                if (i != 0) {
                    i = this.mCallback.interpolateOutOfBoundsScroll(this.mRecyclerView, this.mSelected.itemView.getWidth(), i, this.mRecyclerView.getWidth(), j2);
                }
                i3 = i;
                if (i2 != 0) {
                    i2 = this.mCallback.interpolateOutOfBoundsScroll(this.mRecyclerView, this.mSelected.itemView.getHeight(), i2, this.mRecyclerView.getHeight(), j2);
                }
                if (i3 != 0 && i2 == 0) {
                    this.mDragScrollStartTimeInMs = Long.MIN_VALUE;
                    return false;
                }
                if (this.mDragScrollStartTimeInMs == Long.MIN_VALUE) {
                    this.mDragScrollStartTimeInMs = currentTimeMillis;
                }
                this.mRecyclerView.scrollBy(i3, i2);
                return true;
            }
        }
        i = 0;
        if (layoutManager.canScrollVertically()) {
        }
        i2 = 0;
        if (i != 0) {
        }
        i3 = i;
        if (i2 != 0) {
        }
        if (i3 != 0) {
        }
        if (this.mDragScrollStartTimeInMs == Long.MIN_VALUE) {
        }
        this.mRecyclerView.scrollBy(i3, i2);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0093, code lost:

        if (r8 > 0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void select(RecyclerView.ViewHolder qVar, int i) {
        boolean z;
        RecyclerView.ViewHolder qVar2;
        int i2;
        VelocityTracker velocityTracker;
        float f;
        if (qVar == this.mSelected && i == this.mActionState) {
            return;
        }
        this.mDragScrollStartTimeInMs = Long.MIN_VALUE;
        int i3 = this.mActionState;
        endRecoverAnimation(qVar, true);
        this.mActionState = i;
        if (i == 2) {
            if (qVar == null) {
                bq2.j("Must pass a ViewHolder when dragging");
                return;
            }
            this.mOverdrawChild = qVar.itemView;
        }
        int i4 = (1 << ((i << 3) + 8)) - 1;
        RecyclerView.ViewHolder qVar3 = this.mSelected;
        if (qVar3 != null) {
            if (qVar3.itemView.getParent() != null) {
                boolean shouldSwipeBack = shouldSwipeBack();
                if (i3 != 2 && this.mActionState != 2) {
                    int movementFlags = this.mCallback.getMovementFlags(this.mRecyclerView, qVar3);
                    hn2 hn2Var = this.mCallback;
                    RecyclerView recyclerView = this.mRecyclerView;
                    WeakHashMap weakHashMap = mw6.a;
                    int convertToAbsoluteDirection = (hn2Var.convertToAbsoluteDirection(movementFlags, recyclerView.getLayoutDirection()) & 65280) >> 8;
                    if (convertToAbsoluteDirection != 0) {
                        int i5 = (movementFlags & 65280) >> 8;
                        if (Math.abs(this.mDx) > Math.abs(this.mDy)) {
                            i2 = checkHorizontalSwipe(qVar3, convertToAbsoluteDirection);
                            if (i2 <= 0) {
                                i2 = a(qVar3, convertToAbsoluteDirection);
                            } else if ((i5 & i2) == 0) {
                                i2 = hn2.convertToRelativeDirection(i2, this.mRecyclerView.getLayoutDirection());
                            }
                            velocityTracker = this.mVelocityTracker;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                this.mVelocityTracker = null;
                            }
                            float f2 = 0.0f;
                            if (!shouldSwipeBack) {
                                if (i2 == 1 || i2 == 2) {
                                    f = Math.signum(this.mDy) * this.mRecyclerView.getHeight();
                                } else if (i2 == 4 || i2 == 8 || i2 == 16 || i2 == 32) {
                                    f2 = Math.signum(this.mDx) * this.mRecyclerView.getWidth();
                                    f = 0.0f;
                                }
                                int i6 = i3 != 2 ? i2 > 0 ? 2 : 4 : 8;
                                b(this.mTmpPosition);
                                float[] fArr = this.mTmpPosition;
                                float f3 = f2;
                                float f4 = f;
                                float f5 = fArr[0];
                                float f6 = fArr[1];
                                qVar2 = null;
                                en2 en2Var = new en2(this, qVar3, i3, f5, f6, f3, f4, i2, qVar3);
                                long animationDuration = this.mCallback.getAnimationDuration(this.mRecyclerView, i6, f3 - f5, f4 - f6);
                                ValueAnimator valueAnimator = en2Var.h;
                                valueAnimator.setDuration(animationDuration);
                                this.mRecoverAnimations.add(en2Var);
                                qVar3.setIsRecyclable(false);
                                valueAnimator.start();
                                z = true;
                            }
                            f = 0.0f;
                            if (i3 != 2) {
                            }
                            b(this.mTmpPosition);
                            float[] fArr2 = this.mTmpPosition;
                            float f32 = f2;
                            float f42 = f;
                            float f52 = fArr2[0];
                            float f62 = fArr2[1];
                            qVar2 = null;
                            en2 en2Var2 = new en2(this, qVar3, i3, f52, f62, f32, f42, i2, qVar3);
                            long animationDuration2 = this.mCallback.getAnimationDuration(this.mRecyclerView, i6, f32 - f52, f42 - f62);
                            ValueAnimator valueAnimator2 = en2Var2.h;
                            valueAnimator2.setDuration(animationDuration2);
                            this.mRecoverAnimations.add(en2Var2);
                            qVar3.setIsRecyclable(false);
                            valueAnimator2.start();
                            z = true;
                        } else {
                            i2 = a(qVar3, convertToAbsoluteDirection);
                            if (i2 <= 0) {
                                i2 = checkHorizontalSwipe(qVar3, convertToAbsoluteDirection);
                                if (i2 > 0) {
                                    if ((i5 & i2) == 0) {
                                        i2 = hn2.convertToRelativeDirection(i2, this.mRecyclerView.getLayoutDirection());
                                    }
                                }
                            }
                            velocityTracker = this.mVelocityTracker;
                            if (velocityTracker != null) {
                            }
                            float f22 = 0.0f;
                            if (!shouldSwipeBack) {
                            }
                            f = 0.0f;
                            if (i3 != 2) {
                            }
                            b(this.mTmpPosition);
                            float[] fArr22 = this.mTmpPosition;
                            float f322 = f22;
                            float f422 = f;
                            float f522 = fArr22[0];
                            float f622 = fArr22[1];
                            qVar2 = null;
                            en2 en2Var22 = new en2(this, qVar3, i3, f522, f622, f322, f422, i2, qVar3);
                            long animationDuration22 = this.mCallback.getAnimationDuration(this.mRecyclerView, i6, f322 - f522, f422 - f622);
                            ValueAnimator valueAnimator22 = en2Var22.h;
                            valueAnimator22.setDuration(animationDuration22);
                            this.mRecoverAnimations.add(en2Var22);
                            qVar3.setIsRecyclable(false);
                            valueAnimator22.start();
                            z = true;
                        }
                    }
                }
                i2 = 0;
                velocityTracker = this.mVelocityTracker;
                if (velocityTracker != null) {
                }
                float f222 = 0.0f;
                if (!shouldSwipeBack) {
                }
                f = 0.0f;
                if (i3 != 2) {
                }
                b(this.mTmpPosition);
                float[] fArr222 = this.mTmpPosition;
                float f3222 = f222;
                float f4222 = f;
                float f5222 = fArr222[0];
                float f6222 = fArr222[1];
                qVar2 = null;
                en2 en2Var222 = new en2(this, qVar3, i3, f5222, f6222, f3222, f4222, i2, qVar3);
                long animationDuration222 = this.mCallback.getAnimationDuration(this.mRecyclerView, i6, f3222 - f5222, f4222 - f6222);
                ValueAnimator valueAnimator222 = en2Var222.h;
                valueAnimator222.setDuration(animationDuration222);
                this.mRecoverAnimations.add(en2Var222);
                qVar3.setIsRecyclable(false);
                valueAnimator222.start();
                z = true;
            } else {
                qVar2 = null;
                removeChildDrawingOrderCallbackIfNecessary(qVar3.itemView);
                this.mCallback.clearView(this.mRecyclerView, qVar3);
                z = false;
            }
            this.mSelected = qVar2;
        } else {
            z = false;
        }
        if (qVar != null) {
            this.mSelectedFlags = (this.mCallback.getAbsoluteMovementFlags(this.mRecyclerView, qVar) & i4) >> (this.mActionState << 3);
            this.mSelectedStartX = qVar.itemView.getLeft();
            this.mSelectedStartY = qVar.itemView.getTop();
            this.mSelected = qVar;
            if (i == 2) {
                try {
                    qVar.itemView.performHapticFeedback(0, 2);
                } catch (Exception unused) {
                }
            }
        }
        ViewParent parent = this.mRecyclerView.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(this.mSelected != null);
        }
        if (!z) {
            this.mRecyclerView.getLayoutManager().requestSimpleAnimationsInNextLayout();
        }
        this.mCallback.onSelectedChanged(this.mSelected, this.mActionState);
        this.mRecyclerView.invalidate();
    }

    public boolean shouldSwipeBack() {
        return false;
    }

    public void startDrag(RecyclerView.ViewHolder qVar) {
        if (!this.mCallback.hasDragFlag(this.mRecyclerView, qVar)) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
            return;
        }
        if (qVar.itemView.getParent() != this.mRecyclerView) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
            return;
        }
        obtainVelocityTracker();
        this.mDy = 0.0f;
        this.mDx = 0.0f;
        select(qVar, 2);
    }

    public void updateDxDy(MotionEvent motionEvent, int i, int i2) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.mInitialTouchX;
        this.mDx = f;
        this.mDy = y - this.mInitialTouchY;
        if ((i & 4) == 0) {
            f = Math.max(0.0f, f);
            this.mDx = f;
        }
        if ((i & 8) == 0) {
            this.mDx = Math.min(0.0f, f);
        }
        if ((i & 1) == 0) {
            this.mDy = Math.max(0.0f, this.mDy);
        }
        if ((i & 2) == 0) {
            this.mDy = Math.min(0.0f, this.mDy);
        }
    }

    @Override // n95
    public void onChildViewAttachedToWindow(View view) {
    }
}
