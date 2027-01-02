package org.telegram.ui.bots;

import static org.telegram.messenger.LocaleController.formatPluralString;
import static org.telegram.messenger.LocaleController.formatString;
import static org.telegram.messenger.LocaleController.getString;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.LaunchActivity;

import java.util.ArrayList;
import org.telegram.ui.Opexgram.l;
import org.telegram.ui.Opexgram.w00;
import org.telegram.ui.Opexgram.wd;
import org.telegram.messenger.LocaleController;
import org.telegram.tgnet.TLObject;

/**
 * The owner of a bot invites users to a new private chat with it (messages.inviteUsersToBot).
 */
public class BotInvite {
    public static void a(int account, TLRPC.User bot, ArrayList users) {
        invite(account, bot, users);
    }

    public static final int MAX_USERS = 10;

    public static boolean canInvite(TLRPC.User bot) {
        return bot != null && bot.bot && bot.bot_can_edit;
    }

    public static void open(BaseFragment fragment, int currentAccount, TLRPC.User bot) {
        if (fragment == null || bot == null) {
            return;
        }
        final String botName = UserObject.getUserName(bot);
        if (!canInvite(bot)) {
            BulletinFactory.of(fragment).createErrorBulletin(AndroidUtilities.replaceTags(formatString(R.string.BotInviteErrorNotOwner, botName))).show();
            return;
        }
        GiftRecipientSheet.openMultiSelect(
            fragment,
            getString(R.string.BotInviteToBot),
            null,
            getString(R.string.Invite),
            MAX_USERS,
            users -> invite(currentAccount, bot, users)
        );
    }

    private static void invite(int currentAccount, TLRPC.User bot, ArrayList<TLRPC.User> users) {
        if (users == null || users.isEmpty()) {
            return;
        }
        final MessagesController controller = MessagesController.getInstance(currentAccount);
        final TLRPC.TL_messages_inviteUsersToBot req = new TLRPC.TL_messages_inviteUsersToBot();
        req.bot = controller.getInputUser(bot);
        for (final TLRPC.User user : users) {
            req.users.add(controller.getInputUser(user));
        }
        final String botName = UserObject.getUserName(bot);
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            final BaseFragment lastFragment = LaunchActivity.getSafeLastFragment();
            final BulletinFactory factory = lastFragment != null ? BulletinFactory.of(lastFragment) : BulletinFactory.global();
            if (res instanceof TLRPC.TL_boolTrue) {
                final CharSequence text;
                if (users.size() == 1) {
                    text = AndroidUtilities.replaceTags(formatString(R.string.BotInviteDone, UserObject.getUserName(users.get(0)), botName));
                } else {
                    text = AndroidUtilities.replaceTags(formatPluralString("BotInviteDoneMany", users.size(), botName));
                }
                factory.createUsersBulletin(users, text).show();
            } else if (err != null && "BOT_INVITE_ALREADY_STARTED".equals(err.text)) {
                final CharSequence text;
                if (users.size() == 1) {
                    text = AndroidUtilities.replaceTags(formatString(R.string.BotInviteErrorAlreadyStarted, UserObject.getUserName(users.get(0)), botName));
                } else {
                    text = AndroidUtilities.replaceTags(formatString(R.string.BotInviteErrorAlreadyStartedMany, botName));
                }
                factory.createErrorBulletin(text).show();
            } else if (err == null || err.text == null || err.text.startsWith("BOT_INVITE_")) {
                factory.createErrorBulletin(AndroidUtilities.replaceTags(formatString(R.string.BotInviteErrorFailed, botName))).show();
            } else {
                factory.makeForError(err).show();
            }
        }));
    }


public static void c(java.util.ArrayList p0, java.lang.String p1, org.telegram.tgnet.TLObject p2, org.telegram.tgnet.TLRPC.TL_error p3) {
        org.telegram.ui.bots.BotInvite.opex_lambda$invite$2(p0, p1, p2, p3);
    }


    public static /* synthetic */ void opex_lambda$invite$2(ArrayList arrayList, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new l((Object) tLObject, (Object) arrayList, (Object) str, (Object) tL_error, (byte) 5));
    }


public static void b(java.util.ArrayList p0, java.lang.String p1, org.telegram.tgnet.TLObject p2, org.telegram.tgnet.TLRPC.TL_error p3) {
        org.telegram.ui.bots.BotInvite.opex_lambda$invite$1(p2, p0, p1, p3);
    }


    public static /* synthetic */ void opex_lambda$invite$1(TLObject tLObject, ArrayList arrayList, String str, TLRPC.TL_error tL_error) {
        BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
        BulletinFactory of = safeLastFragment != null ? BulletinFactory.of(safeLastFragment) : BulletinFactory.global();
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            of.createUsersBulletin(arrayList, arrayList.size() == 1 ? AndroidUtilities.replaceTags(LocaleController.formatString(R.string.BotInviteDone, UserObject.getUserName((TLRPC.User) arrayList.get(0)), str)) : AndroidUtilities.replaceTags(LocaleController.formatPluralString("BotInviteDoneMany", arrayList.size(), str))).show();
            return;
        }
        if (tL_error != null) {
            if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error.text)) {
                of.createErrorBulletin(arrayList.size() == 1 ? AndroidUtilities.replaceTags(LocaleController.formatString(R.string.BotInviteErrorAlreadyStarted, UserObject.getUserName((TLRPC.User) arrayList.get(0)), str)) : AndroidUtilities.replaceTags(LocaleController.formatString(R.string.BotInviteErrorAlreadyStartedMany, str))).show();
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && !str2.startsWith("BOT_INVITE_")) {
                of.makeForError(tL_error).show();
                return;
            }
        }
        of.createErrorBulletin(AndroidUtilities.replaceTags(LocaleController.formatString(R.string.BotInviteErrorFailed, str))).show();
    }
}
