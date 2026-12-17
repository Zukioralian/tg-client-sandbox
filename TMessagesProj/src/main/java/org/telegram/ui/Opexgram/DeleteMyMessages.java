package org.telegram.ui.Opexgram;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AvatarDrawable;
import org.telegram.ui.Components.AvatarsImageView;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.StickerImageView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

import java.util.ArrayList;
import java.util.List;

public class DeleteMyMessages {

    private static volatile Job activeJob;

    public static void start(BaseFragment fragment, List<Long> dialogs) {
        start(fragment, dialogs, 0);
    }

    private static void start(BaseFragment fragment, List<Long> dialogs, int retryIndex) {
        if (fragment == null || fragment.getParentActivity() == null || dialogs == null || dialogs.isEmpty()) {
            return;
        }
        ArrayList<Long> list = new ArrayList<>(dialogs);
        if (retryIndex == 0 && activeJob != null && !activeJob.finished) {
            UI ui = new UI(fragment);
            activeJob.ui = ui;
            ui.attach(activeJob);
            return;
        }

        Activity activity = fragment.getParentActivity();
        Theme.ResourcesProvider resourcesProvider = fragment.getResourceProvider();

        LinearLayout container = new LinearLayout(activity);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(16), dp(20), dp(16), dp(8));

        container.addView(createStickerHeader(110, fragment), LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL, 0, 0, 0, 8));

        TextView titleView = new TextView(activity);
        titleView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 20);
        titleView.setTypeface(AndroidUtilities.bold());
        titleView.setGravity(Gravity.CENTER);
        titleView.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, resourcesProvider));
        titleView.setText(LocaleController.getString(R.string.OpexgramDeleteMyMessagesTitle));
        container.addView(titleView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL, 8, 4, 8, 12));

        LinearLayout avatarRow = new LinearLayout(activity);
        avatarRow.setOrientation(LinearLayout.HORIZONTAL);
        avatarRow.setGravity(Gravity.CENTER_VERTICAL);
        avatarRow.setBackground(Theme.createRoundRectDrawable(dp(14), Theme.getColor(Theme.key_groupcreate_spanBackground, resourcesProvider)));
        avatarRow.setPadding(dp(2), dp(2), dp(12), dp(2));

        int account = fragment.getCurrentAccount();
        if (list.size() == 1) {
            long dialogId = list.get(0);
            BackupImageView avatarView = new BackupImageView(activity);
            avatarView.setRoundRadius(dp(14));
            AvatarDrawable avatarDrawable = new AvatarDrawable();
            String name = "";
            if (DialogObject.isUserDialog(dialogId)) {
                TLRPC.User user = MessagesController.getInstance(account).getUser(dialogId);
                if (user != null) {
                    avatarDrawable.setInfo(account, user);
                    avatarView.setForUserOrChat(user, avatarDrawable);
                    name = UserObject.getUserName(user);
                }
            } else {
                TLRPC.Chat chat = MessagesController.getInstance(account).getChat(-dialogId);
                if (chat != null) {
                    avatarDrawable.setInfo(account, chat);
                    avatarView.setForUserOrChat(chat, avatarDrawable);
                    name = chat.title;
                }
            }
            avatarRow.addView(avatarView, LayoutHelper.createLinear(28, 28, 0, 0, 8, 0));

            TextView nameView = new TextView(activity);
            nameView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
            nameView.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, resourcesProvider));
            nameView.setSingleLine(true);
            nameView.setEllipsize(TextUtils.TruncateAt.END);
            nameView.setText(name);
            avatarRow.addView(nameView, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT));
        } else {
            AvatarsImageView avatarsView = new AvatarsImageView(activity, false);
            int count = Math.min(3, list.size());
            avatarsView.setCount(count);
            for (int i = 0; i < count; i++) {
                long dialogId = list.get(i);
                TLObject obj = DialogObject.isUserDialog(dialogId)
                        ? MessagesController.getInstance(account).getUser(dialogId)
                        : MessagesController.getInstance(account).getChat(-dialogId);
                avatarsView.setObject(i, account, obj);
            }
            avatarsView.commitTransition(false);
            avatarRow.addView(avatarsView, LayoutHelper.createLinear(28 + (count - 1) * 14, 28, 0, 0, 8, 0));

            TextView countView = new TextView(activity);
            countView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
            countView.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, resourcesProvider));
            countView.setText(LocaleController.formatPluralString("Chats", list.size()));
            avatarRow.addView(countView, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT));
        }
        container.addView(avatarRow, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, 32, Gravity.CENTER_HORIZONTAL, 0, 0, 0, 16));

        addInfoRow(container, activity, resourcesProvider, R.drawable.msg_groups, LocaleController.getString(R.string.OpexgramDeleteMyMessagesInfo1));
        addInfoRow(container, activity, resourcesProvider, R.drawable.msg_block, LocaleController.getString(R.string.OpexgramDeleteMyMessagesInfo2));

        BottomSheet.Builder builder = new BottomSheet.Builder(activity, false, resourcesProvider);
        builder.setCustomView(container);
        BottomSheet bottomSheet = builder.create();
        bottomSheet.fixNavigationBar(Theme.getColor(Theme.key_dialogBackground, resourcesProvider));

        TimerButton deleteButton = new TimerButton(activity, resourcesProvider);
        deleteButton.setColor(Theme.getColor(Theme.key_text_RedBold, resourcesProvider));
        deleteButton.setText(LocaleController.getString(R.string.Delete), false);
        deleteButton.setOnClickListener(v -> {
            if (deleteButton.isTimerActive()) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP, HapticFeedbackConstants.FLAG_IGNORE_GLOBAL_SETTING);
                AndroidUtilities.shakeViewSpring(v, -6f);
                return;
            }
            int[] loc = new int[2];
            v.getLocationInWindow(loc);
            LaunchActivity.makeRipple(loc[0] + v.getWidth() / 2f, loc[1] + v.getHeight() / 2f, 1.5f);
            bottomSheet.dismiss();
            runCleanup(fragment, list, 0);
        });
        container.addView(deleteButton, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 48, 0, 12, 0, 8));

        ButtonWithCounterView cancelButton = new ButtonWithCounterView(activity, false, resourcesProvider);
        cancelButton.setText(LocaleController.getString(R.string.Cancel), false);
        cancelButton.setOnClickListener(v -> bottomSheet.dismiss());
        container.addView(cancelButton, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 48, 0, 0, 0, 4));

        if (fragment.showDialog(bottomSheet) == null) {
            if (retryIndex < 10) {
                AndroidUtilities.runOnUIThread(() -> start(fragment, list, retryIndex + 1), 200);
            }
        } else {
            deleteButton.setTimer(20, null);
        }
    }

    private static void addInfoRow(LinearLayout parent, Context context, Theme.ResourcesProvider resourcesProvider, int iconRes, String text) {
        LinearLayout row = new LinearLayout(context);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(4), dp(6), dp(4), dp(6));

        ImageView icon = new ImageView(context);
        icon.setImageResource(iconRes);
        icon.setColorFilter(Theme.getColor(Theme.key_dialogTextGray3, resourcesProvider));
        row.addView(icon, LayoutHelper.createLinear(24, 24, 0, 0, 16, 0));

        TextView label = new TextView(context);
        label.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
        label.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, resourcesProvider));
        label.setText(text);
        row.addView(label, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        parent.addView(row, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
    }

    private static void runCleanup(BaseFragment fragment, ArrayList<Long> dialogs, int flag) {
        if (flag == 0) {
            AndroidUtilities.runOnUIThread(() -> runCleanup(fragment, dialogs, 1));
            return;
        }
        if (fragment == null || fragment.getParentActivity() == null) {
            return;
        }
        UI ui = new UI(fragment);
        Job job;
        synchronized (Job.class) {
            if (activeJob != null && !activeJob.finished) {
                job = null;
            } else {
                job = new Job(fragment.getCurrentAccount(), dialogs, ui);
                activeJob = job;
                job.advance();
            }
        }
        if (job == null) {
            BulletinFactory.of(fragment).createErrorBulletin(LocaleController.getString(R.string.OpexgramDeleteMyMessagesBusy)).show();
        } else {
            ui.attach(job);
        }
    }

    public static FrameLayout createStickerHeader(int sizeDp, BaseFragment fragment) {
        Context context = fragment.getParentActivity();
        FrameLayout frame = new FrameLayout(context);
        StickerImageView stickerView = new StickerImageView(context, fragment.getCurrentAccount());
        stickerView.setStickerPackName("UtyaDuckFull");
        stickerView.setStickerNum(29);
        MediaDataController.getInstance(fragment.getCurrentAccount()).loadStickersByEmojiOrName("UtyaDuckFull", false, true);
        frame.addView(stickerView, LayoutHelper.createFrame(sizeDp, sizeDp, Gravity.CENTER));
        return frame;
    }

    public static String formatProgress(int chatIndex, int total, int deleted) {
        if (total <= 1) {
            return LocaleController.formatString(R.string.OpexgramDeleteMyMessagesProgress, deleted);
        }
        return LocaleController.formatString(R.string.OpexgramDeleteMyMessagesProgressChats, Math.min(chatIndex + 1, total), total, deleted);
    }

    private static class TimerButton extends ButtonWithCounterView {
        private final Path clipPath = new Path();
        private final RectF clipRect = new RectF();
        private long timerEndTime;
        private long timerDuration = 20000L;

        public TimerButton(Context context, Theme.ResourcesProvider resourcesProvider) {
            super(context, resourcesProvider);
        }

        @Override
        public void setTimer(int seconds, Runnable onFinish) {
            timerDuration = seconds * 1000L;
            timerEndTime = System.currentTimeMillis() + timerDuration;
            super.setTimer(seconds, onFinish);
        }

        public boolean isTimerActive() {
            return System.currentTimeMillis() < timerEndTime;
        }

        @Override
        protected void onDraw(Canvas canvas) {
            long remaining = timerEndTime - System.currentTimeMillis();
            if (remaining > 0 && timerDuration > 0) {
                float frac = Math.max(0f, Math.min(1f, 1f - remaining / (float) timerDuration));
                clipPath.reset();
                clipRect.set(0, 0, getWidth() * frac, getHeight());
                clipPath.addRoundRect(clipRect, dp(8), dp(8), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(clipPath);
                super.onDraw(canvas);
                canvas.restore();
                invalidate();
            } else {
                super.onDraw(canvas);
            }
        }
    }

    private static class UI {
        final BaseFragment fragment;
        AlertDialog dialog;
        boolean finished;

        UI(BaseFragment fragment) {
            this.fragment = fragment;
        }

        void attach(Job job) {
            if (finished || fragment == null || fragment.getParentActivity() == null) {
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(fragment.getParentActivity(), 2, fragment.getResourceProvider());
            builder.setTopView(createStickerHeader(130, fragment));
            builder.setTopHeight(150);
            builder.setMessage(formatProgress(job.currentIndex, job.dialogs.size(), job.deleted));
            builder.setCanceledOnTouchOutside(true);
            builder.setCancelable(true);
            builder.setPositiveButton(LocaleController.getString(R.string.OpexgramDeleteMyMessagesHide), (d, w) -> dialog = null);
            builder.setNegativeButton(LocaleController.getString(R.string.OpexgramDeleteMyMessagesStop), (d, w) -> {
                dialog = null;
                job.cancel();
            });
            builder.setOnCancelListener(d -> dialog = null);
            AlertDialog created = builder.create();
            dialog = fragment.showDialog(created);
            if (dialog == null) {
                created.show();
                dialog = created;
            }
            if (dialog != null) {
                dialog.setProgress(job.percent());
            }
        }

        void update(int currentIndex, int total, int deleted, int percent) {
            if (dialog != null) {
                dialog.setMessage(formatProgress(currentIndex, total, deleted));
                dialog.setProgress(percent);
            }
        }

        void finish() {
            finished = true;
            if (dialog != null) {
                try {
                    dialog.dismiss();
                } catch (Exception ignore) {
                }
                dialog = null;
            }
        }
    }

    private static class Job {
        final int account;
        final ArrayList<Long> dialogs;
        UI ui;
        int currentIndex = -1;
        int deleted;
        int failed;
        boolean cancelled;
        boolean finished;
        int requestId;
        long dialogId;
        TLRPC.InputPeer inputPeer;
        int offset;
        boolean useSearch;
        int total = -1;
        int loaded;

        Job(int account, ArrayList<Long> dialogs, UI ui) {
            this.account = account;
            this.dialogs = dialogs;
            this.ui = ui;
        }

        void advance() {
            if (cancelled) {
                return;
            }
            currentIndex++;
            if (currentIndex >= dialogs.size()) {
                finish();
                return;
            }
            dialogId = dialogs.get(currentIndex);
            offset = 0;
            useSearch = true;
            total = -1;
            loaded = 0;
            inputPeer = DialogObject.isEncryptedDialog(dialogId) ? null : MessagesController.getInstance(account).getInputPeer(dialogId);
            if (inputPeer == null) {
                failed++;
                advance();
            } else {
                send();
            }
        }

        void send() {
            TLObject req;
            if (useSearch) {
                TLRPC.TL_messages_search search = new TLRPC.TL_messages_search();
                search.peer = inputPeer;
                search.q = "";
                search.from_id = new TLRPC.TL_inputPeerSelf();
                search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                search.offset_id = offset;
                search.limit = 100;
                req = search;
            } else {
                TLRPC.TL_messages_getHistory history = new TLRPC.TL_messages_getHistory();
                history.peer = inputPeer;
                history.offset_id = offset;
                history.limit = 100;
                req = history;
            }
            requestId = ConnectionsManager.getInstance(account).sendRequest(req, (response, error) ->
                    AndroidUtilities.runOnUIThread(() -> onResponse(response, error)));
        }

        void onResponse(TLObject response, TLRPC.TL_error error) {
            requestId = 0;
            if (cancelled) {
                return;
            }
            if (!(response instanceof TLRPC.messages_Messages)) {
                if (useSearch) {
                    useSearch = false;
                    total = -1;
                    loaded = 0;
                    send();
                } else {
                    FileLog.e("MessageCleanup: loading " + dialogId + " failed: " + (error != null ? error.text : "empty response"));
                    failed++;
                    advance();
                }
                return;
            }
            TLRPC.messages_Messages res = (TLRPC.messages_Messages) response;
            ArrayList<TLRPC.Message> messages = res.messages;
            if (messages == null || messages.isEmpty()) {
                advance();
                return;
            }
            if (total < 0) {
                total = Math.max(res.count, messages.size());
            }
            loaded += messages.size();
            ArrayList<Integer> ids = new ArrayList<>();
            int minId = Integer.MAX_VALUE;
            for (int i = 0; i < messages.size(); i++) {
                TLRPC.Message msg = messages.get(i);
                if (msg != null && msg.id > 0) {
                    if (msg.id < minId) {
                        minId = msg.id;
                    }
                    if (msg.out) {
                        ids.add(msg.id);
                    }
                }
            }
            if (!ids.isEmpty()) {
                deleted += ids.size();
                MessagesController.getInstance(account).deleteMessages(ids, null, null, dialogId, 0, true, 0, false);
            }
            if (ui != null) {
                ui.update(currentIndex, dialogs.size(), deleted, percent());
            }
            if (minId != Integer.MAX_VALUE && (offset == 0 || minId < offset)) {
                offset = minId;
                send();
            } else {
                advance();
            }
        }

        int percent() {
            if (dialogs.isEmpty()) {
                return 100;
            }
            float progress = Math.max(0, currentIndex) + Math.min(1.0f, total > 0 ? loaded / (float) total : 0f);
            return Math.max(0, Math.min(100, Math.round(progress / dialogs.size() * 100f)));
        }

        void cancel() {
            cancelled = true;
            if (requestId != 0) {
                ConnectionsManager.getInstance(account).cancelRequest(requestId, true);
                requestId = 0;
            }
            finish();
        }

        void finish() {
            if (finished) {
                return;
            }
            finished = true;
            if (activeJob == this) {
                activeJob = null;
            }
            BaseFragment fragment = ui != null ? ui.fragment : null;
            if (ui != null) {
                ui.finish();
            }
            BulletinFactory factory = (fragment != null && fragment.getParentActivity() != null && fragment.getFragmentView() != null)
                    ? BulletinFactory.of(fragment)
                    : BulletinFactory.global();
            if (deleted > 0) {
                String title = LocaleController.formatPluralString("MessagesDeletedHint", deleted);
                if (failed > 0) {
                    factory.createSimpleBulletin(R.raw.ic_delete, title, LocaleController.getString(R.string.OpexgramDeleteMyMessagesFailed)).show();
                } else {
                    factory.createSimpleBulletin(R.raw.ic_delete, title).show();
                }
            } else {
                int resId = failed > 0 ? R.string.OpexgramDeleteMyMessagesFailed : R.string.OpexgramDeleteMyMessagesEmpty;
                factory.createErrorBulletin(LocaleController.getString(resId)).show();
            }
        }
    }
}
