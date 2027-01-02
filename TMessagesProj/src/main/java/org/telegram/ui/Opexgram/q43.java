package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.blur3.BlurredBackgroundDrawableViewFactory;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundColorProvider;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;

public final class q43 {
    public static final Paint Z = new Paint(1);
    public static String a0;
    public static boolean b0;
    public float A;
    public float B;
    public float C;
    public float D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public long J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean O;
    public int P;
    public android.view.ViewTreeObserver.OnPreDrawListener Q;
    public boolean R;
    public t43 S;
    public t43 T;
    public t43 U;
    public t43 V;
    public t43 W;
    public t43 X;
    public final ChatActivityEnterView a;
    public int h;
    public boolean i;
    public boolean s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public final Paint b = new Paint(1);
    private final Path c = new Path();
    public final float[] d = new float[8];
    public final RectF e = new RectF();
    public final RectF[] f = new RectF[4];
    public final float[] g = new float[4];
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    public final g53 m = new g53(380.0f, 0.8f, 0.4f);
    public final g53 n = new g53(380.0f, 0.8f, 0.4f);
    public final g53 o = new g53(1600.0f, 1.0f, 0.004f);
    public final g53 p = new g53(380.0f, 0.8f, 0.002f);
    public final g53 q = new g53(1600.0f, 1.0f, 0.004f);
    public final g53 r = new g53(380.0f, 0.8f, 0.4f);
    public final RectF y = new RectF();
    public final RectF z = new RectF();
    public final RectF I = new RectF();
    public final t43[] Y = new t43[4];

    public q43(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
        int i = 0;
        while (true) {
            RectF[] rectFArr = this.f;
            if (i >= rectFArr.length) {
                return;
            }
            rectFArr[i] = new RectF();
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.graphics.drawable.Drawable, org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable] */
    public static void a(BlurredBackgroundDrawableViewFactory blurredBackgroundDrawableViewFactory, BlurredBackgroundColorProvider blurredBackgroundColorProvider, View view, Theme.ResourcesProvider resourcesProvider) {
        xe4.d();
        if (!xe4.c || blurredBackgroundDrawableViewFactory == null || blurredBackgroundColorProvider == null || view == null) {
            return;
        }
        ArrayList arrayList = t43.h;
        BlurredBackgroundDrawable create = blurredBackgroundDrawableViewFactory.create(view, new s43(blurredBackgroundColorProvider, resourcesProvider));
        t43.d(create);
        create.setPadding(AndroidUtilities.dp(2.0f));
        create.setRadius(AndroidUtilities.dp(20.0f));
        view.setBackground(create);
    }

    public static boolean b(View view, View view2, RectF rectF) {
        if (view == null || view.getVisibility() != 0 || view.getAlpha() <= 0.01f || Math.abs(view.getScaleX()) <= 0.01f || Math.abs(view.getScaleY()) <= 0.01f || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return false;
        }
        float f = 0.0f;
        View view3 = view;
        float f2 = 0.0f;
        while (view3 != null && view3 != view2) {
            f += view3.getX();
            f2 += view3.getY();
            Object parent = view3.getParent();
            view3 = parent instanceof View ? (View) parent : null;
        }
        if (view3 != view2) {
            return false;
        }
        rectF.set(f, f2, view.getWidth() + f, view.getHeight() + f2);
        return true;
    }

    public static float e(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) / 2.0f;
    }

    public static boolean f(RectF rectF, float f, float f2, float f3, float f4) {
        if (rectF.left == f && rectF.top == f2 && rectF.right == f3 && rectF.bottom == f4) {
            return false;
        }
        rectF.set(f, f2, f3, f4);
        return true;
    }

    public static int g(Theme.ResourcesProvider resourcesProvider) {
        int color = Theme.getColor(Theme.key_chat_messagePanelBackground, resourcesProvider);
        int color2 = Theme.getColor(Theme.key_glass_defaultIcon, resourcesProvider);
        xe4.d();
        return cw0.f((xe4.g / 100.0f) * 0.25f, color, cw0.o(color2, 255));
    }

    public static int h() {
        if (xe4.a()) {
            return AndroidUtilities.dp(8.0f);
        }
        return 0;
    }

