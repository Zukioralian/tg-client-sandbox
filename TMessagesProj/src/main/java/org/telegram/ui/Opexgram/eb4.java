package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;

import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.Stars.ExplainStarsSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public abstract class eb4 {
    public static void a(LinearLayout linearLayout, Context context, Theme.ResourcesProvider resourcesProvider, int i, String str, String str2) {
        ExplainStarsSheet.FeatureCell featureCell = new ExplainStarsSheet.FeatureCell(context, 1, resourcesProvider);
        featureCell.set(i, str, str2);
        linearLayout.addView((View) featureCell, (ViewGroup.LayoutParams) LayoutHelper.createLinear(-1, -2, 0.0f, 0.0f, 0.0f, 8.0f));
    }

    public static void b(Context context, Theme.ResourcesProvider resourcesProvider, long j) {
        View imageView;
        if (context == null || !lb4.j()) {
            return;
        }
        int i = UserConfig.selectedAccount;
        BottomSheet.Builder builder = new BottomSheet.Builder(context, false, resourcesProvider);
        BottomSheet[] bottomSheetArr = new BottomSheet[1];
        LinearLayout m = of4.m(context, 1);
        m.setPadding(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(20.0f), AndroidUtilities.dp(16.0f), AndroidUtilities.dp(8.0f));
        long h = lb4.h(j);
        if (h == 0) {
            h = lb4.b.b;
        }
        if (h == 0) {
            ImageView icon = new ImageView(context);
            icon.setScaleType(ImageView.ScaleType.CENTER);
            icon.setImageResource(R.drawable.msg_premium_liststar);
            icon.setColorFilter(new PorterDuffColorFilter(uh4.g(resourcesProvider), PorterDuff.Mode.SRC_IN));
            icon.setBackground(Theme.createCircleDrawable(AndroidUtilities.dp(100.0f), Theme.getColor(Theme.key_featuredStickers_addButton, resourcesProvider)));
            imageView = icon;
        } else {
            BackupImageView backupImageView = new BackupImageView(context);
            backupImageView.setAnimatedEmojiDrawable(new AnimatedEmojiDrawable(24, i, h));
            ColorDrawable colorDrawable = ua4.a;
            backupImageView.setEmojiColorFilter(new PorterDuffColorFilter(Theme.getColor(Theme.key_chats_verifiedBackground, resourcesProvider), PorterDuff.Mode.SRC_IN));
            imageView = backupImageView;
        }
        m.addView(imageView, LayoutHelper.createLinear(100, 100, 1, 0, 0, 0, 9));
        int i2 = Theme.key_dialogTextBlack;
        TextView makeTextView = TextHelper.makeTextView(context, 20.0f, i2, true, resourcesProvider);
        makeTextView.setGravity(17);
        makeTextView.setText(LocaleController.getString(R.string.OpexgramBadgeSheetTitle));
        m.addView(makeTextView, LayoutHelper.createLinear(-1, -2, 32.0f, 0.0f, 32.0f, 6.0f));
        TextView makeTextView2 = TextHelper.makeTextView(context, 14.0f, i2, false, resourcesProvider);
        makeTextView2.setGravity(17);
        makeTextView2.setText(LocaleController.getString(R.string.OpexgramBadgeSheetSubtitle));
        m.addView(makeTextView2, LayoutHelper.createLinear(-1, -2, 32.0f, 0.0f, 32.0f, 24.0f));
        a(m, context, resourcesProvider, R.drawable.msg_smile_status, LocaleController.getString(R.string.OpexgramBadgeSheetStep1Title), LocaleController.formatString(R.string.OpexgramBadgeSheetStep1Text, new Object[]{lb4.g(1)}));
        a(m, context, resourcesProvider, R.drawable.msg_bot, LocaleController.getString(R.string.OpexgramBadgeSheetStep2Title), LocaleController.getString(R.string.OpexgramBadgeSheetStep2Text));
        a(m, context, resourcesProvider, R.drawable.msg_emoji_stickers, LocaleController.getString(R.string.OpexgramBadgeSheetStep3Title), LocaleController.getString(R.string.OpexgramBadgeSheetStep3Text));
        ButtonWithCounterView q = of4.q(context, resourcesProvider);
        boolean z = lb4.o() == 0 && !TextUtils.isEmpty(lb4.e(1));
        q.setText(LocaleController.getString(z ? R.string.OpexgramBadgeSheetButton : R.string.Close), false);
        q.setOnClickListener(new p81(z, bottomSheetArr, q, context));
        m.addView(q, LayoutHelper.createLinear(-1, 48, 7, 0, 13, 0, 4));
        builder.setCustomView(m);
        BottomSheet create = builder.create();
        bottomSheetArr[0] = create;
        create.useBackgroundTopPadding = false;
        create.fixNavigationBar();
        bottomSheetArr[0].show();
    }
}
