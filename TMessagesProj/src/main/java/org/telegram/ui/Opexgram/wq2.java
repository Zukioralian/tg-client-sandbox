package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.car.app.navigation.model.Maneuver;
import java.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.RandomAccessFile;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LiteMode;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.LocationSharingService;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.Components.Paint.Views.MaskPaintView;
import org.telegram.ui.Gifts.OnchainGiftOffers;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LauncherIconController;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.OAuthSheet;

public final /* synthetic */ class wq2 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ wq2(byte b) {
        this.a = b;
    }

    private final void a() {
        synchronized (y94.class) {
            AndroidUtilities.cancelRunOnUIThread(y94.f);
            SharedPreferences.Editor editor = y94.b;
            if (editor != null) {
                editor.apply();
                y94.b = null;
            }
        }
    }

    private final void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        kb4 l;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                LPhotoPaintView.U();
                return;
            case 1:
                LPhotoPaintView.o0();
                return;
            case 2:
                LaunchActivity.d2();
                return;
            case 3:
                LiteMode.a();
                return;
            case 4:
                LiteMode.c();
                return;
            case 5:
                LocaleController.lambda$applyLanguage$9();
                return;
            case 6:
                LocationController.lambda$setLastKnownLocation$10();
                return;
            case 7:
                LocationSharingService.lambda$onCreate$0();
                return;
            case 8:
                LoginActivity.LoginActivitySmsView.s();
                return;
            case 9:
                LoginActivity.LoginActivitySmsView.Q();
                return;
            case 10:
                MaskPaintView.a();
                return;
            case 11:
                MediaDataController.lambda$cleanup$1();
                return;
            case 12:
                Theme.checkAutoNightThemeConditions();
                return;
            case 13:
                MessagesController.lambda$new$20();
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                try {
                    LauncherIconController.LauncherIcon launcherIcon = LauncherIconController.LauncherIcon.MONET;
                    if (LauncherIconController.isEnabled(launcherIcon)) {
                        Context context = ApplicationLoader.applicationContext;
                        String str = context.getColor(R.color.opexgram_icon_monet_background) + ":" + context.getColor(R.color.opexgram_icon_monet_foreground);
                        SharedPreferences sharedPreferences = context.getSharedPreferences("opexgram_monet_icon", 0);
                        if (str.equals(sharedPreferences.getString("colors", null))) {
                            return;
                        }
                        sharedPreferences.edit().putString("colors", str).apply();
                        LauncherIconController.setIcon(LauncherIconController.LauncherIcon.DEFAULT);
                        LauncherIconController.setIcon(launcherIcon);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    FileLog.e(e);
                    return;
                }
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                NotificationCenter.h();
                return;
            case 16:
                NotificationsController.lambda$dismissNotification$38();
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                OAuthSheet.s();
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                OnchainGiftOffers.v();
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                tx8.b = true;
                if (tx8.a() && hl7.b) {
                    hl7.a();
                    return;
                }
                return;
            case 20:
                break;
            case 21:
                synchronized (w94.class) {
                    AndroidUtilities.cancelRunOnUIThread(w94.f);
                    SharedPreferences.Editor editor = w94.b;
                    if (editor != null) {
                        editor.apply();
                        w94.b = null;
                    }
                }
                return;
            case 22:
                x94.c();
                return;
            case 23:
                try {
                    if (y94.c().getInt("cleanup", 0) < 1) {
                        String a = "oppo";
                        ConcurrentHashMap concurrentHashMap = rk.a;
                        File[] fileArr = {new File(rk.j(), "engine"), new File(rk.j(), "model"), new File(rk.j(), "tmp")};
                        for (int i = 0; i < 3; i++) {
                            File[] listFiles = fileArr[i].listFiles();
                            if (listFiles != null) {
                                for (File file : listFiles) {
                                    if (file.getName().contains(a)) {
                                        rk.a.remove(file.getAbsolutePath());
                                        rk.b(file);
                                    }
                                }
                            }
                        }
                        String a2 = "oppo";
                        SharedPreferences c = y94.c();
                        SharedPreferences.Editor edit = c.edit();
                        for (String str2 : c.getAll().keySet()) {
                            if (str2.startsWith("crashes_") && str2.contains(a2)) {
                                edit.remove(str2);
                            }
                        }
                        String string = c.getString("running", null);
                        if (string != null && string.contains(a2)) {
                            edit.remove("running");
                            edit.remove("running_since");
                        }
                        edit.putInt("cleanup", 1).commit();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                a();
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                File filesDirFixed = ApplicationLoader.getFilesDirFixed("opexgram");
                File file2 = filesDirFixed == null ? null : new File(filesDirFixed, "badges.json");
                if (file2 != null && file2.exists()) {
                    try {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "r");
                        try {
                            byte[] bArr2 = new byte[(int) randomAccessFile.length()];
                            randomAccessFile.readFully(bArr2);
                            randomAccessFile.close();
                            bArr = bArr2;
                        } finally {
                        }
                    } catch (Throwable th) {
                        FileLog.e(th, false);
                    }
                }
                if (bArr != null && (l = lb4.l(bArr)) != null) {
                    AndroidUtilities.runOnUIThread(new gb4(l, (byte) 0));
                }
                lb4.f(false);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                lb4.e = 0L;
                lb4.f(true);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                pe4.d();
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ai4.b();
                ai4.g = !ai4.g;
                ai4.c().edit().putBoolean("biometry_delete", ai4.g).apply();
                return;
            default:
                return;
        }
        for (int i2 = 0; i2 < 5; i2++) {
            NotificationCenter notificationCenter = NotificationCenter.getInstance(i2);
            m94 m94Var = o94.c;
            notificationCenter.addObserver(m94Var, NotificationCenter.didReceiveNewMessages);
            notificationCenter.addObserver(m94Var, NotificationCenter.messageReceivedByServer);
            notificationCenter.addObserver(m94Var, NotificationCenter.messageSendError);
        }
    }
}