    public final boolean c() {
        float f;
        float dpf2;
        boolean z;
        float f2;
        float f3;
        boolean z2;
        float f4;
        float dpf22;
        boolean z3;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        View view;
        boolean f11;
        float f12;
        boolean z4;
        boolean f13;
        float f14;
        boolean z5;
        float f15;
        float f16;
        float f17;
        float f18;
        boolean z6;
        boolean z7;
        float f19;
        boolean z8;
        boolean z9;
        int i;
        ChatActivityEnterView chatActivityEnterView = this.a;
        FrameLayout frameLayout = chatActivityEnterView.messageEditTextContainer;
        if (!chatActivityEnterView.isStories && frameLayout != null) {
            RectF rectF = this.e;
            if (b(frameLayout, chatActivityEnterView, rectF) && rectF.width() >= AndroidUtilities.dpf2(80.0f)) {
                float dpf23 = AndroidUtilities.dpf2(2.0f);
                float dpf24 = AndroidUtilities.dpf2(3.0f);
                float dpf25 = AndroidUtilities.dpf2(40.0f);
                float animatedFieldHeight = chatActivityEnterView.getAnimatedFieldHeight();
                float f20 = animatedFieldHeight > 0.0f ? rectF.bottom - animatedFieldHeight : rectF.top;
                float f21 = rectF.bottom - dpf23;
                float f22 = f20 + dpf23;
                float f23 = f21 - dpf25;
                View emojiButton = chatActivityEnterView.getEmojiButton();
                RectF rectF2 = this.k;
                boolean b = b(emojiButton, chatActivityEnterView, rectF2);
                if (b) {
                    f = rectF2.left + dpf23;
                    dpf2 = rectF2.right - dpf23;
                } else {
                    f = rectF.left + dpf23;
                    dpf2 = AndroidUtilities.dpf2(40.0f) + f;
                }
                boolean a = xe4.a();
                RectF rectF3 = this.j;
                float f24 = rectF3.left;
                float f25 = rectF3.right;
                boolean isEmpty = rectF3.isEmpty();
                if (a) {
                    rectF3.setEmpty();
                    this.i = false;
                    f2 = f21;
                    f3 = f22;
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < frameLayout.getChildCount()) {
                        View childAt = frameLayout.getChildAt(i2);
                        FrameLayout frameLayout2 = frameLayout;
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        int i4 = i2;
                        if ((layoutParams instanceof FrameLayout.LayoutParams) && (i = ((FrameLayout.LayoutParams) layoutParams).gravity) > 0 && (Gravity.getAbsoluteGravity(i, 0) & 7) == 5 && b(childAt, chatActivityEnterView, rectF2) && rectF2.width() >= AndroidUtilities.dpf2(8.0f)) {
                            if (rectF3.isEmpty()) {
                                rectF3.set(rectF2);
                            } else {
                                rectF3.union(rectF2);
                            }
                            RectF[] rectFArr = this.f;
                            if (i3 < rectFArr.length) {
                                rectF2.inset(dpf23, dpf23);
                                z8 = isEmpty;
                                z9 = b;
                                this.i |= f(rectFArr[i3], rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
                                float alpha = childAt.getAlpha();
                                boolean z10 = this.i;
                                float[] fArr = this.g;
                                this.i = z10 | (fArr[i3] != alpha);
                                fArr[i3] = alpha;
                                i3++;
                                i2 = i4 + 1;
                                frameLayout = frameLayout2;
                                isEmpty = z8;
                                b = z9;
                            }
                        }
                        z8 = isEmpty;
                        z9 = b;
                        i2 = i4 + 1;
                        frameLayout = frameLayout2;
                        isEmpty = z8;
                        b = z9;
                    }
                    z = isEmpty;
                    z2 = b;
                    this.i |= i3 != this.h;
                    this.h = i3;
                    if (b(chatActivityEnterView.getAudioVideoButtonContainer(), chatActivityEnterView, rectF2)) {
                        if (rectF3.isEmpty()) {
                            rectF3.set(rectF2);
                        } else {
                            rectF3.union(rectF2);
                        }
                    }
                    if (!rectF3.isEmpty()) {
                        rectF3.inset(dpf23, dpf23);
                    }
                } else {
                    z = isEmpty;
                    f2 = f21;
                    f3 = f22;
                    z2 = b;
                    rectF3.setEmpty();
                    this.i = this.h != 0;
                    this.h = 0;
                }
                View recordSlideText = chatActivityEnterView.getRecordSlideText();
                boolean z11 = chatActivityEnterView.isRecordingAudioVideo() || (recordSlideText != null && recordSlideText.isShown() && recordSlideText.getAlpha() > 0.5f);
                boolean isRecordLocked = chatActivityEnterView.isRecordingAudioVideo() ? chatActivityEnterView.isRecordLocked() : z11 && this.G;
                boolean z12 = (a || z11 || !b(chatActivityEnterView.getSlowModeButton(), chatActivityEnterView, rectF2)) ? false : true;
                float width = chatActivityEnterView.getWidth() - AndroidUtilities.dpf2(42.0f);
                if (a && !rectF3.isEmpty()) {
                    width = Math.min(width, rectF3.left);
                }
                if (z11) {
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.getRecordCircle();
                    if (recordCircle == null || recordCircle.getVisibility() != 0) {
                        f4 = 42.0f;
                        f19 = Float.MAX_VALUE;
                    } else {
                        f4 = 42.0f;
                        f19 = (chatActivityEnterView.getWidth() - AndroidUtilities.dpf2(26.0f)) - recordCircle.getBaseRadius();
                    }
                    width = Math.min(width, f19);
                } else {
                    f4 = 42.0f;
                }
                float f26 = (a && z2) ? dpf2 + dpf24 : rectF.left + dpf23;
                if (z12) {
                    width = chatActivityEnterView.getWidth();
                    dpf22 = AndroidUtilities.dpf2(2.0f);
                } else {
                    dpf22 = a ? dpf24 : AndroidUtilities.dpf2(6.0f);
                }
                float max = Math.max(AndroidUtilities.dpf2(40.0f) + f26, width - dpf22);
                View aiButton = chatActivityEnterView.getAiButton();
                View richButton = chatActivityEnterView.getRichButton();
                boolean b2 = b(aiButton, chatActivityEnterView, rectF2);
                boolean b3 = b(richButton, chatActivityEnterView, rectF2);
                float f27 = ((f2 - f3) - dpf24) / 2.0f;
                boolean z13 = (b2 || b3) && f27 >= AndroidUtilities.dpf2(36.0f);
                if (z13) {
                    z3 = z12;
                    f5 = Math.min(f3 + dpf25, f3 + f27);
                    f23 = Math.max(f23, f5 + dpf24);
                    f6 = (f23 - dpf24) - f5;
                } else {
                    z3 = z12;
                    f5 = 0.0f;
                    f6 = 0.0f;
                }
                if (z13 && b2) {
                    f7 = f5;
                    f8 = aiButton.getAlpha();
                } else {
                    f7 = f5;
                    f8 = 0.0f;
                }
                RectF rectF4 = this.y;
                if (f8 > 0.01f) {
                    view = richButton;
                    f9 = f8;
                    f10 = max;
                    float max2 = Math.max(0.0f, Math.min(aiButton.getTranslationY(), Math.max(0.0f, f6)));
                    f11 = f(rectF4, f, f3 + max2, dpf2, f7 + max2);
                } else {
                    f9 = f8;
                    f10 = max;
                    view = richButton;
                    f11 = f(rectF4, 0.0f, 0.0f, 0.0f, 0.0f);
                }
                float alpha2 = (z13 && b3) ? view.getAlpha() : 0.0f;
                RectF rectF5 = this.z;
                if (alpha2 > 0.01f) {
                    z4 = f11;
                    float max3 = Math.max(0.0f, Math.min(view.getTranslationY(), Math.max(0.0f, f6)));
                    f12 = alpha2;
                    f13 = f(rectF5, chatActivityEnterView.getWidth() - AndroidUtilities.dpf2(f4), f3 + max3, chatActivityEnterView.getWidth() - AndroidUtilities.dpf2(2.0f), f7 + max3);
                } else {
                    f12 = alpha2;
                    z4 = f11;
                    f13 = f(rectF5, 0.0f, 0.0f, 0.0f, 0.0f);
                }
                boolean z14 = z4 | f13;
                RectF rectF6 = this.I;
                float f28 = rectF6.left;
                float f29 = rectF6.top;
                float f30 = rectF6.right;
                float f31 = rectF6.bottom;
                boolean b4 = b(chatActivityEnterView.getTopPanelView(), chatActivityEnterView, rectF2);
                float width2 = chatActivityEnterView.getWidth() - AndroidUtilities.dpf2(2.0f);
                if (a || z3) {
                    f14 = width2;
                    z5 = z14;
                    f15 = f14;
                } else {
                    f14 = width2;
                    z5 = z14;
                    f15 = Math.max(AndroidUtilities.dpf2(40.0f) + f26, f14 - AndroidUtilities.dpf2(46.0f));
                }
                if (a) {
                    f16 = dpf2;
                    f17 = f29;
                    f18 = f30;
                } else {
                    int round = Math.round(f14 - f15);
                    View topPanelView = chatActivityEnterView.getTopPanelView();
                    f17 = f29;
                    if (topPanelView == null) {
                        f18 = f30;
                    } else {
                        if (!this.O) {
                            this.P = topPanelView.getPaddingRight();
                            this.O = true;
                        }
                        int i5 = this.P + round;
                        f18 = f30;
                        if (topPanelView.getPaddingRight() != i5) {
                            f16 = dpf2;
                            AndroidUtilities.runOnUIThread(new p43(topPanelView, i5, (byte) 1));
                        }
                    }
                    f16 = dpf2;
                }
                if (b4) {
                    rectF6.set(f26, rectF2.top + dpf23, f15, Math.min(rectF2.bottom, f20) - dpf23);
                    if (rectF6.bottom <= rectF6.top || rectF6.right <= rectF6.left) {
                        rectF6.setEmpty();
                    }
                } else {
                    rectF6.setEmpty();
                }
                if (this.s && f3 == this.t && f2 == this.u && f23 == this.v && f == this.w && f16 == this.x) {
                    z6 = z2;
                    if (z6 == this.E && f26 == this.C && f10 == this.D && z11 == this.F && isRecordLocked == this.G && z == rectF3.isEmpty() && f24 == rectF3.left && f25 == rectF3.right && b4 == this.H && f28 == rectF6.left && f17 == rectF6.top && f18 == rectF6.right && f31 == rectF6.bottom && !z5 && !this.i && f9 == this.A && f12 == this.B) {
                        z7 = false;
                        this.s = true;
                        this.t = f3;
                        this.u = f2;
                        this.v = f23;
                        this.w = f;
                        this.x = f16;
                        this.E = z6;
                        this.C = f26;
                        this.D = f10;
                        this.F = z11;
                        this.G = isRecordLocked;
                        this.H = (b4 || rectF6.isEmpty()) ? false : true;
                        this.A = f9;
                        this.B = f12;
                        return z7;
                    }
                } else {
                    z6 = z2;
                }
                z7 = true;
                this.s = true;
                this.t = f3;
                this.u = f2;
                this.v = f23;
                this.w = f;
                this.x = f16;
                this.E = z6;
                this.C = f26;
                this.D = f10;
                this.F = z11;
                this.G = isRecordLocked;
                this.H = (b4 || rectF6.isEmpty()) ? false : true;
                this.A = f9;
                this.B = f12;
                return z7;
            }
        }
        boolean z15 = this.s;
        this.s = false;
        return z15;
    }

    public final void d(Canvas canvas, t43 t43Var, RectF rectF, float f, float f2, float f3, float f4, int i, float f5) {
        if (t43Var != null) {
            t43Var.c(canvas, rectF, f, f2, f3, f4, f5);
            return;
        }
        float[] fArr = this.d;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        this.c.rewind();
        this.c.addRoundRect(rectF, fArr, Path.Direction.CW);
        Paint paint = this.b;
        paint.setColor(i);
        paint.setAlpha((int) (Math.min(1.0f, Math.max(0.0f, f5)) * Color.alpha(i)));
        canvas.drawPath(this.c, paint);
    }
}
