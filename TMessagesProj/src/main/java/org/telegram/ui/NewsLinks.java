package org.telegram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;
import static org.telegram.messenger.LocaleController.getString;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.ContactsContract;
import android.telephony.TelephonyManager;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;

import org.telegram.PhoneFormat.PhoneFormat;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.FormattedDateSpan;
import org.telegram.ui.Components.HashtagActivity;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.Components.TextStyleSpan;
import org.telegram.ui.Components.URLSpanMono;
import org.telegram.ui.Components.URLSpanNoUnderline;
import org.telegram.ui.Components.URLSpanReplacement;
import org.telegram.ui.Components.URLSpanUserMention;
import org.telegram.ui.Components.voip.VoIPHelper;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.WalletSendEnterAmount;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import android.app.Activity;
import android.view.View;
import org.telegram.ui.Opexgram.b04;
import org.telegram.ui.Opexgram.g33;
import org.telegram.ui.Opexgram.gj;
import org.telegram.ui.Opexgram.j43;
import org.telegram.ui.Opexgram.pn;
import org.telegram.ui.Opexgram.rh0;
import org.telegram.ui.Opexgram.w04;
import org.telegram.ui.Opexgram.x04;
import org.telegram.ui.Opexgram.xf0;
import org.telegram.ui.Opexgram.xt3;
import android.widget.FrameLayout;
import org.telegram.ui.Opexgram.dw;
import org.telegram.ui.Opexgram.i80;
import org.telegram.ui.Opexgram.ig0;
import org.telegram.ui.Opexgram.jb2;
import org.telegram.ui.Opexgram.k80;
import org.telegram.ui.Opexgram.of4;
import org.telegram.ui.Opexgram.ph0;
import org.telegram.ui.Opexgram.qz;
import org.telegram.ui.Opexgram.sa3;
import org.telegram.ui.Opexgram.tb;
import org.telegram.ui.Opexgram.u04;
import org.telegram.ui.Opexgram.x93;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.CountrySelectActivity;
import org.webrtc.MediaStreamTrack;
import org.telegram.ui.Opexgram.tz;
import org.telegram.ui.Opexgram.w70;
import org.telegram.ui.Opexgram.gg0;
import org.telegram.ui.Opexgram.vz;
import java.util.Objects;
import org.telegram.messenger.R.drawable;
import org.telegram.messenger.R.string;

/**
 * [NEWS-LINKS] Taps and long presses on the links of a News post, as in a chat (ChatActivity.didPressMessageUrl and its
 * menus): a hidden or suspicious URL asks first, a phone number, a date, a username, a TON address or a card opens its menu,
 * and a long press opens the link's menu over the blurred screen with the link lifted out of the post. What only a chat has
 * (bot commands, a reply's media timestamps, a link to a message of the same chat, URL login) is left out.
 */
public class NewsLinks {
    public static void r(NewsLinks owner, TLRPC.User[] users) {
        owner.fragment.presentFragment(org.telegram.ui.ProfileActivity.of(users[0].id));
    }
    public static void y(NewsLinks links, TLRPC.User user) {
        links.fragment.presentFragment(ChatActivity.of(user.id));
    }

    public static void B(NewsLinks owner, TLRPC.TL_bankCardOpenUrl url) {
        owner.opex_lambda$showCardMenu$32(url);
    }

    public static void c0(NewsLinks owner, boolean isMail, String text, boolean isHashtag) {
        owner.opex_lambda$showLinkMenu$6(isMail, text, isHashtag);
    }

    public static void K(NewsLinks owner, ItemOptions options, long dialogId, TLRPC.TL_messageEntityFormattedDate date, ArrayList<MessageObject> messages, ScrimOptions dialog) {
        owner.opex_lambda$showDateMenu$23(options, dialogId, date, messages, dialog);
    }

    public static void m(NewsLinks owner, ArrayList<MessageObject> messages, long dialogId, ScrimOptions dialog, boolean notify, int scheduleDate, int repeatPeriod) {
        owner.opex_lambda$showDateMenu$22(messages, dialogId, dialog, notify, scheduleDate, repeatPeriod);
    }

    public static void addToExistingContact(Utilities.Callback<Boolean> callback) {
        callback.run(false);
    }


    /** The host's part of an open (its telemetry; a mention it opens itself): true when it opened the link. */
    public interface OpenListener {
        boolean onOpen(MessageObject message, ClickableSpan span);
    }

    private final BaseFragment fragment;
    private final Theme.ResourcesProvider resourcesProvider;
    private final OpenListener listener;
    private Browser.Progress currentProgress;

    public NewsLinks(BaseFragment fragment, Theme.ResourcesProvider resourcesProvider, OpenListener listener) {
        this.fragment = fragment;
        this.resourcesProvider = resourcesProvider;
        this.listener = listener;
    }

    private int currentAccount() {
        return fragment.getCurrentAccount();
    }

    private MessagesController controller() {
        return MessagesController.getInstance(currentAccount());
    }

    // MARK: tap

    /** A tap on a link, after the host's {@link OpenListener} left it to us. */
    public void onClick(LinkSpanDrawable.LinksTextView view, MessageObject message, ArrayList<MessageObject> album, CharacterStyle span) {
        open(view, message, album, span, false);
    }

    private void open(LinkSpanDrawable.LinksTextView view, MessageObject message, ArrayList<MessageObject> album, CharacterStyle span, boolean fromMenu) {
        if (span == null || fragment.getParentActivity() == null) return;
        if (span instanceof URLSpanMono) {
            copyMono(message, (URLSpanMono) span);
        } else if (span instanceof URLSpanUserMention) {
            TLRPC.User user = controller().getUser(Utilities.parseLong(((URLSpanUserMention) span).getURL()));
            if (user != null) controller().openChatOrProfileWith(user, null, fragment, 0, false);
        } else if (span instanceof FormattedDateSpan) {
            FormattedDateSpan date = (FormattedDateSpan) span;
            showDateMenu(view, message, album, date, date.entity);
        } else if (span instanceof URLSpanNoUnderline) {
            String str = ((URLSpanNoUnderline) span).getURL();
            if (str == null) return;
            if (str.startsWith("tel:")) {
                showPhoneMenu(view, span, str.substring(4));
            } else if (str.startsWith("tonaddress:")) {
                showTonAddressMenu(view, span, str.substring(11));
            } else if (str.startsWith("card:")) {
                showCardMenu(view, span, str.substring(5));
            } else if (str.startsWith("/") || str.startsWith("video") || str.startsWith("audio")) {
                // a bot command, or a time in the post's own player: a chat's, nothing here
            } else {
                openClickableLink(view, span, str);
            }
        } else if (span instanceof URLSpan) {
            final String url = ((URLSpan) span).getURL();
            if (url == null) return;
            if (url.startsWith("tel:")) {
                showPhoneMenu(view, span, url.substring(4));
                return;
            }
            if (Browser.isGetPremiumUrl(url)) {
                Browser.openUrl(fragment.getParentActivity(), url.contains("://") ? url : "https://" + url);
                return;
            }
            // A text whose link is hidden asks first, as a suspicious URL does; from the link's menu the URL was seen.
            boolean forceAlert = !fromMenu && (span instanceof URLSpanReplacement && !url.startsWith("mailto:") || AndroidUtilities.shouldShowUrlInAlert(url));
            if (Browser.urlMustNotHaveConfirmation(url)) forceAlert = false;
            processExternalUrl(fromMenu ? 0 : 2, url, span, view, forceAlert);
        } else if (span instanceof ClickableSpan) {
            ((ClickableSpan) span).onClick(view);
        }
    }

