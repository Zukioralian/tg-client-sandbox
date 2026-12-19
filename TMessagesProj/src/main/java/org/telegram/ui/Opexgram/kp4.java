package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import org.telegram.ui.Components.blur3.BlurredBackgroundDrawableViewFactory;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProvider;
import org.telegram.ui.Components.blur3.drawable.color.impl.BlurredBackgroundProviderImpl;
import org.telegram.ui.Components.chat.ChatInputViewsContainer;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.utils.glass.source.GlassSourceColor;

import java.util.ArrayList;

public final class kp4 extends FrameLayout {
    public static final wv3 v = new wv3((byte) 20);
    public final Theme.ResourcesProvider a;
    public final Paint b;
    public final RectF c;
    private final Path d;
    public final Rect e;
    public final ChatInputViewsContainer f;
    public final hp4 h;
    public final EditTextCaption l;
    public final ArrayList<ip4> n;
    public final e74 p;
    public int r;
    public boolean s;
    public boolean t;

    public kp4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new Path();
        this.e = new Rect();
        this.n = new ArrayList<>();
        this.p = new e74(this, (byte) 27);
        this.s = true;
        this.a = resourcesProvider;
        setWillNotDraw(false);
        GlassSourceColor glassSourceColor = new GlassSourceColor();
        glassSourceColor.setColor(Theme.getColor(Theme.key_chat_messagePanelBackground, resourcesProvider));
        BlurredBackgroundDrawableViewFactory blurredBackgroundDrawableViewFactory = new BlurredBackgroundDrawableViewFactory(glassSourceColor);
        BlurredBackgroundProvider bottomPanelChatActivity = BlurredBackgroundProviderImpl.bottomPanelChatActivity(resourcesProvider);
        ChatInputViewsContainer chatInputViewsContainer = new ChatInputViewsContainer(context);
        this.f = chatInputViewsContainer;
        chatInputViewsContainer.setClipChildren(false);
        Paint paint = q43.Z;
        xe4.d();
        chatInputViewsContainer.drawInputBackground = !xe4.c;
        chatInputViewsContainer.setWindowInsetsProvider(v);
        chatInputViewsContainer.setInputIslandBubbleDrawable(blurredBackgroundDrawableViewFactory.create(chatInputViewsContainer, bottomPanelChatActivity));
        chatInputViewsContainer.setUnderKeyboardBackgroundDrawable(blurredBackgroundDrawableViewFactory.create(chatInputViewsContainer, bottomPanelChatActivity));
        SizeNotifierFrameLayout sizeNotifierFrameLayout = new SizeNotifierFrameLayout(context);
        hp4 hp4Var = new hp4(this, AndroidUtilities.findActivity(context), sizeNotifierFrameLayout, resourcesProvider);
        this.h = hp4Var;
        hp4Var.setDelegate(new jp4());
        hp4Var.shouldDrawBackground = false;
        hp4Var.setAllowStickersAndGifs(true, true, true);
        hp4Var.setM3GlassFactory(blurredBackgroundDrawableViewFactory, bottomPanelChatActivity);
        hp4Var.setOverrideHint(LocaleController.getString(R.string.TypeMessage));
        hp4Var.setOnSendButtonLongClick(new gp4((byte) 0));
        EditTextCaption editField = hp4Var.getEditField();
        this.l = editField;
        editField.setMaxLines(2);
        editField.getTextAnimation().f = true;
        chatInputViewsContainer.getInputIslandBubbleContainer().addView(hp4Var, LayoutHelper.createFrame(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        addView(chatInputViewsContainer, LayoutHelper.createFrame(-1, -1.0f, Gravity.TOP, 12.0f, 8.0f, 12.0f, 8.0f));
        String string = LocaleController.getString(R.string.OpexgramTextAnimationPreviewFirst);
        String string2 = LocaleController.getString(R.string.OpexgramTextAnimationPreviewSecond);
        int max = Math.max(0, string.lastIndexOf(32));
        String concat = string.substring(0, max).concat("\n");
        for (int i = 1; i <= string.length(); i++) {
            a(170L, string.substring(0, i));
        }
        a(900L, string);
        this.n.add(new ip4(max, string, false, 1100L, string.length()));
        a(700L, string.substring(0, max));
        for (int i2 = 0; i2 <= string2.length(); i2++) {
            a(150L, concat.concat(string2.substring(0, i2)));
        }
        a(1100L, concat.concat(string2));
        this.n.add(new ip4(0, null, true, 1600L, 0));
    }

    public final void a(long j, String str) {
        this.n.add(new ip4(str.length(), str, false, j, str.length()));
    }

    public final boolean b(View view, MotionEvent motionEvent) {
        if (view == null || view.getVisibility() != View.VISIBLE || view.getAlpha() < 0.5f || view.getWidth() == 0) {
            return false;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        Rect rect = this.e;
        rect.set(0, 0, width, height);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider);
        Paint paint = this.b;
        paint.setColor(color);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        canvas.save();
        canvas.clipPath(this.d);
        Drawable cachedWallpaperNonBlocking = Theme.getCachedWallpaperNonBlocking();
        if (Theme.wallpaperLoadTask != null) {
            invalidate();
        }
        RectF rectF = this.c;
        if (cachedWallpaperNonBlocking == null) {
            paint.setColor(Theme.getColor(Theme.key_chat_wallpaper, resourcesProvider));
            canvas.drawRect(rectF, paint);
        } else {
            int width = (int) rectF.width();
            int max = Math.max((int) rectF.height(), AndroidUtilities.displaySize.y);
            canvas.save();
            canvas.translate(rectF.left, rectF.bottom - max);
            if (cachedWallpaperNonBlocking instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) cachedWallpaperNonBlocking;
                bitmapDrawable.setFilterBitmap(true);
                if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
                    float f = 2.0f / AndroidUtilities.density;
                    canvas.scale(f, f);
                    cachedWallpaperNonBlocking.setBounds(0, 0, (int) Math.ceil(width / f), (int) Math.ceil(max / f));
                } else {
                    float max2 = Math.max(width / cachedWallpaperNonBlocking.getIntrinsicWidth(), max / cachedWallpaperNonBlocking.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(cachedWallpaperNonBlocking.getIntrinsicWidth() * max2);
                    int ceil2 = (int) Math.ceil(cachedWallpaperNonBlocking.getIntrinsicHeight() * max2);
                    cachedWallpaperNonBlocking.setBounds((width - ceil) / 2, (max - ceil2) / 2, (width + ceil) / 2, (max + ceil2) / 2);
                }
                cachedWallpaperNonBlocking.draw(canvas);
            } else if ((cachedWallpaperNonBlocking instanceof ColorDrawable) || (cachedWallpaperNonBlocking instanceof GradientDrawable) || (cachedWallpaperNonBlocking instanceof MotionBackgroundDrawable)) {
                cachedWallpaperNonBlocking.setBounds(0, 0, width, max);
                cachedWallpaperNonBlocking.draw(canvas);
            } else {
                StoryEntry.drawBackgroundDrawable(canvas, cachedWallpaperNonBlocking, width, max);
            }
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e74 e74Var = this.p;
        removeCallbacks(e74Var);
        if (this.s) {
            this.r = 0;
            this.l.setText("");
            postDelayed(e74Var, 350L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.p);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            EditTextCaption editTextCaption = this.l;
            boolean b = b(editTextCaption, motionEvent);
            this.t = (b || b(this.h.getSendButtonInternal(), motionEvent)) ? false : true;
            if (b && this.s) {
                this.s = false;
                removeCallbacks(this.p);
                editTextCaption.getTextAnimation().f = false;
                editTextCaption.setText("");
            }
        }
        return this.t;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(120.0f), View.MeasureSpec.EXACTLY));
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.c;
        rectF.set(AndroidUtilities.dp(12.0f), AndroidUtilities.dp(8.0f), i - AndroidUtilities.dp(12.0f), i2 - AndroidUtilities.dp(8.0f));
        this.d.rewind();
        this.d.addRoundRect(rectF, AndroidUtilities.dpf2(16.0f), AndroidUtilities.dpf2(16.0f), Path.Direction.CW);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.t || super.onTouchEvent(motionEvent);
    }
}
