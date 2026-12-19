package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;
import org.telegram.ui.Stories.recorder.StoryEntry;

public final class ap4 extends FrameLayout implements Theme.Colorable {
    public final Theme.ResourcesProvider a;
    public final Paint b;
    public final TextPaint c;
    public final TextPaint d;
    public final ChatMessageCell e;
    public Drawable f;
    public final Path g;
    public final RectF h;
    public final Path i;
    public final RectF j;
    public final float k;
    public float l;
    public float m;
    public boolean n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public int u;
    public boolean v;
    public final rb6 w;
    public zo4 x;
    public boolean y;
    public int z;
    public int A;
    public boolean B;
    public float C;
    public float D;
    public boolean E;
    public long F;
    public float G;
    public float H;
    public int I;
    public int J;
    public float K;
    public float L;
    public boolean M;
    public int N;

    public ap4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.a = resourcesProvider;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.FILL);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(AndroidUtilities.dp(15.0f));
        textPaint.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        textPaint2.setTextSize(AndroidUtilities.dp(13.0f));
        textPaint2.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));
        this.g = new Path();
        this.h = new RectF();
        this.i = new Path();
        this.j = new RectF();
        this.k = AndroidUtilities.dp(24.0f);
        this.u = -1;
        rb6 rb6Var = new rb6(context);
        this.w = rb6Var;
        this.z = 1;
        this.A = 2;
        setWillNotDraw(false);
        setClipToPadding(false);
        setClipChildren(false);
        int dp = AndroidUtilities.dp(16.0f);
        setPadding(0, dp, 0, dp);
        ChatMessageCell chatMessageCell = new ChatMessageCell(context, UserConfig.selectedAccount, false, null, resourcesProvider);
        this.e = chatMessageCell;
        chatMessageCell.setDelegate(new h66());
        chatMessageCell.setAllowAssistant(false);
        chatMessageCell.isChat = true;
        chatMessageCell.setClickable(false);
        chatMessageCell.setLongClickable(false);
        chatMessageCell.setEnabled(false);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.dialog_id = 1L;
        tL_message.message = LocaleController.getString(R.string.OpexgramSwipePreviewMessage);
        tL_message.date = (int) (System.currentTimeMillis() / 1000);
        tL_message.out = false;
        tL_message.from_id = new TLRPC.TL_peerUser();
        tL_message.from_id.user_id = 1L;
        tL_message.peer_id = new TLRPC.TL_peerUser();
        tL_message.peer_id.user_id = 1L;
        tL_message.flags |= 256;
        MessageObject messageObject = new MessageObject(UserConfig.selectedAccount, tL_message, false, false);
        messageObject.forceDrawAvatarAndName = true;
        chatMessageCell.setMessageObject(messageObject, null, false, false, false);
        FrameLayout.LayoutParams createFrame = LayoutHelper.createFrame(-1, -2, 16);
        createFrame.leftMargin = AndroidUtilities.dp(8.0f);
        createFrame.rightMargin = AndroidUtilities.dp(8.0f);
        addView(chatMessageCell, createFrame);
        rb6Var.setTargetView(chatMessageCell);
        rb6Var.setCallback(this);
        updateColors();
    }

    public final void a(int i, float f, int i2, float f2) {
        this.y = true;
        this.F = System.currentTimeMillis();
        this.G = this.C;
        this.H = this.D;
        this.I = this.z;
        this.J = this.A;
        this.K = f;
        this.L = f2;
        this.M = i == 0;
        this.N = i2;
        this.z = i;
        this.A = i2;
        this.B = true;
        if (i == 0) {
            this.u = 0;
            this.w.c(i2, false);
        } else {
            this.u = 1;
            this.w.c(i2, true);
        }
        invalidate();
    }

    public final void b(int i, boolean z) {
        if (i == 0) {
            this.z = 0;
            this.A = 2;
            this.B = false;
            this.u = 0;
            this.C = 0.0f;
            this.D = 0.0f;
            this.w.b();
            this.e.setTranslationX(0.0f);
            invalidate();
            return;
        }
        int i2 = 1;
        if (i != 1) {
            if (i == 2) {
                i2 = 2;
            } else {
                i2 = 3;
                if (i != 3) {
                    i2 = 0;
                }
            }
        }
        if (z) {
            a(0, 0.0f, i2, 1.0f);
        } else {
            a(i2, 1.0f, 0, 0.0f);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width;
        float f;
        String str;
        if (this.y) {
            long currentTimeMillis = System.currentTimeMillis() - this.F;
            if (currentTimeMillis >= 350) {
                this.y = false;
                this.C = this.K;
                this.D = this.L;
                this.z = this.M ? 0 : this.N;
                this.A = this.M ? this.N : 0;
                this.B = false;
                this.u = -1;
                this.w.b();
                this.e.setTranslationX(0.0f);
            } else {
                float interpolation = CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(((float) currentTimeMillis) / 350.0f);
                float f2 = this.G;
                this.C = f2 + ((this.K - f2) * interpolation);
                float f3 = this.H;
                this.D = f3 + ((this.L - f3) * interpolation);
                if (this.M) {
                    this.e.setTranslationX((-this.D) * AndroidUtilities.dp(64.0f));
                    this.w.a(this.D, true);
                } else {
                    this.e.setTranslationX(this.C * AndroidUtilities.dp(64.0f));
                    this.w.a(this.C, false);
                }
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
        this.w.draw(canvas);
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        float f4 = (paddingTop + height) / 2.0f;
        float dp = AndroidUtilities.dp(20.0f);
        float dp2 = AndroidUtilities.dp(36.0f);
        float f5 = dp2 / 2.0f;
        float f6 = f4 - f5;
        float f7 = f4 + f5;
        float f8 = (this.C * 0.4f) + 0.6f;
        float f9 = (this.D * 0.4f) + 0.6f;
        float dp3 = AndroidUtilities.dp(12.0f);
        int i = this.z;
        String string = i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : LocaleController.getString(R.string.OpexgramSwipeReply) : LocaleController.getString(R.string.OpexgramSwipeForward) : LocaleController.getString(R.string.OpexgramSwipeCopy) : LocaleController.getString(R.string.OpexgramSwipeNone);
        int i2 = this.A;
        String string2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? "" : LocaleController.getString(R.string.OpexgramSwipeReply) : LocaleController.getString(R.string.OpexgramSwipeForward) : LocaleController.getString(R.string.OpexgramSwipeCopy) : LocaleController.getString(R.string.OpexgramSwipeNone);
        float measureText = this.c.measureText(string) + AndroidUtilities.dp(28.0f);
        float measureText2 = this.c.measureText(string2) + AndroidUtilities.dp(28.0f);
        float f10 = this.l;
        if (f10 <= 0.0f) {
            f10 = Math.max(measureText, AndroidUtilities.dp(88.0f));
        }
        float f11 = this.m;
        if (f11 <= 0.0f) {
            f11 = Math.max(measureText2, AndroidUtilities.dp(88.0f));
        }
        float f12 = f10;
        float f13 = f11;
        this.g.reset();
        this.h.set(dp, f6, dp + f12, f7);
        this.g.addRoundRect(this.h, dp3, dp3, Path.Direction.CW);
        int themedColor = Theme.getThemedColor(Theme.key_chat_wallpaper_gradient_to1, this.a);
        this.b.setColor(Theme.multAlpha(themedColor, 0.85f));
        canvas.save();
        canvas.scale(f8, f8, this.h.centerX(), this.h.centerY());
        canvas.drawPath(this.g, this.b);
        this.c.setColor(Theme.getThemedColor(Theme.key_actionBarDefaultTitle, this.a));
        this.c.setAlpha((int) (f8 * 255.0f));
        float f14 = f4 + (AndroidUtilities.dp(5.0f) * 1.0f);
        canvas.drawText(string, this.h.centerX() - (this.c.measureText(string) / 2.0f), f14, this.c);
        canvas.restore();
        this.i.reset();
        float width2 = getWidth() - dp;
        this.j.set(width2 - f13, f6, width2, f7);
        this.i.addRoundRect(this.j, dp3, dp3, Path.Direction.CW);
        this.b.setColor(Theme.multAlpha(themedColor, 0.85f));
        canvas.save();
        canvas.scale(f9, f9, this.j.centerX(), this.j.centerY());
        canvas.drawPath(this.i, this.b);
        this.c.setAlpha((int) (f9 * 255.0f));
        canvas.drawText(string2, this.j.centerX() - (this.c.measureText(string2) / 2.0f), f14, this.c);
        canvas.restore();
        String string3 = LocaleController.getString(R.string.OpexgramSwipePreviewHint);
        if (TextUtils.isEmpty(string3)) {
            return;
        }
        this.d.setColor(Theme.getThemedColor(Theme.key_windowBackgroundWhiteGrayText, this.a));
        this.d.setAlpha(180);
        float measureText3 = this.d.measureText(string3);
        if (measureText3 > getWidth() - AndroidUtilities.dp(32.0f)) {
            str = TextUtils.ellipsize(string3, this.d, getWidth() - AndroidUtilities.dp(32.0f), TextUtils.TruncateAt.END).toString();
            width = (getWidth() - this.d.measureText(str)) / 2.0f;
            f = height;
        } else {
            width = (getWidth() - measureText3) / 2.0f;
            f = height;
            str = string3;
        }
        canvas.drawText(str, width, f - AndroidUtilities.dp(8.0f), this.d);
    }

    public final int getLeftAction() {
        return this.z;
    }

    public final int getRightAction() {
        return this.A;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f;
        if (drawable instanceof MotionBackgroundDrawable) {
            ((MotionBackgroundDrawable) drawable).onDetachedFromWindow();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.f;
        if (drawable != null) {
            StoryEntry.drawBackgroundDrawable(canvas, drawable, getWidth(), getHeight());
        } else {
            canvas.drawColor(Theme.getThemedColor(Theme.key_windowBackgroundGray, this.a));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(170.0f), 1073741824));
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.w.setBounds(0, 0, i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            this.o = x;
            this.p = y;
            this.q = x;
            this.r = y;
            this.s = this.e.getTranslationX();
            this.t = 0.0f;
            this.v = false;
            this.u = -1;
            this.y = false;
            this.B = false;
            getParent().requestDisallowInterceptTouchEvent(true);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float f = x - this.o;
                float f2 = y - this.p;
                if (!this.v && (Math.abs(f) > AndroidUtilities.touchSlop || Math.abs(f2) > AndroidUtilities.touchSlop)) {
                    this.v = true;
                }
                if (this.v) {
                    float f3 = x - this.q;
                    this.t = f3;
                    this.q = x;
                    this.r = y;
                    float translationX = this.e.getTranslationX() + f3;
                    float dp = AndroidUtilities.dp(88.0f);
                    float max = Math.max(-dp, Math.min(dp, translationX));
                    this.e.setTranslationX(max);
                    if (max > 0.0f) {
                        this.u = 0;
                        float min = Math.min(1.0f, max / AndroidUtilities.dp(64.0f));
                        this.C = min;
                        this.D = 0.0f;
                        this.w.c(this.z, false);
                        this.w.a(min, false);
                    } else if (max < 0.0f) {
                        this.u = 1;
                        float min2 = Math.min(1.0f, (-max) / AndroidUtilities.dp(64.0f));
                        this.D = min2;
                        this.C = 0.0f;
                        this.w.c(this.A, true);
                        this.w.a(min2, true);
                    } else {
                        this.u = -1;
                        this.C = 0.0f;
                        this.D = 0.0f;
                        this.w.b();
                    }
                    invalidate();
                }
                return true;
            }
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        if (this.v) {
            float translationX2 = this.e.getTranslationX();
            if (translationX2 > AndroidUtilities.dp(40.0f)) {
                zo4 zo4Var = this.x;
                if (zo4Var != null) {
                    ((yo4) zo4Var).a(0, this.z);
                }
                a(this.z, 0.0f, this.A, 0.0f);
            } else if (translationX2 < (-AndroidUtilities.dp(40.0f))) {
                zo4 zo4Var2 = this.x;
                if (zo4Var2 != null) {
                    ((yo4) zo4Var2).a(1, this.A);
                }
                a(this.z, 0.0f, this.A, 0.0f);
            } else {
                a(this.z, 0.0f, this.A, 0.0f);
            }
        } else if (this.h.contains(x, y)) {
            zo4 zo4Var3 = this.x;
            if (zo4Var3 != null) {
                ((yo4) zo4Var3).a(0, this.z);
            }
        } else if (this.j.contains(x, y)) {
            zo4 zo4Var4 = this.x;
            if (zo4Var4 != null) {
                ((yo4) zo4Var4).a(1, this.A);
            }
        }
        this.v = false;
        return true;
    }

    public final void setDelegate(zo4 zo4Var) {
        this.x = zo4Var;
    }

    public final void setLeftAction(int i) {
        this.z = i;
        invalidate();
    }

    public final void setRightAction(int i) {
        this.A = i;
        invalidate();
    }

    @Override
    public final void updateColors() {
        Theme.ResourcesProvider resourcesProvider = this.a;
        Drawable drawable = resourcesProvider != null ? resourcesProvider.getDrawable("paintChatActionBackground") : Theme.getThemeDrawable("paintChatActionBackground");
        this.f = drawable;
        if (drawable == null) {
            this.f = Theme.createDefaultWallpaper(false);
        }
        Drawable drawable2 = this.f;
        if (drawable2 instanceof MotionBackgroundDrawable) {
            ((MotionBackgroundDrawable) drawable2).onAttachedToWindow();
        }
        this.e.invalidate();
        invalidate();
    }
}