    private boolean hostOpens(MessageObject message, CharacterStyle span) {
        return listener != null && span instanceof ClickableSpan && listener.onOpen(message, (ClickableSpan) span);
    }

    private void openClickableLink(LinkSpanDrawable.LinksTextView view, CharacterStyle span, String str) {
        String username = Browser.extractUsername(str);
        if (username != null) {
            username = username.toLowerCase();
            if (str.startsWith("@")) {
                controller().openByUserName(username, fragment, 0, makeProgress(view, span));
            } else {
                processExternalUrl(0, str, span, view, false);
            }
        } else if (str.startsWith("#") || str.startsWith("$")) {
            // No chat to search in: the hashtag across public posts (and the channel's, for #tag@channel).
            fragment.presentFragment(new HashtagActivity(str, resourcesProvider));
        } else {
            processExternalUrl(0, str, span, view, false);
        }
    }

    private void processExternalUrl(int type, String url, CharacterStyle span, LinkSpanDrawable.LinksTextView view, boolean forceAlert) {
        if (forceAlert || AndroidUtilities.shouldShowUrlInAlert(url)) {
            boolean forceNotInternalForApps = false;
            if (span instanceof URLSpanReplacement && ((URLSpanReplacement) span).getTextStyleRun() != null && (((URLSpanReplacement) span).getTextStyleRun().flags & TextStyleSpan.FLAG_STYLE_TEXT_URL) != 0) {
                forceNotInternalForApps = true;
            }
            AlertsCreator.showOpenUrlAlert(fragment, url, true, true, true, forceNotInternalForApps, makeProgress(view, span), resourcesProvider);
        } else {
            Browser.openUrl(fragment.getParentActivity(), Uri.parse(url), true, true, makeProgress(view, span));
        }
    }

    public void copyMono(MessageObject message, URLSpanMono span) {
        if (message != null && (message.messageOwner != null && message.messageOwner.noforwards || controller().isChatNoForwards(-message.getDialogId()))) {
            return;
        }
        span.copyToClipboard();
        BulletinFactory.of(fragment).createCopyBulletin(getString(R.string.TextCopied)).show();
    }

    private /* synthetic */ void opex_lambda$showLinkMenu$6(boolean isMail, String text, boolean isHashtag) {
        AndroidUtilities.addToClipboard(isMail ? text.substring(7) : text);
        if (text.startsWith("@")) {
            of4.w(BulletinFactory.of(fragment), R.string.UsernameCopied);
        } else if (isHashtag) {
            of4.w(BulletinFactory.of(fragment), R.string.HashtagCopied);
        } else {
            BulletinFactory.of(fragment).createCopyLinkBulletin().show();
        }
    }

    /** The link shimmers while what it opens loads, as in a chat. */
    private Browser.Progress makeProgress(LinkSpanDrawable.LinksTextView view, CharacterStyle span) {
        if (currentProgress != null) {
            currentProgress.cancel(true);
            currentProgress = null;
        }
        if (view == null || span == null) return null;
        return currentProgress = new Browser.Progress() {
            @Override
            public void init() {
                view.setLoading(span);
            }

            @Override
            public void end(boolean replaced) {
                if (!replaced) {
                    AndroidUtilities.runOnUIThread(() -> view.setLoading(null), 240);
                }
            }
        };
    }

    // MARK: long press

    /** A long press on a link: its menu, as ChatActivity.didPressMessageUrl with longPress. */
    public void onLongClick(LinkSpanDrawable.LinksTextView view, MessageObject message, ArrayList<MessageObject> album, CharacterStyle span) {
        if (span == null || fragment.getParentActivity() == null) return;
        if (span instanceof URLSpanMono) {
            copyMono(message, (URLSpanMono) span);
        } else if (span instanceof URLSpanUserMention) {
            if (!hostOpens(message, span)) open(view, message, album, span, true);
        } else if (span instanceof FormattedDateSpan) {
            FormattedDateSpan date = (FormattedDateSpan) span;
            showDateMenu(view, message, album, date, date.entity);
        } else if (span instanceof URLSpanNoUnderline) {
            String str = ((URLSpanNoUnderline) span).getURL();
            if (str == null) return;
            if (str.startsWith("tel:")) {
                showPhoneMenu(view, span, str.substring(4));
            } else if (str.startsWith("tonaddress:")) {
                showTonAddressMenu(view, span, str.substring(11));
            } else if (str.startsWith("card:")) {
                showCardMenu(view, span, str.substring(5));
            } else if (str.startsWith("/") || str.startsWith("video") || str.startsWith("audio")) {
                // a chat's, nothing here
            } else if (str.startsWith("@")) {
                showUsernameMenu(view, span, str.substring(1));
            } else {
                showLinkMenu(view, message, album, span, str);
            }
        } else if (span instanceof URLSpan) {
            final String url = ((URLSpan) span).getURL();
            if (url == null) return;
            if (url.startsWith("tel:")) {
                showPhoneMenu(view, span, url.substring(4));
            } else {
                showLinkMenu(view, message, album, span, url);
            }
        }
    }

    private ScrimOptions makeScrim(ItemOptions options) {
        final ScrimOptions dialog = new ScrimOptions(fragment.getContext(), resourcesProvider);
        options.setOnDismiss(dialog::dismissFast);
        return dialog;
    }

