package org.telegram.ui.Components;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.database.sqlite.SQLiteStatement;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;

import androidx.annotation.NonNull;

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.Opexgram.i51;
import org.telegram.ui.Opexgram.oz0;
import org.telegram.ui.Opexgram.p7;
import org.telegram.ui.Opexgram.rh1;
import org.telegram.ui.Opexgram.rk0;
import org.telegram.ui.Opexgram.s47;
import org.telegram.ui.Opexgram.w80;
import org.telegram.ui.Opexgram.z10;
import org.telegram.ui.Opexgram.z4;
import org.telegram.tgnet.TLObject;
import org.telegram.tlgen.*;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Opexgram.th1;
import org.telegram.ui.Opexgram.ij;
import org.telegram.ui.Opexgram.aw;

public class DialogsBotsAdapter extends UniversalAdapter {

    private final Context context;
    private final int currentAccount;
    private final int folderId;
    private final boolean showOnlyPopular;
    private final Theme.ResourcesProvider resourcesProvider;

    private final PopularBots popular;

    public final ArrayList<TLGen_User> searchMine = new ArrayList<>();
    public final ArrayList<TLGen_User> searchGlobal = new ArrayList<>();
    public final ArrayList<MessageObject> searchMessages = new ArrayList<>();

    public boolean expandedMyBots;
    public boolean expandedSearchBots;

    private final CharSequence infoText;

