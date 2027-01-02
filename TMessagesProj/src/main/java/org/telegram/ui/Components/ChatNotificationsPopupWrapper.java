package org.telegram.ui.Components;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Path;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import org.telegram.messenger.OpexgramShapes;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.ui.ProfileNotificationsActivity;

import java.util.HashSet;
import org.telegram.ui.Opexgram.oo;
import android.graphics.RectF;
import org.telegram.ui.Opexgram.bj;
import org.telegram.ui.Opexgram.eh5;
import org.telegram.ui.Opexgram.rh0;
import org.telegram.ui.Opexgram.sq0;
import org.telegram.ui.Opexgram.uh0;
import org.telegram.ui.Opexgram.x93;
import org.telegram.ui.Opexgram.yb;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatNotificationsPopupWrapper;

public class ChatNotificationsPopupWrapper {
    public static void l(ChatNotificationsPopupWrapper wrapper, long dialogId, long topicId, HashSet exceptions) {
        wrapper.update(dialogId, topicId, exceptions);
    }

    View backItem;
    ActionBarMenuSubItem soundToggle;
    ActionBarMenuSubItem muteUnmuteButton;
    ActionBarMenuSubItem muteForLastSelected;
    ActionBarMenuSubItem muteForLastSelected2;
    public ActionBarPopupWindow.ActionBarPopupWindowLayout windowLayout;
    int currentAccount;
    ActionBarPopupWindow popupWindow;
    Callback callback;
    long lastDismissTime;

    public final static String LAST_SELECTED_TIME_KEY_1 = "last_selected_mute_until_time";
    public final static String LAST_SELECTED_TIME_KEY_2 = "last_selected_mute_until_time2";
    private final boolean isProfile;
    private int muteForLastSelected2Time;
    private int muteForLastSelected1Time;
    private final View gap;
    private final TextView topicsExceptionsTextView;

    public final static int TYPE_PREVIEW_MENU = 1;

    public int type;

