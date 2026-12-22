package com.opexgram.core;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.R;
import org.telegram.ui.Opexgram.b34;
import org.telegram.ui.Opexgram.e24;
import org.telegram.ui.Opexgram.li7;
import org.telegram.ui.Opexgram.no0;
import org.telegram.ui.Opexgram.so0;
import org.telegram.ui.Opexgram.to0;
import org.telegram.ui.Opexgram.uo0;
import org.telegram.ui.Opexgram.xy7;

public class ChatExportService extends Service implements so0 {
    public NotificationCompat.Builder a;
    public uo0 b;
    public long c;
    public int d;

    static {
        li7.a(-0x56ca78721628L);
    }

    public ChatExportService() {
        d = -1;
    }

    public static void c(String text) {
        try {
            NotificationCompat.Builder builder = new NotificationCompat.Builder(ApplicationLoader.applicationContext);
            builder.setSmallIcon(android.R.drawable.stat_sys_warning);
            builder.setWhen(System.currentTimeMillis());
            builder.setAutoCancel(true);
            builder.setChannelId(NotificationsController.OTHER_NOTIFICATIONS_CHANNEL);
            builder.setContentTitle(LocaleController.getString(R.string.OpexgramExportChat));
            builder.setContentText(text);
            builder.setStyle(new NotificationCompat.BigTextStyle().bigText(text));
            new b34(ApplicationLoader.applicationContext).e(null, 0x1093, builder.build());
        } catch (Throwable error) {
            FileLog.e(li7.a(-0x569778721628L), error);
        }
    }

    public static void d() {
        try {
            Intent intent = new Intent(ApplicationLoader.applicationContext, ChatExportService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                ApplicationLoader.applicationContext.startForegroundService(intent);
            } else {
                ApplicationLoader.applicationContext.startService(intent);
            }
        } catch (Throwable error) {
            FileLog.e(li7.a(-0x55e378721628L), error);
        }
    }

    @Override
    public final void a(to0 event) {
        byte eventType = event.a;
        if (eventType == 4) {
            c(xy7.b(event));
            stopSelf();
            return;
        }
        if (eventType == 5) {
            String error = LocaleController.formatString(R.string.OpexgramExportError, String.valueOf(event.l));
            c(error);
            stopSelf();
            return;
        }
        if (eventType == 6) {
            stopSelf();
            return;
        }

        long now = System.currentTimeMillis();
        if (eventType == d && now - c < 1000) {
            return;
        }
        d = eventType;
        c = now;
        try {
            b34 notifications = new b34(ApplicationLoader.applicationContext);
            String text = xy7.a(event);
            int progress = xy7.c(event);
            Notification notification = b(progress, text).build();
            notifications.e(null, 0x1092, notification);
        } catch (Throwable error) {
            FileLog.e(li7.a(-0x564078721628L), error);
        }
    }

    public final NotificationCompat.Builder b(int progress, String text) {
        if (a == null) {
            a = new NotificationCompat.Builder(ApplicationLoader.applicationContext);
            a.setSmallIcon(android.R.drawable.stat_sys_upload);
            a.setWhen(System.currentTimeMillis());
            a.setOngoing(true);
            a.setChannelId(NotificationsController.OTHER_NOTIFICATIONS_CHANNEL);
            a.setContentTitle(LocaleController.getString(R.string.OpexgramExportChat));

            Intent cancelIntent = new Intent(ApplicationLoader.applicationContext, ChatExportService.class);
            cancelIntent.setAction(li7.a(-0x566d78721628L));
            String cancelLabel = LocaleController.getString(R.string.Cancel);
            PendingIntent pendingIntent = PendingIntent.getService(
                    ApplicationLoader.applicationContext,
                    0,
                    cancelIntent,
                    0xc000000);
            a.addAction(0, cancelLabel, pendingIntent);
        }
        a.setContentText(text);
        a.setTicker(text);
        if (progress > 0) {
            a.setProgress(100, progress, false);
        } else {
            a.setProgress(100, 0, true);
        }
        return a;
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        uo0 export = b;
        if (export != null) {
            AndroidUtilities.runOnUIThread(new no0(export, this, (byte) 0));
            b = null;
        }
        try {
            stopForeground(true);
        } catch (Throwable ignored) {
        }
        new b34(ApplicationLoader.applicationContext).b(0x1092, null);
    }

    @Override
    public final int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && li7.a(-0x561678721628L).equals(intent.getAction())) {
            uo0 export = uo0.H;
            if (export != null) {
                export.b();
            }
            stopSelf();
            return 2;
        }

        NotificationsController.checkOtherNotificationsChannel();
        String preparing = LocaleController.getString(R.string.OpexgramExportPreparing);
        Notification notification = b(0, preparing).build();
        startForeground(0x1092, notification);

        uo0 export = uo0.H;
        if (export == null) {
            stopSelf();
            return 2;
        }
        uo0 previous = b;
        if (previous != null && previous != export) {
            AndroidUtilities.runOnUIThread(new no0(previous, this, (byte) 0));
        }
        b = export;
        AndroidUtilities.runOnUIThread(new no0(export, this, (byte) 1));
        return 2;
    }
}
