package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.tgnet.TLRPC.TL_chatAdminRights;

public abstract class hd4 {
    public static final int[] a = {1, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 15};
    public static final int[] b = {1, 2, 3, 4, 6, 9, 10, 11, 12, 13, 15};

    public static boolean a(TLRPC.TL_chatAdminRights tLRPC$TL_chatAdminRights, int i) {
        switch (i) {
            case 1:
                return tLRPC$TL_chatAdminRights.change_info;
            case 2:
                return tLRPC$TL_chatAdminRights.post_messages;
            case 3:
                return tLRPC$TL_chatAdminRights.edit_messages;
            case 4:
                return tLRPC$TL_chatAdminRights.delete_messages;
            case 5:
                return tLRPC$TL_chatAdminRights.ban_users;
            case 6:
                return tLRPC$TL_chatAdminRights.invite_users;
            case 7:
                return tLRPC$TL_chatAdminRights.pin_messages;
            case 8:
                return tLRPC$TL_chatAdminRights.manage_topics;
            case 9:
                return tLRPC$TL_chatAdminRights.manage_call;
            case 10:
                return tLRPC$TL_chatAdminRights.post_stories;
            case 11:
                return tLRPC$TL_chatAdminRights.edit_stories;
            case 12:
                return tLRPC$TL_chatAdminRights.delete_stories;
            case 13:
                return tLRPC$TL_chatAdminRights.manage_direct_messages;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return tLRPC$TL_chatAdminRights.anonymous;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return tLRPC$TL_chatAdminRights.add_admins;
            default:
                return false;
        }
    }
}
