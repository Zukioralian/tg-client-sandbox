package org.telegram.ui.Opexgram;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.blur3.BlurredBackgroundDrawableViewFactory;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundColorProvider;

/** Port of q43.java: the Opexgram chat box renderer around ChatActivityEnterView. */
public final class OpexgramChatBoxRenderer {

    public static final Paint Z = new Paint(Paint.ANTI_ALIAS_FLAG);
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
    public ViewTreeObserver.OnPreDrawListener Q;
    public boolean R;
    public OpexgramGlassSurface S;
    public OpexgramGlassSurface T;
    public OpexgramGlassSurface U;
    public OpexgramGlassSurface V;
    public OpexgramGlassSurface W;
    public OpexgramGlassSurface X;
    public final OpexgramGlassSurface[] Y = new OpexgramGlassSurface[4];
    public final ChatActivityEnterView a;
    public int h;
    public boolean i;
    public boolean s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public final Paint b = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path c = new Path();
    public final float[] d = new float[8];
    public final RectF e = new RectF();
    public final RectF[] f = new RectF[4];
    public final float[] g = new float[4];
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    public final OpexgramSpring m = new OpexgramSpring(380.0f, 0.8f, 0.4f);
    public final OpexgramSpring n = new OpexgramSpring(380.0f, 0.8f, 0.4f);
    public final OpexgramSpring o = new OpexgramSpring(1600.0f, 1.0f, 0.004f);
    public final OpexgramSpring p = new OpexgramSpring(380.0f, 0.8f, 0.002f);
    public final OpexgramSpring q = new OpexgramSpring(1600.0f, 1.0f, 0.004f);
    public final OpexgramSpring r = new OpexgramSpring(380.0f, 0.8f, 0.4f);
    public final RectF y = new RectF();
    public final RectF z = new RectF();
    public final RectF I = new RectF();

    public OpexgramChatBoxRenderer(ChatActivityEnterView owner) {
        this.a = owner;
        for (int i = 0; i < f.length; i++) {
            f[i] = new RectF();
        }
    }

    /** Port of q43.a(factory, provider, view, resourcesProvider). */
    public static void a(BlurredBackgroundDrawableViewFactory factory, BlurredBackgroundColorProvider provider, View view, Theme.ResourcesProvider resourcesProvider) {
        if (!OpexgramChatBox.isEnabled() || factory == null || provider == null || view == null) {
            return;
        }
        BlurredBackgroundDrawable drawable = factory.create(view, new OpexgramGlassColorProvider(provider, resourcesProvider));
        OpexgramGlassSurface.register(drawable);
        drawable.setPadding(AndroidUtilities.dp(2.0f));
        drawable.setRadius(AndroidUtilities.dp(20.0f));
        view.setBackground(drawable);
    }

    /** Port of q43.b(view, root, rectF). */
    public static boolean b(View view, View root, RectF rectF) {
        if (view == null || view.getVisibility() != View.VISIBLE || view.getAlpha() <= 0.01f
                || Math.abs(view.getScaleX()) <= 0.01f || Math.abs(view.getScaleY()) <= 0.01f
                || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return false;
        }
        float f = 0.0f;
        float f2 = 0.0f;
        View view3 = view;
        while (view3 != null && view3 != root) {
            f += view3.getX();
            f2 += view3.getY();
            Object parent = view3.getParent();
            view3 = parent instanceof View ? (View) parent : null;
        }
        if (view3 != root) {
            return false;
        }
        rectF.set(f, f2, f + view.getWidth(), f2 + view.getHeight());
        return true;
    }

