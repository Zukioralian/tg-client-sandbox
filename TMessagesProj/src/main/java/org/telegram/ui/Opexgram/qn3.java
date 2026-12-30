package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatScrimPopupContainerLayout;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.PopupSwipeBackLayout;
import org.telegram.ui.Components.ReactionsContainerLayout;

public final class qn3 {
    public float A;
    public int C;
    public int D;
    public int E;
    public int F;
    public tz1 c;
    public ViewGroup d;
    public View e;
    public View f;
    public View[] g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public ValueAnimator q;
    public gy5 r;
    public boolean s;
    public Paint t;
    public float u;
    public float v;
    public Paint w;
    public float z;
    public final rz1 a = new rz1();
    public final pn3 b = new pn3();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final int[] B = new int[2];

    public static boolean g(View view, float f, float f2) {
        if (view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
            float y = view.getY();
            if (y < f2 && y + view.getHeight() > f) {
                return true;
            }
        }
        return false;
    }

    public static void p(RectF rectF, ChatMessageCell chatMessageCell, float f, float f2, boolean z) {
        float x = chatMessageCell.getX() + f + chatMessageCell.getBackgroundDrawableLeft();
        float x2 = chatMessageCell.getX() + f + chatMessageCell.getBackgroundDrawableRight();
        float y = chatMessageCell.getY() + f2;
        float height = chatMessageCell.getHeight() + y;
        if (z) {
            rectF.union(x, y, x2, height);
        } else {
            rectF.set(x, y, x2, height);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ViewGroup viewGroup, View view, View view2, boolean z, int i, int i2, int i3, View[] viewArr) {
        boolean z2;
        float f;
        boolean z3;
        float f2;
        boolean z4;
        if (this.h) {
            o();
        }
        this.d = viewGroup;
        this.e = view;
        rj4.c();
        boolean z5 = rj4.f;
        boolean z6 = this.c != null;
        this.j = z6;
        if (viewGroup == null || view == null || !(z5 || z6)) {
            this.c = null;
            return;
        }
        this.f = view2;
        int length = viewArr.length;
        View[] viewArr2 = new View[length];
        int i4 = 0;
        for (View view3 : viewArr) {
            if (view3 != null && view3.getParent() == viewGroup) {
                int indexOfChild = viewGroup.indexOfChild(view3);
                int i5 = i4 + 1;
                while (i4 > 0) {
                    int i6 = i4 - 1;
                    if (viewGroup.indexOfChild(viewArr2[i6]) <= indexOfChild) {
                        break;
                    }
                    viewArr2[i4] = viewArr2[i6];
                    i4--;
                }
                viewArr2[i4] = view3;
                i4 = i5;
            }
        }
        if (i4 == 0) {
            viewArr2 = null;
        } else if (i4 != length) {
            viewArr2 = (View[]) Arrays.copyOf(viewArr2, i4);
        }
        this.g = viewArr2;
        int width = viewGroup.getWidth();
        pn3 pn3Var = this.b;
        pn3Var.b = width;
        pn3Var.c = viewGroup.getHeight();
        float y = this.e.getY();
        if (this.e.getClipBounds(this.y)) {
            this.z = this.y.top + y;
            this.A = y + this.y.bottom;
        } else {
            this.z = y;
            this.A = y + this.e.getHeight();
        }
        this.z = Math.max(0.0f, this.z);
        this.A = Math.min(pn3Var.c, this.A);
        if (this.j) {
            RectF rectF = pn3Var.a;
            float x = this.e.getX();
            float y2 = this.e.getY();
            rectF.setEmpty();
            if (view2 instanceof ChatActionCell) {
                ChatActionCell chatActionCell = (ChatActionCell) view2;
                float x2 = view2.getX() + x;
                float y3 = view2.getY() + y2;
                float width2 = ((view2.getWidth() + chatActionCell.sideMenuWidth) / 2.0f) + x2;
                float max = Math.max(1.0f, (x2 + chatActionCell.getBoundsRight()) - width2);
                rectF.set(width2 - max, y3, width2 + max, view2.getHeight() + y3);
                z2 = z5;
                f = 0.0f;
                f2 = 1.0f;
            } else {
                ChatMessageCell chatMessageCell = (ChatMessageCell) view2;
                MessageObject.GroupedMessages currentMessagesGroup = chatMessageCell.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    View view4 = this.e;
                    f2 = 1.0f;
                    if (view4 instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) view4;
                        int childCount = viewGroup2.getChildCount();
                        f = 0.0f;
                        int i7 = 0;
                        z4 = false;
                        while (true) {
                            z2 = z5;
                            if (i7 >= childCount) {
                                break;
                            }
                            View childAt = viewGroup2.getChildAt(i7);
                            int i8 = i7;
                            if (childAt instanceof ChatMessageCell) {
                                ChatMessageCell chatMessageCell2 = (ChatMessageCell) childAt;
                                if (chatMessageCell2.getCurrentMessagesGroup() == currentMessagesGroup) {
                                    p(rectF, chatMessageCell2, x, y2, z4);
                                    z4 = true;
                                }
                            }
                            i7 = i8 + 1;
                            z5 = z2;
                        }
                        if (!z4) {
                            p(rectF, chatMessageCell, x, y2, false);
                        }
                    }
                } else {
                    f2 = 1.0f;
                }
                z2 = z5;
                f = 0.0f;
                z4 = false;
                if (!z4) {
                }
            }
            if (rectF.width() <= f) {
                float x3 = view2.getX() + x;
                rectF.left = x3;
                rectF.right = x3 + Math.max(1, view2.getWidth());
            }
            if (rectF.height() <= f) {
                rectF.bottom = rectF.top + f2;
            }
        } else {
            z2 = z5;
            f = 0.0f;
        }
        byte b = !z2 ? (byte) 0 : (Build.VERSION.SDK_INT < 31 || SharedConfig.getDevicePerformanceClass() < 1) ? (byte) 2 : (byte) 1;
        rz1 rz1Var = this.a;
        qz1 qz1Var = rz1Var.d;
        if (qz1Var != null) {
            qz1Var.c();
        }
        Bitmap bitmap = rz1Var.e;
        if (bitmap != null) {
            bitmap.recycle();
            rz1Var.e = null;
        }
        rz1Var.a = b;
        rz1Var.b = z ? -1728053248 : 855640614;
        this.h = true;
        this.i = false;
        float f3 = f;
        this.l = f3;
        this.m = f3;
        this.n = f3;
        this.o = f3;
        this.p = f3;
        if (this.j) {
            this.C = i;
            this.D = i2;
            this.E = i3;
            tz1 tz1Var = this.c;
            int c = tz1Var.c() + tz1Var.e();
            Rect rect = tz1Var.e;
            j(i, i2, i3, Math.max(0, (c - rect.top) - rect.bottom));
            tz1 tz1Var2 = this.c;
            pn3 pn3Var2 = tz1Var2.a.b;
            PopupSwipeBackLayout swipeBack = tz1Var2.d.getSwipeBack();
            if (swipeBack != null) {
                swipeBack.setStickToRight(!pn3Var2.e);
            }
            ReactionsContainerLayout reactionsContainerLayout = tz1Var2.c;
            if (reactionsContainerLayout != null) {
                reactionsContainerLayout.setMirrorX(!pn3Var2.e);
            }
            z3 = false;
            tz1Var2.J = false;
            tz1Var2.K = false;
            tz1Var2.H = 0;
            tz1Var2.a(0.0f);
        } else {
            z3 = false;
        }
        if (rz1Var.a == 2) {
            this.k = true;
            try {
                rz1Var.a(viewGroup);
            } finally {
                this.k = z3;
            }
        }
        view.invalidate();
        viewGroup.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.q = ofFloat;
        ofFloat.addUpdateListener(new xm2(this, (byte) 7));
        this.q.setDuration(200L);
        this.q.setInterpolator(CubicBezierInterpolator.EASE_BOTH);
        this.q.start();
        if (!this.j || pn3Var.d == 0.0f) {
            return;
        }
        n(0.0f);
    }

    public final Canvas b(Canvas canvas, int i, int i2) {
        Canvas canvas2;
        if (this.h && !this.k) {
            rz1 rz1Var = this.a;
            if (rz1Var.a != 1 || i <= 0 || i2 <= 0 || !canvas.isHardwareAccelerated() || Build.VERSION.SDK_INT < 31) {
                canvas2 = null;
            } else {
                qz1 qz1Var = rz1Var.d;
                if (qz1Var == null) {
                    qz1Var = new qz1();
                    rz1Var.d = qz1Var;
                }
                canvas2 = qz1Var.a(i, i2);
            }
            if (canvas2 != null) {
                return canvas2;
            }
        }
        return canvas;
    }

    public final int c(Canvas canvas, float f, int i, int i2) {
        Canvas canvas2;
        int saveLayerAlpha;
        if (!this.h) {
            return -1;
        }
        boolean z = this.j && this.b.g;
        this.s = z;
        float f2 = this.g != null ? 1.0f - this.l : 0.0f;
        this.v = f2;
        if (f < 1.0f || z || f2 > 0.0f) {
            canvas2 = canvas;
            saveLayerAlpha = canvas2.saveLayerAlpha(0.0f, 0.0f, i, i2, (int) (Utilities.clamp(f, 1.0f, 0.0f) * 255.0f), 31);
        } else {
            saveLayerAlpha = canvas.save();
            canvas2 = canvas;
        }
        canvas2.save();
        float f3 = this.n + this.o;
        if (f3 != 0.0f) {
            canvas2.translate(0.0f, f3);
        }
        return saveLayerAlpha;
    }

    public final boolean d() {
        return this.h && !this.i && this.j && this.b.i > 0.0f;
    }

    public final float e(float f) {
        return !this.h ? f : AndroidUtilities.lerp(this.A, this.b.c, this.m) - (this.n + this.o);
    }

    public final float f(float f) {
        return !this.h ? f : AndroidUtilities.lerp(this.z, 0.0f, this.m) - (this.n + this.o);
    }

    public final void h(Canvas canvas, int i, int i2) {
        Canvas canvas2;
        int i3;
        int i4;
        if (!this.h || this.k) {
            return;
        }
        float f = this.l;
        rz1 rz1Var = this.a;
        Paint paint = rz1Var.c;
        qz1 qz1Var = rz1Var.d;
        if (qz1Var == null || !qz1Var.c) {
            canvas2 = canvas;
            i3 = i;
            i4 = i2;
            if (rz1Var.a == 2 && rz1Var.e != null && f > 0.0f) {
                rz1Var.f.setAlpha((int) (255.0f * f));
                canvas2.save();
                canvas2.scale(i3 / rz1Var.e.getWidth(), i4 / rz1Var.e.getHeight());
                canvas2.drawBitmap(rz1Var.e, 0.0f, 0.0f, rz1Var.f);
                canvas2.restore();
            }
        } else {
            canvas2 = canvas;
            i3 = i;
            i4 = i2;
            qz1Var.b(canvas2, f, AndroidUtilities.dpf2(24.0f), i3, i4);
        }
        int i5 = rz1Var.b;
        int i6 = (int) (((i5 >>> 24) & 255) * f);
        if (i6 > 0) {
            paint.setColor((i5 & 16777215) | (i6 << 24));
            canvas2.drawRect(0.0f, 0.0f, i3, i4, paint);
        }
    }

    public final void i(Canvas canvas, int i, on3 on3Var) {
        if (i < 0) {
            return;
        }
        canvas.restoreToCount(i + 1);
        boolean z = this.s;
        pn3 pn3Var = this.b;
        if (z && pn3Var.h > 0.0f && this.l > 0.0f) {
            if (this.t == null) {
                Paint paint = new Paint();
                this.t = paint;
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            float f = this.u;
            float f2 = pn3Var.h;
            if (f != f2) {
                this.u = f2;
                this.t.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.u, -16777216, 0, Shader.TileMode.CLAMP));
            }
            this.t.setAlpha((int) (this.l * 255.0f));
            canvas.drawRect(0.0f, 0.0f, pn3Var.b, pn3Var.h, this.t);
        }
        if (this.v > 0.0f && on3Var != null) {
            View[] viewArr = this.g;
            float y = this.e.getY();
            ChatMessageCell chatMessageCell = (ChatMessageCell) this.f;
            float y2 = chatMessageCell.getY() + y;
            float f3 = pn3Var.b;
            float y3 = chatMessageCell.getY() + y + chatMessageCell.getHeight();
            RectF rectF = this.x;
            rectF.set(0.0f, y2, f3, y3);
            MessageObject.GroupedMessages currentMessagesGroup = chatMessageCell instanceof ChatMessageCell ? chatMessageCell.getCurrentMessagesGroup() : null;
            if (currentMessagesGroup != null) {
                View view = this.e;
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if ((childAt instanceof ChatMessageCell) && ((ChatMessageCell) childAt).getCurrentMessagesGroup() == currentMessagesGroup) {
                            float y4 = childAt.getY() + y;
                            rectF.top = Math.min(rectF.top, y4);
                            rectF.bottom = Math.max(rectF.bottom, y4 + childAt.getHeight());
                        }
                    }
                }
            }
            float f4 = this.n + this.o;
            float max = Math.max(0.0f, rectF.top + f4);
            float min = Math.min(pn3Var.c, rectF.bottom + f4);
            if (min > max) {
                int length = viewArr.length;
                int i3 = 0;
                while (i3 < length) {
                    if (g(viewArr[i3], max, min)) {
                        if (this.w == null) {
                            Paint paint2 = new Paint();
                            this.w = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
                        }
                        this.w.setAlpha((int) (this.v * 255.0f));
                        int saveLayer = canvas.saveLayer(0.0f, max, pn3Var.b, min, this.w);
                        float f5 = min;
                        float f6 = max;
                        for (View view2 : viewArr) {
                            if (g(view2, f6, f5)) {
                                ChatActivity.ChatActivityFragmentView.D((ChatActivity.ChatActivityFragmentView) ((d10) on3Var).b, canvas, view2);
                            }
                        }
                        canvas.restoreToCount(saveLayer);
                        canvas.restoreToCount(i);
                    }
                    i3++;
                    max = max;
                    min = min;
                }
            }
        }
        canvas.restoreToCount(i);
    }

    public final void j(int i, int i2, int i3, int i4) {
        float f;
        pn3 pn3Var = this.b;
        RectF rectF = pn3Var.a;
        this.F = i4;
        pn3Var.b = this.d.getWidth();
        pn3Var.c = this.d.getHeight();
        ViewGroup viewGroup = this.d;
        int[] iArr = this.B;
        viewGroup.getLocationOnScreen(iArr);
        boolean z = true;
        float max = Math.max(0, i - iArr[1]);
        float dp = AndroidUtilities.dp(8.0f) + max;
        float dp2 = (pn3Var.c - i2) - AndroidUtilities.dp(10.0f);
        float min = Math.min(dp2, (pn3Var.c - i3) - AndroidUtilities.dp(8.0f));
        ReactionsContainerLayout reactionsContainerLayout = this.c.c;
        float max2 = (reactionsContainerLayout == null || reactionsContainerLayout.getVisibility() == 8) ? 0 : Math.max(0, (reactionsContainerLayout.getMeasuredHeight() - reactionsContainerLayout.getPaddingTop()) - reactionsContainerLayout.getPaddingBottom());
        float dp3 = AndroidUtilities.dp(8.0f);
        float f2 = dp + (max2 > 0.0f ? max2 + dp3 : 0.0f);
        pn3Var.m = dp3;
        pn3Var.n = f2 - dp3;
        float dp4 = AndroidUtilities.dp(8.0f);
        float height = rectF.height();
        float f3 = i4;
        float min2 = Math.min(min, (dp2 - f3) - dp4) - height;
        if (min2 >= f2) {
            pn3Var.g = false;
            f = Utilities.clamp(rectF.top, min2, f2);
            pn3Var.j = height + f + dp4;
            pn3Var.k = dp2;
            pn3Var.l = f - dp3;
            pn3Var.i = 0.0f;
        } else {
            pn3Var.g = true;
            float min3 = min - Math.min(f3, Math.max(AndroidUtilities.dp(160.0f), (min - f2) * 0.75f));
            float f4 = (min3 - dp4) - height;
            pn3Var.j = min3;
            pn3Var.k = min;
            pn3Var.l = Math.max(f4, f2) - dp3;
            pn3Var.i = Math.max(0.0f, f2 - f4);
            f = f4;
        }
        pn3Var.h = max + AndroidUtilities.dp(12.0f);
        pn3Var.d = f - rectF.top;
        pn3Var.o = dp4;
        ChatMessageCell chatMessageCell = (ChatMessageCell) this.f;
        MessageObject messageObject = chatMessageCell != null ? chatMessageCell.getMessageObject() : null;
        boolean z2 = this.f instanceof ChatActionCell;
        pn3Var.f = z2;
        if (!z2 && (messageObject == null ? rectF.centerX() >= pn3Var.b / 2.0f : messageObject.isOutOwner())) {
            z = false;
        }
        pn3Var.e = z;
    }

    public final void k() {
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
        tz1 tz1Var = this.c;
        if (tz1Var != null) {
            boolean z = this.i;
            float f = this.n;
            pn3 pn3Var = this.b;
            float f2 = z ? this.p + f : f - pn3Var.d;
            float max = z ? 0.0f : (Math.max((pn3Var.a.top + f) - pn3Var.m, pn3Var.n) - pn3Var.l) - f2;
            tz1Var.b.setTranslationY(f2);
            ReactionsContainerLayout reactionsContainerLayout = tz1Var.c;
            if (reactionsContainerLayout == null || reactionsContainerLayout.getTranslationY() == max) {
                return;
            }
            reactionsContainerLayout.setTranslationY(max);
        }
    }

    public final void l(float f) {
        if (d()) {
            float clamp = Utilities.clamp(f, this.b.i, 0.0f);
            if (clamp != this.o) {
                this.o = clamp;
                ViewGroup viewGroup = this.d;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
                tz1 tz1Var = this.c;
                if (tz1Var != null) {
                    tz1Var.g(this.o);
                }
            }
        }
    }

    public final void m(ActionBarPopupWindow actionBarPopupWindow) {
        if (this.c == null || actionBarPopupWindow == null) {
            return;
        }
        actionBarPopupWindow.setAnimationStyle(0);
        actionBarPopupWindow.setClippingEnabled(false);
        if (Build.VERSION.SDK_INT >= 29) {
            actionBarPopupWindow.setIsLaidOutInScreen(true);
        } else {
            actionBarPopupWindow.setLayoutInScreen(true);
        }
    }

    public final void n(float f) {
        gy5 gy5Var = new gy5(new sy1(f));
        this.r = gy5Var;
        hy5 hy5Var = new hy5(this.b.d);
        hy5Var.b(450.0f);
        hy5Var.a(0.78f);
        gy5Var.u = hy5Var;
        this.r.e(0.5f);
        this.r.b(new wn(this, (byte) 8));
        this.r.a(new u40(this, (byte) 8));
        this.r.h();
    }

    public final void o() {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.q.cancel();
            this.q = null;
        }
        gy5 gy5Var = this.r;
        if (gy5Var != null) {
            gy5Var.c();
            this.r = null;
        }
        tz1 tz1Var = this.c;
        if (tz1Var != null) {
            tz1Var.h();
        }
        boolean z = this.h;
        this.h = false;
        this.i = false;
        this.k = false;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.f = null;
        this.g = null;
        rz1 rz1Var = this.a;
        qz1 qz1Var = rz1Var.d;
        if (qz1Var != null) {
            qz1Var.c();
        }
        Bitmap bitmap = rz1Var.e;
        if (bitmap != null) {
            bitmap.recycle();
            rz1Var.e = null;
        }
        if (z) {
            View view = this.e;
            if (view != null) {
                view.invalidate();
            }
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    public final ViewGroup q(View view, ChatScrimPopupContainerLayout chatScrimPopupContainerLayout, ReactionsContainerLayout reactionsContainerLayout, ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout, ActionBarMenuSubItem[] actionBarMenuSubItemArr, Rect rect, boolean z, rg0 rg0Var) {
        o();
        this.c = null;
        if (z) {
            rj4.c();
            if (rj4.e && (((view instanceof ChatMessageCell) || (view instanceof ChatActionCell)) && chatScrimPopupContainerLayout.getParent() == null && actionBarPopupWindowLayout.getParent() == chatScrimPopupContainerLayout)) {
                tz1 tz1Var = new tz1(chatScrimPopupContainerLayout.getContext(), this, chatScrimPopupContainerLayout, (reactionsContainerLayout == null || reactionsContainerLayout.getParent() != chatScrimPopupContainerLayout) ? null : reactionsContainerLayout, actionBarPopupWindowLayout, actionBarMenuSubItemArr, rect, rg0Var);
                this.c = tz1Var;
                return tz1Var;
            }
        }
        return chatScrimPopupContainerLayout;
    }
}