    private void show(ScrimOptions dialog, ItemOptions options, LinkSpanDrawable.LinksTextView view, CharacterStyle span, CharSequence replaceText) {
        dialog.setItemOptions(options);
        dialog.setScrim(view, span, replaceText, Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider));
        fragment.showDialog(dialog);
    }

    /** As ChatActivity.didLongPressLink. */
    private void showLinkMenu(LinkSpanDrawable.LinksTextView view, MessageObject message, ArrayList<MessageObject> album, CharacterStyle span, String str) {
        final Context context = fragment.getParentActivity();
        // An open from this menu is the tap's open_link / open_iv.
        final Runnable feed = () -> hostOpens(message, span);
        final ItemOptions options = ItemOptions.makeOptions(fragment, view, true);
        final ScrimOptions dialog = makeScrim(options);

        final boolean allowCustomTabs = !Browser.isInternalUri(Uri.parse(str), null);
        final boolean inAppBrowser = controller().isWebBrowserOpenInApp(str);
        final boolean customTabs = inAppBrowser && allowCustomTabs;
        final boolean isHashtag = str.startsWith("#") || str.startsWith("$");
        final boolean isMail = str.startsWith("mailto:");

        if (!isMail) {
            options.add(customTabs && !isHashtag ? R.drawable.menu_website : R.drawable.msg_openin, getString(customTabs && !isHashtag ? R.string.OpenInTelegramBrowser2 : R.string.Open), () -> {
                if (customTabs && !isHashtag) {
                    feed.run();
                    Browser.openInTelegramBrowser(context, str, null);
                } else if (!hostOpens(message, span)) {
                    open(view, message, album, span, true);
                }
            });
        }
        if (customTabs && !isHashtag || isMail) {
            options.add(R.drawable.msg_openin, getString(R.string.OpenInSystemBrowser2), () -> {
                if (controller().isWebBrowserExceptionsLimitReached(true)) {
                    feed.run();
                    Browser.openInExternalBrowser(context, str, false);
                } else {
                    AlertsCreator.showOpenExternalBrowserAlert(context, resourcesProvider, str, true, true, (confirmed, checked) -> {
                        if (confirmed) {
                            if (checked) controller().addWebBrowserException(str, true);
                            feed.run();
                            Browser.openInExternalBrowser(context, str, false);
                        }
                    });
                }
            });
        } else if (!isMail && !isHashtag && allowCustomTabs && !inAppBrowser) {
            options.add(R.drawable.menu_website, getString(R.string.OpenInTelegramBrowser2), () -> {
                if (controller().isWebBrowserExceptionsLimitReached(false)) {
                    feed.run();
                    Browser.openInTelegramBrowser(context, str, null);
                } else {
                    AlertsCreator.showOpenExternalBrowserAlert(context, resourcesProvider, str, false, true, (confirmed, checked) -> {
                        if (confirmed) {
                            if (checked) controller().addWebBrowserException(str, false);
                            feed.run();
                            Browser.openInTelegramBrowser(context, str, null);
                        }
                    });
                }
            });
        }

        options.add(R.drawable.msg_copy, getString(isHashtag ? R.string.CopyHashtag : isMail ? R.string.CopyMail : R.string.CopyLink),
                new k80(this, isMail, str, isHashtag));

        if (inAppBrowser && !isHashtag && !isMail && !str.startsWith("tg:") && fragment.getFragmentView() instanceof android.widget.FrameLayout) {
            options.add(R.drawable.outline_saved_24, getString(R.string.WebBookmarkAdd), () -> {
                ArticleViewer.addBookmark(str, currentAccount(), (android.widget.FrameLayout) fragment.getFragmentView(), null, resourcesProvider);
            });
        }

        CharSequence replaceText = null;
        if (isMail) {
            SpannableString s = new SpannableString(str.substring(7));
            s.setSpan(span, 0, s.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            replaceText = s;
        } else if (span instanceof URLSpanReplacement) {
            // A text link shows its URL.
            String formattedUrl = Browser.formatUrlForDisplay(((URLSpanReplacement) span).getURL(), true);
            if (formattedUrl.length() > 204) formattedUrl = formattedUrl.substring(0, 204) + "…";
            SpannableString s = new SpannableString(formattedUrl);
            s.setSpan(span, 0, s.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            replaceText = s;
        }
        show(dialog, options, view, span, replaceText);
    }

    public /* synthetic */ void opex_lambda$showUsernameMenu$12(Browser.Progress progress, LinkSpanDrawable.LinksTextView view, String username, CharacterStyle span, TLObject obj, Boolean selling) {
        progress.end();
        if (fragment.getParentActivity() == null) return;

        boolean isUser = false, isChannel = false;
        final long did;
        if (obj instanceof TLRPC.User) {
            did = ((TLRPC.User) obj).id;
            isUser = true;
        } else if (obj instanceof TLRPC.Chat) {
            did = -((TLRPC.Chat) obj).id;
            isChannel = ChatObject.isChannelAndNotMegaGroup((TLRPC.Chat) obj);
        } else did = 0;

        final ItemOptions options = ItemOptions.makeOptions(fragment, view, true);
        final ScrimOptions dialog = makeScrim(options);
        if (did != 0) {
            options.add(isChannel ? R.drawable.msg_channel : R.drawable.msg_discussion, getString(isChannel ? R.string.ViewChannel : R.string.SendMessage), () -> {
                fragment.presentFragment(ChatActivity.of(did));
            });
        }
        options.add(R.drawable.msg_copy, getString(R.string.ProfileCopyUsername), () -> {
            dialog.dismiss();
            AndroidUtilities.addToClipboard("@" + username);
            BulletinFactory.of(fragment).createCopyBulletin(getString(R.string.UsernameCopied)).show();
        });
        if (selling) {
            options.add(R.drawable.outline_gram_24, getString(R.string.BuyUsernameOnFragment), () -> {
                Browser.openUrl(fragment.getContext(), "https://fragment.com/username/" + username);
            });
        }
        options.addGap();
        if (did != 0) {
            options.addProfile(obj, getString(isUser ? R.string.ViewProfile : (isChannel ? R.string.ViewChannelProfile : R.string.ViewGroupProfile)), () -> {
                fragment.presentFragment(ProfileActivity.of(did));
            });
        } else {
            options.addText(getString(R.string.NoUsernameFound2), 13, dp(200));
        }
        show(dialog, options, view, span, null);
    }

    /** As ChatActivity.didLongPressUsername. */
    private void showUsernameMenu(LinkSpanDrawable.LinksTextView view, CharacterStyle span, String username) {
        final Browser.Progress progress = makeProgress(view, span);
        final TLObject cachedObject = controller().getUserOrChat(username);
        final Utilities.Callback2<TLObject, Boolean> open = (obj, selling) ->
                opex_lambda$showUsernameMenu$12(progress, view, username, span, obj, selling);
        final ConnectionsManager connections = ConnectionsManager.getInstance(currentAccount());
        TL_account.checkUsername req2 = new TL_account.checkUsername();
        req2.username = username;
        int reqId2 = connections.sendRequest(req2, (res2, err2) -> AndroidUtilities.runOnUIThread(() -> {
            final boolean selling = err2 != null && "USERNAME_PURCHASE_AVAILABLE".equals(err2.text);
            if (cachedObject != null || err2 == null && res2 instanceof TLRPC.TL_boolTrue) {
                open.run(cachedObject, selling);
            } else {
                TLRPC.TL_contacts_resolveUsername req = new TLRPC.TL_contacts_resolveUsername();
                req.username = username;
                int reqId = connections.sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                    TLObject obj = null;
                    if (res instanceof TLRPC.TL_contacts_resolvedPeer) {
                        TLRPC.TL_contacts_resolvedPeer r = (TLRPC.TL_contacts_resolvedPeer) res;
                        controller().putUsers(r.users, false);
                        controller().putChats(r.chats, false);
                        long did = DialogObject.getPeerDialogId(r.peer);
                        if (did >= 0) {
                            obj = controller().getUser(did);
                        } else {
                            obj = controller().getChat(-did);
                        }
                    }
                    open.run(obj, selling);
                }));
                progress.onCancel(() -> connections.cancelRequest(reqId, true));
                progress.init();
            }
        }));
        progress.onCancel(() -> connections.cancelRequest(reqId2, true));
        progress.init();
    }

    private /* synthetic */ void opex_lambda$showDateMenu$21(long dialogId) {
        BulletinFactory.createForwardedBulletin(fragment.getContext(), fragment, null, 1, dialogId, 1,
                Theme.getColor(Theme.key_undo_background, resourcesProvider), Theme.getColor(Theme.key_undo_infoColor, resourcesProvider),
                Bulletin.DURATION_PROLONG, true, null, null).allowBlur().show(true);
    }

    private /* synthetic */ void opex_lambda$showDateMenu$22(ArrayList<MessageObject> messages, long dialogId, ScrimOptions dialog, boolean notify, int scheduleDate, int repeatPeriod) {
        if (notify) {
            SendMessagesHelper.getInstance(currentAccount()).sendMessage(messages, dialogId, false, false, true, scheduleDate, 0, null, -1, 0L, 0L, null);
            AndroidUtilities.runOnUIThread(() -> opex_lambda$showDateMenu$21(dialogId), 400L);
            dialog.dismiss();
        }
    }

    private /* synthetic */ void opex_lambda$showDateMenu$23(ItemOptions options, long dialogId, TLRPC.TL_messageEntityFormattedDate date, ArrayList<MessageObject> messages, ScrimOptions dialog) {
        options.dontDismiss();
        AlertsCreator.createScheduleDatePickerDialog(fragment.getContext(), null, dialogId, date.date, true,
                new tb(this, messages, dialogId, dialog, (byte) 6), dialog::dismiss);
    }

    /** As ChatActivity.didLongPressFormattedDate; the reminder forwards the post (its album) to Saved Messages. */
    private void showDateMenu(LinkSpanDrawable.LinksTextView view, MessageObject message, ArrayList<MessageObject> album, CharacterStyle span, TLRPC.TL_messageEntityFormattedDate entity) {
        if (entity == null || message == null) return;
        final ArrayList<MessageObject> messages = album != null && !album.isEmpty() ? album : new ArrayList<>(Collections.singletonList(message));
        final long selfDialogId = UserConfig.getInstance(currentAccount()).getClientUserId();
        final String formattedDate = LocaleController.formatEntityFormattedDate(entity, true);

        final ItemOptions options = ItemOptions.makeOptions(fragment, view, true);
        final ScrimOptions dialog = makeScrim(options);
        options.add(R.drawable.msg_copy, getString(R.string.RelativeDateMenuCopy), () -> {
            dialog.dismiss();
            AndroidUtilities.addToClipboard(formattedDate);
            BulletinFactory.of(fragment).createCopyBulletin(getString(R.string.RelativeDateCopied)).show();
        });
        options.add(R.drawable.msg_calendar2, getString(R.string.RelativeDateMenuAddToACalendar), () -> {
            options.dontDismiss();
            final String description;
            if (!TextUtils.isEmpty(message.caption)) {
                description = message.caption.toString();
            } else if (!TextUtils.isEmpty(message.messageText)) {
                description = message.messageText.toString();
            } else {
                description = formattedDate;
            }
            final String title = description.length() > 21 ? description.substring(0, 21) + "..." : description;
            AndroidUtilities.createCalendarEvent(fragment.getParentActivity(), entity.date * 1000L, title, description, !entity.long_time && !entity.short_time);
            dialog.dismiss();
        });
        options.add(R.drawable.msg_notifications, getString(R.string.RelativeDateMenuSetAReminder),
                new gg0(this, options, selfDialogId, entity, messages, dialog, (byte) 3));

        SpannableString s = new SpannableString(formattedDate);
        s.setSpan(span, 0, s.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        show(dialog, options, view, span, s);
    }

    /** As ChatActivity.didPressTonAddress. */
    private void showTonAddressMenu(LinkSpanDrawable.LinksTextView view, CharacterStyle span, String address) {
        final GramWallet wallet = GramWallet.getInstance(currentAccount());
        final boolean valid = WalletEngine2.isValidAddress(address);
        final TLRPC.User[] user = new TLRPC.User[1];
        final Runnable show = () -> {
            if (fragment.getParentActivity() == null) return;
            final ItemOptions options = ItemOptions.makeOptions(fragment, view, true);
            final ScrimOptions dialog = makeScrim(options);
            if (valid && controller().config.walletAvailable.get()) {
                options.add(R.drawable.ic_gram, getString(R.string.WalletSendMoney), () -> {
                    fragment.presentFragment(new WalletSendEnterAmount(address));
                });
            }
            options.add(R.drawable.msg_copy, getString(R.string.WalletCopyAddress), () -> {
                dialog.dismiss();
                AndroidUtilities.addToClipboard(address);
                BulletinFactory.of(fragment).createCopyBulletin(getString(R.string.WalletAddressCopiedBulletin)).show();
            });
            if (valid) {
                options.add(R.drawable.msg_search, getString(R.string.WalletViewInExplorer), () -> {
                    String baseUrl = controller().config.tonBlockchainExplorerUrl.get();
                    if (TextUtils.isEmpty(baseUrl)) {
                        baseUrl = "https://tonviewer.com/";
                    } else if (!baseUrl.endsWith("/")) {
                        baseUrl += "/";
                    }
                    Browser.openUrlInSystemBrowser(fragment.getContext(), baseUrl + Uri.encode(address));
                });
                options.addGap();
                if (user[0] != null) {
                    options.addDialog(currentAccount(), user[0].id, () -> fragment.presentFragment(ProfileActivity.of(user[0].id)));
                } else {
                    options.addText(getString(R.string.WalletAddressNoLinkedAccount), 13);
                }
            }
            show(dialog, options, view, span, null);
        };
        if (valid) {
            final Browser.Progress progress = makeProgress(view, span);
            final boolean[] cancelled = {false};
            if (progress != null) {
                progress.onCancel(() -> cancelled[0] = true);
                progress.init();
            }
            wallet.resolveWallet(address, (w, error) -> opex_lambda$showTonAddressMenu$30(cancelled, progress, user, show, w, error));
        } else {
            show.run();
        }
    }

    public /* synthetic */ void opex_lambda$showTonAddressMenu$30(boolean[] cancelled, Browser.Progress progress, TLRPC.User[] user, Runnable show, TL_wallet.walletUserAddress w, String error) {
        if (cancelled[0]) return;
        if (progress != null) progress.end();
        user[0] = w != null && w.user_id != 0 ? controller().getUser(w.user_id) : null;
        show.run();
    }

    private /* synthetic */ void opex_lambda$showCardMenu$32(TLRPC.TL_bankCardOpenUrl url) {
        Browser.openUrl(fragment.getContext(), url.url, true, false);
    }

    /** As ChatActivity.didLongPressCard. */
    private void showCardMenu(LinkSpanDrawable.LinksTextView view, CharacterStyle span, String card) {
        final Browser.Progress progress = makeProgress(view, span);
        final ConnectionsManager connections = ConnectionsManager.getInstance(currentAccount());
        TLRPC.TL_payments_getBankCardData req = new TLRPC.TL_payments_getBankCardData();
        req.number = card;
        int reqId = connections.sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            progress.end();
            if (fragment.getParentActivity() == null) return;
            final ItemOptions options = ItemOptions.makeOptions(fragment, view, true);
            final ScrimOptions dialog = makeScrim(options);
            options.add(R.drawable.msg_copy, getString(R.string.CopyCardNumber), () -> {
                dialog.dismiss();
                AndroidUtilities.addToClipboard(card);
                BulletinFactory.of(fragment).createCopyBulletin(getString(R.string.CardNumberCopied)).show();
            });
            if (res instanceof TLRPC.TL_payments_bankCardData) {
                TLRPC.TL_payments_bankCardData i = (TLRPC.TL_payments_bankCardData) res;
                for (TLRPC.TL_bankCardOpenUrl d : i.open_urls) {
                    options.add(R.drawable.msg_payment_card, d.name, () -> Browser.openUrl(fragment.getContext(), d.url, true, false));
                }
                if (!TextUtils.isEmpty(i.title)) {
                    options.addGap();
                    options.addText(i.title, 13, dp(200));
                }
            }
            show(dialog, options, view, span, null);
        }), null, null, 0, controller().webFileDatacenterId, ConnectionsManager.ConnectionTypeGeneric, true);
        progress.onCancel(() -> connections.cancelRequest(reqId, true));
        progress.init();
    }

    /** As ChatActivity.didPressPhoneNumber. */
    private void showPhoneMenu(LinkSpanDrawable.LinksTextView view, CharacterStyle span, String phone) {
        final Browser.Progress progress = makeProgress(view, span);
        final ContactsController contacts = ContactsController.getInstance(currentAccount());
        final TLRPC.TL_contact contact = contacts.contactsByPhone.get(PhoneFormat.stripExceptNumbers(phone));
        final Utilities.Callback<TLRPC.User> open = user -> {
            if (fragment.getParentActivity() == null) return;
            final TLRPC.UserFull userInfo = user != null ? controller().getUserFull(user.id) : null;

            final ItemOptions options = ItemOptions.makeOptions(fragment, view, true);
            final ScrimOptions dialog = new ScrimOptions(fragment.getContext(), resourcesProvider);
            options.setOnDismiss(dialog::dismiss);

            final Utilities.Callback<Boolean> addToContacts = asNew -> {
                if (fragment.getParentActivity() == null) return;
                Intent intent;
                if (asNew) {
                    intent = new Intent(ContactsContract.Intents.Insert.ACTION);
                    intent.setType(ContactsContract.RawContacts.CONTENT_TYPE);
                } else {
                    intent = new Intent(Intent.ACTION_INSERT_OR_EDIT);
                    intent.setType(ContactsContract.Contacts.CONTENT_ITEM_TYPE);
                }
                if (user != null) {
                    intent.putExtra(ContactsContract.Intents.Insert.NAME, ContactsController.formatName(user.first_name, user.last_name));
                }
                ArrayList<ContentValues> data = new ArrayList<>();
                ContentValues row = new ContentValues();
                row.put(ContactsContract.Data.MIMETYPE, ContactsContract.CommonDataKinds.Phone.CONTENT_ITEM_TYPE);
                row.put(ContactsContract.CommonDataKinds.Phone.NUMBER, withCountryCode(phone));
                row.put(ContactsContract.CommonDataKinds.Phone.TYPE, ContactsContract.CommonDataKinds.Phone.TYPE_MOBILE);
                data.add(row);
                intent.putExtra("finishActivityOnSaveCompleted", true);
                intent.putParcelableArrayListExtra(ContactsContract.Intents.Insert.DATA, data);
                fragment.getParentActivity().startActivity(intent);
            };
            ItemOptions subOptions = options.makeSwipeback();
            subOptions.add(R.drawable.ic_ab_back, getString(R.string.Back), options::closeSwipeback);
            subOptions.addGap();
            subOptions.add(R.drawable.msg_addbot, getString(R.string.CreateNewContact), () -> {
                options.dismiss();
                new NewContactBottomSheet(fragment, fragment.getContext()).setInitialPhoneNumber(phone, false).show();
            });
            subOptions.add(R.drawable.menu_contact_existing, getString(R.string.AddToExistingContact), () -> addToExistingContact(addToContacts));

            if (contact == null && (user == null || !contacts.contactsDict.containsKey(user.id))) {
                options.add(R.drawable.msg_contact_add, getString(R.string.AddToContacts), () -> options.openSwipeback(subOptions));
                options.addGap();
            }
            if (user == null) {
                options.add(R.drawable.menu_invit_telegram, getString(R.string.InviteToTelegramShort), () -> {
                    if (fragment.getParentActivity() == null) return;
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.fromParts("sms", phone, null));
                        intent.putExtra("sms_body", contacts.getInviteText(1));
                        fragment.getParentActivity().startActivityForResult(intent, 500);
                    } catch (Exception e) {
                        FileLog.e(e);
                    }
                });
                options.add(R.drawable.msg_calls_regular, getString(R.string.VoiceCallViaCarrier), () -> Browser.openUrl(fragment.getContext(), "tel:" + phone));
                options.add(R.drawable.msg_copy, getString(R.string.CopyNumber), () -> {
                    AndroidUtilities.addToClipboard(phone);
                    BulletinFactory.of(fragment).createCopyBulletin(getString(R.string.PhoneCopied)).show();
                });
                options.addGap();
                options.addText(getString(R.string.NumberNotOnTelegram), 13);
            } else {
                options.add(R.drawable.msg_discussion, getString(R.string.SendMessage), () -> fragment.presentFragment(ChatActivity.of(user.id)));
                if (!UserObject.isUserSelf(user)) {
                    options.add(R.drawable.msg_calls, getString(R.string.VoiceCallViaTelegram), () -> {
                        VoIPHelper.startCall(user, false, userInfo != null && userInfo.video_calls_available, fragment.getParentActivity(), userInfo, fragment.getAccountInstance());
                    });
                    options.add(R.drawable.msg_videocall, getString(R.string.VideoCallViaTelegram), () -> {
                        VoIPHelper.startCall(user, true, userInfo != null && userInfo.video_calls_available, fragment.getParentActivity(), userInfo, fragment.getAccountInstance());
                    });
                }
                options.add(R.drawable.msg_calls_regular, getString(R.string.VoiceCallViaCarrier), () -> Browser.openUrl(fragment.getContext(), "tel:" + phone));
                options.add(R.drawable.msg_copy, getString(R.string.CopyNumber), () -> {
                    AndroidUtilities.addToClipboard(phone);
                    BulletinFactory.of(fragment).createCopyBulletin(getString(R.string.PhoneCopied)).show();
                });
                options.addGap();
                options.addProfile(user, getString(R.string.ViewProfile), () -> {
                    dialog.dismiss();
                    fragment.presentFragment(ProfileActivity.of(user.id));
                });
            }

            CharSequence replaceText = null;
            if (span instanceof URLSpanReplacement) {
                String formattedUrl = ((URLSpanReplacement) span).getURL();
                if (formattedUrl == null) formattedUrl = "";
                formattedUrl = formattedUrl.trim();
                if (formattedUrl.startsWith("tel:")) formattedUrl = formattedUrl.substring(4);
                if (formattedUrl.length() > 204) formattedUrl = formattedUrl.substring(0, 204) + "…";
                SpannableString s = new SpannableString(formattedUrl);
                s.setSpan(span, 0, s.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                replaceText = s;
            }
            show(dialog, options, view, span, replaceText);
        };
        if (contact != null) {
            TLRPC.User user = controller().getUser(contact.user_id);
            if (user != null) {
                open.run(user);
            } else {
                fragment.getMessagesStorage().getStorageQueue().postRunnable(() -> {
                    TLRPC.User user2 = fragment.getMessagesStorage().getUser(contact.user_id);
                    AndroidUtilities.runOnUIThread(() -> open.run(user2));
                });
            }
        } else {
            final ConnectionsManager connections = ConnectionsManager.getInstance(currentAccount());
            TLRPC.TL_contacts_resolvePhone req = new TLRPC.TL_contacts_resolvePhone();
            req.phone = PhoneFormat.stripExceptNumbers(phone);
            int reqId = connections.sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                progress.end();
                TLRPC.User user = null;
                if (res instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer r = (TLRPC.TL_contacts_resolvedPeer) res;
                    controller().putUsers(r.users, false);
                    controller().putChats(r.chats, false);
                    long did = DialogObject.getPeerDialogId(r.peer);
                    if (did >= 0) user = controller().getUser(did);
                }
                open.run(user);
            }));
            progress.onCancel(() -> connections.cancelRequest(reqId, true));
            progress.init();
        }
    }

    /** A number without its country code gets the user's, as the chat's "Add to existing contact" does. */
    private String withCountryCode(String phone) {
        if (phone.startsWith("+")) return phone;
        String thisPhone = phone;
        TLRPC.User myself = UserConfig.getInstance(currentAccount()).getCurrentUser();
        HashMap<String, List<CountrySelectActivity.Country>> codesMap = new HashMap<>();
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(ApplicationLoader.applicationContext.getResources().getAssets().open("countries.txt")));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] args = line.split(";");
                CountrySelectActivity.Country countryWithCode = new CountrySelectActivity.Country();
                countryWithCode.name = args[2];
                countryWithCode.code = args[0];
                countryWithCode.shortname = args[1];
                List<CountrySelectActivity.Country> countryList = codesMap.get(args[0]);
                if (countryList == null) {
                    codesMap.put(args[0], countryList = new ArrayList<>());
                }
                countryList.add(countryWithCode);
            }
            reader.close();
        } catch (Exception e) {
            FileLog.e(e);
        }
        boolean foundCountry = false;
        String myphone = myself != null && myself.phone != null ? myself.phone : "";
        for (int a = Math.min(4, myphone.length()); a >= 1; a--) {
            String sub = myphone.substring(0, a);
            List<CountrySelectActivity.Country> country = codesMap.get(sub);
            if (country != null && country.size() > 0) {
                final String regionCode = country.get(0).code;
                if (regionCode.endsWith("0") && thisPhone.startsWith("0")) {
                    thisPhone = thisPhone.substring(1);
                }
                thisPhone = "+" + regionCode + thisPhone;
                foundCountry = true;
                break;
            }
        }
        if (!foundCountry) {
            final Context ctx = ApplicationLoader.applicationContext;
            final String regionCode = ctx != null ? ctx.getSystemService(TelephonyManager.class).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
            if (regionCode.endsWith("0") && thisPhone.startsWith("0")) {
                thisPhone = thisPhone.substring(1);
            }
            thisPhone = "+" + regionCode + thisPhone;
        }
        return thisPhone;
    }


        public /* synthetic */ void opex_lambda$showPhoneMenu$49(LinkSpanDrawable.LinksTextView linksTextView, String str, TLRPC.TL_contact tL_contact, ContactsController contactsController, CharacterStyle characterStyle, final TLRPC.User user) {
        SpannableString spannableString;
        if (this.fragment.getParentActivity() == null) {
            return;
        }
        final TLRPC.UserFull userFull = user != null ? controller().getUserFull(user.id) : null;
        ItemOptions makeOptions = ItemOptions.makeOptions(this.fragment, (View) linksTextView, true);
        ScrimOptions scrimOptions = new ScrimOptions(this.fragment.getContext(), this.resourcesProvider);
        makeOptions.setOnDismiss(new xf0(scrimOptions, (byte) 1));
        gj gjVar = new gj(this, user, str, (byte) 25);
        ItemOptions makeSwipeback = makeOptions.makeSwipeback();
        final byte b = 0;
        makeSwipeback.add(R.drawable.ic_ab_back, LocaleController.getString(R.string.Back), new rh0(makeOptions, b));
        makeSwipeback.addGap();
        makeSwipeback.add(R.drawable.msg_addbot, LocaleController.getString(R.string.CreateNewContact), new b04((Object) this, (Object) makeOptions, (Object) str, (byte) 4));
        makeSwipeback.add(R.drawable.menu_contact_existing, LocaleController.getString(R.string.AddToExistingContact), new j43(gjVar, (byte) 22));
        if (tL_contact == null && (user == null || !contactsController.contactsDict.containsKey(Long.valueOf(user.id)))) {
            makeOptions.add(R.drawable.msg_contact_add, LocaleController.getString(R.string.AddToContacts), new pn(makeOptions, makeSwipeback, (byte) 7));
            makeOptions.addGap();
        }
        byte b2 = 3;
        if (user == null) {
            makeOptions.add(R.drawable.menu_invit_telegram, LocaleController.getString(R.string.InviteToTelegramShort), new b04((Object) this, (Object) str, (Object) contactsController, (byte) 5));
            makeOptions.add(R.drawable.msg_calls_regular, LocaleController.getString(R.string.VoiceCallViaCarrier), new w04(this, str, (byte) 2));
            makeOptions.add(R.drawable.msg_copy, LocaleController.getString(R.string.CopyNumber), new w04(this, str, b2));
            makeOptions.addGap();
            makeOptions.addText(LocaleController.getString(R.string.NumberNotOnTelegram), 13);
        } else {
            makeOptions.add(R.drawable.msg_discussion, LocaleController.getString(R.string.SendMessage), new xt3(this, user, (byte) 15));
            if (!UserObject.isUserSelf(user)) {
                makeOptions.add(R.drawable.msg_calls, LocaleController.getString(R.string.VoiceCallViaTelegram), () -> opex_lambda$showPhoneMenu$44(user, userFull));
                final byte b3 = 1;
                makeOptions.add(R.drawable.msg_videocall, LocaleController.getString(R.string.VideoCallViaTelegram), () -> opex_lambda$showPhoneMenu$45(user, userFull));
            }
            makeOptions.add(R.drawable.msg_calls_regular, LocaleController.getString(R.string.VoiceCallViaCarrier), new w04(this, str, b));
            makeOptions.add(R.drawable.msg_copy, LocaleController.getString(R.string.CopyNumber), new w04(this, str, (byte) 1));
            makeOptions.addGap();
            makeOptions.addProfile(user, LocaleController.getString(R.string.ViewProfile), new b04(this, scrimOptions, user, b2));
        }
        if (characterStyle instanceof URLSpanReplacement) {
            String url = ((URLSpanReplacement) characterStyle).getURL();
            if (url == null) {
                url = "";
            }
            String trim = url.trim();
            if (trim.startsWith("tel:")) {
                trim = trim.substring(4);
            }
            if (trim.length() > 204) {
                trim = trim.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(trim);
            spannableString2.setSpan(characterStyle, 0, spannableString2.length(), 33);
            spannableString = spannableString2;
        } else {
            spannableString = null;
        }
        show(scrimOptions, makeOptions, linksTextView, characterStyle, spannableString);
    }


        public /* synthetic */ void opex_lambda$showPhoneMenu$53(Browser.Progress progress, Utilities.Callback callback, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new g33((Object) this, (Object) progress, (Object) tLObject, (Object) callback, (byte) 27));
    }


        public /* synthetic */ void opex_lambda$showPhoneMenu$36(TLRPC.User user, String str, Boolean bool) {
        Intent intent;
        if (this.fragment.getParentActivity() == null) {
            return;
        }
        if (bool.booleanValue()) {
            intent = new Intent("android.intent.action.INSERT");
            intent.setType("vnd.android.cursor.dir/raw_contact");
        } else {
            intent = new Intent("android.intent.action.INSERT_OR_EDIT");
            intent.setType("vnd.android.cursor.item/contact");
        }
        if (user != null) {
            intent.putExtra("name", ContactsController.formatName(user.first_name, user.last_name));
        }
        ArrayList<ContentValues> arrayList = new ArrayList<>();
        ContentValues contentValues = new ContentValues();
        contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
        contentValues.put("data1", withCountryCode(str));
        contentValues.put("data2", (Integer) 2);
        arrayList.add(contentValues);
        intent.putExtra("finishActivityOnSaveCompleted", true);
        intent.putParcelableArrayListExtra("data", arrayList);
        this.fragment.getParentActivity().startActivity(intent);
    }


        public /* synthetic */ void opex_lambda$showDateMenu$20(ItemOptions itemOptions, MessageObject messageObject, String str, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate, ScrimOptions scrimOptions) {
        itemOptions.dontDismiss();
        if (!TextUtils.isEmpty(messageObject.caption)) {
            str = messageObject.caption.toString();
        } else if (!TextUtils.isEmpty(messageObject.messageText)) {
            str = messageObject.messageText.toString();
        }
        String str2 = str;
        boolean z = false;
        String concat = str2.length() > 21 ? str2.substring(0, 21).concat("...") : str2;
        Activity parentActivity = this.fragment.getParentActivity();
        long j = 1000 * tL_messageEntityFormattedDate.date;
        if (!tL_messageEntityFormattedDate.long_time && !tL_messageEntityFormattedDate.short_time) {
            z = true;
        }
        AndroidUtilities.createCalendarEvent(parentActivity, j, concat, str2, z);
        scrimOptions.dismiss();
    }


        public /* synthetic */ void opex_lambda$showCardMenu$33(Browser.Progress progress, LinkSpanDrawable.LinksTextView linksTextView, String str, TLObject tLObject, CharacterStyle characterStyle) {
        progress.end();
        if (this.fragment.getParentActivity() == null) {
            return;
        }
        ItemOptions makeOptions = ItemOptions.makeOptions(this.fragment, (View) linksTextView, true);
        ScrimOptions makeScrim = makeScrim(makeOptions);
        makeOptions.add(R.drawable.msg_copy, LocaleController.getString(R.string.CopyCardNumber), new x04(this, makeScrim, str, (byte) 2));
        if (tLObject instanceof TLRPC.TL_payments_bankCardData) {
            TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject;
            ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList = tL_payments_bankCardData.open_urls;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList.get(i);
                i++;
                TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                makeOptions.add(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new xt3(this, tL_bankCardOpenUrl2, (byte) 17));
            }
            if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                makeOptions.addGap();
                makeOptions.addText(tL_payments_bankCardData.title, 13, AndroidUtilities.dp(200.0f));
            }
        }
        show(makeScrim, makeOptions, linksTextView, characterStyle, null);
    }


        public /* synthetic */ void opex_lambda$showPhoneMenu$44(TLRPC.User user, TLRPC.UserFull userFull) {
        VoIPHelper.startCall(user, false, userFull != null && userFull.video_calls_available, this.fragment.getParentActivity(), userFull, this.fragment.getAccountInstance());
    }


        public /* synthetic */ void opex_lambda$showPhoneMenu$45(TLRPC.User user, TLRPC.UserFull userFull) {
        VoIPHelper.startCall(user, true, userFull != null && userFull.video_calls_available, this.fragment.getParentActivity(), userFull, this.fragment.getAccountInstance());
    }