    /** Port of q43.e(rectF). */
    public static float e(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) / 2.0f;
    }

    /** Port of q43.f(rectF, left, top, right, bottom). */
    public static boolean f(RectF rectF, float left, float top, float right, float bottom) {
        if (rectF.left == left && rectF.top == top && rectF.right == right && rectF.bottom == bottom) {
            return false;
        }
        rectF.set(left, top, right, bottom);
        return true;
    }

    /** Port of q43.g(resourcesProvider). */
    public static int g(Theme.ResourcesProvider resourcesProvider) {
        int color = Theme.getColor(Theme.key_chat_messagePanelBackground, resourcesProvider);
        int color2 = Theme.getColor(Theme.key_glass_defaultIcon, resourcesProvider);
        float factor = (OpexgramChatBox.getContrast() / 100.0f) * 0.25f;
        return OpexgramGlassColorProvider.blendARGB(factor, color, OpexgramGlassColorProvider.setAlpha(color2, 255));
    }

    /** Port of q43.h(). */
    public static int h() {
        return OpexgramChatBox.isProminent() ? AndroidUtilities.dp(8.0f) : 0;
    }

    /** Port of q43.c(): computes chat box geometry. */
    public final boolean c() {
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
                boolean hasEmoji = b(emojiButton, chatActivityEnterView, rectF2);
                float mainLeft;
                float mainBaseRight;
                if (hasEmoji) {
                    mainLeft = rectF2.left + dpf23;
                    mainBaseRight = rectF2.right - dpf23;
                } else {
                    mainLeft = rectF.left + dpf23;
                    mainBaseRight = AndroidUtilities.dpf2(40.0f) + mainLeft;
                }
                boolean prominent = OpexgramChatBox.isProminent();
                RectF sideRect = this.j;
                float oldSideLeft = sideRect.left;
                float oldSideRight = sideRect.right;
                boolean sideEmpty = sideRect.isEmpty();
                float composerBottom;
                float mainTop;
                if (prominent) {
                    sideRect.setEmpty();
                    this.i = false;
                    composerBottom = f21;
                    mainTop = f22;
                    int count = 0;
                    for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
                        View childAt = frameLayout.getChildAt(i2);
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        if (layoutParams instanceof FrameLayout.LayoutParams) {
                            int gravity = ((FrameLayout.LayoutParams) layoutParams).gravity;
                            if (gravity > 0 && (Gravity.getAbsoluteGravity(gravity, 0) & 7) == Gravity.RIGHT
                                    && b(childAt, chatActivityEnterView, rectF2)
                                    && rectF2.width() >= AndroidUtilities.dpf2(8.0f)) {
                                if (sideRect.isEmpty()) {
                                    sideRect.set(rectF2);
                                } else {
                                    sideRect.union(rectF2);
                                }
                                RectF[] rectFArr = this.f;
                                if (count < rectFArr.length) {
                                    rectF2.inset(dpf23, dpf23);
                                    this.i |= f(rectFArr[count], rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
                                    float alpha = childAt.getAlpha();
                                    boolean z10 = this.i;
                                    float[] fArr = this.g;
                                    this.i = z10 | (fArr[count] != alpha);
                                    fArr[count] = alpha;
                                    count++;
                                }
                            }
                        }
                    }
                    this.i |= count != this.h;
                    this.h = count;
                    if (b(chatActivityEnterView.getAudioVideoButtonContainer(), chatActivityEnterView, rectF2)) {
                        if (sideRect.isEmpty()) {
                            sideRect.set(rectF2);
                        } else {
                            sideRect.union(rectF2);
                        }
                    }
                    if (!sideRect.isEmpty()) {
                        sideRect.inset(dpf23, dpf23);
                    }
                } else {
                    composerBottom = f21;
                    mainTop = f22;
                    sideRect.setEmpty();
                    this.i = this.h != 0;
                    this.h = 0;
                }
                View recordSlideText = chatActivityEnterView.getRecordSlideText();
                boolean recordingOrSlide = chatActivityEnterView.isRecordingAudioVideo()
                        || (recordSlideText != null && recordSlideText.isShown() && recordSlideText.getAlpha() > 0.5f);
                boolean recordLocked = chatActivityEnterView.isRecordingAudioVideo()
                        ? chatActivityEnterView.isRecordLocked()
                        : recordingOrSlide && this.G;
                boolean hasSlowMode = !(prominent || recordingOrSlide || !b(chatActivityEnterView.getSlowModeButton(), chatActivityEnterView, rectF2));
                float width = chatActivityEnterView.getWidth() - AndroidUtilities.dpf2(42.0f);
                if (prominent && !sideRect.isEmpty()) {
                    width = Math.min(width, sideRect.left);
                }
                if (recordingOrSlide) {
                    ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.getRecordCircle();
                    float recordRight;
                    if (recordCircle == null || recordCircle.getVisibility() != View.VISIBLE) {
                        recordRight = Float.MAX_VALUE;
                    } else {
                        recordRight = (chatActivityEnterView.getWidth() - AndroidUtilities.dpf2(26.0f)) - recordCircle.getBaseRadius();
                    }
                    width = Math.min(width, recordRight);
                }
                float mainLeftExtra = (prominent && hasEmoji) ? mainBaseRight + dpf24 : rectF.left + dpf23;
                float mainRight;
                if (hasSlowMode) {
                    width = chatActivityEnterView.getWidth();
                    mainRight = AndroidUtilities.dpf2(2.0f);
                } else {
                    mainRight = prominent ? dpf24 : AndroidUtilities.dpf2(6.0f);
                }
                float max = Math.max(AndroidUtilities.dpf2(40.0f) + mainLeftExtra, width - mainRight);
                View aiButton = chatActivityEnterView.getAiButton();
                View richButton = chatActivityEnterView.getRichButton();
                boolean hasAi = b(aiButton, chatActivityEnterView, rectF2);
                boolean hasRich = b(richButton, chatActivityEnterView, rectF2);
                float sideMid = ((composerBottom - mainTop) - dpf24) / 2.0f;
                boolean showSide = (hasAi || hasRich) && sideMid >= AndroidUtilities.dpf2(36.0f);
                float sideTop;
                float sideHeight;
                if (showSide) {
                    sideTop = Math.min(mainTop + dpf25, mainTop + sideMid);
                    f23 = Math.max(f23, sideTop + dpf24);
                    sideHeight = (f23 - dpf24) - sideTop;
                } else {
                    sideTop = 0.0f;
                    sideHeight = 0.0f;
                }
                float aiAlpha = (showSide && hasAi) ? aiButton.getAlpha() : 0.0f;
                RectF aiRect = this.y;
                boolean aiChanged;
                if (aiAlpha > 0.01f) {
                    float max2 = Math.max(0.0f, Math.min(aiButton.getTranslationY(), Math.max(0.0f, sideHeight)));
                    aiChanged = f(aiRect, mainLeft, mainTop + max2, mainBaseRight, sideTop + max2);
                } else {
                    aiChanged = f(aiRect, 0.0f, 0.0f, 0.0f, 0.0f);
                }
                float richAlpha = (showSide && hasRich) ? richButton.getAlpha() : 0.0f;
                RectF richRect = this.z;
                boolean richChanged;
                if (richAlpha > 0.01f) {
                    float max3 = Math.max(0.0f, Math.min(richButton.getTranslationY(), Math.max(0.0f, sideHeight)));
                    richChanged = f(richRect, chatActivityEnterView.getWidth() - AndroidUtilities.dpf2(42.0f), mainTop + max3,
                            chatActivityEnterView.getWidth() - AndroidUtilities.dpf2(2.0f), sideTop + max3);
                } else {
                    richChanged = f(richRect, 0.0f, 0.0f, 0.0f, 0.0f);
                }
                boolean sideChanged = aiChanged | richChanged;
                RectF topPanelRect = this.I;
                float oldTopLeft = topPanelRect.left;
                float oldTopTop = topPanelRect.top;
                float oldTopRight = topPanelRect.right;
                float oldTopBottom = topPanelRect.bottom;
                boolean hasTopPanel = b(chatActivityEnterView.getTopPanelView(), chatActivityEnterView, rectF2);
                float width2 = chatActivityEnterView.getWidth() - AndroidUtilities.dpf2(2.0f);
                float topPanelRight;
                if (prominent || hasSlowMode) {
                    topPanelRight = width2;
                } else {
                    topPanelRight = Math.max(AndroidUtilities.dpf2(40.0f) + mainLeftExtra, width2 - AndroidUtilities.dpf2(46.0f));
                }
                if (!prominent) {
                    int delta = Math.round(width2 - topPanelRight);
                    View topPanelView = chatActivityEnterView.getTopPanelView();
                    if (topPanelView != null) {
                        if (!this.O) {
                            this.P = topPanelView.getPaddingRight();
                            this.O = true;
                        }
                        int newPadding = this.P + delta;
                        if (topPanelView.getPaddingRight() != newPadding) {
                            final View target = topPanelView;
                            final int padding = newPadding;
                            AndroidUtilities.runOnUIThread(() -> target.setPadding(target.getPaddingLeft(), target.getPaddingTop(), padding, target.getPaddingBottom()));
                        }
                    }
                }
                if (hasTopPanel) {
                    topPanelRect.set(mainLeftExtra, rectF2.top + dpf23, topPanelRight, Math.min(rectF2.bottom, f20) - dpf23);
                    if (topPanelRect.bottom <= topPanelRect.top || topPanelRect.right <= topPanelRect.left) {
                        topPanelRect.setEmpty();
                    }
                } else {
                    topPanelRect.setEmpty();
                }
                float dp2 = mainBaseRight;
                if (this.s && mainTop == this.t && composerBottom == this.u && f23 == this.v && mainLeft == this.w && dp2 == this.x) {
                    if (hasEmoji == this.E && mainLeftExtra == this.C && max == this.D && recordingOrSlide == this.F
                            && recordLocked == this.G && sideEmpty == sideRect.isEmpty() && oldSideLeft == sideRect.left && oldSideRight == sideRect.right
                            && hasTopPanel == this.H && oldTopLeft == topPanelRect.left && oldTopTop == topPanelRect.top
                            && oldTopRight == topPanelRect.right && oldTopBottom == topPanelRect.bottom
                            && !sideChanged && !this.i && aiAlpha == this.A && richAlpha == this.B) {
                        this.s = true;
                        this.t = mainTop;
                        this.u = composerBottom;
                        this.v = f23;
                        this.w = mainLeft;
                        this.x = dp2;
                        this.E = hasEmoji;
                        this.C = mainLeftExtra;
                        this.D = max;
                        this.F = recordingOrSlide;
                        this.G = recordLocked;
                        this.H = hasTopPanel && !topPanelRect.isEmpty();
                        this.A = aiAlpha;
                        this.B = richAlpha;
                        return false;
                    }
                }
                this.s = true;
                this.t = mainTop;
                this.u = composerBottom;
                this.v = f23;
                this.w = mainLeft;
                this.x = dp2;
                this.E = hasEmoji;
                this.C = mainLeftExtra;
                this.D = max;
                this.F = recordingOrSlide;
                this.G = recordLocked;
                this.H = hasTopPanel && !topPanelRect.isEmpty();
                this.A = aiAlpha;
                this.B = richAlpha;
                return true;
            }
        }
        boolean z15 = this.s;
        this.s = false;
        return z15;
    }

    /** Port of q43.d(canvas, surface, rectF, r1, r2, r3, r4, color, alpha). */
    public final void d(Canvas canvas, OpexgramGlassSurface surface, RectF rectF, float f, float f2, float f3, float f4, int color, float f5) {
        if (surface != null) {
            surface.draw(canvas, rectF, f, f2, f3, f4, f5);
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
        paint.setColor(color);
        paint.setAlpha((int) (Math.min(1.0f, Math.max(0.0f, f5)) * Color.alpha(color)));
        canvas.drawPath(this.c, paint);
    }

    /** Port of the chat box drawing part of ChatActivityEnterView.onDraw. */
    public void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!OpexgramChatBox.isEnabled()) {
            if (L) {
                L = false;
                View view = chatActivityEnterView.getRecordSlideText();
                if (view != null && view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                    final FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) view.getLayoutParams();
                    lp.leftMargin = M;
                    lp.rightMargin = N;
                    AndroidUtilities.runOnUIThread(() -> view.setLayoutParams(lp));
                }
            }
            if (O) {
                O = false;
                View view = chatActivityEnterView.getTopPanelView();
                if (view != null) {
                    final int right = P;
                    AndroidUtilities.runOnUIThread(() -> view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), right, view.getPaddingBottom()));
                }
            }
            J = 0;
            return;
        }
        c();
        if (!s) {
            J = 0;
            return;
        }
        float stiffness = OpexgramChatBox.getMotion() == 0 ? 380.0f : 700.0f;
        float damping = OpexgramChatBox.getMotion() == 0 ? 0.8f : 0.9f;
        m.configure(stiffness, damping);
        n.configure(stiffness, damping);
        p.configure(stiffness, damping);
        r.configure(stiffness, damping);
        OpexgramGlassSurface.updateAllColors();
        long now = SystemClock.elapsedRealtime();
        long last = J;
        float dt;
        if (last == 0L) {
            dt = 0.0f;
        } else if (K) {
            dt = 0.016666668f;
        } else {
            dt = Math.min((now - last) / 1000.0f, 0.05f);
        }
        J = now;
        K = false;
        boolean animate = OpexgramChatBox.isAnimationsEnabled() && dt > 0.0f;
        float mVal = m.update(C, dt, animate);
        float nVal = n.update(D, dt, animate);
        float oVal = o.update(E ? 1.0f : 0.0f, dt, animate);
        float pVal = p.update(F ? 1.0f : 0.0f, dt, animate);
        float qVal = q.update(H ? 1.0f : 0.0f, dt, animate);
        float rVal;
        if (I.isEmpty()) {
            rVal = r.current;
        } else {
            boolean rAnimate = animate && qVal > 0.01f;
            rVal = r.update(I.right, dt, rAnimate);
        }
        int color = R ? 0 : g(chatActivityEnterView.getThemeResourcesProvider());
        float corner = AndroidUtilities.dpf2(3.0f);
        if (OpexgramChatBox.isProminent()) {
            if (oVal > 0.01f) {
                l.set(w, v, x, u);
                float rad = e(l);
                d(canvas, T, l, rad, rad, rad, rad, color, oVal);
            }
            if (A > 0.01f && !y.isEmpty()) {
                l.set(y);
                float rad = e(l);
                d(canvas, W, l, rad, rad, rad, rad, color, A);
            }
            if (B > 0.01f && !z.isEmpty()) {
                l.set(z);
                float rad = e(l);
                d(canvas, X, l, rad, rad, rad, rad, color, B);
            }
            for (int i = 0; i < h; i++) {
                RectF rect = f[i];
                float alpha = g[i];
                if (alpha > 0.01f && rect.width() >= AndroidUtilities.dpf2(8.0f)) {
                    l.set(rect);
                    float rad = e(l);
                    d(canvas, Y[i], l, rad, rad, rad, rad, color, alpha);
                }
            }
        } else {
            if (qVal > 0.01f && !I.isEmpty()) {
                l.set(I);
                l.right = Math.max(AndroidUtilities.dpf2(40.0f) + l.left, rVal);
                float rTop = Math.min(AndroidUtilities.dpf2(20.0f), e(l));
                float rBottom = Math.min(AndroidUtilities.dpf2(8.0f), e(l));
                d(canvas, S, l, rTop, rTop, rBottom, rBottom, color, qVal);
            }
            if (B > 0.01f && !z.isEmpty()) {
                l.set(z);
                float rad = Math.min(AndroidUtilities.dpf2(14.0f), e(l));
                d(canvas, X, l, rad, rad, rad, rad, color, B);
            }
            float top = t;
            float bottom = u;
            if (nVal - mVal >= AndroidUtilities.dpf2(8.0f)) {
                l.set(mVal, top, nVal, bottom);
                float eRad = e(l);
                float r24 = Math.min(AndroidUtilities.dpf2(24.0f), eRad);
                float r8 = Math.min(AndroidUtilities.dpf2(8.0f), r24);
                float rq = AndroidUtilities.lerp(r24, r8, Math.min(1.0f, Math.max(0.0f, qVal)));
                float leftLimit = AndroidUtilities.dpf2(112.0f) + mVal;
                if (pVal > 0.01f && AndroidUtilities.dpf2(40.0f) + leftLimit < nVal) {
                    float pa = Math.min(1.0f, Math.max(0.0f, pVal));
                    float newRight = AndroidUtilities.lerp(nVal, leftLimit, pVal);
                    float halfCorner = corner / 2.0f;
                    float collapse = halfCorner * pa;
                    float rRec = AndroidUtilities.lerp(r24, r8, pa);
                    float rMin = Math.min(rRec, rq);
                    float cut = Math.min(nVal, newRight - collapse);
                    l.set(mVal, top, cut, bottom);
                    float oldR24 = r24;
                    float recRadius = rRec;
                    float leftR = rq;
                    float midR = Math.min(recRadius, leftR);
                    // exact parameter order from the smali call
                    d(canvas, U, l, leftR, midR, recRadius, oldR24, color, 1.0f);
                    float start = newRight + collapse;
                    if (nVal - start >= AndroidUtilities.dpf2(1.0f)) {
                        l.set(start, top, nVal, bottom);
                        float e2 = e(l);
                        float minR24 = Math.min(oldR24, e2);
                        float rRight = Math.min(recRadius, minR24);
                        float p6 = minR24;
                        float p4 = Math.min(midR, rRight);
                        float p5 = Math.min(leftR, minR24);
                        d(canvas, V, l, p4, p5, p6, rRight, color, 1.0f);
                    }
                } else {
                    d(canvas, U, l, rq, rq, r24, r24, color, 1.0f);
                }
            }
        }
        View recordSlideText = chatActivityEnterView.getRecordSlideText();
        if (recordSlideText != null && recordSlideText.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            float slideLimit = C + AndroidUtilities.dpf2(112.0f);
            if (AndroidUtilities.dpf2(40.0f) + slideLimit < D) {
                FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) recordSlideText.getLayoutParams();
                if (!L) {
                    M = lp.leftMargin;
                    N = lp.rightMargin;
                    L = true;
                }
                if (G) {
                    String slide = LocaleController.getString(org.telegram.messenger.R.string.SlideToCancel2);
                    if (slide != a0) {
                        a0 = slide;
                        b0 = slide != null && slide.contains(LocaleController.getString(org.telegram.messenger.R.string.Cancel).toUpperCase());
                    }
                }
                float extra = G ? (b0 ? AndroidUtilities.dpf2(16.0f) : 0.0f) : 0.0f;
                int leftMargin = Math.round((corner / 2.0f) + slideLimit - e.left - extra);
                int rightMargin = Math.round((e.right - D) + extra);
                if (lp.leftMargin != leftMargin || lp.rightMargin != rightMargin) {
                    AndroidUtilities.runOnUIThread(() -> {
                        lp.leftMargin = leftMargin;
                        lp.rightMargin = rightMargin;
                        recordSlideText.setLayoutParams(lp);
                    });
                }
            }
        }
        if (m.isAtRest() && n.isAtRest() && o.isAtRest() && p.isAtRest() && q.isAtRest() && r.isAtRest()) {
            K = true;
            return;
        }
        chatActivityEnterView.invalidate();
    }
}
