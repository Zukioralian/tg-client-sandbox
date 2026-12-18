package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.graphics.ColorUtils;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.CheckBox2;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SeekBarView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.SettingsActivity;

import java.util.HashSet;

/** Ports of bo4/do4/co4/zn4/ao4/pj4/qj4 helper classes for swipe actions settings. */
public final class OpexgramSwipeSettingsHelper {

    private OpexgramSwipeSettingsHelper() {
    }

    public static final class SliderData {
        public final int min;
        public final int max;
        public final byte step;
        public final Utilities.CallbackReturn<Integer, CharSequence> formatter;
        public final Utilities.Callback<Integer> onChanged;
        public final Runnable onReleased;

        public SliderData(int min, int max, byte step,
                          Utilities.CallbackReturn<Integer, CharSequence> formatter,
                          Utilities.Callback<Integer> onChanged,
                          Runnable onReleased) {
            this.min = min;
            this.max = max;
            this.step = step;
            this.formatter = formatter;
            this.onChanged = onChanged;
            this.onReleased = onReleased;
        }
    }

    public static final class SliderDelegate implements SeekBarView.SeekBarViewDelegate {
        private final SliderView cell;

        public SliderDelegate(SliderView cell) {
            this.cell = cell;
        }

        @Override
        public CharSequence getContentDescription() {
            return cell.titleView.getText() + ", " + cell.valueView.getText();
        }

        @Override
        public int getStepsCount() {
            return Math.max(1, (cell.endValue - cell.startValue) / cell.step);
        }

        @Override
        public boolean needVisuallyDivideSteps() {
            return false;
        }

        @Override
        public void onSeekBarDrag(boolean stop, float progress) {
            int steps = Math.max(1, (cell.endValue - cell.startValue) / cell.step);
            int value = Math.round(Utilities.clamp01(progress) * steps) * cell.step + cell.startValue;
            if (value != cell.value) {
                cell.value = value;
                if (cell.step == 1) {
                    AndroidUtilities.vibrateCursor(cell.seekBar);
                }
                cell.valueView.cancelAnimation();
                CharSequence text = cell.formatter == null
                        ? String.valueOf(cell.value)
                        : cell.formatter.run(cell.value);
                cell.valueView.setText(text, true);
                if (cell.onChanged != null) {
                    cell.onChanged.run(cell.value);
                }
            }
            if (stop) {
                cell.pressed = false;
                if (cell.onReleased != null) {
                    cell.onReleased.run();
                }
            }
        }

        @Override
        public void onSeekBarPressed(boolean pressed) {
        }
    }

    public static final class SliderSeekBar extends SeekBarView {
        private final SliderView cell;

