package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;

import java.util.ArrayList;
import java.util.HashSet;

/** Port of ap4.java (preview) and its zo4 delegate: swipe actions preview widget. */
public final class OpexgramSwipePreviewView extends FrameLayout implements Theme.Colorable {

    private static final PorterDuffXfermode XFERMODE = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);

    private final int account;
    private final Theme.ResourcesProvider resourcesProvider;
    private final OpexgramSwipeOverlay overlay;
    private final LinearLayout linearLayout;
    private final ChatMessageCell centerCell;
    private final Paint maskPaint;
    private final Paint circlePaint;
    private final TextPaint textPaint;
    private final RectF rect = new RectF();
    private final Path path = new Path();
    private final Drawable replyIcon;
    private final ChatMessageCell.ChatMessageCellDelegate delegate;
    private Drawable wallpaper;
    private LinearGradient topGradient;
    private LinearGradient bottomGradient;
    private StaticLayout emptyTextLayout;
    private int phase;
    private long phaseStart;
    private long touchDownTime;
    private long touchReleaseTime;
    private boolean touchActive;
    private boolean pressing;
    private boolean released;
    private float touchStartX;
    private float dragProgress;
    private float touchUpProgress;
    private long touchUpTime;
    private long releaseTouchTime;
    private int actionCount;
    private int actionIndex;

    private static float clamp(float value, float min, float max) {
        return value < min ? min : Math.min(value, max);
    }

    private static void translateLayout(Canvas canvas, float height, float divisor, float centerY, float x) {
        canvas.translate(x, centerY - (height / divisor));
    }

    public OpexgramSwipePreviewView(Context context, int account, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.maskPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        this.circlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        this.textPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
        this.delegate = new PreviewDelegate();
        this.account = account;
        this.resourcesProvider = resourcesProvider;
        setWillNotDraw(false);
        this.overlay = new OpexgramSwipeOverlay(this, resourcesProvider);
        this.replyIcon = context.getResources().getDrawable(R.drawable.filled_button_reply).mutate();
        this.textPaint.setTextSize(AndroidUtilities.dp(14.0f));
        this.circlePaint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = new LinearLayout(context);
        this.linearLayout = linearLayout;
        linearLayout.setOrientation(LinearLayout.VERTICAL);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(AndroidUtilities.dp(36.0f), 0, AndroidUtilities.dp(8.0f), 0);
        addView(linearLayout, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 16));
        int now = (int) (System.currentTimeMillis() / 1000);
        addMessageCell(context, createMessage(1, LocaleController.getString(R.string.OpexgramSwipeActionsPreviewLine1), true, now - 180));
        this.centerCell = addMessageCell(context, createMessage(2, LocaleController.getString(R.string.OpexgramSwipeActionsPreviewText), false, now - 150));
        addMessageCell(context, createMessage(3, LocaleController.getString(R.string.OpexgramSwipeActionsPreviewLine2), true, now - 120));
        updateColors();
    }

    private void setPhase(int phase) {
        this.phase = phase;
        this.phaseStart = SystemClock.elapsedRealtime();
    }

    private ChatMessageCell addMessageCell(Context context, MessageObject messageObject) {
        ChatMessageCell cell = new ChatMessageCell(context, this.account, false, null, this.resourcesProvider);
        cell.setDelegate(this.delegate);
        cell.isChat = false;
        cell.setFullyDraw(true);
        cell.setClickable(false);
        cell.setMessageObject(messageObject, null, false, false, false);
        this.linearLayout.addView(cell, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        return cell;
    }

    @Override
    public void addColorKeys(HashSet<Integer> colors) {
    }

    private float getCenterY() {
        return (this.centerCell.getMeasuredHeight() / 2.0f) + this.centerCell.getTop() + this.linearLayout.getTop();
    }

    private MessageObject createMessage(int id, String text, boolean out, int date) {
        TLRPC.TL_message message = new TLRPC.TL_message();
        message.id = id;
        message.date = date;
        message.dialog_id = 1L;
        message.out = out;
        message.flags = out ? 259 : 257;
        message.message = text.toString();
        message.media = new TLRPC.TL_messageMediaEmpty();
        TLGen_Peer_peerUser from = new TLGen_Peer_peerUser();
        message.from_id = from;
        from.user_id = out ? UserConfig.getInstance(this.account).getClientUserId() : 777000L;
        TLGen_Peer_peerUser peer = new TLGen_Peer_peerUser();
        message.peer_id = peer;
        peer.user_id = out ? 777000L : UserConfig.getInstance(this.account).getClientUserId();
        MessageObject messageObject = new MessageObject(this.account, message, true, false);
        messageObject.eventId = 1L;
        messageObject.resetLayout();
        return messageObject;
    }

    public void d() {
        if (!OpexgramSwipeActions.isEnabled() || OpexgramSwipeActions.getEnabledCount() < 2) {
            this.overlay.r = false;
            this.overlay.b();
            setPhase(0);
        } else if (this.phase == 3 && !this.touchActive) {
            e();
        }
        invalidate();
    }

    private void e() {
        ArrayList<OpexgramSwipeActions.Action> actions = OpexgramSwipeActions.getEnabledActions();
        float centerY = getCenterY();
        this.actionCount = actions.size();
        this.actionIndex = 0;
        float width = getMeasuredWidth() - AndroidUtilities.dp(36.0f);
        float top = centerY - AndroidUtilities.dp(4000.0f);
        float bottom = centerY + AndroidUtilities.dp(4000.0f);
        OpexgramSwipeOverlay overlay = this.overlay;
        if (overlay.m(actions, width, centerY, top, bottom)) {
            overlay.N = centerY;
            overlay.r = true;
            overlay.n();
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        boolean emptyPreview = OpexgramSwipeActions.isEnabled() && OpexgramSwipeActions.getEnabledCount() < 2;
        OpexgramSwipeOverlay overlay = this.overlay;
        float slide = 0.0f;

        if (!emptyPreview) {
            if (!this.touchActive) {
                long now = SystemClock.elapsedRealtime();
                if (this.touchReleaseTime > 0L) {
                    if (now - this.touchReleaseTime >= 2400L) {
                        this.touchReleaseTime = 0L;
                        setPhase(0);
                    } else {
                        // keep phase frozen while the post-release animation is pending
                        now = -1L;
                    }
                }
                if (now >= 0L) {
                    long elapsed = now - this.phaseStart;
                    int phase = this.phase;
                    if (phase == 0) {
                        if (elapsed >= 900L) {
                            setPhase(1);
                        }
                    } else if (phase == 1) {
                        if (elapsed >= 320L) {
                            this.touchDownTime = SystemClock.elapsedRealtime();
                            this.pressing = false;
                            setPhase(2);
                        }
                    } else if (phase == 2) {
                        if (elapsed >= 160L) {
                            if (OpexgramSwipeActions.isEnabled()) {
                                e();
                                setPhase(3);
                            } else {
                                setPhase(4);
                            }
                        }
                    } else if (phase == 3) {
                        long actionDelay = (((long) OpexgramSwipeActions.getThreshold()) << 2) + 340L;
                        if (elapsed >= actionDelay) {
                            int next = this.actionIndex + 1;
                            if (next < this.actionCount) {
                                this.actionIndex = next;
                                if (overlay.s) {
                                    int index = Math.max(0, Math.min(next, overlay.k.size() - 1));
                                    overlay.H = index;
                                    if (index != overlay.G) {
                                        overlay.G = index;
                                        overlay.I = index;
                                        overlay.J = System.currentTimeMillis();
                                        overlay.a.invalidate();
                                    }
                                }
                                this.phaseStart = now;
                            } else {
                                overlay.c(true);
                                setPhase(4);
                            }
                        }
                    } else {
                        if (elapsed >= 460L) {
                            setPhase(0);
                        }
                    }
                }
            }

            if (this.touchActive) {
                slide = this.dragProgress;
            } else {
                long now = SystemClock.elapsedRealtime();
                if (this.touchReleaseTime > 0L) {
                    float progress = CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(
                            clamp((now - this.touchReleaseTime) / 220.0f, 0.0f, 1.0f));
                    slide = (1.0f - progress) * this.touchUpProgress;
                } else {
                    long elapsed = now - this.phaseStart;
                    int phase = this.phase;
                    if (phase == 1) {
                        slide = CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(
                                clamp(elapsed / 320.0f, 0.0f, 1.0f));
                    } else if (phase == 2 || phase == 3) {
                        slide = 1.0f;
                    } else if (phase == 4) {
                        float progress = CubicBezierInterpolator.EASE_OUT_QUINT.getInterpolation(
                                clamp(elapsed / 220.0f, 0.0f, 1.0f));
                        slide = 1.0f - progress;
                    } else {
                        slide = 0.0f;
                    }
                }
            }
        }

        this.centerCell.setSlidingOffset(-slide * AndroidUtilities.dp(36.0f));
        super.dispatchDraw(canvas);

        if (emptyPreview) {
            if (this.emptyTextLayout == null) {
                String text = LocaleController.getString(R.string.OpexgramSwipeActionsPreviewEmpty);
                int width = (int) Math.min(
                        (double) (getMeasuredWidth() - AndroidUtilities.dp(64.0f)),
                        Math.ceil(Layout.getDesiredWidth(text, this.textPaint)));
                this.emptyTextLayout = new StaticLayout(text, 0, text.length(), this.textPaint, Math.max(1, width),
                        Layout.Alignment.ALIGN_CENTER, 1.2f, 0.0f, false);
            }
            float halfWidth = getMeasuredWidth() / 2.0f;
            float halfHeight = getMeasuredHeight() / 2.0f;
            float textHalfWidth = this.emptyTextLayout.getWidth() / 2.0f;
            float left = halfWidth - textHalfWidth - AndroidUtilities.dp(12.0f);
            float textHalfHeight = this.emptyTextLayout.getHeight() / 2.0f;
            float top = halfHeight - textHalfHeight - AndroidUtilities.dp(7.0f);
            float right = textHalfWidth + halfWidth + AndroidUtilities.dp(12.0f);
            float bottom = textHalfHeight + halfHeight + AndroidUtilities.dp(7.0f);
            this.rect.set(left, top, right, bottom);
            float radius = this.rect.height() / 2.0f;
            this.path.rewind();
            this.path.addRoundRect(this.rect, radius, radius, Path.Direction.CW);
            if (this.resourcesProvider != null) {
                this.resourcesProvider.applyServiceShaderMatrix(getMeasuredWidth(), getMeasuredHeight(), 0.0f, 0.0f);
            } else {
                Theme.applyServiceShaderMatrix(getMeasuredWidth(), getMeasuredHeight(), 0.0f, 0.0f);
            }
            Paint backgroundPaint = this.resourcesProvider != null
                    ? this.resourcesProvider.getPaint(Theme.key_paint_chatActionBackground) : null;
            if (backgroundPaint == null) {
                backgroundPaint = Theme.getThemePaint(Theme.key_paint_chatActionBackground);
            }
            canvas.drawPath(this.path, backgroundPaint);
            canvas.save();
            translateLayout(canvas, this.emptyTextLayout.getHeight(), 2.0f, halfHeight,
                    halfWidth - (this.emptyTextLayout.getWidth() / 2.0f));
            this.emptyTextLayout.draw(canvas);
            canvas.restore();
            return;
        }

        if (slide > 0.0f) {
            long now = SystemClock.elapsedRealtime();
            float reveal = clamp((slide - 0.3f) / 0.099999994f, 0.0f, 1.0f);
            float ringReveal = 1.0f;
            if (this.touchDownTime <= 0L) {
                ringReveal = clamp((slide - 0.4f) / 0.60000002f, 0.0f, 1.0f);
            }
            float impact;
            if (this.touchDownTime > 0L) {
                float t = (now - this.touchDownTime) / 1000.0f;
                float arg = t * 17.320507f;
                float amplitude = (float) Math.exp(-10.0f * t);
                impact = 1.0f - amplitude * ((float) Math.cos(arg) + 0.5773503f * (float) Math.sin(arg));
            } else {
                impact = 0.0f;
            }
            if (impact > 1.0f) {
                this.pressing = true;
            }
            float pulse = this.pressing ? impact : reveal;
            float ringAlpha;
            if (this.touchDownTime > 0L) {
                float t = ((now - this.touchDownTime) * 14.142f) / 1000.0f;
                ringAlpha = 1.0f - (1.0f + t) * (float) Math.exp(-t);
            } else {
                ringAlpha = 0.0f;
            }
            float iconScale = 1.0f - (1.0f - ringReveal * 0.60000002f) * 0.60000002f;
            float revealClamped = clamp(reveal, 0.0f, 1.0f);
            overlay.T = revealClamped;
            overlay.U = Math.max(0.0f, pulse);
            overlay.V = clamp(iconScale, 0.0f, 1.0f);

            if (reveal > 0.0f) {
                float centerX = getMeasuredWidth() - AndroidUtilities.dp(36.0f) * slide;
                float centerY = getCenterY();
                Paint backgroundPaint = this.resourcesProvider != null
                        ? this.resourcesProvider.getPaint(Theme.key_paint_chatActionBackground) : null;
                if (backgroundPaint == null) {
                    backgroundPaint = Theme.getThemePaint(Theme.key_paint_chatActionBackground);
                }
                int backgroundAlpha = backgroundPaint.getAlpha();
                int backgroundColor = backgroundPaint.getColor();
                Paint ringPaint = this.circlePaint;
                ringPaint.setColor(backgroundColor);
                ringPaint.setShader(backgroundPaint.getShader());
                if (this.resourcesProvider != null) {
                    this.resourcesProvider.applyServiceShaderMatrix(getMeasuredWidth(), getMeasuredHeight(), 0.0f, 0.0f);
                } else {
                    Theme.applyServiceShaderMatrix(getMeasuredWidth(), getMeasuredHeight(), 0.0f, 0.0f);
                }

                if (overlay.i() < 1.0f) {
                    float radius = AndroidUtilities.dp(16.0f) * pulse;
                    if (impact <= 0.0f) {
                        float inset = AndroidUtilities.dp(2.0f) / 2.0f;
                        this.rect.set(
                                centerX - AndroidUtilities.dp(16.0f) + inset,
                                centerY - AndroidUtilities.dp(16.0f) + inset,
                                centerX + AndroidUtilities.dp(16.0f) - inset,
                                centerY + AndroidUtilities.dp(16.0f) - inset);
                        ringPaint.setStrokeWidth(AndroidUtilities.dp(2.0f));
                        ringPaint.setAlpha((int) (backgroundAlpha * revealClamped));
                        canvas.drawArc(this.rect, -90.0f, 360.0f * ringReveal, false, ringPaint);
                    }
                    Paint ripplePaint = backgroundPaint;
                    ripplePaint.setAlpha((int) (backgroundAlpha * revealClamped * 0.60000002f * ringReveal));
                    canvas.drawCircle(centerX, centerY, radius, ripplePaint);
                    ripplePaint.setAlpha(backgroundAlpha);
                    if (impact > 0.0f) {
                        float maxStroke = AndroidUtilities.dp(16.0f) * Math.min(impact, 1.0f);
                        float strokeWidth = Math.min(radius, maxStroke);
                        ringPaint.setStrokeWidth(strokeWidth);
                        ringPaint.setAlpha((int) (backgroundAlpha * revealClamped * 0.40000001f));
                        canvas.drawCircle(centerX, centerY, radius - strokeWidth / 2.0f, ringPaint);
                    }
                    this.replyIcon.setAlpha((int) (255.0f * revealClamped));
                    float iconWidth = (this.replyIcon.getIntrinsicWidth() / 2.0f) * pulse;
                    float iconHeight = (this.replyIcon.getIntrinsicHeight() / 2.0f) * pulse;
                    this.replyIcon.setBounds(
                            (int) (centerX - iconWidth), (int) (centerY - iconHeight),
                            (int) (centerX + iconWidth), (int) (centerY + iconHeight));
                    this.replyIcon.draw(canvas);
                }
                if (ringAlpha > 0.0f && ringAlpha < 0.995f) {
                    float stroke = (1.0f - ringAlpha) * AndroidUtilities.dp(2.0f);
                    ringPaint.setStrokeWidth(stroke);
                    ringPaint.setAlpha((int) (backgroundAlpha * revealClamped));
                    float radius = (ringAlpha + 1.0f) * AndroidUtilities.dp(16.0f) - stroke / 2.0f;
                    canvas.drawCircle(centerX, centerY, radius, ringPaint);
                }
            }

            if (overlay.j()) {
                float centerX = getMeasuredWidth() - AndroidUtilities.dp(36.0f) * slide;
                float centerY = getCenterY() - overlay.K * AndroidUtilities.dp(40.0f);
                if (!overlay.k.isEmpty()) {
                    overlay.P = centerX;
                    overlay.Q = centerY;
                }
                canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null);
                overlay.e(canvas, getMeasuredHeight(), 0.0f);
                this.maskPaint.setXfermode(XFERMODE);
                this.maskPaint.setShader(this.topGradient);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), AndroidUtilities.dp(30.0f), this.maskPaint);
                this.maskPaint.setShader(this.bottomGradient);
                canvas.drawRect(0.0f, getMeasuredHeight() - AndroidUtilities.dp(30.0f),
                        getMeasuredWidth(), getMeasuredHeight(), this.maskPaint);
                this.maskPaint.setXfermode(null);
                this.maskPaint.setShader(null);
                canvas.restore();
            }
        }

        if (!overlay.j() && !overlay.r) {
            long now = SystemClock.elapsedRealtime();
            if (this.touchDownTime > 0L && now - this.touchDownTime < 600L) {
                invalidate();
                return;
            }
            if (this.touchActive) {
                return;
            }
            long delay;
            if (this.touchReleaseTime > 0L) {
                long diff = now - this.touchReleaseTime;
                if (diff < 220L) {
                    delay = 0L;
                } else {
                    delay = 2400L - diff;
                }
            } else {
                long elapsed = now - this.phaseStart;
                int phase = this.phase;
                if (phase == 0) {
                    delay = 900L - elapsed;
                } else if (phase == 3) {
                    delay = ((((long) OpexgramSwipeActions.getThreshold()) << 2) + 340L) - elapsed;
                } else {
                    delay = 0L;
                }
            }
            if (delay > 0L) {
                postInvalidateDelayed(delay);
                return;
            }
            invalidate();
            return;
        }
        invalidate();
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.overlay.r = false;
        this.overlay.b();
        this.centerCell.setSlidingOffset(0.0f);
        this.touchActive = false;
        this.touchReleaseTime = 0L;
        this.touchDownTime = 0L;
        setPhase(0);
    }

    @Override
    public void onDraw(Canvas canvas) {
        Drawable cachedWallpaper = Theme.getCachedWallpaperNonBlocking();
        if (Theme.wallpaperLoadTask != null) {
            invalidate();
        }
        if (cachedWallpaper != null) {
            this.wallpaper = cachedWallpaper;
        }
        int width = getMeasuredWidth();
        int height = getMeasuredHeight();
        Drawable drawable = this.wallpaper;
        if (drawable == null) {
            canvas.drawColor(Theme.getColor(Theme.key_windowBackgroundGray, this.resourcesProvider));
            return;
        }
        drawable.setAlpha(255);
        if (drawable instanceof ColorDrawable || drawable instanceof GradientDrawable
                || drawable instanceof MotionBackgroundDrawable) {
            drawable.setBounds(0, 0, width, height);
            drawable.draw(canvas);
            return;
        }
        if (!(drawable instanceof BitmapDrawable)) {
            StoryEntry.drawBackgroundDrawable(canvas, drawable, width, height);
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        bitmapDrawable.setFilterBitmap(true);
        canvas.save();
        if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
            float scale = 2.0f / AndroidUtilities.density;
            canvas.scale(scale, scale);
            bitmapDrawable.setBounds(0, 0, (int) Math.ceil(width / scale), (int) Math.ceil(height / scale));
        } else {
            float scale = Math.max(width / (float) Math.max(1, bitmapDrawable.getIntrinsicWidth()),
                    height / (float) Math.max(1, bitmapDrawable.getIntrinsicHeight()));
            int scaledWidth = (int) Math.ceil(bitmapDrawable.getIntrinsicWidth() * scale);
            int scaledHeight = (int) Math.ceil(bitmapDrawable.getIntrinsicHeight() * scale);
            int left = (width - scaledWidth) / 2;
            int top = (height - scaledHeight) / 2;
            bitmapDrawable.setBounds(left, top, scaledWidth + left, scaledHeight + top);
        }
        bitmapDrawable.draw(canvas);
        canvas.restore();
    }

    @Override
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(180.0f), TLObject.FLAG_30));
    }

    @Override
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.topGradient = new LinearGradient(0.0f, 0.0f, 0.0f, AndroidUtilities.dp(30.0f),
                0, 0xFF000000, Shader.TileMode.CLAMP);
        this.bottomGradient = new LinearGradient(0.0f, h - AndroidUtilities.dp(30.0f), 0.0f, h,
                0xFF000000, 0, Shader.TileMode.CLAMP);
        this.emptyTextLayout = null;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (OpexgramSwipeActions.isEnabled() && OpexgramSwipeActions.getEnabledCount() >= 2) {
            int action = event.getAction();
            OpexgramSwipeOverlay overlay = this.overlay;
            if (action == MotionEvent.ACTION_DOWN) {
                this.touchActive = true;
                this.released = false;
                this.touchStartX = event.getX();
                this.dragProgress = 0.0f;
                this.touchReleaseTime = 0L;
                this.touchDownTime = 0L;
                this.pressing = false;
                overlay.r = false;
                overlay.b();
                setPhase(0);
                invalidate();
                return true;
            }
            if (action != MotionEvent.ACTION_MOVE) {
                if (this.touchActive) {
                    this.touchActive = false;
                    this.touchUpProgress = this.dragProgress;
                    this.touchReleaseTime = SystemClock.elapsedRealtime();
                    if (overlay.s) {
                        overlay.c(event.getAction() == MotionEvent.ACTION_UP);
                    } else {
                        overlay.d();
                    }
                    this.released = false;
                    invalidate();
                    return true;
                }
            } else if (this.touchActive) {
                this.dragProgress = clamp((this.touchStartX - event.getX()) / AndroidUtilities.dp(36.0f), 0.0f, 1.0f);
                if (!this.released && this.touchStartX - event.getX() > ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    this.released = true;
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
                if (this.released) {
                    if (this.dragProgress >= 1.0f) {
                        if (this.touchDownTime == 0L) {
                            this.touchDownTime = SystemClock.elapsedRealtime();
                            this.pressing = false;
                            performHapticFeedback(3, 2);
                        }
                        if (!overlay.r && !overlay.j()) {
                            float y = event.getY();
                            float centerY = getCenterY();
                            ArrayList<OpexgramSwipeActions.Action> actions = OpexgramSwipeActions.getEnabledActions();
                            float width = getMeasuredWidth() - AndroidUtilities.dp(36.0f);
                            float top = centerY - AndroidUtilities.dp(4000.0f);
                            float bottom = centerY + AndroidUtilities.dp(4000.0f);
                            if (overlay.m(actions, width, centerY, top, bottom)) {
                                overlay.r = true;
                                overlay.M = y;
                                overlay.N = y;
                                overlay.a.postDelayed(overlay.q, 120L);
                            }
                        }
                    } else {
                        overlay.d();
                        if (overlay.s && this.dragProgress < 0.60000002f) {
                            overlay.c(false);
                        }
                    }
                    overlay.l(event.getY());
                }
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override
    public void setBackgroundColor(int color) {
    }

    @Override
    public void updateColors() {
        this.replyIcon.setColorFilter(new PorterDuffColorFilter(
                Theme.getColor(Theme.key_chat_serviceIcon, this.resourcesProvider), PorterDuff.Mode.SRC_IN));
        this.textPaint.setColor(Theme.getColor(Theme.key_chat_serviceText, this.resourcesProvider));
        this.emptyTextLayout = null;
        invalidate();
    }

    private static final class PreviewDelegate implements ChatMessageCell.ChatMessageCellDelegate {
        @Override
        public boolean canToggleRichMessageCheckbox(ChatMessageCell cell) {
            return false;
        }

        @Override
        public boolean canSaveRichDocument(ChatMessageCell cell) {
            return false;
        }

        @Override
        public boolean allowAddPollOptions() {
            return false;
        }

        @Override
        public boolean canPerformActions() {
            return false;
        }

        @Override
        public boolean canPerformReply() {
            return false;
        }

        @Override
        public boolean canDrawOutboundsContent() {
            return true;
        }

        @Override
        public boolean shouldRepeatSticker(MessageObject message) {
            return true;
        }
    }
}
