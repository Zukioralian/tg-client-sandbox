package org.telegram.ui.Opexgram;

import static org.telegram.messenger.LocaleController.formatString;
import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.OpexgramRounding;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.SlideIntChooseView;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

/** Settings screen for the Opexgram unified rounding feature. */
public class RoundingSettingsFragment extends UniversalFragment {

    private static final int ID_ENABLED = 1;
    private static final int ID_PRESET = 2;
    private static final int ID_GLOBAL = 3;
    private static final int ID_MODE = 4;
    private static final int ID_CATEGORY_BASE = 100;

    private static final int[] CATEGORY_LABELS = {
        R.string.OpexgramRoundingAvatars,
        R.string.OpexgramRoundingFields,
        R.string.OpexgramRoundingInput,
        R.string.OpexgramRoundingHeader,
        R.string.OpexgramRoundingSheets,
        R.string.OpexgramRoundingButtons
    };

    private static final int[] PRESET_LABELS = {
        R.string.OpexgramRoundingPresetSquare,
        R.string.OpexgramRoundingPresetSoft,
        R.string.OpexgramRoundingPresetSquircle,
        R.string.OpexgramRoundingPresetRound
    };

    private RoundingPreviewView previewView;
    private boolean pendingCategoryChange;

    @Override
    public View createView(Context context) {
        View view = super.createView(context);

        actionBar.createMenu().addItem(0, R.drawable.ic_ab_other)
            .addSubItem(1, R.drawable.msg_reset, getString(R.string.OpexgramRoundingReset));
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                } else if (id == 1) {
                    showResetDialog();
                }
            }
        });

        previewView = new RoundingPreviewView(context, getResourceProvider());
        contentView.addView(previewView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 184, Gravity.TOP));
        listView.setSections();
        listView.setClipToPadding(true);
        listView.setPadding(0, AndroidUtilities.dp(184), 0, 0);
        return view;
    }

    @Override
    protected CharSequence getTitle() {
        return getString(R.string.OpexgramRounding);
    }

    private static String formatValue(int value) {
        if (OpexgramRounding.isAbsoluteMode()) {
            return formatString(R.string.OpexgramValueDp, value);
        }
        return value + "%";
    }

    private static String getPresetLabel(int index) {
        if (index >= 0 && index < PRESET_LABELS.length) {
            return getString(PRESET_LABELS[index]);
        }
        return getString(R.string.OpexgramRoundingPresetCustom);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asCheck(ID_ENABLED, getString(R.string.OpexgramRoundingEnabled))
            .setChecked(OpexgramRounding.isEnabled()));
        if (!OpexgramRounding.isEnabled()) {
            items.add(UItem.asShadow(null));
            return;
        }

        final int presetIndex = OpexgramRounding.getPresetIndex();
        items.add(UItem.asButton(ID_PRESET, getString(R.string.OpexgramRoundingPreset), getPresetLabel(presetIndex)));

        items.add(UItem.asHeader(getString(R.string.OpexgramRoundingGlobal)));
        items.add(UItem.asIntSlideView(
            0,
            0,
            OpexgramRounding.getGlobalValue(),
            OpexgramRounding.getMaxValue(),
            value -> formatValue(value),
            value -> {
                OpexgramRounding.setGlobalValue(value);
                invalidatePreview();
                refreshList();
                notifyInterfaceChanged();
            }
        ));

        items.add(UItem.asButton(
            ID_MODE,
            getString(R.string.OpexgramRoundingMode),
            getString(OpexgramRounding.isAbsoluteMode()
                ? R.string.OpexgramRoundingModeAbsolute
                : R.string.OpexgramRoundingModeScale)
        ));
        items.add(UItem.asShadow(getString(R.string.OpexgramRoundingPresetInfo)));

        items.add(UItem.asHeader(getString(R.string.OpexgramRoundingCategories)));
        for (int category = 0; category < OpexgramRounding.CATEGORY_COUNT; category++) {
            final int cat = category;
            final boolean following = OpexgramRounding.isFollowing(category);
            final UItem row = UItem.asButton(
                ID_CATEGORY_BASE + category,
                getString(CATEGORY_LABELS[category]),
                formatValue(OpexgramRounding.getCategoryValue(category))
            );
            if (following) {
                row.onBind(v -> {
                    if (v instanceof TextCell) {
                        ((TextCell) v).valueTextView.setTextColor(
                            Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, getResourceProvider())
                        );
                    }
                });
            }
            items.add(row);
        }
        items.add(UItem.asShadow(getString(R.string.OpexgramRoundingCategoriesInfo)));
    }

    private void invalidatePreview() {
        if (previewView != null) {
            previewView.invalidate();
        }
    }

    private void refreshList() {
        if (listView != null && listView.adapter != null) {
            listView.adapter.update(true);
        }
    }

    private void notifyInterfaceChanged() {
        final INavigationLayout layout = getParentLayout();
        if (layout != null) {
            layout.rebuildAllFragmentViews(false, false);
        }
        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.reloadInterface);
    }

    private void showResetDialog() {
        final Context context = getContext();
        if (context == null) {
            return;
        }
        new AlertDialog.Builder(context, getResourceProvider())
            .setTitle(getString(R.string.OpexgramRoundingResetTitle))
            .setMessage(getString(R.string.OpexgramRoundingResetMessage))
            .setNegativeButton(getString(R.string.Cancel), null)
            .setPositiveButton(getString(R.string.Reset), (dialog, which) -> {
                OpexgramRounding.reset();
                invalidatePreview();
                refreshList();
                notifyInterfaceChanged();
            })
            .show();
    }

    private void showPresetOptions(View view) {
        final int current = OpexgramRounding.getPresetIndex();
        final ItemOptions options = ItemOptions.makeOptions(this, view);
        for (int i = 0; i < PRESET_LABELS.length; i++) {
            final int index = i;
            options.addChecked(current == i, getString(PRESET_LABELS[i]), () -> {
                OpexgramRounding.setPreset(index);
                invalidatePreview();
                refreshList();
                notifyInterfaceChanged();
            });
        }
        options.show();
    }

    private void showModeOptions(View view) {
        final boolean absolute = OpexgramRounding.isAbsoluteMode();
        final ItemOptions options = ItemOptions.makeOptions(this, view);
        options.addChecked(absolute, getString(R.string.OpexgramRoundingModeAbsolute), () -> {
            if (!OpexgramRounding.isAbsoluteMode()) {
                OpexgramRounding.setAbsoluteMode(true);
                invalidatePreview();
                refreshList();
                notifyInterfaceChanged();
            }
        });
        options.addChecked(!absolute, getString(R.string.OpexgramRoundingModeScale), () -> {
            if (OpexgramRounding.isAbsoluteMode()) {
                OpexgramRounding.setAbsoluteMode(false);
                invalidatePreview();
                refreshList();
                notifyInterfaceChanged();
            }
        });
        options.show();
    }

    private void showCategoryOptions(int category, View view) {
        final Context context = getContext();
        if (context == null) {
            return;
        }
        final int max = OpexgramRounding.getMaxValue();
        final SlideIntChooseView slider = new SlideIntChooseView(context, getResourceProvider());
        slider.setLabel(getString(CATEGORY_LABELS[category]));
        slider.set(
            OpexgramRounding.getCategoryValue(category),
            SlideIntChooseView.Options.make(0, 0, max, value -> formatValue(value)),
            value -> {
                OpexgramRounding.setCategoryValue(category, value);
                invalidatePreview();
                pendingCategoryChange = true;
            }
        );
        slider.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
            @Override
            public void onViewAttachedToWindow(View v) {
            }

            @Override
            public void onViewDetachedFromWindow(View v) {
                if (pendingCategoryChange) {
                    pendingCategoryChange = false;
                    refreshList();
                    notifyInterfaceChanged();
                }
            }
        });

        final ItemOptions options = ItemOptions.makeOptions(this, view);
        options.setMinWidth(280).setDimAlpha(0);
        final TextView title = new TextView(context);
        title.setText(getString(CATEGORY_LABELS[category]));
        title.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 16);
        title.setTypeface(AndroidUtilities.getTypeface("fonts/rmedium.ttf"));
        title.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, getResourceProvider()));
        title.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(8), AndroidUtilities.dp(16), 0);
        options.addView(title);
        options.addView(slider);
        options.addGap();
        options.addChecked(OpexgramRounding.isFollowing(category), getString(R.string.OpexgramRoundingFollowShape), () -> {
            OpexgramRounding.setFollow(category);
            invalidatePreview();
            refreshList();
            notifyInterfaceChanged();
        });
        options.show();
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == ID_ENABLED) {
            OpexgramRounding.setEnabled(!OpexgramRounding.isEnabled());
            invalidatePreview();
            refreshList();
            notifyInterfaceChanged();
            return;
        }
        if (item.id == ID_PRESET) {
            showPresetOptions(view);
            return;
        }
        if (item.id == ID_MODE) {
            showModeOptions(view);
            return;
        }
        if (item.id >= ID_CATEGORY_BASE && item.id < ID_CATEGORY_BASE + OpexgramRounding.CATEGORY_COUNT) {
            showCategoryOptions(item.id - ID_CATEGORY_BASE, view);
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        if (item.id >= ID_CATEGORY_BASE && item.id < ID_CATEGORY_BASE + OpexgramRounding.CATEGORY_COUNT) {
            final int category = item.id - ID_CATEGORY_BASE;
            if (!OpexgramRounding.isFollowing(category)) {
                OpexgramRounding.setFollow(category);
                invalidatePreview();
                refreshList();
                notifyInterfaceChanged();
                return true;
            }
        }
        return false;
    }

    @Override
    public void onPause() {
        super.onPause();
        if (pendingCategoryChange) {
            pendingCategoryChange = false;
            refreshList();
            notifyInterfaceChanged();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshList();
    }
}