public static void A(org.telegram.ui.NewsLinks p0, org.telegram.tgnet.TLObject p1, org.telegram.messenger.Utilities.Callback2 p2, boolean p3) {
        p0.opex_lambda$showUsernameMenu$13(p1, p2, p3);
    }


    public /* synthetic */ void opex_lambda$showTonAddressMenu$26(String str) {
        String str2 = controller().config.tonBlockchainExplorerUrl.get();
        if (TextUtils.isEmpty(str2)) {
            str2 = "https://tonviewer.com/";
        } else if (!str2.endsWith("/")) {
            str2 = str2.concat("/");
        }
        Browser.openUrlInSystemBrowser(this.fragment.getContext(), str2 + Uri.encode(str));
    }


    public /* synthetic */ void opex_lambda$showUsernameMenu$17(TLObject tLObject, Utilities.Callback2 callback2, String str, ConnectionsManager connectionsManager, Browser.Progress progress, TLObject tLObject2, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new tz((Object) this, tL_error, tLObject, tLObject2, (Object) callback2, (Object) str, (Object) connectionsManager, (Object) progress, (byte) 7));
    }


    public /* synthetic */ void opex_lambda$showDateMenu$19(ScrimOptions scrimOptions, String str) {
        scrimOptions.dismiss();
        AndroidUtilities.addToClipboard(str);
        of4.w(BulletinFactory.of(this.fragment), R.string.RelativeDateCopied);
    }


    public /* synthetic */ void opex_lambda$showPhoneMenu$42(String str) {
        AndroidUtilities.addToClipboard(str);
        of4.w(BulletinFactory.of(this.fragment), R.string.PhoneCopied);
    }


    public /* synthetic */ void opex_lambda$showCardMenu$31(ScrimOptions scrimOptions, String str) {
        scrimOptions.dismiss();
        AndroidUtilities.addToClipboard(str);
        of4.w(BulletinFactory.of(this.fragment), R.string.CardNumberCopied);
    }


    public /* synthetic */ void opex_lambda$showLinkMenu$7(String str) {
        ArticleViewer.addBookmark(str, currentAccount(), (FrameLayout) this.fragment.getFragmentView(), null, this.resourcesProvider);
    }


    public /* synthetic */ void opex_lambda$showTonAddressMenu$25(ScrimOptions scrimOptions, String str) {
        scrimOptions.dismiss();
        AndroidUtilities.addToClipboard(str);
        of4.w(BulletinFactory.of(this.fragment), R.string.WalletAddressCopiedBulletin);
    }


    public /* synthetic */ void opex_lambda$showUsernameMenu$10(String str) {
        Browser.openUrl(this.fragment.getContext(), "https://fragment.com/username/" + str);
    }


    public /* synthetic */ void opex_lambda$showUsernameMenu$9(ScrimOptions scrimOptions, String str) {
        scrimOptions.dismiss();
        AndroidUtilities.addToClipboard("@" + str);
        of4.w(BulletinFactory.of(this.fragment), R.string.UsernameCopied);
    }


    public /* synthetic */ void opex_lambda$showPhoneMenu$47(String str) {
        AndroidUtilities.addToClipboard(str);
        of4.w(BulletinFactory.of(this.fragment), R.string.PhoneCopied);
    }


    public /* synthetic */ void opex_lambda$showTonAddressMenu$24(String str) {
        this.fragment.presentFragment(new WalletSendEnterAmount(str));
    }


    public /* synthetic */ void opex_lambda$showPhoneMenu$46(String str) {
        Browser.openUrl(this.fragment.getContext(), "tel:" + str);
    }


    public /* synthetic */ void opex_lambda$showPhoneMenu$41(String str) {
        Browser.openUrl(this.fragment.getContext(), "tel:" + str);
    }


    public /* synthetic */ void opex_lambda$showUsernameMenu$13(TLObject tLObject, Utilities.Callback2 callback2, boolean z) {
        TLObject tLObject2;
        if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            controller().putUsers(tL_contacts_resolvedPeer.users, false);
            controller().putChats(tL_contacts_resolvedPeer.chats, false);
            long peerDialogId = DialogObject.getPeerDialogId(tL_contacts_resolvedPeer.peer);
            tLObject2 = peerDialogId >= 0 ? controller().getUser(Long.valueOf(peerDialogId)) : controller().getChat(Long.valueOf(-peerDialogId));
        } else {
            tLObject2 = null;
        }
        callback2.run(tLObject2, Boolean.valueOf(z));
    }


