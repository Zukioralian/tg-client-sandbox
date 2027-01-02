package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class pb4 extends UniversalFragment {
    public final boolean a;
    public TLRPC.TL_chatAdminRights b;
    public boolean c;
    public boolean d;

    public pb4(boolean z) {
        this.a = z;
    }

    public static TLRPC.TL_chatAdminRights f(TLObject tlObject, boolean z) {
        TLGen_UserFull userFull;
        if (!(tlObject instanceof TLGen_users_UserFull) || (userFull = ((TLGen_users_UserFull) tlObject).full_user) == null) {
            return null;
        }
        return z ? userFull.bot_broadcast_admin_rights : userFull.bot_group_admin_rights;
    }

    @Override
    public final View createView(Context context) {
        View view = super.createView(context);
        this.listView.setSections();
        return view;
    }

    @Override
    public final void fillItems(ArrayList items, UniversalAdapter adapter) {
        int strRes;
        x93.s(R.string.EditAdminWhatCanDo, items);
        if (this.b == null) {
            x93.D(R.string.Loading, -1, items);
        } else {
            boolean z = this.a;
            int[] iArr = z ? hd4.b : hd4.a;
            for (int i : iArr) {
                int i2 = i + 100;
                switch (i) {
                    case 1:
                        strRes = z ? R.string.EditAdminChangeChannelInfo : R.string.EditAdminChangeGroupInfo;
                        break;
                    case 2:
                        strRes = R.string.EditAdminPostMessages;
                        break;
                    case 3:
                        strRes = R.string.EditAdminEditMessages;
                        break;
                    case 4:
                        strRes = R.string.EditAdminDeleteMessages;
                        break;
                    case 5:
                        strRes = R.string.EditAdminBanUsers;
                        break;
                    case 6:
                        strRes = z ? R.string.EditAdminAddUsersViaLink : R.string.EditAdminAddUsers;
                        break;
                    case 7:
                        strRes = R.string.EditAdminPinMessages;
                        break;
                    case 8:
                        strRes = R.string.ManageTopicsPermission;
                        break;
                    case 9:
                        strRes = R.string.StartVoipChatPermission;
                        break;
                    case 10:
                        strRes = R.string.EditAdminPostStories;
                        break;
                    case 11:
                        strRes = R.string.EditAdminEditStories;
                        break;
                    case 12:
                        strRes = R.string.EditAdminDeleteStories;
                        break;
                    case 13:
                        strRes = R.string.EditAdminManageDirect;
                        break;
                    case 14:
                        strRes = R.string.EditAdminSendAnonymously;
                        break;
                    default:
                        strRes = R.string.EditAdminAddAdmins;
                        break;
                }
                items.add(UItem.asCheck(i2, LocaleController.getString(strRes)).setChecked(hd4.a(this.b, i)));
            }
        }
        w80.q(R.string.OpexgramBotRightsScreenInfo, items);
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(this.a ? R.string.OpexgramBotChannelRights : R.string.OpexgramBotGroupRights);
    }

    @Override
    public final void onClick(UItem item, View view, int position, float x, float y) {
        int i;
        if (this.b == null || (i = item.id) < 100) {
            return;
        }
        int i2 = i - 100;
        boolean z = !hd4.a(this.b, i2);
        TLRPC.TL_chatAdminRights rights = this.b;
        switch (i2) {
            case 1:
                rights.change_info = z;
                break;
            case 2:
                rights.post_messages = z;
                break;
            case 3:
                rights.edit_messages = z;
                break;
            case 4:
                rights.delete_messages = z;
                break;
            case 5:
                rights.ban_users = z;
                break;
            case 6:
                rights.invite_users = z;
                break;
            case 7:
                rights.pin_messages = z;
                break;
            case 8:
                rights.manage_topics = z;
                break;
            case 9:
                rights.manage_call = z;
                break;
            case 10:
                rights.post_stories = z;
                break;
            case 11:
                rights.edit_stories = z;
                break;
            case 12:
                rights.delete_stories = z;
                break;
            case 13:
                rights.manage_direct_messages = z;
                break;
            case 14:
                rights.anonymous = z;
                break;
            case 15:
                rights.add_admins = z;
                break;
        }
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(z);
        }
        this.listView.adapter.update(true);
        save();
    }

    @Override
    public final boolean onFragmentCreate() {
        TLMethod_users_getFullUser req = new TLMethod_users_getFullUser();
        req.id = new TLGen_InputUser_inputUserSelf();
        getConnectionsManager().sendRequest(req, new ob4(this, (byte) 0));
        return super.onFragmentCreate();
    }

    @Override
    public final boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    public final void save() {
        TLRPC.TL_chatAdminRights rights;
        TLObject req;
        if (this.c) {
            this.d = true;
            return;
        }
        this.c = true;
        this.d = false;
        TLRPC.TL_chatAdminRights current = this.b;
        boolean z = this.a;
        if (current != null) {
            int[] iArr = z ? hd4.b : hd4.a;
            int count = 0;
            for (int i : iArr) {
                if (hd4.a(current, i)) {
                    count++;
                }
            }
            if (count != 0) {
                rights = TLRPC.TL_chatAdminRights.clone(current);
                rights.other = true;
            } else {
                rights = new TLRPC.TL_chatAdminRights();
            }
        } else {
            rights = new TLRPC.TL_chatAdminRights();
        }
        if (z) {
            wb4 wb4Var = new wb4();
            wb4Var.a = rights;
            req = wb4Var;
        } else {
            yb4 yb4Var = new yb4();
            yb4Var.a = rights;
            req = yb4Var;
        }
        getConnectionsManager().sendRequest(req, new ob4(this, (byte) 1));
    }
}