    public DialogsBotsAdapter(RecyclerListView listView, Context context, int currentAccount, int folderId, boolean showOnlyPopular, Theme.ResourcesProvider resourcesProvider) {
        super(listView, context, currentAccount, 0, true, null, resourcesProvider);
        super.fillItems = this::fillItems;
        this.context = context;
        this.currentAccount = currentAccount;
        this.folderId = folderId;
        this.resourcesProvider = resourcesProvider;
        this.showOnlyPopular = showOnlyPopular;
        this.popular = new PopularBots(currentAccount, () -> update(true));
        this.infoText = AndroidUtilities.replaceArrows(AndroidUtilities.replaceSingleTag(LocaleController.getString(R.string.AppsTabInfo), () -> {
            final AlertDialog[] alert = new AlertDialog[1];
            SpannableStringBuilder text = AndroidUtilities.replaceTags(AndroidUtilities.replaceLinks(LocaleController.getString(R.string.AppsTabInfoText), resourcesProvider, () -> {
                if (alert[0] != null) {
                    alert[0].dismiss();
                }
            }));
            Matcher m = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(text);
            while (m.find()) {
                final String username = m.group(1);
                text.setSpan(new ClickableSpan() {
                    @Override
                    public void onClick(@NonNull View widget) {
                        if (alert[0] != null) {
                            alert[0].dismiss();
                        }
                        Browser.openUrl(context, "https://t.me/" + username);
                    }
                    @Override
                    public void updateDrawState(@NonNull TextPaint ds) {
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                    }
                }, m.start(), m.end(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
            alert[0] = new AlertDialog.Builder(context, resourcesProvider)
                .setTitle(LocaleController.getString(R.string.AppsTabInfoTitle))
                .setMessage(text)
                .setPositiveButton(LocaleController.getString(R.string.AppsTabInfoButton), null)
                .show();
        }), true);
        update(false);
        MediaDataController.getInstance(currentAccount).loadHints(true);
    }

    private int topPeersStart, topPeersEnd;
    public void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        HashSet<Long> uids = new HashSet<>();

        if (!TextUtils.isEmpty(query)) {
            ArrayList<TLGen_User> foundBots = new ArrayList<>();
            foundBots.addAll(searchMine);
            foundBots.addAll(searchGlobal);
            if (!foundBots.isEmpty()) {
                if (foundBots.size() > 5 && (!searchMessages.isEmpty() && !showOnlyPopular)) {
                    items.add(UItem.asGraySection(getString(R.string.SearchApps), getString(expandedSearchBots ? R.string.ShowLess : R.string.ShowMore), this::toggleExpandedSearchBots));
                } else {
                    items.add(UItem.asGraySection(getString(R.string.SearchApps)));
                }
                int count = foundBots.size();
                if (!expandedSearchBots && (!searchMessages.isEmpty() && !showOnlyPopular))
                    count = Math.min(5, count);
                for (int i = 0; i < count; ++i) {
                    items.add(UItem.asProfileCell(foundBots.get(i)).withOpenButton(openBotCallback));
                }
            }
            if (!searchMessages.isEmpty() && !showOnlyPopular) {
                items.add(UItem.asGraySection(getString(R.string.SearchMessages)));
                for (MessageObject message : searchMessages) {
                    items.add(UItem.asSearchMessage(message));
                }
                if (hasMore) {
                    items.add(UItem.asFlicker(FlickerLoadingView.DIALOG_TYPE));
                }
            }
        } else {
            ArrayList<TLGen_TopPeer> top_peers = MediaDataController.getInstance(currentAccount).webapps;
            ArrayList<TLGen_User> top_peers_bots = new ArrayList<>();
            if (top_peers != null) {
                for (int i = 0; i < top_peers.size(); ++i) {
                    TLGen_TopPeer peer = top_peers.get(i);
                    long dialogId = DialogObject.getPeerDialogId(peer.peer);
                    TLGen_User user = MessagesController.getInstance(currentAccount).getUser(dialogId);
                    if (user == null || !user.bot) continue;
                    top_peers_bots.add(user);
                }
            }
            boolean hasAdded = false;
            topPeersStart = items.size();
            if (!top_peers_bots.isEmpty() && !showOnlyPopular) {
                if (top_peers_bots.size() > 5) {
                    items.add(UItem.asGraySection(getString(R.string.SearchAppsMine), getString(expandedMyBots ? R.string.ShowLess : R.string.ShowMore), this::toggleExpandedMyBots));
                } else {
                    items.add(UItem.asGraySection(getString(R.string.SearchAppsMine)));
                }
                for (int i = 0; i < top_peers_bots.size(); ++i) {
                    if (i >= 5 && !expandedMyBots) break;
                    final TLGen_User user = top_peers_bots.get(i);
                    if (uids.contains(user.id)) continue;
                    uids.add(user.id);
                    items.add(UItem.asProfileCell(user).accent().withOpenButton(openBotCallback));
                }
            }
            uids.clear();
            topPeersEnd = items.size();
            if (!popular.bots.isEmpty()) {
                if (!showOnlyPopular) items.add(UItem.asGraySection(getString(R.string.SearchAppsPopular)));
                for (int i = 0; i < popular.bots.size(); ++i) {
                    final TLGen_User user = popular.bots.get(i);
                    if (uids.contains(user.id)) continue;
                    uids.add(user.id);
                    items.add(UItem.asProfileCell(user).accent().red().withOpenButton(openBotCallback));
                    hasAdded = true;
                }
                if (popular.loading || !popular.endReached) {
                    items.add(UItem.asFlicker(FlickerLoadingView.PROFILE_SEARCH_CELL));
                    items.add(UItem.asFlicker(FlickerLoadingView.PROFILE_SEARCH_CELL));
                    items.add(UItem.asFlicker(FlickerLoadingView.PROFILE_SEARCH_CELL));
                }
            } else if (popular.loading || !popular.endReached) {
                if (!showOnlyPopular) items.add(UItem.asFlicker(FlickerLoadingView.GRAY_SECTION));
                items.add(UItem.asFlicker(FlickerLoadingView.PROFILE_SEARCH_CELL));
                items.add(UItem.asFlicker(FlickerLoadingView.PROFILE_SEARCH_CELL));
                items.add(UItem.asFlicker(FlickerLoadingView.PROFILE_SEARCH_CELL));
                items.add(UItem.asFlicker(FlickerLoadingView.PROFILE_SEARCH_CELL));
            }
            if (hasAdded) {
                items.add(UItem.asShadow(infoText));
            }
        }
    }

    private void toggleExpandedMyBots(View view) {
        expandedMyBots = !expandedMyBots;
        update(true);
    }

    private void toggleExpandedSearchBots(View view) {
        expandedSearchBots = !expandedSearchBots;
        update(true);
    }


    protected void hideKeyboard() {

    }

    public Object getTopPeerObject(int position) {
        if (position < topPeersStart || position >= topPeersEnd) {
            return false;
        }
        return getObject(position);
    }

    public Object getObject(int position) {
        UItem item = getItem(position);
        return item != null ? item.object : null;
    }

    public boolean loadingMessages;
    public boolean loadingBots;

    private boolean hasMore;
    private int allCount;
    private int nextRate;
    private int searchBotsId;
    public String query;
    private void searchMessages(boolean next) {
        loadingMessages = true;
        final int searchId = ++searchBotsId;
        TLMethod_messages_searchGlobal req = new TLMethod_messages_searchGlobal();
        req.broadcasts_only = false;
        if (folderId != 0) {
            req.flags |= 1;
            req.folder_id = folderId;
        }
        req.q = this.query;
        req.limit = 25;
        req.filter = new TLGen_MessagesFilter_inputMessagesFilterEmpty();
        if (next && !searchMessages.isEmpty()) {
            MessageObject lastMessage = searchMessages.get(searchMessages.size() - 1);
            req.offset_rate = nextRate;
            req.offset_id = lastMessage.getId();
            if (lastMessage.messageOwner.peer_id == null) {
                req.offset_peer = new TLGen_InputPeer_inputPeerEmpty();
            } else {
                req.offset_peer = MessagesController.getInstance(currentAccount).getInputPeer(lastMessage.messageOwner.peer_id);
            }
        } else {
            req.offset_rate = 0;
            req.offset_id = 0;
            req.offset_peer = new TLGen_InputPeer_inputPeerEmpty();
        }
        AndroidUtilities.runOnUIThread(() -> {
            if (searchId != searchBotsId || !TextUtils.equals(req.q, this.query)) return;
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                if (searchId != searchBotsId || !TextUtils.equals(req.q, this.query)) return;
                loadingMessages = false;
                if (!next) {
                    searchMessages.clear();
                }
                if (res instanceof TLGen_messages_Messages) {
                    TLGen_messages_Messages response = (TLGen_messages_Messages) res;
                    MessagesStorage.getInstance(currentAccount).putUsersAndChats(response.users, response.chats, true, true);
                    MessagesController.getInstance(currentAccount).putUsers(response.users, false);
                    MessagesController.getInstance(currentAccount).putChats(response.chats, false);

                    for (TLRPC.Message message : response.messages) {
                        MessageObject messageObject = new MessageObject(currentAccount, message, false, true);
                        messageObject.setQuery(query);
                        searchMessages.add(messageObject);
                    }

                    hasMore = response instanceof TLGen_messages_Messages_messagesSlice;
                    allCount = Math.max(searchMessages.size(), response.count);
                    nextRate = response.next_rate;
                }
                update(true);
            }));
        }, next ? 800 : 0);

