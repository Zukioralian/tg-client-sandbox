package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;

import java.util.LinkedHashMap;

public final class OpexgramDoubleTap {

    public static final class Action {
        public final String id;
        public final int titleRes;
        public final int iconRes;
        public final int[] menuIds;

        public Action(String id, int titleRes, int iconRes, int... menuIds) {
            this.id = id;
            this.titleRes = titleRes;
            this.iconRes = iconRes;
            this.menuIds = menuIds;
        }
    }

    public static final LinkedHashMap<String, Action> ACTIONS = new LinkedHashMap<>();
    private static SharedPreferences prefs;
    private static String incomingAction = "reaction";
    private static String outgoingAction = "reaction";
    private static boolean loaded = false;

    static {
        register("reaction", R.string.OpexgramDoubleTapReaction, R.drawable.msg_reactions2);
        register("reply", R.string.Reply, R.drawable.menu_reply, 8);
        register("edit", R.string.Edit, R.drawable.msg_edit, 12);
        register("copy", R.string.Copy, R.drawable.msg_copy, 3, 16);
        register("forward", R.string.Forward, R.drawable.msg_forward, 2);
        register("delete", R.string.Delete, R.drawable.msg_delete, 1);
        register("pin", R.string.PinMessage, R.drawable.msg_pin, 13, 14);
        register("translate", R.string.TranslateMessage, R.drawable.msg_translate, 29);
        register("save", R.string.Save, R.drawable.msg_download, 4, 7, 10);
        register("select", R.string.Select, R.drawable.msg_select);
        register("none", R.string.None, R.drawable.msg_cancel);
    }

    private static void register(String id, int titleRes, int iconRes, int... menuIds) {
        ACTIONS.put(id, new Action(id, titleRes, iconRes, menuIds));
    }

    private static synchronized SharedPreferences getPrefs() {
        if (prefs == null) {
            prefs = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_double_tap", 0);
        }
        return prefs;
    }

    private static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            SharedPreferences p = getPrefs();
            outgoingAction = sanitize(p.getString("out", "reaction"), true);
            incomingAction = sanitize(p.getString("in", "reaction"), false);
        } catch (Throwable ignore) {
        }
    }

    private static String sanitize(String id, boolean outgoing) {
        if (id == null || !ACTIONS.containsKey(id) || (!outgoing && "edit".equals(id))) {
            return "reaction";
        }
        return id;
    }

    public static synchronized String getAction(boolean outgoing) {
        ensureLoaded();
        return outgoing ? outgoingAction : incomingAction;
    }

    public static synchronized void setAction(boolean outgoing, String id) {
        ensureLoaded();
        String valid = sanitize(id, outgoing);
        if (outgoing) {
            outgoingAction = valid;
            getPrefs().edit().putString("out", valid).apply();
        } else {
            incomingAction = valid;
            getPrefs().edit().putString("in", valid).apply();
        }
    }
}