    public ChatNotificationsPopupWrapper(Context context, int currentAccount, PopupSwipeBackLayout swipeBackLayout, boolean createBackground, boolean isProfile, Callback callback, Theme.ResourcesProvider resourcesProvider) {
        this.currentAccount = currentAccount;
        this.callback = callback;
        this.isProfile = isProfile;
        windowLayout = new ActionBarPopupWindow.ActionBarPopupWindowLayout(context, createBackground ? R.drawable.popup_fixed_alert : 0, resourcesProvider) {
            Path path = new Path();

            @Override
            protected boolean drawChild(Canvas canvas, View child, long drawingTime) {
                canvas.save();
                path.rewind();
                AndroidUtilities.rectTmp.set(child.getLeft(), child.getTop(), child.getRight(), child.getBottom());
                final float childRadius = OpexgramShapes.sheetRadiusDp(6);
                path.addRoundRect(AndroidUtilities.rectTmp, childRadius, childRadius, Path.Direction.CW);
                canvas.clipPath(path);
                boolean draw = super.drawChild(canvas, child, drawingTime);
                canvas.restore();
                return draw;
            }
        };
        windowLayout.setFitItems(true);

        if (swipeBackLayout != null) {
            backItem = ActionBarMenuItem.addItem(windowLayout, R.drawable.msg_arrow_back, LocaleController.getString(R.string.Back), false, resourcesProvider);
            backItem.setOnClickListener(view -> {
                swipeBackLayout.closeForeground();
            });
        }

        soundToggle = ActionBarMenuItem.addItem(windowLayout, R.drawable.msg_tone_on, LocaleController.getString(R.string.SoundOn), false, resourcesProvider);
        soundToggle.setOnClickListener(view -> {
            dismiss();
            callback.toggleSound();
        });

        muteForLastSelected = ActionBarMenuItem.addItem(windowLayout, R.drawable.msg_mute_1h, LocaleController.getString(R.string.MuteFor1h), false, resourcesProvider);
        muteForLastSelected.setOnClickListener(view -> {
            dismiss();
            callback.muteFor(muteForLastSelected1Time);
        });

        muteForLastSelected2 = ActionBarMenuItem.addItem(windowLayout, R.drawable.msg_mute_1h, LocaleController.getString(R.string.MuteFor1h), false, resourcesProvider);
        muteForLastSelected2.setOnClickListener(view -> {
            dismiss();
            callback.muteFor(muteForLastSelected2Time);
        });

        ActionBarMenuSubItem item = ActionBarMenuItem.addItem(windowLayout, R.drawable.msg_mute_period, LocaleController.getString(R.string.MuteForPopup), false, resourcesProvider);
        item.setOnClickListener(view -> {
            dismiss();
            AlertsCreator.createMuteForPickerDialog(context, resourcesProvider, (notify, inSecond, scheduleRepeatPeriod) -> {
                AndroidUtilities.runOnUIThread(() -> {
                    if (inSecond != 0) {
                        SharedPreferences sharedPreferences = MessagesController.getNotificationsSettings(currentAccount);
                        int time1 = sharedPreferences.getInt(LAST_SELECTED_TIME_KEY_1, 0);
                        int time2;
                        time2 = time1;
                        time1 = inSecond;
                        sharedPreferences.edit()
                                .putInt(LAST_SELECTED_TIME_KEY_1, time1)
                                .putInt(LAST_SELECTED_TIME_KEY_2, time2)
                                .apply();
                    }
                    callback.muteFor(inSecond);
                }, 16);
            });
        });

        item = ActionBarMenuItem.addItem(windowLayout, R.drawable.msg_customize, LocaleController.getString(R.string.NotificationsCustomize), false, resourcesProvider);
        item.setOnClickListener(view -> {
            dismiss();
            callback.showCustomize();
        });

        muteUnmuteButton = ActionBarMenuItem.addItem(windowLayout, 0, "", false, resourcesProvider);
        muteUnmuteButton.setOnClickListener(view -> {
            dismiss();
            AndroidUtilities.runOnUIThread(() -> {
                callback.toggleMute();
            });
        });

        gap = new FrameLayout(context);
        ThemeBind.backgroundColor(gap, Theme.key_actionBarDefaultSubmenuSeparator, resourcesProvider);
        windowLayout.addView(gap, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 8));

