package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.LocaleController;

public abstract class dy8 {
    public static String a(long j) {
        String a;
        String formatDateChat = LocaleController.formatDateChat(j);
        if (formatDateChat == null) {
            return formatDateChat;
        }
        AtomicLong atomicLong = uf4.a;
        if (!uf4.i("weekday_in_date", false)) {
            return formatDateChat;
        }
        try {
            a = LocaleController.getInstance().getFormatterWeekLong().format(j * 1000);
        } catch (Throwable unused) {
            a = "";
        }
        if (TextUtils.isEmpty(a) || formatDateChat.contains(a)) {
            return formatDateChat;
        }
        return formatDateChat + ", " + a;
    }
}