        if (!next) {
            loadingBots = true;
            TLMethod_contacts_search req2 = new TLMethod_contacts_search();
            req2.limit = 30;
            req2.bots = true;
            req2.q = this.query;
            ConnectionsManager.getInstance(currentAccount).sendRequestTyped(req2, AndroidUtilities::runOnUIThread, (res, err) -> {
                if (!TextUtils.equals(req2.q, this.query) || TextUtils.isEmpty(this.query)) return;

                loadingBots = false;
                TLGen_contacts_Found response = null;
                if (res != null) {
                    response = res;
                    MessagesStorage.getInstance(currentAccount).putUsersAndChats(response.users, response.chats, true, true);
                    MessagesController.getInstance(currentAccount).putUsers(response.users, false);
                    MessagesController.getInstance(currentAccount).putChats(response.chats, false);
                }

                HashSet<Long> userIds = new HashSet<>();

                searchMine.clear();
                if (response != null) {
                    for (TLGen_Peer peer : response.my_results) {
                        if (!(peer instanceof TLGen_Peer_peerUser)) continue;
                        TLGen_User user = MessagesController.getInstance(currentAccount).getUser(peer.user_id);
                        if (user == null || !user.bot) continue;
                        if (userIds.contains(user.id))
                            continue;
                        userIds.add(user.id);
                        searchMine.add(user);
                    }
                }

//                searchRecommendedChannels.clear();
//                String q = this.query.toLowerCase(), qT = AndroidUtilities.translitSafe(q);
//                MessagesController.ChannelRecommendations recommendations = MessagesController.getInstance(currentAccount).getCachedChannelRecommendations(0);
//                if (recommendations != null && !recommendations.chats.isEmpty()) {
//                    for (TLGen_Chat chat : recommendations.chats) {
//                        if (chat == null)
//                            continue;
//                        if (!ChatObject.isChannelAndNotMegaGroup(chat))
//                            continue;
//                        TLGen_Chat localChat = MessagesController.getInstance(currentAccount).getChat(chat.id);
//                        if (!(ChatObject.isNotInChat(chat) && (localChat == null || ChatObject.isNotInChat(localChat))))
//                            continue;
//                        String t = chat.title.toLowerCase(), tT = AndroidUtilities.translitSafe(t);
//                        if (
//                                t.startsWith(q) || t.contains(" " + q) ||
//                                        tT.startsWith(qT) || tT.contains(" " + qT)
//                        ) {
//                            if (chatIds.contains(chat.id))
//                                continue;
//                            chatIds.add(chat.id);
//                            searchRecommendedChannels.add(chat);
//                        }
//                    }
//                }

                searchGlobal.clear();
                if (response != null) {
                    for (TLGen_Peer peer : response.results) {
                        if (!(peer instanceof TLGen_Peer_peerUser)) continue;
                        TLGen_User user = MessagesController.getInstance(currentAccount).getUser(peer.user_id);
                        if (user == null || !user.bot) continue;
                        if (userIds.contains(user.id))
                            continue;
                        userIds.add(user.id);
                        searchGlobal.add(user);
                    }
                }

                if (listView != null) {
                    listView.scrollToPosition(0);
                }
                update(true);
            });
        }
    }

    private Runnable searchMessagesRunnable = () -> searchMessages(false);
    public void search(String query) {
        if (TextUtils.equals(query, this.query)) return;
        this.query = query;
        AndroidUtilities.cancelRunOnUIThread(searchMessagesRunnable);
        if (TextUtils.isEmpty(this.query)) {
            searchMessages.clear();
            update(true);
            searchBotsId++;
            loadingMessages = false;
            loadingBots = false;
            hasMore = false;
            nextRate = 0;
            if (listView != null) {
                listView.scrollToPosition(0);
            }
            return;
        }

        searchMessages.clear();

        AndroidUtilities.runOnUIThread(searchMessagesRunnable, 1000);
        loadingMessages = true;
        loadingBots = true;

        update(true);

        if (listView != null) {
            listView.scrollToPosition(0);
        }
    }

    public void searchMore() {
        if (!hasMore || loadingMessages || TextUtils.isEmpty(this.query)) {
            return;
        }
        searchMessages(true);
    }

    private boolean first = true;
    public void checkBottom() {
        if (!TextUtils.isEmpty(this.query)) {
            if (hasMore && !loadingMessages && seesLoading()) {
                searchMore();
            }
        } else {
            if (first || seesLoading()) {
                popular.load();
            }
        }
        first = false;
    }

    public boolean seesLoading() {
        if (listView == null) return false;
        for (int i = 0; i < listView.getChildCount(); ++i) {
            View child = listView.getChildAt(i);
            if (child instanceof FlickerLoadingView) {
                return true;
            }
        }
        return false;
    }

    public boolean atTop() {
        if (listView == null) return false;
        for (int i = 0; i < listView.getChildCount(); ++i) {
            View child = listView.getChildAt(i);
            if (listView.getChildAdapterPosition(child) == 0)
                return true;
        }
        return false;
    }

    public static class PopularBots {
        public static void b(PopularBots owner, TLObject response, TLRPC.TL_error error) {
            org.telegram.messenger.AndroidUtilities.runOnUIThread(new org.telegram.ui.Opexgram.i51(owner, response, (byte) 16));
        }

        private final int currentAccount;
        private final Runnable whenUpdated;
        public PopularBots(int currentAccount, Runnable whenUpdated) {
            this.currentAccount = currentAccount;
            this.whenUpdated = whenUpdated;
        }

        public boolean loading;
        private boolean cacheLoaded;
        private boolean endReached;

        private long cacheTime;
        private String lastOffset;
        public final ArrayList<TLGen_User> bots = new ArrayList<>();

        private void loadCache(Runnable whenDone) {
            final MessagesStorage storage = MessagesStorage.getInstance(currentAccount);
            storage.getStorageQueue().postRunnable(() -> g(this, storage, whenDone));
        }

        public static void g(PopularBots owner, MessagesStorage storage, Runnable whenDone) {
            long time = 0;
            String offset = null;
            final ArrayList<TLGen_User> users = new ArrayList<>();
            final ArrayList<Long> userIds = new ArrayList<>();

            final SQLiteDatabase db = storage.getDatabase();
            SQLiteCursor cursor = null;
            try {
                cursor = db.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos");
                while (cursor.next()) {
                    userIds.add(cursor.longValue(0));
                    time = Math.max(time, cursor.longValue(1));
                    offset = cursor.stringValue(2);
                }
                cursor.dispose();
                ArrayList<TLGen_User> usersByIds = storage.getUsers(userIds);
                if (usersByIds != null) {
                    for (long userId : userIds) {
                        for (TLGen_User user : usersByIds) {
                            if (user != null && user.id == userId) {
                                users.add(user);
                                break;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                FileLog.e(e);
            } finally {
                if (cursor != null) {
                    cursor.dispose();
                }
            }

            final long finalTime = time;
            final String finalOffset = offset;
            AndroidUtilities.runOnUIThread(() -> d(owner, users, finalTime, finalOffset, whenDone));
        }

        public static void d(PopularBots owner, ArrayList<TLGen_User> users, long cacheTime, String lastOffset, Runnable whenDone) {
            MessagesController.getInstance(owner.currentAccount).putUsers(users, true);
            owner.bots.addAll(users);
            owner.cacheTime = cacheTime;
            owner.lastOffset = lastOffset;
            owner.endReached = TextUtils.isEmpty(lastOffset);
            owner.cacheLoaded = true;
            whenDone.run();
        }

        private boolean savingCache = false;
        private void saveCache() {
            if (savingCache) return;
            savingCache = true;

            final long time = cacheTime;
            final String offset = lastOffset == null ? "" : lastOffset;
            final ArrayList<Long> ids = new ArrayList<>();
            for (int i = 0; i < bots.size(); ++i) {
                ids.add(bots.get(i).id);
            }

            final MessagesStorage storage = MessagesStorage.getInstance(currentAccount);
            storage.getStorageQueue().postRunnable(() -> f(this, storage, ids, time, offset));
        }

        public static void f(PopularBots owner, MessagesStorage storage, ArrayList<Long> ids, long time, String offset) {
            final SQLiteDatabase db = storage.getDatabase();
            SQLitePreparedStatement state = null;
            try {
                db.executeFast("DELETE FROM popular_bots").stepThis().dispose();
                state = db.executeFast("REPLACE INTO popular_bots VALUES(?, ?, ?, ?)");
                for (int i = 0; i < ids.size(); i++) {
                    state.requery();
                    state.bindLong(1, ids.get(i));
                    state.bindLong(2, time);
                    state.bindString(3, offset);
                    state.bindInteger(4, i);
                    state.step();
                }
            } catch (Exception e) {
                FileLog.e(e);
            } finally {
                if (state != null) {
                    state.dispose();
                }
            }

            AndroidUtilities.runOnUIThread(() -> {
                owner.savingCache = false;
            });
        }

        public void load() {
            if (loading || endReached) return;
            loading = true;

            if (!cacheLoaded) {
                loadCache(() -> {
                    loading = false;
                    whenUpdated.run();

                    if (bots.isEmpty() || System.currentTimeMillis() - cacheTime > 60 * 60 * 1000) {
                        bots.clear();
                        endReached = false;
                        lastOffset = null;
                        load();
                    }
                });
                return;
            }

            final TLMethod_bots_getPopularAppBots req = new TLMethod_bots_getPopularAppBots();
            req.limit = 20;
            req.offset = lastOffset == null ? "" : lastOffset;
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> e(this, res)));
        }

        public static void e(PopularBots bots, TLObject res) {
            bots.applyPopularBots(res);
        }

        private void applyPopularBots(TLObject res) {
            if (res instanceof TLGen_bots_PopularAppBots) {
                TLGen_bots_PopularAppBots r = (TLGen_bots_PopularAppBots) res;
                MessagesController.getInstance(currentAccount).putUsers(r.users, false);
                MessagesStorage.getInstance(currentAccount).putUsersAndChats(r.users, null, false, true);
                bots.addAll(r.users);
                lastOffset = r.next_offset;
                endReached = lastOffset == null;
                cacheTime = System.currentTimeMillis();
                saveCache();
                loading = false;
                whenUpdated.run();
            } else {
                lastOffset = null;
                endReached = true;
                loading = false;
                whenUpdated.run();
            }
        }
    }

    private final Utilities.Callback<TLGen_User> openBotCallback = this::openBot;
    public void openBot(TLGen_User user) {
        MessagesController.getInstance(currentAccount).openApp(user, 0);
    }




public static void j(org.telegram.ui.Components.DialogsBotsAdapter p0, int p1, TLMethod_messages_searchGlobal p2, boolean p3, org.telegram.tgnet.TLObject p4) {
        p0.opex_lambda$searchMessages$3(p1, p2, p3, p4);
    }


    public /* synthetic */ void opex_lambda$searchMessages$3(int i, TLMethod_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject) {
        if (i == this.searchBotsId && TextUtils.equals(tL_messages_searchGlobal.q, this.query)) {
            this.loadingMessages = false;
            if (!z) {
                this.searchMessages.clear();
            }
            if (tLObject instanceof TLGen_messages_Messages) {
                TLGen_messages_Messages messages_messages = (TLGen_messages_Messages) tLObject;
                MessagesStorage.getInstance(this.currentAccount).putUsersAndChats(messages_messages.users, messages_messages.chats, true, true);
                MessagesController.getInstance(this.currentAccount).putUsers(messages_messages.users, false);
                MessagesController.getInstance(this.currentAccount).putChats(messages_messages.chats, false);
                ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Message message = arrayList.get(i2);
                    i2++;
                    MessageObject messageObject = new MessageObject(this.currentAccount, message, false, true);
                    messageObject.setQuery(this.query);
                    this.searchMessages.add(messageObject);
                }
                this.hasMore = messages_messages instanceof TLGen_messages_Messages_messagesSlice;
                this.allCount = Math.max(this.searchMessages.size(), messages_messages.count);
                this.nextRate = messages_messages.next_rate;
            }
            update(true);
        }
    }


        public /* synthetic */ void opex_lambda$searchMessages$5(int i, TLMethod_messages_searchGlobal tL_messages_searchGlobal, boolean z) {
        if (i == this.searchBotsId && TextUtils.equals(tL_messages_searchGlobal.q, this.query)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_searchGlobal, new th1(this, i, tL_messages_searchGlobal, z, (byte) 0));
        }
    }


        public /* synthetic */ void opex_lambda$searchMessages$6(TLMethod_contacts_search tL_contacts_search, TLGen_contacts_Found tL_contacts_found, TLRPC.TL_error tL_error) {
        TLGen_User user;
        TLGen_User user2;
        if (!TextUtils.equals(tL_contacts_search.q, this.query) || TextUtils.isEmpty(this.query)) {
            return;
        }
        this.loadingBots = false;
        if (tL_contacts_found != null) {
            MessagesStorage.getInstance(this.currentAccount).putUsersAndChats(tL_contacts_found.users, tL_contacts_found.chats, true, true);
            MessagesController.getInstance(this.currentAccount).putUsers(tL_contacts_found.users, false);
            MessagesController.getInstance(this.currentAccount).putChats(tL_contacts_found.chats, false);
        } else {
            tL_contacts_found = null;
        }
        HashSet hashSet = new HashSet();
        this.searchMine.clear();
        if (tL_contacts_found != null) {
            ArrayList<TLGen_Peer> arrayList = tL_contacts_found.my_results;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLGen_Peer peer = arrayList.get(i);
                i++;
                TLGen_Peer peer2 = peer;
                if ((peer2 instanceof TLGen_Peer_peerUser) && (user2 = MessagesController.getInstance(this.currentAccount).getUser(Long.valueOf(peer2.user_id))) != null && user2.bot && !hashSet.contains(Long.valueOf(user2.id))) {
                    hashSet.add(Long.valueOf(user2.id));
                    this.searchMine.add(user2);
                }
            }
        }
        this.searchGlobal.clear();
        if (tL_contacts_found != null) {
            ArrayList<TLGen_Peer> arrayList2 = tL_contacts_found.results;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                TLGen_Peer peer3 = arrayList2.get(i2);
                i2++;
                TLGen_Peer peer4 = peer3;
                if ((peer4 instanceof TLGen_Peer_peerUser) && (user = MessagesController.getInstance(this.currentAccount).getUser(Long.valueOf(peer4.user_id))) != null && user.bot && !hashSet.contains(Long.valueOf(user.id))) {
                    hashSet.add(Long.valueOf(user.id));
                    this.searchGlobal.add(user);
                }
            }
        }
        RecyclerListView recyclerListView = this.listView;
        if (recyclerListView != null) {
            recyclerListView.scrollToPosition(0);
        }
        update(true);
    }


