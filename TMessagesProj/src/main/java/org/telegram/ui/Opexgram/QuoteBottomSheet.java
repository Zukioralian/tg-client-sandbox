package org.telegram.ui.Opexgram;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.ScaleStateListAnimator;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

public class QuoteBottomSheet extends BottomSheet {

    private static final int[] HIDE_FLAGS = {
            OpexgramQuotePrefs.HIDE_NAME,
            OpexgramQuotePrefs.HIDE_AVATAR,
            OpexgramQuotePrefs.HIDE_MEDIA,
            OpexgramQuotePrefs.HIDE_REACTIONS,
            OpexgramQuotePrefs.HIDE_TIME,
            OpexgramQuotePrefs.HIDE_STATUS
    };

    private static final int[] HIDE_ICONS = {
            R.drawable.msg_contacts_name,
            R.drawable.msg_openprofile,
            R.drawable.menu_photo_off_24,
            R.drawable.msg_reactions,
            R.drawable.msg_contacts_time,
            R.drawable.msg_markread
    };

    private static final int[] HIDE_STRINGS = {
            R.string.OpexgramQuoteHideName,
            R.string.OpexgramQuoteHideAvatar,
            R.string.OpexgramQuoteHideMedia,
            R.string.OpexgramQuoteHideReactions,
            R.string.OpexgramQuoteHideTime,
            R.string.OpexgramQuoteHideStatus
    };

    private final ChatActivity chatActivity;
    private final ArrayList<MessageObject> messages;
    private final ImageView previewImage;
    private final ImageView[] toggleIcons = new ImageView[6];
    private Bitmap previewBitmap;

    public QuoteBottomSheet(ChatActivity chatActivity, ArrayList<MessageObject> messages) {
        super(chatActivity.getParentActivity(), false, chatActivity.getResourceProvider());
        this.chatActivity = chatActivity;
        this.messages = messages;

        OpexgramQuotePrefs.ensureLoaded();
        Context context = getContext();
        int bgColor = getThemedColor(Theme.key_dialogBackground);
        int textColor = getThemedColor(Theme.key_dialogTextBlack);
        setBackgroundColor(bgColor);
        fixNavigationBar(bgColor);

        LinearLayout container = new LinearLayout(context);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(14), dp(10), dp(14), dp(12));

        FrameLayout previewBox = new FrameLayout(context);
        previewBox.setMinimumHeight(dp(120));
        previewBox.setBackground(Theme.createRoundRectDrawable(dp(14), Theme.multAlpha(textColor, 0.06f)));
        previewBox.setClipToOutline(true);

        previewImage = new ImageView(context);
        previewImage.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        previewBox.addView(previewImage, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER));
        container.addView(previewBox, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        LinearLayout togglesRow = new LinearLayout(context);
        togglesRow.setOrientation(LinearLayout.HORIZONTAL);
        togglesRow.setGravity(Gravity.CENTER);
        for (int i = 0; i < 6; i++) {
            final int flag = HIDE_FLAGS[i];
            FrameLayout btn = new FrameLayout(context);
            String label = LocaleController.getString(HIDE_STRINGS[i]);
            btn.setContentDescription(label);
            if (Build.VERSION.SDK_INT >= 26) {
                btn.setTooltipText(label);
            }
            ImageView icon = new ImageView(context);
            icon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            icon.setImageResource(HIDE_ICONS[i]);
            btn.addView(icon, LayoutHelper.createFrame(20, 20, Gravity.CENTER));
            btn.setOnClickListener(v -> {
                OpexgramQuotePrefs.toggleHidden(flag);
                updateToggleStates();
                renderPreview();
            });
            ScaleStateListAnimator.apply(btn, 0.1f, 1.5f);
            togglesRow.addView(btn, LayoutHelper.createLinear(44, 34, 0, i == 0 ? 0 : 6, 0, 0, 0));
            toggleIcons[i] = icon;
        }
        container.addView(togglesRow, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL, 0, 12, 0, 0));

        ButtonWithCounterView sendBtn = new ButtonWithCounterView(context, true, resourcesProvider);
        sendBtn.setText(LocaleController.getString(R.string.Send), false);
        sendBtn.setOnClickListener(v -> {
            File out = savePreviewToFile();
            if (out != null) {
                dismiss();
                BulletinFactory.of(chatActivity).createSimpleBulletin(R.raw.ic_save_to_gallery, out.getName()).show();
            }
        });
        container.addView(sendBtn, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 48, 0, 14, 0, 0));

        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(container, new FrameLayout.LayoutParams(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        setCustomView(scrollView);

        updateToggleStates();
        renderPreview();
    }

    private void updateToggleStates() {
        int activeColor = getThemedColor(Theme.key_featuredStickers_addButton);
        int inactiveColor = getThemedColor(Theme.key_dialogTextGray3);
        for (int i = 0; i < 6; i++) {
            boolean active = (OpexgramQuotePrefs.hidden & HIDE_FLAGS[i]) != 0;
            toggleIcons[i].setColorFilter(new PorterDuffColorFilter(active ? activeColor : inactiveColor, PorterDuff.Mode.SRC_IN));
        }
    }

    private void renderPreview() {
        if (messages == null || messages.isEmpty()) {
            return;
        }
        int w = dp(320);
        int h = dp(120);
        Bitmap bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bmp);
        canvas.drawColor(OpexgramQuotePrefs.backgroundColor);
        if (previewBitmap != null && !previewBitmap.isRecycled()) {
            previewBitmap.recycle();
        }
        previewBitmap = bmp;
        previewImage.setImageBitmap(bmp);
    }

    private File savePreviewToFile() {
        if (previewBitmap == null) {
            return null;
        }
        try {
            File dir = new File(AndroidUtilities.getCacheDir(), "opexgram_quotes");
            if (!dir.exists()) {
                dir.mkdirs();
            }
            File file = new File(dir, "quote_" + System.currentTimeMillis() + ".png");
            try (FileOutputStream fos = new FileOutputStream(file)) {
                previewBitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            }
            return file;
        } catch (Throwable e) {
            FileLog.e(e);
            return null;
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        OpexgramQuotePrefs.flush();
        if (previewBitmap != null && !previewBitmap.isRecycled()) {
            previewBitmap.recycle();
            previewBitmap = null;
        }
    }
}
