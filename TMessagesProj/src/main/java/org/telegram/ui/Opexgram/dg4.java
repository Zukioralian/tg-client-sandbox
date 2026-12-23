package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesController.DialogFilter;

public abstract class dg4 {
    public static final HashMap a;
    public static SharedPreferences b;
    public static SparseArray c;

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        hashMap.put(of4.p(R.drawable.opex_folder_custom, hashMap, of4.p(R.drawable.opex_folder_channels, hashMap, of4.p(R.drawable.opex_folder_unmuted, hashMap, of4.p(R.drawable.opex_folder_work, hashMap, of4.p(R.drawable.opex_folder_trade, hashMap, of4.p(R.drawable.opex_folder_party, hashMap, of4.p(R.drawable.opex_folder_mask, hashMap, of4.p(R.drawable.opex_folder_love, hashMap, of4.p(R.drawable.opex_folder_home, hashMap, of4.p(R.drawable.opex_folder_flower, hashMap, of4.p(R.drawable.opex_folder_crown, hashMap, of4.p(R.drawable.opex_folder_bots, hashMap, of4.p(R.drawable.opex_folder_unread, hashMap, of4.p(R.drawable.opex_folder_all, hashMap, of4.p(R.drawable.opex_folder_group, hashMap, of4.p(R.drawable.opex_folder_private, hashMap, of4.p(R.drawable.opex_folder_airplane, hashMap, of4.p(R.drawable.opex_folder_study, hashMap, of4.p(R.drawable.opex_folder_favorite, hashMap, of4.p(R.drawable.opex_folder_sport, hashMap, of4.p(R.drawable.opex_folder_travel, hashMap, of4.p(R.drawable.opex_folder_palette, hashMap, of4.p(R.drawable.opex_folder_note, hashMap, of4.p(R.drawable.opex_folder_like, hashMap, of4.p(R.drawable.opex_folder_light, hashMap, of4.p(R.drawable.opex_folder_game, hashMap, of4.p(R.drawable.opex_folder_money, hashMap, of4.p(R.drawable.opex_folder_book, hashMap, of4.p(R.drawable.opex_folder_cat, hashMap, li7.a(-157726104753704L), -157738989655592L), -157751874557480L), -157764759459368L), -157777644361256L), -157790529263144L), -157803414165032L), -157816299066920L), -157829183968808L), -157837773903400L), -157846363837992L), -157854953772584L), -157867838674472L), -157880723576360L), -157893608478248L), -157906493380136L), -157919378282024L), -157927968216616L), -157940853118504L), -157953738020392L), -157966622922280L), -157979507824168L), -157988097758760L), -158000982660648L), -158013867562536L), -158026752464424L), -158039637366312L), -158052522268200L), -158065407170088L), -158078292071976L), Integer.valueOf(R.drawable.opex_folder_setup));
    }

    public static SparseArray a() {
        if (c == null) {
            c = new SparseArray();
            try {
                for (Map.Entry<String, ?> entry : d().getAll().entrySet()) {
                    Object value = entry.getValue();
                    if ((value instanceof String) && !TextUtils.isEmpty((String) value)) {
                        try {
                            c.put(Integer.parseInt(entry.getKey()), (String) value);
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        return c;
    }

    public static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        HashMap hashMap = a;
        Integer num = (Integer) hashMap.get(str);
        if (num == null) {
            StringBuilder sb = new StringBuilder(str.length());
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt != 65039 && charAt != 65038 && charAt != 8205) {
                    sb.append(charAt);
                }
            }
            num = (Integer) hashMap.get(sb.toString());
        }
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static int c(MessagesController.DialogFilter messagesController$DialogFilter) {
        String a2;
        if (messagesController$DialogFilter == null || messagesController$DialogFilter.isDefault()) {
            a2 = li7.a(-157403982206504L);
        } else {
            int i = messagesController$DialogFilter.id;
            synchronized (dg4.class) {
                a2 = (String) a().get(i);
            }
            if (TextUtils.isEmpty(a2)) {
                int i2 = messagesController$DialogFilter.flags;
                a2 = (MessagesController.DIALOG_FILTER_FLAG_BOTS & i2) != 0 ? li7.a(-157416867108392L) : (MessagesController.DIALOG_FILTER_FLAG_CHANNELS & i2) != 0 ? li7.a(-157429752010280L) : (MessagesController.DIALOG_FILTER_FLAG_GROUPS & i2) != 0 ? li7.a(-157442636912168L) : ((MessagesController.DIALOG_FILTER_FLAG_CONTACTS | MessagesController.DIALOG_FILTER_FLAG_NON_CONTACTS) & i2) != 0 ? li7.a(-157455521814056L) : (MessagesController.DIALOG_FILTER_FLAG_EXCLUDE_READ & i2) != 0 ? "\u2705" : (i2 & MessagesController.DIALOG_FILTER_FLAG_EXCLUDE_MUTED) != 0 ? li7.a(-157476996650536L) : li7.a(-157489881552424L);
            }
        }
        int b2 = b(a2);
        return b2 == 0 ? R.drawable.opex_folder_custom : b2;
    }

    public static SharedPreferences d() {
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_folder_icons", 0);
        b = sharedPreferences2;
        return sharedPreferences2;
    }

    public static synchronized void e(int i, String str) {
        synchronized (dg4.class) {
            SparseArray a2 = a();
            if (TextUtils.equals((CharSequence) a2.get(i), str)) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                a2.remove(i);
            } else {
                a2.put(i, str);
            }
            try {
                SharedPreferences.Editor edit = d().edit();
                if (TextUtils.isEmpty(str)) {
                    edit.remove(String.valueOf(i));
                } else {
                    edit.putString(String.valueOf(i), str);
                }
                edit.apply();
            } catch (Throwable unused) {
            }
        }
    }
}