public static void m(org.telegram.ui.Components.DialogsBotsAdapter p0, org.telegram.ui.ActionBar.Theme.ResourcesProvider p1, android.content.Context p2) {
        p0.opex_lambda$new$2(p1, p2);
    }


    public /* synthetic */ void opex_lambda$new$2(Theme.ResourcesProvider resourcesProvider, final Context context) {
        final AlertDialog[] alertDialogArr = new AlertDialog[1];
        SpannableStringBuilder replaceTags = AndroidUtilities.replaceTags(AndroidUtilities.replaceLinks(LocaleController.getString(R.string.AppsTabInfoText), resourcesProvider, new aw(alertDialogArr, (byte) 8)));
        Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(replaceTags);
        while (matcher.find()) {
            final String group = matcher.group(1);
            replaceTags.setSpan(new ClickableSpan() { // from class: org.telegram.ui.Components.DialogsBotsAdapter.1
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    AlertDialog alertDialog = alertDialogArr[0];
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                    }
                    Browser.openUrl(context, "https://t.me/" + group);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                }
            }, matcher.start(), matcher.end(), 33);
        }
        alertDialogArr[0] = new AlertDialog.Builder(context, resourcesProvider).setTitle(LocaleController.getString(R.string.AppsTabInfoTitle)).setMessage(replaceTags).setPositiveButton(LocaleController.getString(R.string.AppsTabInfoButton), null).show();
    }


    public static /* synthetic */ void opex_lambda$new$1(AlertDialog[] alertDialogArr) {
        AlertDialog alertDialog = alertDialogArr[0];
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }




    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void opex_lambda$searchMessages$4(int i, TLMethod_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new rh1(this, i, tL_messages_searchGlobal, z, tLObject, (byte) 0));
    }
}
