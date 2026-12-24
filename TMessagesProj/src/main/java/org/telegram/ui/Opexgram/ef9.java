package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.os.Looper;
import androidx.car.app.navigation.model.Maneuver;
import java.util.HashSet;
import java.util.Iterator;

public final class ef9 {
    public static final y03 i = new y03("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static ef9 k;
    public final ag8 a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final ya5 e = new ya5(Looper.getMainLooper(), (byte) 3);
    public final sx7 d = new sx7(this, (byte) 2);

    public ef9(SharedPreferences sharedPreferences, ag8 ag8Var, String str) {
        this.b = sharedPreferences;
        this.a = ag8Var;
        this.c = str;
    }

    public static void a(eb9 eb9Var) {
        ef9 ef9Var;
        if (!ag8.j || (ef9Var = k) == null) {
            return;
        }
        SharedPreferences sharedPreferences = ef9Var.b;
        String num = Integer.toString(eb9Var.a);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String j2 = yz4.j("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(j2)) {
            j2 = yz4.j("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(j2, System.currentTimeMillis()).apply();
        ef9Var.f.add(eb9Var);
        ef9Var.e.post(ef9Var.d);
    }

    public static eb9 b(String str) {
        switch (Integer.parseInt(str)) {
            case 0:
                return eb9.DEVELOPER_FEATURE_FLAG_UNKNOWN;
            case 1:
                return eb9.CAF_CAST_BUTTON;
            case 2:
                return eb9.CAF_EXPANDED_CONTROLLER;
            case 3:
                return eb9.CAF_MINI_CONTROLLER;
            case 4:
                return eb9.CAF_CONTAINER_CONTROLLER;
            case 5:
                return eb9.CAST_CONTEXT;
            case 6:
                return eb9.IMAGE_CACHE;
            case 7:
                return eb9.IMAGE_PICKER;
            case 8:
                return eb9.AD_BREAK_PARSER;
            case 9:
                return eb9.UI_STYLE;
            case 10:
                return eb9.HARDWARE_VOLUME_BUTTON;
            case 11:
                return eb9.NON_CAST_DEVICE_PROVIDER;
            case 12:
                return eb9.PAUSE_CONTROLLER;
            case 13:
                return eb9.SEEK_CONTROLLER;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return eb9.STREAM_VOLUME;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return eb9.UI_MEDIA_CONTROLLER;
            case 16:
                return eb9.PLAYBACK_RATE_CONTROLLER;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return eb9.PRECACHE;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return eb9.INSTRUCTIONS_VIEW;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return eb9.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
            case 20:
                return eb9.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
            case 21:
                return eb9.OPTION_DISABLE_DISCOVERY_AUTOSTART;
            case 22:
                return eb9.OPTION_DISABLE_ANALYTICS_LOGGING;
            case 23:
                return eb9.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return eb9.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return eb9.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return eb9.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return eb9.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return eb9.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                return eb9.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
            case 30:
                return eb9.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
            case 31:
                return eb9.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
            case 32:
                return eb9.CAST_UNAVAILABLE_BUTTON_VISIBLE;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                return eb9.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                return eb9.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                return eb9.CAST_OUTPUT_SWITCHER_ENABLED;
            case Maneuver.TYPE_STRAIGHT /* 36 */:
                return eb9.CAST_TRANSFER_TO_LOCAL_ENABLED;
            case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                return eb9.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
            case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                return eb9.CAST_BUTTON_DELEGATE;
            case Maneuver.TYPE_DESTINATION /* 39 */:
                return eb9.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
            case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                return eb9.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
            case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                return eb9.CAST_TRANSFER_TO_LOCAL_USED;
            case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                return eb9.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                return eb9.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
            case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                return eb9.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                return eb9.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
            case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                return eb9.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
            case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                return eb9.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
            case 48:
                return eb9.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
            case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                return eb9.CAF_NOTIFICATION_SERVICE;
            case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                return eb9.HARDWARE_VOLUME_BUTTON_PRESS;
            case 51:
                return eb9.CAST_SDK_DEFAULT_DEVICE_DIALOG;
            case 52:
                return eb9.CAST_SDK_CUSTOM_DEVICE_DIALOG;
            case 53:
                return eb9.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
            case 54:
                return eb9.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
            case 55:
                return eb9.CAF_MEDIA_NOTIFICATION_PROXY;
            default:
                return null;
        }
    }

    public final void c(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences.Editor edit = this.b.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        edit.apply();
    }
}
