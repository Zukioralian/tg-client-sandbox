package org.telegram.ui;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import android.text.TextUtils;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ManageChatUserCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;

import java.util.ArrayList;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Opexgram.b04;
import org.telegram.ui.Opexgram.b9;
import org.telegram.ui.Opexgram.be2;
import org.telegram.ui.Opexgram.j43;
import org.telegram.ui.Opexgram.of4;
import org.telegram.ui.Opexgram.pk0;
import org.telegram.ui.Opexgram.q95;
import org.telegram.ui.Opexgram.w80;
import org.telegram.ui.Opexgram.xt3;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.NewsHiddenChannelsActivity;
import org.telegram.messenger.R.drawable;
import org.telegram.messenger.R.raw;
import org.telegram.messenger.R.string;

/**
 * [NEWS-SETTINGS] The channels hidden from For you (feed.getHiddenChannels, newest first, paged by next_offset; the
 * search runs on the server by title and username): the standard channel rows (avatar, name, subscribers) with a menu
 * that shows the channel in For you again (feed.setChannelHidden).
 */
public class NewsHiddenChannelsActivity extends UniversalFragment {

    public void runPendingSearch() {
        searchRunnable = null;
        load(true);
    }


    private static final int PAGE = 50;

    /** gets the hidden channels' count after an unhide */
    private final org.telegram.messenger.Utilities.Callback<Integer> onChanged;
    private final ArrayList<Long> hidden = new ArrayList<>();
    /** all hidden channels (not only the search's) */
    private int count;
    private String nextOffset = "";
    private boolean loading, endReached, loaded;
    private int requestId;
    private Runnable searchRunnable;
    private String query;
    private org.telegram.ui.ActionBar.ActionBarMenuItem searchItem;
    private boolean searching;
    /** the search shows from this many hidden channels */
    private static final int SEARCH_FROM = 7;

    private void updateSearchVisibility() {
        if (searchItem == null || searching) return;
        searchItem.setVisibility(count >= SEARCH_FROM ? View.VISIBLE : View.GONE);
    }

    public NewsHiddenChannelsActivity(org.telegram.messenger.Utilities.Callback<Integer> onChanged) {
        this.onChanged = onChanged;
    }

    @Override
    public boolean onFragmentCreate() {
        // the device's copy shows until the server answers
        hidden.addAll(NewsSettings.getHiddenChannels(currentAccount));
        count = hidden.size();
        // after a restart the channel may only be in the local database
        for (Long chatId : hidden) {
            if (getMessagesController().getChat(chatId) != null) continue;
            TLRPC.Chat chat = getMessagesStorage().getChatSync(chatId);
            if (chat != null) getMessagesController().putChat(chat, true);
        }
        load(true);
        return super.onFragmentCreate();
    }

