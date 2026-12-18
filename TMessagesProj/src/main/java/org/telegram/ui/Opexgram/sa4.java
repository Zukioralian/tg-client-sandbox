package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.Gravity;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.StickerImageView;

import java.util.Date;

public abstract class sa4 {
    public static final /* synthetic */ int a = 0;

    public static void a(BaseFragment fragment, bo backup) {
        Activity activity = fragment == null ? null : fragment.getParentActivity();
        if (activity == null) {
            return;
        }
        if (backup == null) {
            b(R.string.OpexgramBackupBroken, fragment);
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, fragment.getResourceProvider());
        int currentAccount = fragment.getCurrentAccount();
        MediaDataController.getInstance(currentAccount).loadStickersByEmojiOrName("UtyaDuck", false, true);

        StickerImageView stickerImageView = new StickerImageView(activity, currentAccount);
        stickerImageView.setStickerPackName("UtyaDuck");
        stickerImageView.setStickerNum(16);

        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.addView(stickerImageView, LayoutHelper.createFrame(130, 130, Gravity.CENTER));
        builder.setTopView(frameLayout);
        builder.setTopAnimationIsNew(true);
        builder.setTitle(LocaleController.getString(R.string.OpexgramBackupImport));

        long dateMs = backup.a;
        if (dateMs <= 0) {
            dateMs = System.currentTimeMillis();
        }
        String formattedDate = LocaleController.getInstance().getFormatterYearMax().format(new Date(dateMs));
        String version = (String) backup.c;
        if (version != null && !version.isEmpty()) {
            formattedDate = formattedDate + " · Opexgram " + version;
        }
        builder.setMessage(AndroidUtilities.replaceTags(LocaleController.formatString(R.string.OpexgramBackupImportText, formattedDate)));
        builder.setNeutralButton(LocaleController.getString(R.string.Cancel), null);
        builder.setPositiveButton(LocaleController.getString(R.string.OpexgramBackupImportApply), (dialog, which) -> {
            if (!ta4.a(backup)) {
                b(R.string.OpexgramBackupImportFailed, fragment);
            } else {
                c(activity);
            }
        });
        builder.show();
    }

    public static void b(int resId, BaseFragment fragment) {
        if (!BulletinFactory.canShowBulletin(fragment)) {
            return;
        }
        BulletinFactory.of(fragment).createSimpleBulletin(R.raw.info, LocaleController.getString(resId)).show();
    }

    public static void c(Activity activity) {
        try {
            Intent intent = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
            activity.finishAffinity();
            if (intent != null) {
                activity.startActivity(intent);
            }
        } catch (Throwable e) {
            FileLog.e("OpexgramBackup: restart failed", e);
        }
        System.exit(0);
    }
}
