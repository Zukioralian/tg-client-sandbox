package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.Components.ChatScrimPopupContainerLayout;
import org.telegram.ui.Components.PopupSwipeBackLayout;
import org.telegram.ui.Components.ReactionsContainerLayout;

public final class tz1 extends FrameLayout implements zk4 {
    public float E;
    public float F;
    public boolean G;
    public int H;
    public gy5 I;
    public boolean J;
    public boolean K;
    public float L;
    public float M;
    public final sz1 N;
    public final cn2 O;
    public final qn3 a;
    public final ChatScrimPopupContainerLayout b;
    public final ReactionsContainerLayout c;
    public final ActionBarPopupWindow.ActionBarPopupWindowLayout d;
    public final Rect e;
    public final rg0 f;
    public final wz1 h;
    public final int[] l;
    public final int[] n;
    public float p;
    public float r;
    public final int s;
    public final OverScroller t;
    public VelocityTracker v;
    public boolean w;
    public boolean x;
    public boolean y;
    public float z;

    public tz1(Context context, qn3 qn3Var, ChatScrimPopupContainerLayout chatScrimPopupContainerLayout, ReactionsContainerLayout reactionsContainerLayout, ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout, ActionBarMenuSubItem[] actionBarMenuSubItemArr, Rect rect, rg0 rg0Var) {
        super(context);
        Rect rect2 = new Rect();
        this.e = rect2;
        this.l = new int[2];
        this.n = new int[2];
        this.N = new sz1(this);
        this.O = new cn2((Object) this, (byte) 9);
        this.a = qn3Var;
        this.b = chatScrimPopupContainerLayout;
        this.c = reactionsContainerLayout;
        this.d = actionBarPopupWindowLayout;
        this.f = rg0Var;
        rect2.set(rect);
        setClipChildren(false);
        setClipToPadding(false);
        chatScrimPopupContainerLayout.setClipChildren(false);
        chatScrimPopupContainerLayout.setClipToPadding(false);
        addView((View) chatScrimPopupContainerLayout, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -1));
        if (reactionsContainerLayout != null) {
            reactionsContainerLayout.setParentLayout((ChatScrimPopupContainerLayout) null);
        }
        PopupSwipeBackLayout swipeBack = actionBarPopupWindowLayout.getSwipeBack();
        if (swipeBack != null) {
            swipeBack.addOnSwipeBackProgressListener(new mr0(this, (byte) 1));
        }
        this.s = ViewConfiguration.get(context).getScaledTouchSlop();
        this.t = new OverScroller(context);
        int b = b(AndroidUtilities.displaySize.x);
        mn1 mn1Var = new mn1((Object) this, (byte) 22);
        rj4.c();
        int i = rj4.g;
        this.h = i != 0 ? wz1.d(actionBarMenuSubItemArr, i, actionBarPopupWindowLayout.getResourcesProvider(), actionBarPopupWindowLayout, b, true, mn1Var) : null;
    }

    public final void a(float f) {
        float f2 = (0.99f * f) + 0.01f;
        float clamp = Utilities.clamp(f * 5.0f, 1.0f, 0.0f);
        boolean z = this.K;
        this.K = clamp >= 1.0f;
        ChatScrimPopupContainerLayout chatScrimPopupContainerLayout = this.b;
        int childCount = chatScrimPopupContainerLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = chatScrimPopupContainerLayout.getChildAt(i);
            if (childAt != this.c) {
                childAt.setScaleX(f2);
                childAt.setScaleY(f2);
                if (!z) {
                    childAt.setAlpha(clamp);
                }
            }
        }
    }

    public final int b(int i) {
        int i2 = this.a.b.b;
        int min = (i2 > 0 ? Math.min(i, i2) : i) - (AndroidUtilities.dp(12.0f) << 1);
        Rect rect = this.e;
        int i3 = min + rect.left + rect.right;
        ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindowLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = actionBarPopupWindowLayout.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i = (i - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
            }
            i3 = Math.min(i3, i);
        }
        return (i3 - actionBarPopupWindowLayout.getPaddingLeft()) - actionBarPopupWindowLayout.getPaddingRight();
    }

    public final int c() {
        ChatScrimPopupContainerLayout chatScrimPopupContainerLayout = this.b;
        int childCount = chatScrimPopupContainerLayout.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = chatScrimPopupContainerLayout.getChildAt(i2);
            if (childAt != this.c && childAt != this.d && childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i;
                if (childAt.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                    i = layoutParams.topMargin + layoutParams.bottomMargin + measuredHeight;
                } else {
                    i = measuredHeight;
                }
            }
        }
        return i;
    }

    public final boolean d(View view, MotionEvent motionEvent) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        float x = motionEvent.getX();
        ChatScrimPopupContainerLayout chatScrimPopupContainerLayout = this.b;
        float translationX = x - chatScrimPopupContainerLayout.getTranslationX();
        float y = motionEvent.getY() - chatScrimPopupContainerLayout.getTranslationY();
        return translationX >= ((float) view.getLeft()) && translationX <= ((float) view.getRight()) && y >= ((float) view.getTop()) && y <= ((float) view.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() != 0 || keyEvent.getRepeatCount() != 0) {
            return true;
        }
        this.f.run();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            h();
            this.z = motionEvent.getX();
            float y = motionEvent.getY();
            this.F = y;
            this.E = y;
            View view = this.c;
            this.y = d(view, motionEvent);
            if (this.a.d() && !this.y) {
                ChatScrimPopupContainerLayout chatScrimPopupContainerLayout = this.b;
                int childCount = chatScrimPopupContainerLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = chatScrimPopupContainerLayout.getChildAt(i);
                    if (childAt == view || !d(childAt, motionEvent)) {
                    }
                }
                this.w = true;
                this.x = false;
                this.F = motionEvent.getY();
                VelocityTracker velocityTracker = this.v;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                VelocityTracker obtain = VelocityTracker.obtain();
                this.v = obtain;
                obtain.addMovement(motionEvent);
                return true;
            }
        }
        if (!this.w) {
            return super.dispatchTouchEvent(motionEvent);
        }
        i(motionEvent);
        return true;
    }

    public final int e() {
        ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout = this.d;
        PopupSwipeBackLayout swipeBack = actionBarPopupWindowLayout.getSwipeBack();
        if (swipeBack == null || swipeBack.getChildCount() <= 0) {
            return actionBarPopupWindowLayout.getMeasuredHeight();
        }
        return Math.min(actionBarPopupWindowLayout.getMeasuredHeight(), actionBarPopupWindowLayout.getPaddingBottom() + actionBarPopupWindowLayout.getPaddingTop() + swipeBack.getChildAt(0).getMeasuredHeight());
    }

    public final void f() {
        ChatScrimPopupContainerLayout chatScrimPopupContainerLayout = this.b;
        int childCount = chatScrimPopupContainerLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = chatScrimPopupContainerLayout.getChildAt(i);
            if (childAt != this.c && childAt.getTranslationX() != 0.0f) {
                childAt.setTranslationX(0.0f);
            }
        }
    }

    public final void g(float f) {
        int round = Math.round(f);
        int i = round - this.H;
        if (i == 0) {
            return;
        }
        this.H = round;
        ChatScrimPopupContainerLayout chatScrimPopupContainerLayout = this.b;
        int childCount = chatScrimPopupContainerLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = chatScrimPopupContainerLayout.getChildAt(i2);
            if (childAt != this.c) {
                childAt.offsetTopAndBottom(i);
            }
        }
        chatScrimPopupContainerLayout.invalidate();
    }

    public final void h() {
        this.t.forceFinished(true);
        removeCallbacks(this.O);
        this.w = false;
        this.x = false;
        VelocityTracker velocityTracker = this.v;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.v = null;
        }
    }

    public final void i(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        VelocityTracker velocityTracker = this.v;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        qn3 qn3Var = this.a;
        if (actionMasked == 2) {
            float y = motionEvent.getY();
            if (!this.x && Math.abs(y - this.E) > this.s) {
                this.x = true;
                this.F = y;
            }
            if (this.x) {
                qn3Var.l((qn3Var.o + y) - this.F);
                this.F = y;
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.w = false;
                this.x = false;
                VelocityTracker velocityTracker2 = this.v;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.v = null;
                    return;
                }
                return;
            }
            return;
        }
        if (this.x) {
            VelocityTracker velocityTracker3 = this.v;
            if (velocityTracker3 != null) {
                velocityTracker3.computeCurrentVelocity(1000);
                float yVelocity = this.v.getYVelocity();
                pn3 pn3Var = qn3Var.b;
                this.t.fling(0, Math.round(qn3Var.o), 0, Math.round(yVelocity), 0, 0, 0, (int) Math.floor(pn3Var.i));
                cn2 cn2Var = this.O;
                removeCallbacks(cn2Var);
                postOnAnimation(cn2Var);
            }
        } else {
            this.f.run();
        }
        this.w = false;
        this.x = false;
        VelocityTracker velocityTracker4 = this.v;
        if (velocityTracker4 != null) {
            velocityTracker4.recycle();
            this.v = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wz1 wz1Var = this.h;
        if (wz1Var != null) {
            wz1Var.n();
            getViewTreeObserver().addOnPreDrawListener(this.N);
        }
        if (this.J) {
            return;
        }
        this.J = true;
        gy5 gy5Var = new gy5(new sy1(0.0f));
        this.I = gy5Var;
        gy5Var.u = nv1.f(1.0f, 450.0f, 0.78f);
        this.I.e(0.002f);
        this.I.b(new wn(this, (byte) 4));
        this.I.a(new u40(this, (byte) 5));
        this.I.h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wz1 wz1Var = this.h;
        if (wz1Var != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.N);
            if (wz1Var.A) {
                wz1Var.A = false;
                gy5 gy5Var = wz1Var.B;
                if (gy5Var != null) {
                    wz1Var.B = null;
                    gy5Var.c();
                }
                wz1Var.f();
            }
        }
        h();
        gy5 gy5Var2 = this.I;
        if (gy5Var2 != null) {
            gy5Var2.c();
            this.I = null;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 2 || this.w || this.y || this.G || !this.a.d() || Math.abs(motionEvent.getY() - this.E) <= this.s || Math.abs(motionEvent.getY() - this.E) <= Math.abs(motionEvent.getX() - this.z)) {
            return false;
        }
        this.w = true;
        this.x = true;
        this.F = motionEvent.getY();
        VelocityTracker velocityTracker = this.v;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        VelocityTracker obtain = VelocityTracker.obtain();
        this.v = obtain;
        obtain.addMovement(motionEvent);
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float clamp;
        pn3 pn3Var;
        ViewGroup viewGroup;
        int i5;
        int i6;
        int i7;
        float dp;
        float f2;
        float f3;
        ViewGroup viewGroup2 = this.b;
        viewGroup2.layout(0, 0, i3 - i, i4 - i2);
        int[] screenLocation = this.l;
        getLocationOnScreen(screenLocation);
        qn3 qn3Var = this.a;
        ViewGroup viewGroup3 = qn3Var.d;
        pn3 pn3Var2 = qn3Var.b;
        int[] iArr = this.n;
        if (viewGroup3 != null) {
            viewGroup3.getLocationOnScreen(iArr);
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        this.p = iArr[0] - (screenLocation[0] - getTranslationX());
        this.r = iArr[1] - (screenLocation[1] - getTranslationY());
        int i8 = 8;
        View view = this.c;
        if (view == null || view.getVisibility() == 8) {
            f = 12.0f;
        } else {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            float dp2 = AndroidUtilities.dp(12.0f);
            boolean z2 = pn3Var2.f;
            RectF rectF = pn3Var2.a;
            if (z2) {
                f3 = rectF.centerX() - (((measuredWidth + paddingLeft) - paddingRight) / 2.0f);
            } else {
                if (pn3Var2.e) {
                    dp = rectF.right + AndroidUtilities.dp(22.0f) + paddingRight;
                    f2 = measuredWidth;
                } else {
                    dp = rectF.left - AndroidUtilities.dp(26.0f);
                    f2 = paddingLeft;
                }
                f3 = dp - f2;
            }
            float f4 = dp2 - paddingLeft;
            f = 12.0f;
            int containerWidth = pn3Var2.b;
            float f5 = (containerWidth - dp2) + paddingRight;
            float f6 = measuredWidth;
            float f7 = f5 - f6;
            float clamp2 = f7 < f4 ? (containerWidth - measuredWidth) / 2.0f : Utilities.clamp(f3, f7, f4);
            float paddingBottom = (pn3Var2.l + view.getPaddingBottom()) - measuredHeight;
            boolean z3 = LocaleController.isRTL || !pn3Var2.e;
            float centerX = pn3Var2.f ? rectF.centerX() : pn3Var2.e ? rectF.right - AndroidUtilities.dp(12.0f) : rectF.left + AndroidUtilities.dp(12.0f);
            float f8 = z3 ? centerX - clamp2 : (f6 + clamp2) - centerX;
            int circleInset = AndroidUtilities.dp(36.0f);
            ((ReactionsContainerLayout) view).bigCircleOffset = (int) Math.max(circleInset, Math.min(measuredWidth - circleInset, f8));
            int round = Math.round(clamp2 + this.p);
            int round2 = Math.round(paddingBottom + this.r);
            view.layout(round, round2, measuredWidth + round, measuredHeight + round2);
        }
        ActionBarPopupWindow.ActionBarPopupWindowLayout view2 = this.d;
        int measuredWidth2 = view2.getMeasuredWidth();
        int measuredHeight2 = view2.getMeasuredHeight();
        PopupSwipeBackLayout swipeBack = view2.getSwipeBack();
        int max = (swipeBack == null || swipeBack.getChildCount() <= 0) ? measuredWidth2 : measuredWidth2 - Math.max(0, swipeBack.getMeasuredWidth() - swipeBack.getChildAt(0).getMeasuredWidth());
        float dp3 = AndroidUtilities.dp(f);
        Rect rect = this.e;
        int i9 = rect.left;
        int i10 = rect.right;
        float f9 = (max - i9) - i10;
        boolean z4 = pn3Var2.f;
        RectF rectF2 = pn3Var2.a;
        if (z4) {
            float centerX2 = rectF2.centerX() - (f9 / 2.0f);
            float f10 = rect.left;
            clamp = Utilities.clamp(centerX2 - f10, ((pn3Var2.b - dp3) + rect.right) - max, dp3 - f10);
        } else if (pn3Var2.e) {
            float f11 = rectF2.left;
            float f12 = i9;
            clamp = Utilities.clamp(f11 - f12, ((pn3Var2.b - dp3) + i10) - max, dp3 - f12);
        } else {
            float f13 = rectF2.right;
            float f14 = i10;
            clamp = Utilities.clamp(f13 + f14, (pn3Var2.b - dp3) + f14, (dp3 - i9) + max) - measuredWidth2;
        }
        float f15 = (pn3Var2.j - rect.top) + this.H;
        int round3 = Math.round(clamp + this.p);
        int round4 = Math.round(f15 + this.r);
        int i11 = measuredWidth2 + round3;
        int i12 = measuredHeight2 + round4;
        view2.layout(round3, round4, i11, i12);
        float f16 = pn3Var2.e ? (f9 / 2.0f) + rect.left + round3 : (i11 - rect.right) - (f9 / 2.0f);
        this.L = f16;
        this.M = (rect.top + round4) - pn3Var2.o;
        view2.setPivotX(f16 - round3);
        view2.setPivotY(this.M - round4);
        LinearLayout.LayoutParams layoutParams = view2.getLayoutParams() instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) view2.getLayoutParams() : null;
        int i13 = i12 + (layoutParams != null ? layoutParams.bottomMargin : 0);
        int childCount = viewGroup2.getChildCount();
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = viewGroup2.getChildAt(i14);
            if (childAt == view || childAt == view2 || childAt.getVisibility() == i8) {
                pn3Var = pn3Var2;
                viewGroup = viewGroup2;
            } else {
                LinearLayout.LayoutParams layoutParams2 = childAt.getLayoutParams() instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) childAt.getLayoutParams() : null;
                if (layoutParams2 != null) {
                    i13 += layoutParams2.topMargin;
                }
                int measuredWidth3 = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                viewGroup = viewGroup2;
                if (pn3Var2.f) {
                    i6 = Math.round(((f9 - measuredWidth3) / 2.0f) + rect.left + round3);
                    i5 = measuredWidth3;
                } else if (pn3Var2.e) {
                    if (layoutParams2 == null || layoutParams == null) {
                        i5 = measuredWidth3;
                        i7 = 0;
                    } else {
                        i5 = measuredWidth3;
                        i7 = layoutParams2.leftMargin - layoutParams.leftMargin;
                    }
                    i6 = i7 + round3;
                } else {
                    i5 = measuredWidth3;
                    i6 = i11 - i5;
                }
                int i15 = i6 + i5;
                pn3Var = pn3Var2;
                childAt.layout(i6, i13, i15, i13 + measuredHeight3);
                childAt.setPivotX(this.L - i6);
                childAt.setPivotY(this.M - i13);
                i13 = measuredHeight3 + (layoutParams2 != null ? layoutParams2.bottomMargin : 0) + i13;
            }
            i14++;
            viewGroup2 = viewGroup;
            pn3Var2 = pn3Var;
            i8 = 8;
        }
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int max;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        wz1 wz1Var = this.h;
        if (wz1Var != null) {
            int b = b(size);
            if (wz1Var.a == 2 && (max = Math.max(2, (b - (AndroidUtilities.dp(2.0f) << 1)) / AndroidUtilities.dp(40.0f))) != wz1Var.v) {
                wz1Var.v = max;
                wz1Var.k();
            }
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(size2, AndroidUtilities.dp(3000.0f)), Integer.MIN_VALUE);
        ChatScrimPopupContainerLayout chatScrimPopupContainerLayout = this.b;
        chatScrimPopupContainerLayout.setMaxHeight(0);
        chatScrimPopupContainerLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout = this.d;
        if (wz1Var != null) {
            vz1 vz1Var = wz1Var.p;
            if (vz1Var.getVisibility() != 8 && vz1Var.getMeasuredWidth() < vz1Var.b) {
                ViewGroup.LayoutParams layoutParams = actionBarPopupWindowLayout.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    size = (size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
                }
                actionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size), Integer.MIN_VALUE), makeMeasureSpec2);
            }
        }
        Rect rect = this.e;
        qn3 qn3Var = this.a;
        if (wz1Var != null) {
            int max2 = Math.max(0, ((c() + e()) - rect.top) - rect.bottom) - ((!wz1Var.A || wz1Var.y) ? 0 : wz1Var.e());
            pn3 pn3Var = qn3Var.b;
            if (qn3Var.h && !qn3Var.i && qn3Var.j && qn3Var.c != null && qn3Var.d != null && max2 != qn3Var.F) {
                float f = pn3Var.d;
                qn3Var.j(qn3Var.C, qn3Var.D, qn3Var.E, max2);
                float clamp = Utilities.clamp(qn3Var.o, pn3Var.i, 0.0f);
                if (clamp != qn3Var.o) {
                    qn3Var.o = clamp;
                    qn3Var.c.g(clamp);
                }
                float f2 = pn3Var.d;
                if (f2 != f) {
                    gy5 gy5Var = qn3Var.r;
                    if (gy5Var == null) {
                        qn3Var.n(qn3Var.n);
                    } else {
                        gy5Var.g(f2);
                    }
                }
                qn3Var.k();
            }
        }
        pn3 pn3Var2 = qn3Var.b;
        this.G = false;
        float f3 = pn3Var2.k;
        float f4 = pn3Var2.j;
        if (f3 > f4) {
            i3 = (((((int) (f3 - f4)) + rect.top) + rect.bottom) - c()) + ((wz1Var == null || !wz1Var.A || wz1Var.y) ? 0 : wz1Var.e());
            if (i3 > 0 && actionBarPopupWindowLayout.getMeasuredHeight() > i3) {
                this.G = e() > i3;
                if (wz1Var != null) {
                    int measuredHeight = actionBarPopupWindowLayout.getMeasuredHeight();
                    if (wz1Var.A) {
                        measuredHeight -= Math.round((1.0f - wz1Var.z) * wz1Var.e());
                    }
                    i3 = Math.min(i3, measuredHeight);
                }
                if (i3 >= actionBarPopupWindowLayout.getMeasuredHeight()) {
                    actionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(actionBarPopupWindowLayout.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE));
                    return;
                }
                return;
            }
        }
        i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (wz1Var != null) {
        }
        if (i3 >= actionBarPopupWindowLayout.getMeasuredHeight()) {
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.w) {
            return super.onTouchEvent(motionEvent);
        }
        i(motionEvent);
        return true;
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindowLayout != null) {
            actionBarPopupWindowLayout.setBackgroundColor(i);
        }
    }
}