    /** The first page (reset: for the current query) or the next one. */
    private void load(boolean reset) {
        if (reset) {
            if (requestId != 0) getConnectionsManager().cancelRequest(requestId, true);
            requestId = 0;
            loading = false;
            nextOffset = "";
            endReached = false;
        }
        if (loading || endReached) return;
        loading = true;
        final String q = TextUtils.isEmpty(query) ? null : query;
        TL_feed.TL_feed_getHiddenChannels req = new TL_feed.TL_feed_getHiddenChannels();
        req.query = q;
        req.offset = nextOffset == null ? "" : nextOffset;
        req.limit = PAGE;
        final boolean first = TextUtils.isEmpty(req.offset);
        requestId = getConnectionsManager().sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
            requestId = 0;
            loading = false;
            if (!TextUtils.equals(q, TextUtils.isEmpty(query) ? null : query)) return;
            if (!(response instanceof TL_feed.HiddenChannels)) {
                endReached = true;
                return;
            }
            TL_feed.HiddenChannels result = (TL_feed.HiddenChannels) response;
            getMessagesController().putUsers(result.users, false);
            getMessagesController().putChats(result.chats, false);
            if (first) hidden.clear();
            for (TL_feed.HiddenChannel item : result.items) {
                long chatId = item.peer == null ? 0 : -DialogObject.getPeerDialogId(item.peer);
                if (chatId > 0 && !hidden.contains(chatId)) hidden.add(chatId);
            }
            nextOffset = result.next_offset;
            endReached = TextUtils.isEmpty(result.next_offset);
            loaded = true;
            if (q == null) {
                count = result.count;
                // the whole list came: the device's copy follows it
                if (first && endReached) NewsSettings.setHiddenChannels(currentAccount, hidden);
            }
            if (listView != null) listView.adapter.update(true);
            updateSearchVisibility();


}));
    }

    @Override
    protected boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public View createView(Context context) {
        setHasOwnBackground(true);
        fragmentView = super.createView(context);
        listView.setSections();
        listView.setSectionsDrawBackground(true);
        org.telegram.ui.ActionBar.SimpleActionBarMenu menu = simpleActionBar.createMenu();
        searchItem = menu.addItem(0, R.drawable.outline_header_search).setIsSearchField(true).setActionBarMenuItemSearchListener(new org.telegram.ui.ActionBar.ActionBarMenuItem.ActionBarMenuItemSearchListener() {
            @Override
            public void onSearchExpand() {
                searching = true;
            }

            @Override
            public void onSearchCollapse() {
                searching = false;
                setQuery(null);
                updateSearchVisibility();
            }

            @Override
            public void onTextChanged(android.widget.EditText editText) {
                setQuery(editText.getText().toString().trim());
            }
        });
        searchItem.setSearchFieldHint(getString(R.string.Search));
        updateSearchVisibility();
        listView.addOnScrollListener(new androidx.recyclerview.widget.RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView recyclerView, int dx, int dy) {
                if (loading || endReached || !loaded) return;
                int last = listView.layoutManager.findLastVisibleItemPosition();
                if (last >= listView.adapter.getItemCount() - 6) load(false);
            }
        });
        return fragmentView;
    }

    /** The search asks the server once typing pauses. */
    private void setQuery(String text) {
        String q = TextUtils.isEmpty(text) ? null : text;
        if (TextUtils.equals(q, query)) return;
        query = q;
        if (searchRunnable != null) AndroidUtilities.cancelRunOnUIThread(searchRunnable);
        searchRunnable = this::runPendingSearch;
        AndroidUtilities.runOnUIThread(searchRunnable, q == null ? 0 : 300);
    }

    @Override
    public void onFragmentDestroy() {
        if (searchRunnable != null) AndroidUtilities.cancelRunOnUIThread(searchRunnable);
        if (requestId != 0) getConnectionsManager().cancelRequest(requestId, true);
        super.onFragmentDestroy();
    }

    @Override
    protected RecyclerListView getListViewForSimpleGlass() {
        return listView;
    }

    @Override
    public boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public CharSequence getTitle() {
        return getString(R.string.NewsSettingsHidden);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        if (count == 0 && TextUtils.isEmpty(query)) {
            // leaving after the last unhide: no empty state flash
            if (!leavingEmpty && loaded) items.add(UItem.asButton(-1, getString(R.string.NewsSettingsHiddenEmpty)).setEnabled(false));
        } else {
            for (Long chatId : hidden) items.add(ChannelRow.of(chatId, this::showRowMenu));
            if (hidden.isEmpty() && loaded && !loading) items.add(UItem.asButton(-1, getString(R.string.NoResult)).setEnabled(false));
            if (!endReached && loaded) items.add(UItem.asFlicker(-2, org.telegram.ui.Components.FlickerLoadingView.USERS_TYPE));
        }
        items.add(UItem.asShadow(getString(R.string.NewsSettingsHiddenInfo)));
    }

    /** The row's ⋮ menu: Unhide, Open Channel. */
    private void showRowMenu(long chatId, View anchor) {
        // the row lifts as a white rounded card over the dimmed page
        org.telegram.ui.Components.ItemOptions.makeOptions(this, anchor)
            .setScrimViewBackground(org.telegram.ui.ActionBar.Theme.createRoundRectDrawable(AndroidUtilities.dp(16), getThemedColor(org.telegram.ui.ActionBar.Theme.key_windowBackgroundWhite)))
            .setDimAlpha(0x33)
            .setGravity(android.view.Gravity.RIGHT)
            .add(R.drawable.msg_message, getString(R.string.NewsSettingsShowInNews), () -> unhide(chatId))
            .add(R.drawable.msg_viewintopic, getString(R.string.OpenChannel2), () -> openChannel(chatId))
            .show();
    }

    private void openChannel(long chatId) {
        android.os.Bundle args = new android.os.Bundle();
        args.putLong("chat_id", chatId);
        if (getMessagesController().checkCanOpenChat(args, this)) presentFragment(new ChatActivity(args));
    }

    private boolean leavingEmpty;

    private void unhide(long chatId) {
        final int index = hidden.indexOf(chatId);
        if (!hidden.remove(chatId)) return;
        count = Math.max(0, count - 1);
        if (count == 0) leavingEmpty = true;
        NewsSettings.setChannelHidden(currentAccount, chatId, false, error -> {
            if (error == null) return;
            // the server kept it hidden: back in the list (and on the device), with the error
            NewsSettings.addHiddenChannel(currentAccount, chatId);
            if (isFinishing() || hidden.contains(chatId)) {
                BulletinFactory.showError(error);
                return;
            }
            leavingEmpty = false;
            hidden.add(Math.min(index, hidden.size()), chatId);
            count++;
            if (onChanged != null) onChanged.run(count);
            if (listView != null) listView.adapter.update(true);
            updateSearchVisibility();
            BulletinFactory.of(this).showForError(error);
        });
        if (onChanged != null) onChanged.run(count);
        listView.adapter.update(true);
        updateSearchVisibility();
        TLRPC.Chat chat = getMessagesController().getChat(chatId);
        final CharSequence toast = chat == null ? null :
            AndroidUtilities.replaceTags(LocaleController.formatString(R.string.NewsSettingsUnhidden, chat.title));
        if (count == 0) {
            // the last one: back to News Settings after the row collapses; the toast shows there
            final org.telegram.ui.ActionBar.BaseFragment previous = getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1
                ? getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2) : null;
            AndroidUtilities.runOnUIThread(() -> {
                if (isFinishing()) return;
                finishFragment();
                if (previous != null && toast != null) {
                    AndroidUtilities.runOnUIThread(() -> BulletinFactory.of(previous).createSimpleBulletin(R.raw.news_thumb_up, toast).show(), 60);
                }
            }, 300);
            return;
        }
        if (toast != null) BulletinFactory.of(this).createSimpleBulletin(R.raw.news_thumb_up, toast).show();
    }

    @Override
    public void onClick(UItem item, View view, int position, float x, float y) {
        if (item.dialogId != 0) openChannel(item.dialogId);
    }

    @Override
    public boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    /** A channel row (ManageChatUserCell) with its ⋮ button. */
    public static class ChannelRow extends UItem.UItemFactory<ManageChatUserCell> {
        public static boolean a(Utilities.Callback2 callback, long id, ManageChatUserCell cell, boolean selected) {
            if (selected) {
                callback.run(id, cell);
            }
            return true;
        }
        static { setup(new ChannelRow()); }

        @Override
        public ManageChatUserCell createView(Context context, RecyclerListView listView, int currentAccount, int classGuid, Theme.ResourcesProvider resourcesProvider) {
            ManageChatUserCell cell = new ManageChatUserCell(context, 6, 2, true, resourcesProvider);
            // a 50dp button, its dots 26dp from the island's edge
            for (int i = 0; i < cell.getChildCount(); i++) {
                View child = cell.getChildAt(i);
                if (child instanceof android.widget.ImageView && getString(R.string.AccDescrUserOptions).contentEquals(String.valueOf(child.getContentDescription()))) {
                    android.widget.FrameLayout.LayoutParams lp = (android.widget.FrameLayout.LayoutParams) child.getLayoutParams();
                    lp.width = AndroidUtilities.dp(50);
                    child.setLayoutParams(lp);
                    child.setTranslationX(LocaleController.isRTL ? AndroidUtilities.dp(2.7f) : -AndroidUtilities.dp(2.7f));
                    child.setBackground(Theme.createSelectorDrawable(Theme.getColor(Theme.key_listSelector, resourcesProvider), Theme.RIPPLE_MASK_CIRCLE_20DP));
                }
            }
            return cell;
        }

        @Override
        public void bindView(View view, UItem item, boolean divider, UniversalAdapter adapter, UniversalRecyclerView listView) {
            ManageChatUserCell cell = (ManageChatUserCell) view;
            final long chatId = item.dialogId;
            @SuppressWarnings("unchecked") final org.telegram.messenger.Utilities.Callback2<Long, View> menu = (org.telegram.messenger.Utilities.Callback2<Long, View>) item.object;
            cell.setDelegate((c, click) -> {
                if (click) menu.run(chatId, c);
                return true;
            });
            TLRPC.Chat chat = org.telegram.messenger.MessagesController.getInstance(UserConfig_currentAccount(listView)).getChat(chatId);
            CharSequence status = chat != null && chat.participants_count > 0
                ? LocaleController.formatPluralStringComma("Subscribers", chat.participants_count)
                : getString(R.string.ChannelPublic);
            cell.setData(chat, chat != null ? chat.title : "", status, divider);
        }

        private static int UserConfig_currentAccount(UniversalRecyclerView listView) {
            return org.telegram.messenger.UserConfig.selectedAccount;
        }

        public static UItem of(long chatId, org.telegram.messenger.Utilities.Callback2<Long, View> menu) {
            UItem item = UItem.ofFactory(ChannelRow.class);
            item.dialogId = chatId;
            item.object = menu;
            return item;
        }

        @Override
        public boolean isClickable() {
            return true;
        }

        @Override
        public boolean equals(UItem a, UItem b) {
            return a.dialogId == b.dialogId;
        }

        @Override
        public boolean contentsEquals(UItem a, UItem b) {
            return a.dialogId == b.dialogId;
        }
    }


