package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.StickerImageView;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.Stars.ExplainStarsSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public abstract class w84 {

    public static void a(LinearLayout layout, Activity activity, Theme.ResourcesProvider resourcesProvider, int iconRes, int titleRes, int textRes) {
        ExplainStarsSheet.FeatureCell cell = new ExplainStarsSheet.FeatureCell(activity, 1, resourcesProvider);
        cell.set(iconRes, LocaleController.getString(titleRes), LocaleController.getString(textRes));
        layout.addView(cell, LayoutHelper.createLinear(-1, -2, 0f, 0f, 0f, 6.0f));
    }

    public static void b(we4 fragment, Runnable onDone) {
        Activity activity = fragment.getParentActivity();
        if (activity == null) {
            return;
        }
        Theme.ResourcesProvider resourcesProvider = fragment.getResourceProvider();
        BottomSheet[] sheetHolder = new BottomSheet[1];
        LinearLayout layout = new LinearLayout(activity);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(14.0f), AndroidUtilities.dp(16.0f), AndroidUtilities.dp(8.0f));

        StickerImageView stickerView = new StickerImageView(activity, fragment.getCurrentAccount());
        stickerView.setStickerPackName("UtyaDuck");
        stickerView.setStickerNum(244);
        layout.addView(stickerView, LayoutHelper.createLinear(96, 96, Gravity.CENTER_HORIZONTAL, 0, 0, 0, 12));

        TextView titleView = TextHelper.makeTextView(activity, 20.0f, Theme.key_dialogTextBlack, true, resourcesProvider);
        titleView.setGravity(Gravity.CENTER);
        titleView.setText(LocaleController.getString(R.string.OpexgramAiSetupTitle));
        layout.addView(titleView, LayoutHelper.createLinear(-1, -2, 12.0f, 0f, 12.0f, 6.0f));

        TextView subtitleView = TextHelper.makeTextView(activity, 14.0f, Theme.key_dialogTextGray2, false, resourcesProvider);
        subtitleView.setGravity(Gravity.CENTER);
        subtitleView.setText(LocaleController.getString(R.string.OpexgramAiSetupSubtitle));
        layout.addView(subtitleView, LayoutHelper.createLinear(-1, -2, 12.0f, 0f, 12.0f, 20.0f));

        a(layout, activity, resourcesProvider, R.drawable.msg_secret, R.string.OpexgramAiSetupStep1Title, R.string.OpexgramAiSetupStep1Text);
        a(layout, activity, resourcesProvider, R.drawable.msg_edit, R.string.OpexgramAiSetupStep2Title, R.string.OpexgramAiSetupStep2Text);
        a(layout, activity, resourcesProvider, R.drawable.msg_retry, R.string.OpexgramAiSetupStep3Title, R.string.OpexgramAiSetupStep3Text);

        ButtonWithCounterView pasteButton = new ButtonWithCounterView(activity, resourcesProvider);
        pasteButton.setText(LocaleController.getString(R.string.OpexgramAiSetupPaste), false);
        pasteButton.setOnClickListener(new gb2(sheetHolder, fragment, onDone, (byte) 9));
        layout.addView(pasteButton, LayoutHelper.createLinear(-1, 48, Gravity.FILL_HORIZONTAL, 0, 12, 0, 0));

        ButtonWithCounterView settingsButton = new ButtonWithCounterView(activity, false, resourcesProvider);
        settingsButton.setText(LocaleController.getString(R.string.OpexgramAiSetupSettings), false);
        settingsButton.setOnClickListener(new v84(sheetHolder, fragment, (byte) 0));
        layout.addView(settingsButton, LayoutHelper.createLinear(-1, 48, Gravity.FILL_HORIZONTAL, 0, 0, 0, 0));

        BottomSheet.Builder builder = new BottomSheet.Builder(activity, false, resourcesProvider);
        builder.setCustomView(layout);
        BottomSheet sheet = builder.create();
        sheetHolder[0] = sheet;
        sheet.useBackgroundTopPadding = false;
        sheet.fixNavigationBar();
        fragment.showDialog(sheetHolder[0]);
    }
}