public static void n(org.telegram.ui.NewsLinks p0, java.lang.String p1, org.telegram.messenger.ContactsController p2) {
        p0.opex_lambda$showPhoneMenu$40(p1, p2);
    }


public static void C(org.telegram.ui.NewsLinks p0, org.telegram.tgnet.TLRPC.TL_contact p1, org.telegram.ui.Opexgram.jb2 p2) {
        p0.opex_lambda$showPhoneMenu$51(p1, p2);
    }


public static void U(org.telegram.ui.NewsLinks p0, org.telegram.ui.Components.ItemOptions p1, java.lang.String p2) {
        p0.opex_lambda$showPhoneMenu$37(p1, p2);
    }


public static void W(org.telegram.ui.NewsLinks p0, org.telegram.messenger.browser.Browser.Progress p1, org.telegram.tgnet.TLObject p2, org.telegram.messenger.Utilities.Callback p3) {
        p0.opex_lambda$showPhoneMenu$52(p1, p2, p3);
    }


public static void P(org.telegram.ui.NewsLinks p0, org.telegram.ui.Components.ScrimOptions p1, org.telegram.tgnet.TLRPC.User p2) {
        p0.opex_lambda$showPhoneMenu$48(p1, p2);
    }


public static void L(org.telegram.ui.NewsLinks p0, org.telegram.messenger.MessageObject p1, android.text.style.CharacterStyle p2) {
        p0.opex_lambda$showLinkMenu$0(p1, p2);
    }


    public /* synthetic */ void opex_lambda$showPhoneMenu$40(String str, ContactsController contactsController) {
        if (this.fragment.getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", contactsController.getInviteText(1));
            this.fragment.getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            FileLog.e(e);
        }
    }


    public /* synthetic */ void opex_lambda$showPhoneMenu$51(TLRPC.TL_contact tL_contact, Utilities.Callback callback) {
        AndroidUtilities.runOnUIThread(new ph0(callback, this.fragment.getMessagesStorage().getUser(tL_contact.user_id), (byte) 3));
    }


    public /* synthetic */ void opex_lambda$showPhoneMenu$37(ItemOptions itemOptions, String str) {
        itemOptions.dismiss();
        BaseFragment baseFragment = this.fragment;
        new NewContactBottomSheet(baseFragment, baseFragment.getContext()).setInitialPhoneNumber(str, false).show();
    }


    public /* synthetic */ void opex_lambda$showPhoneMenu$52(Browser.Progress progress, TLObject tLObject, Utilities.Callback callback) {
        TLRPC.User user;
        progress.end();
        if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            controller().putUsers(tL_contacts_resolvedPeer.users, false);
            controller().putChats(tL_contacts_resolvedPeer.chats, false);
            long peerDialogId = DialogObject.getPeerDialogId(tL_contacts_resolvedPeer.peer);
            if (peerDialogId >= 0) {
                user = controller().getUser(Long.valueOf(peerDialogId));
                callback.run(user);
            }
        }
        user = null;
        callback.run(user);
    }


    public /* synthetic */ void opex_lambda$showPhoneMenu$48(ScrimOptions scrimOptions, TLRPC.User user) {
        scrimOptions.dismiss();
        this.fragment.presentFragment(ProfileActivity.of(user.id));
    }


    public boolean opex_lambda$showLinkMenu$0(MessageObject messageObject, CharacterStyle characterStyle) {
        return hostOpens(messageObject, characterStyle);
    }


