package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Configuration;
import android.icu.text.DecimalFormatSymbols;
import android.os.LocaleList;
import android.os.UserManager;
import java.util.stream.IntStream;
import java.io.File;
import java.util.Locale;

public abstract class sv {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static IntStream b(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.chars());
        return convert;
    }

    public static IntStream c(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.codePoints());
        return convert;
    }

    public static Context d(Context context) {
        return context.createDeviceProtectedStorageContext();
    }

    public static LocaleList e(Locale... localeArr) {
        return new LocaleList(localeArr);
    }

    public static File f(Context context) {
        return context.createDeviceProtectedStorageContext().getCodeCacheDir();
    }

    public static DecimalFormatSymbols g(Locale locale) {
        return DecimalFormatSymbols.getInstance(locale);
    }

    public static LocaleList h(Configuration configuration) {
        return configuration.getLocales();
    }

    public static boolean i(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static void j(Notification.Action.Builder builder, boolean z) {
        builder.setAllowGeneratedReplies(z);
    }

    public static void k(Notification.Builder builder) {
        builder.setRemoteInputHistory(null);
    }
}