        public SliderSeekBar(SliderView cell, Context context, Theme.ResourcesProvider resourcesProvider) {
            super(context, resourcesProvider);
            this.cell = cell;
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                cell.pressed = true;
            }
            return super.onTouchEvent(event);
        }
    }

    public static final class SliderView extends FrameLayout {
        private final Theme.ResourcesProvider resourcesProvider;
        public final TextView titleView;
        public final AnimatedTextView valueView;
        public final SliderSeekBar seekBar;
        public int startValue;
        public int endValue;
        public int step = 1;
        public int value;
        public boolean gray = true;
        public Utilities.CallbackReturn<Integer, CharSequence> formatter;
        public Utilities.Callback<Integer> onChanged;
        public Runnable onReleased;
        public boolean drawDivider;
        public boolean pressed;

        public SliderView(Context context, Theme.ResourcesProvider resourcesProvider) {
            super(context);
            this.resourcesProvider = resourcesProvider;

            TextView textView = new TextView(context);
            titleView = textView;
            textView.setTextSize(1, 16.0f);
            textView.setLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity((LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT) | Gravity.CENTER_VERTICAL);
            boolean rtl = LocaleController.isRTL;
            addView(textView, LayoutHelper.createFrame(-1, 22.0f, 55,
                    rtl ? 80.0f : 21.0f, 10.0f, rtl ? 21.0f : 80.0f, 0.0f));

            AnimatedTextView animatedTextView = new AnimatedTextView(context, false, true, true);
            valueView = animatedTextView;
            animatedTextView.setAnimationProperties(0.3f, 0L, 220L, CubicBezierInterpolator.EASE_OUT_QUINT);
            animatedTextView.setTextSize(AndroidUtilities.dp(14.0f));
            animatedTextView.setGravity(LocaleController.isRTL ? Gravity.LEFT : Gravity.RIGHT);
            animatedTextView.setIgnoreRTL(!LocaleController.isRTL);
            addView(animatedTextView, LayoutHelper.createFrame(-1, 22.0f, 55,
                    21.0f, 11.0f, 21.0f, 0.0f));

            SliderSeekBar bar = new SliderSeekBar(this, context, resourcesProvider);
            seekBar = bar;
            bar.setReportChanges(true);
            bar.setDelegate(new SliderDelegate(this));
            addView(bar, LayoutHelper.createFrame(-1, 30.0f, 55, 6.0f, 28.0f, 6.0f, 0.0f));

            textView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider));
            animatedTextView.setTextColor(Theme.getColor(
                    gray ? Theme.key_windowBackgroundWhiteGrayText : Theme.key_windowBackgroundWhiteValueText,
                    resourcesProvider), false);
        }

        public void bind(CharSequence text, int min, int max, int stepByte, int current,
                         boolean grayState,
                         Utilities.CallbackReturn<Integer, CharSequence> formatter,
                         Utilities.Callback<Integer> onChanged,
                         Runnable onReleased,
                         boolean drawDivider) {
            boolean equal = TextUtils.equals(titleView.getText(), text);
            startValue = min;
            this.step = Math.max(1, stepByte);
            endValue = Math.max(this.step + min, max);
            value = Math.max(min, Math.min(endValue, current));
            this.formatter = formatter;
            this.onChanged = onChanged;
            this.onReleased = onReleased;
            this.drawDivider = drawDivider;
            titleView.setText(text);
            valueView.cancelAnimation();
            CharSequence valueText = formatter == null
                    ? String.valueOf(value)
                    : formatter.run(value);
            valueView.setText(valueText, equal);
            if (this.gray != grayState) {
                this.gray = grayState;
                valueView.setTextColor(Theme.getColor(
                        grayState ? Theme.key_windowBackgroundWhiteGrayText : Theme.key_windowBackgroundWhiteValueText,
                        resourcesProvider), equal);
            }
            int separators = this.step > 1
                    ? Math.max(1, (endValue - startValue) / this.step) + 1
                    : 0;
            seekBar.setSeparatorsCount(separators);
            if (!pressed) {
                seekBar.setProgress((value - min) / (float) (endValue - min), false);
            }
            setWillNotDraw(!drawDivider);
            invalidate();
        }

        @Override
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            if (drawDivider) {
                canvas.drawLine(
                        LocaleController.isRTL ? 0.0f : AndroidUtilities.dp(21.0f),
                        getMeasuredHeight() - 1,
                        getMeasuredWidth() - (LocaleController.isRTL ? AndroidUtilities.dp(21.0f) : 0),
                        getMeasuredHeight() - 1,
                        Theme.dividerPaint);
            }
        }

        @Override
        public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int size = MeasureSpec.getSize(widthMeasureSpec);
            FrameLayout.LayoutParams titleParams = (FrameLayout.LayoutParams) titleView.getLayoutParams();
            int minMargin = Math.min(Math.max(0, size - AndroidUtilities.dp(146.0f)), valueView.finalWidth())
                    + AndroidUtilities.dp(29.0f);
            if (LocaleController.isRTL) {
                titleParams.leftMargin = minMargin;
            } else {
                titleParams.rightMargin = minMargin;
            }
            FrameLayout.LayoutParams seekParams = (FrameLayout.LayoutParams) seekBar.getLayoutParams();
            int seekHeight = AndroidUtilities.dp(30.0f);
            if (seekParams.height != seekHeight) {
                seekParams.height = seekHeight;
            }
            int extra = 0;
            int topMargin = AndroidUtilities.dp(extra + 28);
            if (seekParams.topMargin != topMargin) {
                seekParams.topMargin = topMargin;
            }
            super.onMeasure(
                    MeasureSpec.makeMeasureSpec(size, MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(62 + extra), MeasureSpec.EXACTLY));
        }

        @Override
        public void onSizeChanged(int w, int h, int oldw, int oldh) {
            super.onSizeChanged(w, h, oldw, oldh);
            if (w == oldw || pressed || endValue <= startValue) {
                return;
            }
            seekBar.setProgress((value - startValue) / (float) (endValue - startValue), false);
        }
    }

    public static final class SliderFactory extends UItem.UItemFactory<SliderView> {
        static {
            UItem.UItemFactory.setup(new SliderFactory());
        }

        public static UItem of(int id, String text, int min, int max, int step, int value,
                               boolean accent,
                               Utilities.CallbackReturn<Integer, CharSequence> formatter,
                               Utilities.Callback<Integer> onChanged,
                               Runnable onReleased) {
            UItem item = UItem.ofFactory(SliderFactory.class);
            item.id = id;
            item.text = text;
            item.intValue = value;
            item.accent = accent;
            item.object = new SliderData(min, max, (byte) step, formatter, onChanged, onReleased);
            return item;
        }

        @Override
        public SliderView createView(Context context, RecyclerListView listView, int currentAccount, int classGuid,
                               Theme.ResourcesProvider resourcesProvider) {
            return new SliderView(context, resourcesProvider);
        }

        @Override
        public void bindView(View view, UItem item, boolean divider, UniversalAdapter adapter,
                             UniversalRecyclerView listView) {
            SliderData data = (SliderData) item.object;
            boolean drawDivider = divider && !(listView != null && listView.hasSections());
            ((SliderView) view).bind(item.text, data.min, data.max, data.step, item.intValue,
                    !item.accent, data.formatter, data.onChanged, data.onReleased, drawDivider);
        }

        @Override
        public boolean contentsEquals(UItem a, UItem b) {
            return a.id == b.id && a.intValue == b.intValue && a.accent == b.accent
                    && TextUtils.equals(a.text, b.text);
        }

        @Override
        public boolean equals(UItem a, UItem b) {
            return a.id == b.id;
        }

        @Override
        public boolean isClickable() {
            return false;
        }
    }

    public static final class CheckCell extends FrameLayout implements Theme.Colorable {
        private final Theme.ResourcesProvider resourcesProvider;
        public final CheckBox2 checkBox;
        public final ImageView iconView;
        public final TextView titleView;
        public final ImageView reorderView;
        public boolean divider;
        public boolean hasIconBackground;
        public int topColor;
        public int bottomColor;

        public CheckCell(Context context, Theme.ResourcesProvider resourcesProvider) {
            super(context);
            this.resourcesProvider = resourcesProvider;
            setWillNotDraw(false);

            CheckBox2 cb = new CheckBox2(context, 21, resourcesProvider);
            checkBox = cb;
            cb.setDrawUnchecked(true);
            cb.setDrawBackgroundAsArc(10);
            addView(cb, LayoutHelper.createFrame(24, 24.0f,
                    (LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT) | Gravity.CENTER_VERTICAL,
                    20.0f, 0.0f, 20.0f, 0.0f));

            ImageView image = new ImageView(context);
            iconView = image;
            image.setScaleType(ImageView.ScaleType.CENTER);
            addView(image, LayoutHelper.createFrame(24, 24.0f,
                    (LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT) | Gravity.CENTER_VERTICAL,
                    60.0f, 0.0f, 60.0f, 0.0f));

            TextView text = new TextView(context);
            titleView = text;
            text.setTextSize(1, 16.0f);
            text.setLines(1);
            text.setEllipsize(TextUtils.TruncateAt.END);
            text.setGravity((LocaleController.isRTL ? Gravity.RIGHT : Gravity.LEFT) | Gravity.CENTER_VERTICAL);
            boolean rtl = LocaleController.isRTL;
            addView(text, LayoutHelper.createFrame(-1, -1.0f, 55,
                    rtl ? 56.0f : 100.0f, 0.0f, rtl ? 100.0f : 56.0f, 0.0f));

            ImageView reorder = new ImageView(context);
            reorderView = reorder;
            reorder.setScaleType(ImageView.ScaleType.CENTER);
            reorder.setImageResource(R.drawable.list_reorder);
            reorder.setContentDescription(LocaleController.getString(R.string.FilterReorder));
            addView(reorder, LayoutHelper.createFrame(50, -1.0f,
                    (LocaleController.isRTL ? Gravity.LEFT : Gravity.RIGHT) | Gravity.CENTER_VERTICAL,
                    3.0f, 0.0f, 3.0f, 0.0f));
            updateColors();
        }

        public void setChecked(boolean checked) {
            checkBox.setChecked(checked, true);
            setCheckedVisual(checked, true);
        }

        public void setCheckedVisual(boolean checked, boolean animated) {
            float alpha = checked ? 1.0f : 0.5f;
            if (animated) {
                iconView.animate().alpha(alpha).setDuration(180L).start();
                titleView.animate().alpha(alpha).setDuration(180L).start();
            } else {
                iconView.animate().cancel();
                titleView.animate().cancel();
                iconView.setAlpha(alpha);
                titleView.setAlpha(alpha);
            }
        }

        public void setOnReorderTouchListener(View.OnTouchListener listener) {
            reorderView.setOnTouchListener(listener);
        }

        public void updateIconColor() {
            if (hasIconBackground) {
                int top = topColor;
                int bottom = bottomColor;
                int blended = ColorUtils.blendARGB(top, bottom, 0.5f);
                iconView.setColorFilter(new PorterDuffColorFilter(blended, PorterDuff.Mode.SRC_IN));
            } else {
                iconView.setColorFilter(new PorterDuffColorFilter(
                        Theme.getColor(Theme.key_windowBackgroundWhiteGrayIcon, resourcesProvider),
                        PorterDuff.Mode.MULTIPLY));
            }
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            if (divider) {
                canvas.drawLine(
                        LocaleController.isRTL ? 0.0f : AndroidUtilities.dp(100.0f),
                        getMeasuredHeight() - 1,
                        getMeasuredWidth() - (LocaleController.isRTL ? AndroidUtilities.dp(100.0f) : 0),
                        getMeasuredHeight() - 1,
                        Theme.dividerPaint);
            }
        }

        @Override
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
            super.onInitializeAccessibilityNodeInfo(info);
            info.setClassName("android.widget.CheckBox");
            info.setCheckable(true);
            info.setChecked(checkBox.isChecked());
            info.setContentDescription(titleView.getText());
        }

        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            super.onMeasure(
                    MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(widthMeasureSpec), MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(50.0f), MeasureSpec.EXACTLY));
        }

        @Override
        public void updateColors() {
            checkBox.setColor(Theme.key_checkbox, Theme.key_windowBackgroundWhiteGrayIcon, Theme.key_checkboxCheck);
            updateIconColor();
            if (iconView.getBackground() instanceof SettingsActivity.SettingCell.Background) {
                ((SettingsActivity.SettingCell.Background) iconView.getBackground()).updateColors();
            }
            titleView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider));
            reorderView.setColorFilter(new PorterDuffColorFilter(
                    Theme.getColor(Theme.key_stickers_menu, resourcesProvider), PorterDuff.Mode.MULTIPLY));
        }

        @Override
        public void addColorKeys(HashSet<Integer> colors) {
        }
    }

    public static final class CheckFactory extends UItem.UItemFactory<CheckCell> {
        static {
            UItem.UItemFactory.setup(new CheckFactory());
        }

        public static UItem of(int id, String text, int iconResId, int colorTop, int colorBottom,
                               boolean checked) {
            UItem item = UItem.ofFactory(CheckFactory.class);
            item.id = id;
            item.text = text;
            item.iconResId = iconResId;
            item.checked = checked;
            item.longValue = ((long) colorBottom << 32) | (colorTop & 0xffffffffL);
            return item;
        }

        @Override
        public CheckCell createView(Context context, RecyclerListView listView, int currentAccount, int classGuid,
                               Theme.ResourcesProvider resourcesProvider) {
            return new CheckCell(context, resourcesProvider);
        }

        @Override
        public void bindView(View view, UItem item, boolean divider, UniversalAdapter adapter,
                             UniversalRecyclerView listView) {
            CheckCell cell = (CheckCell) view;
            CharSequence text = item.text;
            int iconResId = item.iconResId;
            int colorTop = (int) item.longValue;
            int colorBottom = (int) (item.longValue >>> 32);
            boolean checked = item.checked;
            boolean textEqual = TextUtils.equals(cell.titleView.getText(), text);
            cell.titleView.setText(text);
            cell.iconView.setImageResource(iconResId);
            boolean hasBg = colorTop != 0 || colorBottom != 0;
            cell.hasIconBackground = hasBg;
            cell.topColor = colorTop;
            cell.bottomColor = colorBottom;
            cell.iconView.setScaleType(hasBg ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER);
            if (hasBg) {
                SettingsActivity.SettingCell.Background background = new SettingsActivity.SettingCell.Background();
                background.setColor(colorTop, colorBottom);
                Theme.ResourcesProvider provider = cell.resourcesProvider;
                background.setDrawBorder(provider != null ? provider.isDark() : Theme.isCurrentThemeDark());
                cell.iconView.setPadding(AndroidUtilities.dp(3.0f), AndroidUtilities.dp(3.0f),
                        AndroidUtilities.dp(3.0f), AndroidUtilities.dp(3.0f));
                cell.iconView.setBackground(background);
            } else {
                cell.iconView.setPadding(0, 0, 0, 0);
                cell.iconView.setBackground(null);
            }
            cell.updateIconColor();
            cell.checkBox.setChecked(checked, textEqual);
            cell.setCheckedVisual(checked, textEqual);
            cell.divider = divider;
            cell.invalidate();
            cell.setOnReorderTouchListener((v, event) -> {
                if (event.getAction() == MotionEvent.ACTION_DOWN && listView != null
                        && listView.itemTouchHelper != null) {
                    listView.itemTouchHelper.startDrag(listView.getChildViewHolder(cell));
                }
                return false;
            });
        }

        @Override
        public boolean contentsEquals(UItem a, UItem b) {
            return a.id == b.id && a.checked == b.checked && a.longValue == b.longValue
                    && TextUtils.equals(a.text, b.text);
        }

        @Override
        public boolean equals(UItem a, UItem b) {
            return a.id == b.id;
        }
    }
}
