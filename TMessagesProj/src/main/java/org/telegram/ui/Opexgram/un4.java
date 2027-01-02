package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;
import org.telegram.tlgen.*;
import org.telegram.ui.Components.IconBackgroundColors;
import org.telegram.ui.Components.UItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;

public abstract class un4 {
    public static final LinkedHashMap<String, tn4> a = new LinkedHashMap<>();
    public static final HashMap<Integer, tn4> b = new HashMap<>();
    public static SharedPreferences c;
    public static final ArrayList<ArrayList<String>> d = new ArrayList<>();
    public static final HashSet<String> e = new HashSet<>();
    public static boolean f;

    static {
        e("account", 0, 1, R.string.SettingsAccount, R.drawable.settings_account, IconBackgroundColors.BLUE);
        e("chat", 0, 2, R.string.SettingsChat, R.drawable.settings_chat, IconBackgroundColors.ORANGE);
        e("privacy", 0, 3, R.string.SettingsPrivacySecurity, R.drawable.settings_privacy, IconBackgroundColors.GREEN);
        e("notifications", 0, 5, R.string.SettingsNotifications, R.drawable.settings_sounds, IconBackgroundColors.RED);
        e("data", 0, 6, R.string.SettingsData, R.drawable.settings_data, IconBackgroundColors.BLUE_DEEP);
        e("folders", 0, 7, R.string.SettingsFolders, R.drawable.settings_folders, IconBackgroundColors.BLUE_ALT);
        e("devices", 0, 8, R.string.SettingsDevices, R.drawable.settings_devices, IconBackgroundColors.CYAN);
        e("power", 0, 9, R.string.SettingsPowerSaving, R.drawable.settings_power, IconBackgroundColors.ORANGE_DEEP);
        e("language", 0, 10, R.string.SettingsLanguage, R.drawable.settings_language, IconBackgroundColors.ORANGE_DEEP);

        d("premium", 1, 11, R.string.TelegramPremium, R.drawable.settings_premium, -4826625, -10388225);
        d("stars", 1, 12, R.string.TelegramStars, R.drawable.settings_stars, -1071598, -1608430);
        d("ton", 1, 13, R.string.GramEarnings, R.drawable.filled_gram_earnings, -14965523, -15431455);
        d("wallet", 1, 0, R.string.OpexgramSettingsMenuWallet, R.drawable.settings_gram_24, -14965523, -15431455);
        d("business", 1, 15, R.string.TelegramBusiness, R.drawable.settings_business, -765355, -2148011);
        d("gift", 1, 16, R.string.SendAGift, R.drawable.settings_gift, -816335, -1940716);

        e("ask", 2, 17, R.string.AskAQuestion, R.drawable.settings_ask, IconBackgroundColors.ORANGE);
        e("faq", 2, 18, R.string.TelegramFAQ, R.drawable.settings_faq, IconBackgroundColors.BLUE_LIGHT);
        e("features", 2, 23, R.string.TelegramFeatures, R.drawable.settings_features, IconBackgroundColors.PURPLE);
        e("policy", 2, 19, R.string.PrivacyPolicy, R.drawable.settings_policy, IconBackgroundColors.GREEN);
    }

    public static int a(int startIndex, int section, ArrayList<UItem> items) {
        b();
        if (section < 0 || section >= 3 || startIndex < 0 || startIndex > items.size()) {
            return 0;
        }
        ArrayList<UItem> tail = new ArrayList<>(items.subList(startIndex, items.size()));
        if (tail.isEmpty()) {
            return 0;
        }
        while (items.size() > startIndex) {
            items.remove(items.size() - 1);
        }
        ArrayList<UItem> filtered = new ArrayList<>(tail.size());
        IdentityHashMap<UItem, Integer> orderMap = new IdentityHashMap<>();
        for (int i = 0; i < tail.size(); i++) {
            UItem item = tail.get(i);
            tn4 entry;
            if (item.object instanceof TLGen_AttachMenuBot_attachMenuBot) {
                entry = a.get("wallet");
                if (entry == null || entry.b != section) {
                    entry = null;
                }
            } else {
                entry = b.get(section * 1000 + item.id);
            }
            int pos;
            if (entry != null) {
                if (!f(entry.a)) {
                    continue;
                }
                synchronized (un4.class) {
                    ArrayList<String> order = d.get(section);
                    pos = order.indexOf(entry.a);
                    if (pos < 0) {
                        pos = order.size();
                    }
                }
            } else {
                pos = Integer.MAX_VALUE;
            }
            orderMap.put(item, pos);
            filtered.add(item);
        }
        Collections.sort(filtered, (u1, u2) -> Integer.compare(orderMap.get(u1), orderMap.get(u2)));
        items.addAll(filtered);
        return filtered.size();
    }