        topicsExceptionsTextView = new TextView(context);
        topicsExceptionsTextView.setPadding(AndroidUtilities.dp(13), AndroidUtilities.dp(8), AndroidUtilities.dp(13), AndroidUtilities.dp(8));
        topicsExceptionsTextView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13);
        ThemeBind.textColor(topicsExceptionsTextView, Theme.key_actionBarDefaultSubmenuItem, resourcesProvider);

        gap.setTag(R.id.fit_width_tag, 1);
        topicsExceptionsTextView.setTag(R.id.fit_width_tag, 1);
        windowLayout.addView(topicsExceptionsTextView, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT));

        ThemeBind.selectorBackground(topicsExceptionsTextView, Theme.createRadSelectorDrawable(Theme.getColor(Theme.key_dialogButtonSelector, resourcesProvider), 0,6), null, ThemeBind.of(Theme.key_dialogButtonSelector), resourcesProvider);
        topicsExceptionsTextView.setOnClickListener(v -> {
            if (callback != null) {
                callback.openExceptions();
            }
            dismiss();
        });
    }

    private void dismiss() {
        if (popupWindow != null) {
            popupWindow.dismiss();
            popupWindow.dismiss();
        }
        callback.dismiss();
        lastDismissTime = System.currentTimeMillis();
    }

    public void update(long dialogId, long topicId, HashSet<Integer> topicExceptions) {
        if (System.currentTimeMillis() - lastDismissTime < 200) {
            //do on popup close
            AndroidUtilities.runOnUIThread(() -> {
                update(dialogId, topicId, topicExceptions);
            });
            return;
        }
        boolean muted = MessagesController.getInstance(currentAccount).isDialogMuted(dialogId, topicId);

        int color;
        if (muted) {
            muteUnmuteButton.setTextAndIcon(LocaleController.getString(R.string.UnmuteNotifications), R.drawable.msg_unmute);
            color = Theme.key_windowBackgroundWhiteGreenText2;
            soundToggle.setVisibility(View.GONE);
        } else {
            muteUnmuteButton.setTextAndIcon(LocaleController.getString(R.string.MuteNotifications), R.drawable.msg_mute);
            color = Theme.key_text_RedBold;
            soundToggle.setVisibility(View.VISIBLE);
            boolean soundOn = MessagesController.getInstance(currentAccount).isDialogNotificationsSoundEnabled(dialogId, topicId);
            if (soundOn) {
                soundToggle.setTextAndIcon(LocaleController.getString(R.string.SoundOff), R.drawable.msg_tone_off);
            } else {
                soundToggle.setTextAndIcon(LocaleController.getString(R.string.SoundOn), R.drawable.msg_tone_on);
            }
        }

        if (type == TYPE_PREVIEW_MENU) {
            backItem.setVisibility(View.GONE);
        }

        int time1;
        int time2;
        if (muted || type == TYPE_PREVIEW_MENU) {
            time1 = 0;
            time2 = 0;
        } else {
            SharedPreferences sharedPreferences = MessagesController.getNotificationsSettings(currentAccount);
            time1 = sharedPreferences.getInt(LAST_SELECTED_TIME_KEY_1, 0);
            time2 = sharedPreferences.getInt(LAST_SELECTED_TIME_KEY_2, 0);
        }
        if (time1 != 0) {
            muteForLastSelected1Time = time1;
            muteForLastSelected.setVisibility(View.VISIBLE);
            muteForLastSelected.getImageView().setImageDrawable(TimerDrawable.getTtlIcon(time1));
            muteForLastSelected.setText(formatMuteForTime(time1));
        } else {
            muteForLastSelected.setVisibility(View.GONE);
        }

        if (time2 != 0) {
            muteForLastSelected2Time = time2;
            muteForLastSelected2.setVisibility(View.VISIBLE);
            muteForLastSelected2.getImageView().setImageDrawable(TimerDrawable.getTtlIcon(time2));
            muteForLastSelected2.setText(formatMuteForTime(time2));
        } else {
            muteForLastSelected2.setVisibility(View.GONE);
        }

        setMuteButtonColorKey(muteUnmuteButton, color);

        if (topicExceptions == null || topicExceptions.isEmpty()) {
            gap.setVisibility(View.GONE);
            topicsExceptionsTextView.setVisibility(View.GONE);
        } else {
            gap.setVisibility(View.VISIBLE);
            topicsExceptionsTextView.setVisibility(View.VISIBLE);
            topicsExceptionsTextView.setText(AndroidUtilities.replaceSingleTag(
                    LocaleController.formatPluralString("TopicNotificationsExceptions", topicExceptions.size()),
                    Theme.key_windowBackgroundWhiteBlueText,
                    AndroidUtilities.REPLACING_TAG_TYPE_BOLD,
                    null
            ));
        }
    }

    private String formatMuteForTime(int time) {
        StringBuilder stringBuilder = new StringBuilder();
        int days = time / (60 * 60 * 24);
        time -= days * (60 * 60 * 24);
        int hours = time / (60 * 60);
        time -= hours * (60 * 60);
        int minutes = time / 60;

        if (days != 0) {
            stringBuilder.append(days).append(LocaleController.getString(R.string.SecretChatTimerDays));
        }
        if (hours != 0) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(" ");
            }
            stringBuilder.append(hours).append(LocaleController.getString(R.string.SecretChatTimerHours));
        }
        if (minutes != 0) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(" ");
            }
            stringBuilder.append(minutes).append(LocaleController.getString(R.string.SecretChatTimerMinutes));
        }
        return LocaleController.formatString("MuteForButton", R.string.MuteForButton, stringBuilder.toString());
    }

    public void showAsOptions(BaseFragment parentFragment, View anchorView, float touchedX, float touchedY, boolean fromProfileActions) {
        if (parentFragment == null || parentFragment.getFragmentView() == null) {
            return;
        }
        popupWindow = new ActionBarPopupWindow(windowLayout, LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT);
        popupWindow.setPauseNotifications(true);
        popupWindow.setDismissAnimationDuration(220);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setClippingEnabled(true);
        popupWindow.setAnimationStyle(R.style.PopupContextAnimation);
        popupWindow.setFocusable(true);
        windowLayout.measure(View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(1000), View.MeasureSpec.AT_MOST), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(1000), View.MeasureSpec.AT_MOST));
        popupWindow.setInputMethodMode(ActionBarPopupWindow.INPUT_METHOD_NOT_NEEDED);
        popupWindow.getContentView().setFocusableInTouchMode(true);

        float x = touchedX, y = touchedY;
        View view = anchorView;
        while (view != parentFragment.getFragmentView()) {
            if (view.getParent() == null) {
                return;
            }
            x += view.getX();
            y += view.getY();
            view = (View) view.getParent();
        }
        if (fromProfileActions) {
            x -= AndroidUtilities.dpf2(8);
            y -= AndroidUtilities.dpf2(16);
        } else {
            x -= windowLayout.getMeasuredWidth() / 2f;
            y -= windowLayout.getMeasuredHeight() / 2f;
        }
        popupWindow.showAtLocation(parentFragment.getFragmentView(), 0, (int) x, (int) y);
        popupWindow.dimBehind();
        //  parentFragment.dimBehindView(true);
    }

    public interface Callback {
        default void dismiss() {}

        void toggleSound();

        void muteFor(int timeInSecond);

        void showCustomize();

        void toggleMute();

        default void openExceptions() {

        }
    }

    // same as setColors(Theme.getColor(key)) + setSelectorColor(multAlpha(.1f)), following theme changes when the item resolves the same color
    private static void setMuteButtonColorKey(ActionBarMenuSubItem item, int key) {
        final int color = Theme.getColor(key);
        item.setColorKeys(key, key);
        item.setSelectorColorKey(key, .1f);
        if (item.getTextView() == null || item.getTextView().getCurrentTextColor() != color) {
            item.setColors(color, color);
            item.setSelectorColor(Theme.multAlpha(color, .1f));
        }
    }

    public static ItemOptions addAsItemOptions(BaseFragment fragment, ItemOptions o, long dialogId, long topicId) {
        final int currentAccount = fragment.getCurrentAccount();
        final Theme.ResourcesProvider resourcesProvider = fragment.getResourceProvider();

        final Utilities.Callback<Integer> muteFor = (timeInSeconds) -> {
            o.dismiss();
            if (timeInSeconds == 0) {
                if (MessagesController.getInstance(currentAccount).isDialogMuted(dialogId, topicId)) {
                    NotificationsController.getInstance(currentAccount).muteDialog(dialogId, topicId, false);
                }
                if (BulletinFactory.canShowBulletin(fragment)) {
                    BulletinFactory.createMuteBulletin(fragment, NotificationsController.SETTING_MUTE_UNMUTE, timeInSeconds, resourcesProvider).show();
                }
            } else {
                NotificationsController.getInstance(currentAccount).muteUntil(dialogId, topicId, timeInSeconds);
                if (BulletinFactory.canShowBulletin(fragment)) {
                    BulletinFactory.createMuteBulletin(fragment, NotificationsController.SETTING_MUTE_CUSTOM, timeInSeconds, resourcesProvider).show();
                }
            }
        };

        final ItemOptions options = o.makeSwipeback();
        options.add(R.drawable.msg_arrow_back, getString(R.string.Back), o::closeSwipeback);
        options.add(R.drawable.msg_tone_on, getString(R.string.SoundOn), () -> {
            o.dismiss();
            SharedPreferences preferences = MessagesController.getNotificationsSettings(currentAccount);
            boolean enabled = !preferences.getBoolean("sound_enabled_" + NotificationsController.getSharedPrefKey(dialogId, topicId), true);
            preferences.edit().putBoolean("sound_enabled_" + NotificationsController.getSharedPrefKey(dialogId, topicId), enabled).apply();
            options.dismiss();
            if (BulletinFactory.canShowBulletin(fragment)) {
                BulletinFactory.createSoundEnabledBulletin(fragment, enabled ? NotificationsController.SETTING_SOUND_ON : NotificationsController.SETTING_SOUND_OFF, resourcesProvider).show();
            }
        });
        final ActionBarMenuSubItem soundToggle = options.getLast();

        options.add(R.drawable.msg_mute_period, LocaleController.getString(R.string.MuteForPopup), () -> {
            AlertsCreator.createMuteForPickerDialog(o.getContext(), resourcesProvider, (notify, inSecond, scheduleRepeatPeriod) -> {
                AndroidUtilities.runOnUIThread(() -> {
                    if (inSecond != 0) {
                        SharedPreferences sharedPreferences = MessagesController.getNotificationsSettings(currentAccount);
                        int time1 = sharedPreferences.getInt(LAST_SELECTED_TIME_KEY_1, 0);
                        int time2;
                        time2 = time1;
                        time1 = inSecond;
                        sharedPreferences.edit()
                            .putInt(LAST_SELECTED_TIME_KEY_1, time1)
                            .putInt(LAST_SELECTED_TIME_KEY_2, time2)
                            .apply();
                    }
                    muteFor.run(inSecond);
                }, 16);
            });
        });

        options.add(R.drawable.msg_customize, getString(R.string.NotificationsCustomize),
                () -> openNotificationSettings(o, dialogId, topicId, fragment, resourcesProvider));

        options.add(0, "", () -> {
            o.dismiss();
            boolean mute = !MessagesController.getInstance(currentAccount).isDialogMuted(dialogId, topicId);
            NotificationsController.getInstance(currentAccount).muteDialog(dialogId, topicId, mute);

            if (BulletinFactory.canShowBulletin(fragment)) {
                BulletinFactory.createMuteBulletin(fragment, mute ? NotificationsController.SETTING_MUTE_FOREVER : NotificationsController.SETTING_MUTE_UNMUTE, mute ? Integer.MAX_VALUE : 0, resourcesProvider).show();
            }
        });
        final ActionBarMenuSubItem muteUnmuteButton = options.getLast();

        Runnable update = () -> {
            boolean muted = MessagesController.getInstance(currentAccount).isDialogMuted(dialogId, topicId);

            int color;
            if (muted) {
                muteUnmuteButton.setTextAndIcon(LocaleController.getString(R.string.UnmuteNotifications), R.drawable.msg_unmute);
                color = Theme.key_windowBackgroundWhiteGreenText2;
                soundToggle.setVisibility(View.GONE);
            } else {
                muteUnmuteButton.setTextAndIcon(LocaleController.getString(R.string.MuteNotifications), R.drawable.msg_mute);
                color = Theme.key_text_RedBold;
                soundToggle.setVisibility(View.VISIBLE);
                boolean soundOn = MessagesController.getInstance(currentAccount).isDialogNotificationsSoundEnabled(dialogId, topicId);
                if (soundOn) {
                    soundToggle.setTextAndIcon(LocaleController.getString(R.string.SoundOff), R.drawable.msg_tone_off);
                } else {
                    soundToggle.setTextAndIcon(LocaleController.getString(R.string.SoundOn), R.drawable.msg_tone_on);
                }
            }

            setMuteButtonColorKey(muteUnmuteButton, color);
        };
        update.run();

        return options;
    }



        public static /* synthetic */ void opex_lambda$addAsItemOptions$12(ItemOptions itemOptions, int i, long j, long j2, BaseFragment baseFragment, Theme.ResourcesProvider resourcesProvider, Integer num) {
        itemOptions.dismiss();
        if (num.intValue() != 0) {
            NotificationsController.getInstance(i).muteUntil(j, j2, num.intValue());
            if (BulletinFactory.canShowBulletin(baseFragment)) {
                BulletinFactory.createMuteBulletin(baseFragment, 5, num.intValue(), resourcesProvider).show();
                return;
            }
            return;
        }
        if (MessagesController.getInstance(i).isDialogMuted(j, j2)) {
            NotificationsController.getInstance(i).muteDialog(j, j2, false);
        }
        if (BulletinFactory.canShowBulletin(baseFragment)) {
            BulletinFactory.createMuteBulletin(baseFragment, 4, num.intValue(), resourcesProvider).show();
        }
    }


        public void opex_lambda$update$11(long j, long j2, HashSet<Integer> hashSet) {
        int i;
        int i2;
        int i3;
        if (System.currentTimeMillis() - this.lastDismissTime < 200) {
            AndroidUtilities.runOnUIThread(new oo((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        boolean isDialogMuted = MessagesController.getInstance(this.currentAccount).isDialogMuted(j, j2);
        ActionBarMenuSubItem actionBarMenuSubItem = this.muteUnmuteButton;
        if (isDialogMuted) {
            actionBarMenuSubItem.setTextAndIcon(LocaleController.getString(R.string.UnmuteNotifications), R.drawable.msg_unmute);
            i = Theme.key_windowBackgroundWhiteGreenText2;
            this.soundToggle.setVisibility(8);
        } else {
            actionBarMenuSubItem.setTextAndIcon(LocaleController.getString(R.string.MuteNotifications), R.drawable.msg_mute);
            i = Theme.key_text_RedBold;
            this.soundToggle.setVisibility(0);
            boolean isDialogNotificationsSoundEnabled = MessagesController.getInstance(this.currentAccount).isDialogNotificationsSoundEnabled(j, j2);
            ActionBarMenuSubItem actionBarMenuSubItem2 = this.soundToggle;
            if (isDialogNotificationsSoundEnabled) {
                actionBarMenuSubItem2.setTextAndIcon(LocaleController.getString(R.string.SoundOff), R.drawable.msg_tone_off);
            } else {
                actionBarMenuSubItem2.setTextAndIcon(LocaleController.getString(R.string.SoundOn), R.drawable.msg_tone_on);
            }
        }
        if (this.type == 1) {
            this.backItem.setVisibility(8);
        }
        if (isDialogMuted || this.type == 1) {
            i2 = 0;
            i3 = 0;
        } else {
            SharedPreferences notificationsSettings = MessagesController.getNotificationsSettings(this.currentAccount);
            i3 = notificationsSettings.getInt("last_selected_mute_until_time", 0);
            i2 = notificationsSettings.getInt("last_selected_mute_until_time2", 0);
        }
        if (i3 != 0) {
            this.muteForLastSelected1Time = i3;
            this.muteForLastSelected.setVisibility(0);
            this.muteForLastSelected.getImageView().setImageDrawable(TimerDrawable.getTtlIcon(i3));
            this.muteForLastSelected.setText(formatMuteForTime(i3));
        } else {
            this.muteForLastSelected.setVisibility(8);
        }
        if (i2 != 0) {
            this.muteForLastSelected2Time = i2;
            this.muteForLastSelected2.setVisibility(0);
            this.muteForLastSelected2.getImageView().setImageDrawable(TimerDrawable.getTtlIcon(i2));
            this.muteForLastSelected2.setText(formatMuteForTime(i2));
        } else {
            this.muteForLastSelected2.setVisibility(8);
        }
        setMuteButtonColorKey(this.muteUnmuteButton, i);
        if (hashSet == null || hashSet.isEmpty()) {
            this.gap.setVisibility(8);
            this.topicsExceptionsTextView.setVisibility(8);
        } else {
            this.gap.setVisibility(0);
            this.topicsExceptionsTextView.setVisibility(0);
            this.topicsExceptionsTextView.setText(AndroidUtilities.replaceSingleTag(LocaleController.formatPluralString("TopicNotificationsExceptions", hashSet.size(), new Object[0]), Theme.key_windowBackgroundWhiteBlueText, 1, null));
        }
    }


public static void r(int p0, org.telegram.messenger.Utilities.Callback p1, boolean p2, int p3, int p4) {
        org.telegram.ui.Components.ChatNotificationsPopupWrapper.opex_lambda$addAsItemOptions$15(p0, p1, p2, p3, p4);
    }


public static void s(int p0, org.telegram.ui.Components.ChatNotificationsPopupWrapper.Callback p1, boolean p2, int p3, int p4) {
        org.telegram.ui.Components.ChatNotificationsPopupWrapper.opex_lambda$new$5(p0, p1, p2, p3, p4);
    }


    public static /* synthetic */ void opex_lambda$new$5(int i, Callback callback, boolean z, int i2, int i3) {
        AndroidUtilities.runOnUIThread(new bj(i2, i, (Object) callback, (byte) 1), 16L);
    }


    public static /* synthetic */ void opex_lambda$addAsItemOptions$15(int i, Utilities.Callback callback, boolean z, int i2, int i3) {
        AndroidUtilities.runOnUIThread(new bj(i2, i, (Object) callback, (byte) 2), 16L);
    }


public static void k(org.telegram.ui.Components.ItemOptions p0, org.telegram.ui.ActionBar.Theme.ResourcesProvider p1, int p2, org.telegram.ui.Opexgram.sq0 p3) {
        org.telegram.ui.Components.ChatNotificationsPopupWrapper.opex_lambda$addAsItemOptions$16(p0, p1, p2, p3);
    }


    public static /* synthetic */ void opex_lambda$addAsItemOptions$16(ItemOptions itemOptions, Theme.ResourcesProvider resourcesProvider, int i, Utilities.Callback callback) {
        AlertsCreator.createMuteForPickerDialog(itemOptions.getContext(), resourcesProvider, new yb(i, (Object) callback, (byte) 4));
    }


    public static void m(ItemOptions o, long dialogId, long topicId, BaseFragment fragment, Theme.ResourcesProvider resourcesProvider) {
        openNotificationSettings(o, dialogId, topicId, fragment, resourcesProvider);
    }

    private static void openNotificationSettings(ItemOptions o, long dialogId, long topicId, BaseFragment fragment, Theme.ResourcesProvider resourcesProvider) {
        o.dismiss();
        Bundle args = new Bundle();
        args.putLong("dialog_id", dialogId);
        args.putLong("topic_id", topicId);
        fragment.presentFragment(new ProfileNotificationsActivity(args, resourcesProvider));
    }

    public static void i(Callback callback) {
        callback.toggleMute();
    }


public static void q(int p0, int p1, org.telegram.ui.Components.ChatNotificationsPopupWrapper.Callback p2) {
        org.telegram.ui.Components.ChatNotificationsPopupWrapper.opex_lambda$new$4(p0, p1, p2);
    }


public static void b(int p0, int p1, org.telegram.messenger.Utilities.Callback p2) {
        org.telegram.ui.Components.ChatNotificationsPopupWrapper.opex_lambda$addAsItemOptions$14(p0, p1, p2);
    }


    public static /* synthetic */ void opex_lambda$new$4(int i, int i2, Callback callback) {
        if (i != 0) {
            SharedPreferences notificationsSettings = MessagesController.getNotificationsSettings(i2);
            notificationsSettings.edit().putInt("last_selected_mute_until_time", i).putInt("last_selected_mute_until_time2", notificationsSettings.getInt("last_selected_mute_until_time", 0)).apply();
        }
        callback.muteFor(i);
    }


    public static /* synthetic */ void opex_lambda$addAsItemOptions$14(int i, int i2, Utilities.Callback callback) {
        if (i != 0) {
            SharedPreferences notificationsSettings = MessagesController.getNotificationsSettings(i2);
            notificationsSettings.edit().putInt("last_selected_mute_until_time", i).putInt("last_selected_mute_until_time2", notificationsSettings.getInt("last_selected_mute_until_time", 0)).apply();
        }
        callback.run(Integer.valueOf(i));
    }
}
