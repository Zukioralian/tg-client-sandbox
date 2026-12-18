package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import android.text.TextUtils;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;

public final class OpexgramSwipeActions {

    public static final class Action {
        public final String id;
        public final int titleRes;
        public final int iconRes;
        public final int filledIconRes;
        public final float iconScale;
        public final int[] menuIds;

        public Action(String id, int titleRes, int iconRes, int filledIconRes, float iconScale, int... menuIds) {
            this.id = id;
            this.titleRes = titleRes;
            this.iconRes = iconRes;
            this.filledIconRes = filledIconRes;
            this.iconScale = iconScale;
            this.menuIds = menuIds;
        }
    }

    public static final LinkedHashMap<String, Action> ACTIONS = new LinkedHashMap<>();
    private static SharedPreferences prefs;
    private static final ArrayList<String> order = new ArrayList<>();
    private static final HashSet<String> hidden = new HashSet<>();
    private static boolean enabled = true;
    private static boolean compact = false;
    private static int threshold = 100;
    private static boolean loaded = false;

    static {
        register("reply", R.string.Reply, R.drawable.menu_reply, R.drawable.filled_button_reply, 1.0f, 8);
        register("forward", R.string.Forward, R.drawable.msg_forward, R.drawable.filled_button_share, 1.0f, 2);
        register("copy", R.string.Copy, R.drawable.msg_copy, R.drawable.msg_copy_filled, 0.85f, 3, 16);
        register("save", R.string.Save, R.drawable.msg_download, R.drawable.opexgram_swipe_save, 1.0f, 4, 7, 10);
        register("retry", R.string.Retry, R.drawable.msg_retry, R.drawable.opexgram_swipe_retry, 1.0f, 0);
        register("edit", R.string.Edit, R.drawable.msg_edit, R.drawable.filled_profile_edit_24, 1.0f, 12);
        register("translate", R.string.TranslateMessage, R.drawable.msg_translate, R.drawable.menu_feature_translate, 0.75f, 29);
        register("delete", R.string.Delete, R.drawable.msg_delete, R.drawable.msg_delete_filled, 0.85f, 1);
    }

    private static void register(String id, int titleRes, int iconRes, int filledIconRes, float iconScale, int... menuIds) {
        ACTIONS.put(id, new Action(id, titleRes, iconRes, filledIconRes, iconScale, menuIds));
    }

    private static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_swipe_actions", 0);
        }
        return prefs;
    }

    private static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        String orderStr = "";
        String hiddenStr = "";
        try {
            SharedPreferences p = getPrefs();
            enabled = p.getBoolean("enabled", true);
            compact = p.getBoolean("compact", false);
            threshold = Math.max(50, Math.min(250, p.getInt("threshold", 100)));
            orderStr = p.getString("order", "");
            hiddenStr = p.getString("hidden", "");
        } catch (Throwable ignore) {
        }
        for (String id : split(orderStr)) {
            if (ACTIONS.containsKey(id) && !order.contains(id)) {
                order.add(id);
            }
        }
        for (String id : ACTIONS.keySet()) {
            if (!order.contains(id)) {
                order.add(id);
            }
        }
        for (String id : split(hiddenStr)) {
            if (ACTIONS.containsKey(id)) {
                hidden.add(id);
            }
        }
    }

    private static ArrayList<String> split(String str) {
        ArrayList<String> list = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            for (String part : str.split(",")) {
                String trimmed = part.trim();
                if (!trimmed.isEmpty()) {
                    list.add(trimmed);
                }
            }
        }
        return list;
    }

    private static synchronized void save() {
        try {
            getPrefs().edit()
                    .putBoolean("enabled", enabled)
                    .putBoolean("compact", compact)
                    .putInt("threshold", threshold)
                    .putString("order", TextUtils.join(",", order))
                    .putString("hidden", TextUtils.join(",", hidden))
                    .apply();
        } catch (Throwable ignore) {
        }
    }

    public static synchronized boolean isEnabled() {
        ensureLoaded();
        return enabled;
    }

    public static synchronized void setEnabled(boolean value) {
        ensureLoaded();
        enabled = value;
        save();
    }

    public static synchronized boolean isCompact() {
        ensureLoaded();
        return compact;
    }

    public static synchronized void toggleCompact() {
        ensureLoaded();
        compact = !compact;
        save();
    }

    public static synchronized int getThreshold() {
        ensureLoaded();
        return threshold;
    }

    public static synchronized void setThreshold(int value) {
        ensureLoaded();
        threshold = Math.max(50, Math.min(250, value));
        save();
    }

    public static synchronized boolean isActionEnabled(String id) {
        ensureLoaded();
        return !hidden.contains(id);
    }

    public static synchronized void setActionEnabled(String id, boolean value) {
        ensureLoaded();
        if (!ACTIONS.containsKey(id)) {
            return;
        }
        boolean changed = value ? hidden.remove(id) : hidden.add(id);
        if (changed) {
            save();
        }
    }

    public static synchronized ArrayList<Action> getOrderedActions() {
        ensureLoaded();
        ArrayList<Action> result = new ArrayList<>(order.size());
        for (String id : order) {
            Action action = ACTIONS.get(id);
            if (action != null) {
                result.add(action);
            }
        }
        return result;
    }

    public static synchronized ArrayList<Action> getEnabledActions() {
        ArrayList<Action> result = getOrderedActions();
        for (int i = result.size() - 1; i >= 0; i--) {
            if (hidden.contains(result.get(i).id)) {
                result.remove(i);
            }
        }
        return result;
    }

    public static synchronized int getEnabledCount() {
        ensureLoaded();
        return ACTIONS.size() - hidden.size();
    }

    public static synchronized void setOrder(ArrayList<String> newOrder) {
        ensureLoaded();
        ArrayList<String> result = new ArrayList<>(ACTIONS.size());
        for (String id : newOrder) {
            if (ACTIONS.containsKey(id) && !result.contains(id)) {
                result.add(id);
            }
        }
        for (String id : order) {
            if (!result.contains(id)) {
                result.add(id);
            }
        }
        if (!result.equals(order)) {
            order.clear();
            order.addAll(result);
            save();
        }
    }

    public static synchronized void reset() {
        ensureLoaded();
        enabled = true;
        compact = false;
        threshold = 100;
        hidden.clear();
        order.clear();
        order.addAll(ACTIONS.keySet());
        save();
    }
}