public static void g(org.telegram.ui.NewsHiddenChannelsActivity p0, org.telegram.ui.ActionBar.BaseFragment p1, android.text.SpannableStringBuilder p2) {
        p0.opex_lambda$unhide$7(p1, p2);
    }


    public /* synthetic */ void opex_lambda$unhide$7(BaseFragment baseFragment, CharSequence charSequence) {
        if (isFinishing()) {
            return;
        }
        finishFragment();
        if (baseFragment == null || charSequence == null) {
            return;
        }
        AndroidUtilities.runOnUIThread(new xt3(baseFragment, charSequence, (byte) 14), 60L);
    }


public static void n(org.telegram.ui.NewsHiddenChannelsActivity p0, long p1, android.view.View p2) {
        p0.showRowMenu(p1, p2);
    }


public static void m(org.telegram.ui.NewsHiddenChannelsActivity p0, java.lang.String p1, org.telegram.tgnet.TLObject p2, boolean p3) {
        p0.opex_lambda$load$0(p1, p2, p3);
    }


    public /* synthetic */ void opex_lambda$load$0(String str, TLObject tLObject, boolean z) {
        int i = 0;
        this.requestId = 0;
        this.loading = false;
        if (TextUtils.equals(str, TextUtils.isEmpty(this.query) ? null : this.query)) {
            if (!(tLObject instanceof TL_feed.HiddenChannels)) {
                this.endReached = true;
                return;
            }
            TL_feed.HiddenChannels hiddenChannels = (TL_feed.HiddenChannels) tLObject;
            getMessagesController().putUsers(hiddenChannels.users, false);
            getMessagesController().putChats(hiddenChannels.chats, false);
            if (z) {
                this.hidden.clear();
            }
            ArrayList<TL_feed.HiddenChannel> arrayList = hiddenChannels.items;
            int size = arrayList.size();
            while (i < size) {
                TL_feed.HiddenChannel hiddenChannel = arrayList.get(i);
                i++;
                TLRPC.Peer peer = hiddenChannel.peer;
                long j = peer == null ? 0L : -DialogObject.getPeerDialogId(peer);
                if (j > 0 && !this.hidden.contains(Long.valueOf(j))) {
                    this.hidden.add(Long.valueOf(j));
                }
            }
            String str2 = hiddenChannels.next_offset;
            this.nextOffset = str2;
            boolean isEmpty = TextUtils.isEmpty(str2);
            this.endReached = isEmpty;
            this.loaded = true;
            if (str == null) {
                this.count = hiddenChannels.count;
                if (z && isEmpty) {
                    NewsSettings.setHiddenChannels(this.currentAccount, this.hidden);
                }
            }
            UniversalRecyclerView universalRecyclerView = this.listView;
            if (universalRecyclerView != null) {
                universalRecyclerView.adapter.update(true);
            }
            updateSearchVisibility();
        }
    }

    public static void l(org.telegram.ui.ActionBar.BaseFragment p0, java.lang.CharSequence p1) {
        org.telegram.ui.Components.BulletinFactory.of(p0)
            .createSimpleBulletin(R.raw.news_thumb_up, p1)
            .show();
    }
}