public static void F(org.telegram.ui.NewsLinks p0, org.telegram.ui.Components.LinkSpanDrawable.LinksTextView p1, boolean p2, java.lang.String p3, org.telegram.tgnet.TLRPC.User[] p4, android.text.style.CharacterStyle p5) {
        p0.opex_lambda$showTonAddressMenu$28(p1, p2, p3, p4, p5);
    }


    public /* synthetic */ void opex_lambda$showTonAddressMenu$28(LinkSpanDrawable.LinksTextView linksTextView, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        if (this.fragment.getParentActivity() == null) {
            return;
        }
        ItemOptions makeOptions = ItemOptions.makeOptions(this.fragment, (View) linksTextView, true);
        ScrimOptions makeScrim = makeScrim(makeOptions);
        if (z && controller().config.walletAvailable.get()) {
            makeOptions.add(R.drawable.ic_gram, LocaleController.getString(R.string.WalletSendMoney), new w04(this, str, (byte) 4));
        }
        makeOptions.add(R.drawable.msg_copy, LocaleController.getString(R.string.WalletCopyAddress), new x04(this, makeScrim, str, (byte) 0));
        if (z) {
            makeOptions.add(R.drawable.msg_search, LocaleController.getString(R.string.WalletViewInExplorer), new w04(this, str, (byte) 5));
            makeOptions.addGap();
            if (userArr[0] != null) {
                makeOptions.addDialog(currentAccount(), userArr[0].id, new xt3(this, userArr, (byte) 16));
            } else {
                makeOptions.addText(LocaleController.getString(R.string.WalletAddressNoLinkedAccount), 13);
            }
        }
        show(makeScrim, makeOptions, linksTextView, characterStyle, null);
    }


    public /* synthetic */ void opex_lambda$showCardMenu$34(Browser.Progress progress, LinkSpanDrawable.LinksTextView linksTextView, String str, CharacterStyle characterStyle, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new dw(this, progress, linksTextView, str, tLObject, characterStyle, (byte) 16));
    }


    public /* synthetic */ void opex_lambda$showUsernameMenu$16(TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Utilities.Callback2 callback2, String str, ConnectionsManager connectionsManager, Browser.Progress progress) {
        boolean z = tL_error != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text);
        if (tLObject != null || (tL_error == null && (tLObject2 instanceof TLRPC.TL_boolTrue))) {
            callback2.run(tLObject, Boolean.valueOf(z));
            return;
        }
        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
        tL_contacts_resolveUsername.username = str;
        int reqId = connectionsManager.sendRequest(tL_contacts_resolveUsername, new vz((Object) this, (Object) callback2, z, (byte) 11));
        progress.onCancel(() -> connectionsManager.cancelRequest(reqId, true));
        progress.init();
    }
}
