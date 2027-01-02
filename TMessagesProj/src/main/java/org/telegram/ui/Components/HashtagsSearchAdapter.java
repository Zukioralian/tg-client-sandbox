package org.telegram.ui.Components;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Adapters.MessagesSearchAdapter;
import org.telegram.ui.Stories.StoriesController;

import java.util.ArrayList;
import org.telegram.ui.Opexgram.w80;
import org.telegram.ui.Opexgram.xz;
import org.telegram.ui.Opexgram.be2;
import org.telegram.ui.Opexgram.m72;
import org.telegram.tgnet.TLObject;

public class HashtagsSearchAdapter extends UniversalAdapter {
    public static void e(HashtagsSearchAdapter owner, int id, String query, TLObject response, TLRPC.TL_error error) {
        org.telegram.messenger.AndroidUtilities.runOnUIThread(new org.telegram.ui.Opexgram.n4(owner, id, response, query, (byte) 25));
    }

    private final int currentAccount;
    private final ArrayList<MessageObject> messages = new ArrayList<>();
    public boolean hasList;
    public StoriesController.SearchStoriesList list;

    public HashtagsSearchAdapter(RecyclerListView listView, Context context, int currentAccount, int folderId, Theme.ResourcesProvider resourcesProvider) {
        super(listView, context, currentAccount, 0, null, resourcesProvider);
        super.fillItems = this::fillItems;
        this.currentAccount = currentAccount;
    }

    private boolean hadStories;
    public void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        boolean hasStories = hasList && list != null && list.getLoadedCount() > 0;
        if (hasStories) {
            items.add(MessagesSearchAdapter.StoriesView.Factory.asStoriesList(list));
        }
        hadStories = hasStories;
        for (int i = 0; i < messages.size(); ++i) {
            items.add(UItem.asSearchMessage(1 + i, messages.get(i)));
        }
        if (loading || !endReached) {
            items.add(UItem.asFlicker(-2, FlickerLoadingView.DIALOG_TYPE));
            items.add(UItem.asFlicker(-3, FlickerLoadingView.DIALOG_TYPE));
            items.add(UItem.asFlicker(-4, FlickerLoadingView.DIALOG_TYPE));
        }
        if (!hadStories && hasStories) {
            AndroidUtilities.runOnUIThread(this::opexScrollToTop);
        }
    }

    protected boolean loading;
    private int searchId = 0;
    private int reqId = -1;
    private boolean endReached;
    private int totalCount;
    private String lastQuery;
    private String hashtagQuery;
    private int lastRate;
    private Runnable searchRunnable;

    public void setInitialData(String hashtag, ArrayList<MessageObject> messages, int messagesLastRate, int totalCount) {
        if (TextUtils.equals(hashtag, hashtagQuery)) return;
        cancel();
        this.messages.clear();
        this.messages.addAll(messages);
        this.totalCount = totalCount;
        endReached = totalCount > messages.size();
        this.lastRate = messagesLastRate;
        hashtagQuery = hashtag;
        update(true);
    }

    private final boolean[] cashtag = new boolean[1];

    public void search(String query) {
        lastQuery = query;
        final String hashtag = getHashtag(query, cashtag);
        if (!TextUtils.equals(this.hashtagQuery, hashtag)) {
            messages.clear();
            endReached = false;
            totalCount = 0;
            cancel();
        } else if (loading) {
            return;
        }
        final int id = ++searchId;
        if (hashtag == null) return;
        loading = true;
        update(true);
        AndroidUtilities.runOnUIThread(searchRunnable = () -> {
            if (id != searchId) {
                return;
            }
            final String finalQuery = (cashtag[0] ? "$" : "#") + hashtagQuery;
            if (list == null || !TextUtils.equals(list.query, finalQuery)) {
                list = new StoriesController.SearchStoriesList(currentAccount, null, finalQuery);
            }
            if (list.getLoadedCount() <= 0) {
                list.load(true, 4);
            }
            hasList = true;
            final TLMethod_channels_searchPosts req = new TLMethod_channels_searchPosts();
            req.flags |= 1;
            req.hashtag = this.hashtagQuery = hashtag;
            req.limit = 10;
            if (!messages.isEmpty()) {
                MessageObject lastMessage = messages.get(messages.size() - 1);
                req.offset_rate = lastRate;
                req.offset_peer = MessagesController.getInstance(currentAccount).getInputPeer(lastMessage.messageOwner.peer_id);
            } else {
                req.offset_peer = new TLGen_InputPeer_inputPeerEmpty();
            }
            reqId = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                if (id != searchId) {
                    return;
                }
                final boolean wasEmpty = messages.isEmpty();
                loading = false;
                if (res instanceof TLGen_messages_Messages) {
                    TLGen_messages_Messages msgs = (TLGen_messages_Messages) res;
                    if (msgs instanceof TLGen_messages_Messages_messages) {
                        totalCount = ((TLGen_messages_Messages_messages) msgs).messages.size();
                    } else if (msgs instanceof TLGen_messages_Messages_messagesSlice) {
                        totalCount = ((TLGen_messages_Messages_messagesSlice) msgs).count;
                    }
                    lastRate = msgs.next_rate;
                    MessagesController.getInstance(currentAccount).putUsers(msgs.users, false);
                    MessagesController.getInstance(currentAccount).putChats(msgs.chats, false);
                    for (int i = 0; i < msgs.messages.size(); ++i) {
                        final TLRPC.Message msg = msgs.messages.get(i);
                        final MessageObject messageObject = new MessageObject(currentAccount, msg, false, true);
                        messageObject.setQuery(finalQuery);
                        messages.add(messageObject);
                    }
                    endReached = messages.size() >= totalCount;
                    checkBottom();
                } else {
                    endReached = true;
                    totalCount = messages.size();
                }
                update(true);
                if (wasEmpty) {
                    scrollToTop(false);
                }
            }));
        }, 300);
    }

    public String getHashtag(String query) {
        return getHashtag(query, null);
    }

    public String getHashtag(String query, final boolean[] cashtag) {
        if (cashtag != null) cashtag[0] = false;
        if (query == null || query.isEmpty()) return null;
        String tquery = query.trim();
        if (tquery.length() <= 1) return null;
        if (tquery.charAt(0) != '#' && tquery.charAt(0) != '$') return null;
        if (tquery.indexOf('@') >= 0) return null;
        if (cashtag != null) cashtag[0] = tquery.charAt(0) == '$';
        return tquery.substring(1);
    }

    public void cancel() {
        if (list != null) {
            list.cancel();
        }
        hasList = false;
        if (reqId >= 0) {
            ConnectionsManager.getInstance(currentAccount).cancelRequest(reqId, true);
            reqId = -1;
        }
        AndroidUtilities.cancelRunOnUIThread(searchRunnable);
        searchId++;
        loading = false;
    }


    public void checkBottom() {
        if (!TextUtils.isEmpty(lastQuery)) {
            if (!endReached && !loading && seesLoading()) {
                search(lastQuery);
            }
        }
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

    public void opexScrollToTop() {
        scrollToTop(true);
    }

    protected void scrollToTop(boolean ifAtTop) {

    }



        public /* synthetic */ void opex_lambda$search$3(int i, String str) {
        if (i != this.searchId) {
            return;
        }
        String str2 = (this.cashtag[0] ? "$" : "#") + this.hashtagQuery;
        StoriesController.SearchStoriesList searchStoriesList = this.list;
        if (searchStoriesList == null || !TextUtils.equals(searchStoriesList.query, str2)) {
            this.list = new StoriesController.SearchStoriesList(this.currentAccount, null, str2);
        }
        if (this.list.getLoadedCount() <= 0) {
            this.list.load(true, 4);
        }
        this.hasList = true;
        TLMethod_channels_searchPosts tL_channels_searchPosts = new TLMethod_channels_searchPosts();
        tL_channels_searchPosts.flags |= 1;
        this.hashtagQuery = str;
        tL_channels_searchPosts.hashtag = str;
        tL_channels_searchPosts.limit = 10;
        if (this.messages.isEmpty()) {
            tL_channels_searchPosts.offset_peer = new TLGen_InputPeer_inputPeerEmpty();
        } else {
            MessageObject messageObject = (MessageObject) w80.i(1, this.messages);
            tL_channels_searchPosts.offset_rate = this.lastRate;
            tL_channels_searchPosts.offset_peer = MessagesController.getInstance(this.currentAccount).getInputPeer(messageObject.messageOwner.peer_id);
        }
        this.reqId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_searchPosts, new xz((Object) this, i, (Object) str2, (byte) 5));
    }