    public static synchronized void b() {
        if (f) {
            return;
        }
        f = true;
        for (int i = 0; i < 3; i++) {
            d.add(new ArrayList<>());
        }
        for (int i = 0; i < 3; i++) {
            String raw = "";
            try {
                raw = g().getString("order_" + i, "");
            } catch (Throwable ignored) {
            }
            ArrayList<String> list = d.get(i);
            ArrayList<String> parsed = j(raw);
            for (int j = 0; j < parsed.size(); j++) {
                String key = parsed.get(j);
                tn4 entry = a.get(key);
                if (entry != null && entry.b == i && !list.contains(key)) {
                    list.add(key);
                }
            }
            for (tn4 entry : a.values()) {
                if (entry.b == i && !list.contains(entry.a)) {
                    list.add(entry.a);
                }
            }
        }
        String hiddenRaw = "";
        try {
            hiddenRaw = g().getString("hidden", "");
        } catch (Throwable ignored) {
        }
        ArrayList<String> hiddenParsed = j(hiddenRaw);
        for (int i = 0; i < hiddenParsed.size(); i++) {
            String key = hiddenParsed.get(i);
            if (a.containsKey(key)) {
                e.add(key);
            }
        }
    }

    public static synchronized ArrayList<tn4> c(int section) {
        b();
        ArrayList<tn4> result = new ArrayList<>();
        if (section >= 0 && section < 3) {
            ArrayList<String> keys = d.get(section);
            for (int i = 0; i < keys.size(); i++) {
                tn4 entry = a.get(keys.get(i));
                if (entry != null) {
                    result.add(entry);
                }
            }
        }
        return result;
    }

    public static void d(String key, int section, int id, int titleRes, int iconRes, int topColor, int bottomColor) {
        tn4 entry = new tn4(key, section, titleRes, iconRes, topColor, bottomColor);
        a.put(key, entry);
        if (id != 0) {
            b.put(section * 1000 + id, entry);
        }
    }

    public static void e(String key, int section, int id, int titleRes, int iconRes, IconBackgroundColors colors) {
        d(key, section, id, titleRes, iconRes, colors.top, colors.bottom);
    }

    public static synchronized boolean f(String key) {
        b();
        return !e.contains(key);
    }

    public static synchronized SharedPreferences g() {
        if (c == null) {
            c = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_settings_menu", Context.MODE_PRIVATE);
        }
        return c;
    }

    public static synchronized void g(int section, ArrayList<String> keys) {
        if (section >= 0 && section < d.size()) {
            d.get(section).clear();
            d.get(section).addAll(keys);
        }
        i();
    }

    public static synchronized void h() {
        b();
        e.clear();
        for (int i = 0; i < 3; i++) {
            ArrayList<String> list = d.get(i);
            list.clear();
            for (tn4 entry : a.values()) {
                if (entry.b == i) {
                    list.add(entry.a);
                }
            }
        }
        i();
    }

    public static synchronized void i() {
        try {
            SharedPreferences.Editor editor = g().edit();
            for (int i = 0; i < 3; i++) {
                editor.putString("order_" + i, TextUtils.join(",", d.get(i)));
            }
            editor.putString("hidden", TextUtils.join(",", e)).apply();
        } catch (Throwable ignored) {
        }
    }

    public static ArrayList<String> j(String str) {
        ArrayList<String> result = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            String[] parts = str.split(",");
            for (String part : parts) {
                String trimmed = part.trim();
                if (!trimmed.isEmpty()) {
                    result.add(trimmed);
                }
            }
        }
        return result;
    }
}
