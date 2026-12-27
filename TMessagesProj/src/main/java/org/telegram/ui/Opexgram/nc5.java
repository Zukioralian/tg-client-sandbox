package org.telegram.ui.Opexgram;

import android.os.Environment;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BotWebViewVibrationEffect;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.ImageLoader;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.SvgHelper;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.simbinding.SimBindController;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.voip.RtmpStreamPipContent;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsIntroActivity;

import java.io.File;

public final class nc5 implements Runnable {
    public final byte a;

    public nc5(byte b) {
        this.a = b;
    }

    @Override
    public void run() {
        switch (a) {
            case 0: {
                BaseFragment fragment = LaunchActivity.getSafeLastFragment();
                if (fragment != null) {
                    BulletinFactory factory = BulletinFactory.of(fragment);
                    if (factory != null) {
                        factory.createSimpleBulletin(R.raw.msg_antispam,
                                LocaleController.getString(R.string.ReportChatSent),
                                LocaleController.getString(R.string.Reported2))
                                .setDuration(Bulletin.DURATION_PROLONG).show();
                    }
                }
                return;
            }
            case 2:
                RtmpStreamPipContent.update();
                return;
            case 3:
                NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.groupCallVisibilityChanged);
                return;
            case 4: {
                BaseFragment fragment = LaunchActivity.getLastFragment();
                if (fragment != null) {
                    BaseFragment.BottomSheetParams params = new BaseFragment.BottomSheetParams();
                    params.transitionFromLeft = true;
                    params.allowNestedScroll = false;
                    fragment.showAsSheet(new PremiumPreviewFragment("noncontacts"), params);
                }
                return;
            }
            case 5:
                SharedConfig.saveConfig();
                return;
            case 6:
                updateGalleryFiles();
                return;
            case 7:
                showSdCardError();
                return;
            case 9:
                SimBindController.registerSimListener();
                return;
            case 10:
                SimBindController.dispatchSimEventNow();
                return;
            case 12:
                StarGiftSheet.d2();
                return;
            case 13:
                StarGiftSheet.E3();
                return;
            case 14:
                BotWebViewVibrationEffect.APP_ERROR.vibrate();
                return;
            case 15: {
                BaseFragment fragment = LaunchActivity.getSafeLastFragment();
                if (fragment != null) {
                    fragment.presentFragment(new StarsIntroActivity());
                }
                return;
            }
            case 18:
                NotificationCenter.getInstance(UserConfig.selectedAccount)
                        .postNotificationNameOnUIThread(NotificationCenter.customStickerCreated);
                return;
            case 23:
                MessagesController.getGlobalMainSettings().edit().putInt("storydualhint",
                        MessagesController.getGlobalMainSettings().getInt("storydualhint", 0) + 1).apply();
                return;
            case 24:
                SvgHelper.SvgDrawable.clearShiftRunnable();
                return;
            case 27:
                Theme.setChangingWallpaper(false);
                return;
            default:
                // Cases 1, 8, 11, 16, 17, 19–22, 25, 26, 28 and the default callback only return.
                return;
        }
    }

    private static void updateGalleryFiles() {
        try {
            File telegramPath = new File(Environment.getExternalStorageDirectory(), "Telegram");
            File imagePath = new File(telegramPath, "Telegram Images");
            imagePath.mkdir();
            File videoPath = new File(telegramPath, "Telegram Video");
            videoPath.mkdir();
            boolean hide = BuildVars.NO_SCOPED_STORAGE;
            updateNoMedia(imagePath, hide);
            updateNoMedia(videoPath, hide);
        } catch (Throwable e) {
            FileLog.e(e);
        }
    }

    private static void updateNoMedia(File directory, boolean hide) {
        if (directory.isDirectory()) {
            File marker = new File(directory, ".nomedia");
            if (hide) {
                AndroidUtilities.createEmptyFile(marker);
            } else {
                marker.delete();
            }
        }
    }

    private static void showSdCardError() {
        if (SharedConfig.readOnlyStorageDirAlertShowed) {
            return;
        }
        BaseFragment fragment = LaunchActivity.getLastFragment();
        if (fragment == null || fragment.getParentActivity() == null) {
            return;
        }
        SharedConfig.storageCacheDir = null;
        SharedConfig.saveConfig();
        ImageLoader.getInstance().checkMediaPaths(new nc5((byte) 8));
        SharedConfig.readOnlyStorageDirAlertShowed = true;
        AlertDialog.Builder builder = new AlertDialog.Builder(fragment.getParentActivity());
        builder.setTitle(LocaleController.getString(R.string.SdCardError));
        builder.setSubtitle(LocaleController.getString(R.string.SdCardErrorDescription));
        builder.setPositiveButton(LocaleController.getString(R.string.DoNotUseSDCard), new fi5((byte) 21));
        AlertDialog dialog = builder.create();
        dialog.setCanceledOnTouchOutside(false);
        dialog.show();
    }
}