public static void g(org.telegram.ui.Components.HashtagsSearchAdapter p0, int p1, org.telegram.tgnet.TLObject p2, java.lang.String p3) {
        p0.opex_lambda$search$1(p1, p2, p3);
    }


    public /* synthetic */ void opex_lambda$search$1(int i, TLObject tLObject, String str) {
        if (i == this.searchId) {
            boolean isEmpty = this.messages.isEmpty();
            this.loading = false;
            if (tLObject instanceof TLGen_messages_Messages) {
                TLGen_messages_Messages messages_messages = (TLGen_messages_Messages) tLObject;
                if (messages_messages instanceof TLGen_messages_Messages_messages) {
                    this.totalCount = ((TLGen_messages_Messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLGen_messages_Messages_messagesSlice) {
                    this.totalCount = ((TLGen_messages_Messages_messagesSlice) messages_messages).count;
                }
                this.lastRate = messages_messages.next_rate;
                MessagesController.getInstance(this.currentAccount).putUsers(messages_messages.users, false);
                MessagesController.getInstance(this.currentAccount).putChats(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    MessageObject messageObject = new MessageObject(this.currentAccount, messages_messages.messages.get(i2), false, true);
                    messageObject.setQuery(str);
                    this.messages.add(messageObject);
                }
                this.endReached = this.messages.size() >= this.totalCount;
                checkBottom();
            } else {
                this.endReached = true;
                this.totalCount = this.messages.size();
            }
            update(true);
            if (isEmpty) {
                scrollToTop(false);
            }
        }
    }
}
