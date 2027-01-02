package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.util.Consumer;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ImageLocation;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeBind;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import org.telegram.ui.Opexgram.n01;
import org.telegram.ui.Opexgram.b25;
import org.telegram.ui.Opexgram.gn3;
import org.telegram.ui.Opexgram.w65;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.ui.Components.ReactedHeaderView;

public class ReactedHeaderView extends FrameLayout {
    private FlickerLoadingView flickerLoadingView;
    private TextView titleView;
    private AvatarsImageView avatarsImageView;
    private ImageView iconView;
    private BackupImageView reactView;

    private int currentAccount;
    private boolean ignoreLayout;
    private List<UserSeen> seenUsers = new ArrayList<>();
    private List<UserSeen> users = new ArrayList<>();
    private long dialogId;
    private MessageObject message;
    private int fixedWidth;

    private boolean isLoaded;

    private Consumer<List<UserSeen>> seenCallback;

    public ReactedHeaderView(@NonNull Context context, int currentAccount, MessageObject message, long dialogId) {
        super(context);
        this.currentAccount = currentAccount;
        this.message = message;
        this.dialogId = dialogId;

        flickerLoadingView = new FlickerLoadingView(context);
        flickerLoadingView.setColors(Theme.key_actionBarDefaultSubmenuBackground, Theme.key_listSelector, -1);
        flickerLoadingView.setViewType(FlickerLoadingView.MESSAGE_SEEN_TYPE);
        flickerLoadingView.setIsSingleCell(false);
        addView(flickerLoadingView, LayoutHelper.createFrame(LayoutHelper.WRAP_CONTENT, LayoutHelper.MATCH_PARENT));

        titleView = new TextView(context);
        ThemeBind.textColor(titleView, Theme.key_actionBarDefaultSubmenuItem);
        titleView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 16);
        titleView.setLines(1);
        titleView.setEllipsize(TextUtils.TruncateAt.END);
        addView(titleView, LayoutHelper.createFrameRelatively(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT, Gravity.START | Gravity.CENTER_VERTICAL, 40, 0, 62, 0));

        avatarsImageView = new AvatarsImageView(context, false);
        avatarsImageView.setStyle(AvatarsDrawable.STYLE_MESSAGE_SEEN);
        avatarsImageView.setAvatarsTextSize(AndroidUtilities.dp(22));
        addView(avatarsImageView, LayoutHelper.createFrameRelatively(24 + 12 + 12 + 8, LayoutHelper.MATCH_PARENT, Gravity.END | Gravity.CENTER_VERTICAL, 0, 0, 0, 0));

        iconView = new ImageView(context);
        addView(iconView, LayoutHelper.createFrameRelatively(24, 24, Gravity.START | Gravity.CENTER_VERTICAL, 11, 0, 0, 0));
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.msg_reactions).mutate();
        ThemeBind.drawableColorFilter(this, drawable, Theme.key_actionBarDefaultSubmenuItemIcon, PorterDuff.Mode.MULTIPLY);
        iconView.setImageDrawable(drawable);
        iconView.setVisibility(View.GONE);

        reactView = new BackupImageView(context);
        addView(reactView, LayoutHelper.createFrameRelatively(24, 24, Gravity.START | Gravity.CENTER_VERTICAL, 11, 0, 0, 0));

        titleView.setAlpha(0);
        avatarsImageView.setAlpha(0);

        setBackground(Theme.getSelectorDrawable(false));
    }

    public void setSeenCallback(Consumer<List<UserSeen>> seenCallback) {
        this.seenCallback = seenCallback;
    }

    public static class UserSeen {
        public TLObject user;
        long dialogId;
        public int date = 0;

        public UserSeen(TLGen_User user) {
            this.user = user;
            dialogId = user.id;
        }
        public UserSeen(TLObject user, int date) {
            this.user = user;
            this.date = date;
            if (user instanceof TLGen_User) {
                dialogId = ((TLGen_User) user).id;
            } else if (user instanceof TLGen_Chat) {
                dialogId = -((TLGen_Chat) user).id;
            }
        }
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();

        if (!isLoaded) {
            MessagesController ctrl = MessagesController.getInstance(currentAccount);
            TLGen_Chat chat = ctrl.getChat(message.getChatId());
            TLGen_ChatFull chatInfo = ctrl.getChatFull(message.getChatId());
            boolean showSeen = chat != null && message.isOutOwner() && message.isSent() && !message.isEditing() && !message.isSending() && !message.isSendError() && !message.isContentUnread() && !message.isUnread() && (ConnectionsManager.getInstance(currentAccount).getCurrentTime() - message.messageOwner.date < 7 * 86400)  && (ChatObject.isMegagroup(chat) || !ChatObject.isChannel(chat)) && chatInfo != null && chatInfo.participants_count <= MessagesController.getInstance(currentAccount).config.chatReadMarkSizeThreshold.get() && !(message.messageOwner.action instanceof TLGen_MessageAction_messageActionChatJoinedByRequest);

            if (showSeen) {
                TLMethod_messages_getMessageReadParticipants req = new TLMethod_messages_getMessageReadParticipants();
                req.msg_id = message.getId();
                req.peer = MessagesController.getInstance(currentAccount).getInputPeer(message.getDialogId());
                long fromId = message.messageOwner.from_id != null ? message.messageOwner.from_id.user_id : 0;
                ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> {
                    if (response instanceof Vector) {
                        List<Long> usersToRequest = new ArrayList<>();
                        List<Integer> dates = new ArrayList<>();
                        Vector v = (Vector) response;
                        for (Object obj : v.objects) {
                            if (obj instanceof Long) {
                                long l = (long) obj;
                                if (fromId != l) {
                                    usersToRequest.add(l);
                                    dates.add(0);
                                }
                            } else if (obj instanceof TLGen_ReadParticipantDate) {
                                long userId = ((TLGen_ReadParticipantDate) obj).user_id;
                                int date = ((TLGen_ReadParticipantDate) obj).date;
                                if (fromId != userId) {
                                    usersToRequest.add(userId);
                                    dates.add(date);
                                }
                            }
                        }
                        usersToRequest.add(fromId);
                        dates.add(0);

                        List<UserSeen> usersRes = new ArrayList<>();
                        Runnable callback = () -> {
                            seenUsers.addAll(usersRes);
                            for (UserSeen p : usersRes) {
                                boolean hasSame = false;
                                for (int i = 0; i < users.size(); i++) {
                                    if (MessageObject.getObjectPeerId(users.get(i).user) == MessageObject.getObjectPeerId(p.user)) {
                                        hasSame = true;
                                        if (p.date > 0) {
                                            users.get(i).date = p.date;
                                        }
                                        break;
                                    }
                                }
                                if (!hasSame) {
                                    users.add(p);
                                }
                            }
                            if (seenCallback != null)
                                seenCallback.accept(usersRes);
                            loadReactions();
                        };
                        if (ChatObject.isChannel(chat)) {
                            TLMethod_channels_getParticipants usersReq = new TLMethod_channels_getParticipants();
                            usersReq.limit = MessagesController.getInstance(currentAccount).config.chatReadMarkSizeThreshold.get();
                            usersReq.offset = 0;
                            usersReq.filter = new TLGen_ChannelParticipantsFilter_channelParticipantsRecent();
                            usersReq.channel = MessagesController.getInstance(currentAccount).getInputChannel(chat.id);
                            ConnectionsManager.getInstance(currentAccount).sendRequest(usersReq, (response1, error1) -> AndroidUtilities.runOnUIThread(() -> {
                                if (response1 != null) {
                                    TLGen_channels_ChannelParticipants_channelParticipants users = (TLGen_channels_ChannelParticipants_channelParticipants) response1;
                                    for (int i = 0; i < users.users.size(); i++) {
                                        TLGen_User user = users.users.get(i);
                                        MessagesController.getInstance(currentAccount).putUser(user, false);
                                        int index = usersToRequest.indexOf(user.id);
                                        if (!user.self && index >= 0) {
                                            usersRes.add(new UserSeen(user, dates.get(index)));
                                        }
                                    }
                                }
                                callback.run();
                            }));
                        } else {
                            TLMethod_messages_getFullChat usersReq = new TLMethod_messages_getFullChat();
                            usersReq.chat_id = chat.id;
                            ConnectionsManager.getInstance(currentAccount).sendRequest(usersReq, (response1, error1) -> AndroidUtilities.runOnUIThread(() -> {
                                if (response1 != null) {
                                    TLGen_messages_ChatFull chatFull = (TLGen_messages_ChatFull) response1;
                                    for (int i = 0; i < chatFull.users.size(); i++) {
                                        TLGen_User user = chatFull.users.get(i);
                                        MessagesController.getInstance(currentAccount).putUser(user, false);
                                        int index = usersToRequest.indexOf(user.id);
                                        if (!user.self && index >= 0) {
                                            usersRes.add(new UserSeen(user, dates.get(index)));
                                        }
                                    }
                                }
                                callback.run();
                            }));
                        }
                    }
                }, ConnectionsManager.RequestFlagInvokeAfter);
            } else loadReactions();
        }
    }

    private void loadReactions() {
        MessagesController ctrl = MessagesController.getInstance(currentAccount);
        TLMethod_messages_getMessageReactionsList getList = new TLMethod_messages_getMessageReactionsList();
        getList.peer = ctrl.getInputPeer(message.getDialogId());
        getList.id = message.getId();
        getList.limit = 3;
        getList.reaction = null;
        getList.offset = null;
        ConnectionsManager.getInstance(currentAccount).sendRequest(getList, (response, error) -> {
            if (response instanceof TLGen_messages_MessageReactionsList) {
                TLGen_messages_MessageReactionsList list = (TLGen_messages_MessageReactionsList) response;
                int c = list.count;
                int ic = list.users.size();
                post(() -> {
                    String str;
                    if (seenUsers.isEmpty() || seenUsers.size() < c) {
                        str = LocaleController.formatPluralString("ReactionsCount", c);
                    } else {
                        String countStr;
                        int n;
                        if (c == seenUsers.size()) {
                            countStr = String.valueOf(n = c);
                        } else {
                            countStr = (n = c) + "/" + seenUsers.size();
                        }
                        str = String.format(LocaleController.getPluralString("Reacted", n), countStr);
                    }

                    if (getMeasuredWidth() > 0) {
                        fixedWidth = getMeasuredWidth();
                    }
                    titleView.setText(str);
                    boolean showIcon = true;
                    if (message.messageOwner.reactions != null && message.messageOwner.reactions.results.size() == 1 && !list.reactions.isEmpty()) {
                        for (TLGen_AvailableReaction r : MediaDataController.getInstance(currentAccount).getReactionsList()) {
                            if (r.reaction.equals(list.reactions.get(0).reaction)) {
                                reactView.setImage(ImageLocation.getForDocument(r.center_icon), "40_40_lastreactframe", "webp", null, r);
                                reactView.setVisibility(VISIBLE);
                                reactView.setAlpha(0);
                                reactView.animate().alpha(1f).start();
                                iconView.setVisibility(GONE);
                                showIcon = false;
                                break;
                            }
                        }
                    }
                    if (showIcon) {
                        iconView.setVisibility(VISIBLE);
                        iconView.setAlpha(0f);
                        iconView.animate().alpha(1f).start();
                    }
                    for (TLGen_User u : list.users) {
                        if (message.messageOwner.from_id != null && u.id != message.messageOwner.from_id.user_id) {
                            boolean hasSame = false;
                            for (int i = 0; i < users.size(); i++) {
                                if (users.get(i).dialogId == u.id) {
                                    hasSame = true;
                                    break;
                                }
                            }
                            if (!hasSame) {
                                users.add(new UserSeen(u, 0));
                            }
                        }
                    }
                    for (TLGen_Chat u : list.chats) {
                        if (message.messageOwner.from_id != null && u.id != message.messageOwner.from_id.user_id) {
                            boolean hasSame = false;
                            for (int i = 0; i < users.size(); i++) {
                                if (users.get(i).dialogId == -u.id) {
                                    hasSame = true;
                                    break;
                                }
                            }
                            if (!hasSame) {
                                users.add(new UserSeen(u, 0));
                            }
                        }
                    }

                    updateView();
                });
            }
        }, ConnectionsManager.RequestFlagInvokeAfter);
    }

    public List<UserSeen> getSeenUsers() {
        return seenUsers;
    }

    private void updateView() {
        setEnabled(users.size() > 0);
        for (int i = 0; i < 3; i++) {
            if (i < users.size()) {
                avatarsImageView.setObject(i, currentAccount, users.get(i).user);
            } else {
                avatarsImageView.setObject(i, currentAccount, null);
            }
        }
        float tX;
        switch (users.size()) {
            case 1:
                tX = AndroidUtilities.dp(24);
                break;
            case 2:
                tX = AndroidUtilities.dp(12);
                break;
            default:
                tX = 0;
        }
        avatarsImageView.setTranslationX(LocaleController.isRTL ? AndroidUtilities.dp(12) : tX);

        avatarsImageView.commitTransition(false);
        titleView.animate().alpha(1f).setDuration(220).start();
        avatarsImageView.animate().alpha(1f).setDuration(220).start();
        flickerLoadingView.animate().alpha(0f).setDuration(220).setListener(new HideViewAfterAnimation(flickerLoadingView)).start();
    }

    @Override
    public void requestLayout() {
        if (ignoreLayout) {
            return;
        }
        super.requestLayout();
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (fixedWidth > 0) {
            widthMeasureSpec = MeasureSpec.makeMeasureSpec(fixedWidth, MeasureSpec.EXACTLY);
        }
        if (flickerLoadingView.getVisibility() == View.VISIBLE) {
            // Idk what is happening here, but this class is a clone of MessageSeenView, so this might help with something?
            ignoreLayout = true;
            flickerLoadingView.setVisibility(View.GONE);
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            flickerLoadingView.getLayoutParams().width = getMeasuredWidth();
            flickerLoadingView.setVisibility(View.VISIBLE);
            ignoreLayout = false;
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }


        public /* synthetic */ void opex_lambda$onAttachedToWindow$0(List list) {
        this.seenUsers.addAll(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UserSeen userSeen = (UserSeen) it.next();
            int i = 0;
            while (true) {
                int size = this.users.size();
                List<UserSeen> list2 = this.users;
                if (i >= size) {
                    list2.add(userSeen);
                    break;
                } else if (MessageObject.getObjectPeerId(list2.get(i).user) != MessageObject.getObjectPeerId(userSeen.user)) {
                    i++;
                } else if (userSeen.date > 0) {
                    this.users.get(i).date = userSeen.date;
                }
            }
        }
        Consumer<List<UserSeen>> consumer = this.seenCallback;
        if (consumer != null) {
            consumer.accept(list);
        }
        loadReactions();
    }


public static void a(org.telegram.ui.Components.ReactedHeaderView p0, org.telegram.tgnet.TLObject p1, org.telegram.tgnet.TLRPC.TL_error p2) {
        p0.opex_lambda$loadReactions$7(p1, p2);
    }


public static void g(org.telegram.ui.Components.ReactedHeaderView p0, int p1, org.telegram.tgnet.TLRPC.TL_messages_messageReactionsList p2) {
        p0.opex_lambda$loadReactions$6(p1, p2);
    }


    public /* synthetic */ void opex_lambda$loadReactions$6(int i, TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList) {
        String formatPluralString;
        if (this.seenUsers.isEmpty() || this.seenUsers.size() < i) {
            formatPluralString = LocaleController.formatPluralString("ReactionsCount", i, new Object[0]);
        } else {
            formatPluralString = String.format(LocaleController.getPluralString("Reacted", i), i == this.seenUsers.size() ? String.valueOf(i) : i + "/" + this.seenUsers.size());
        }
        if (getMeasuredWidth() > 0) {
            this.fixedWidth = getMeasuredWidth();
        }
        this.titleView.setText(formatPluralString);
        TLRPC.TL_messageReactions tL_messageReactions = this.message.messageOwner.reactions;
        if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
            for (TLRPC.TL_availableReaction tL_availableReaction : MediaDataController.getInstance(this.currentAccount).getReactionsList()) {
                if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                    this.reactView.setImage(ImageLocation.getForDocument(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", (Drawable) null, tL_availableReaction);
                    this.reactView.setVisibility(0);
                    this.reactView.setAlpha(0.0f);
                    this.reactView.animate().alpha(1.0f).start();
                    this.iconView.setVisibility(8);
                    break;
                }
            }
        }
        this.iconView.setVisibility(0);
        this.iconView.setAlpha(0.0f);
        this.iconView.animate().alpha(1.0f).start();
        ArrayList<TLRPC.User> arrayList = tL_messages_messageReactionsList.users;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            TLRPC.User user = arrayList.get(i2);
            i2++;
            TLRPC.User user2 = user;
            TLRPC.Peer peer = this.message.messageOwner.from_id;
            if (peer != null && user2.id != peer.user_id) {
                int i3 = 0;
                while (true) {
                    int size2 = this.users.size();
                    List<UserSeen> list = this.users;
                    if (i3 >= size2) {
                        list.add(new UserSeen(user2, 0));
                        break;
                    } else if (list.get(i3).dialogId != user2.id) {
                        i3++;
                    }
                }
            }
        }
        ArrayList<TLRPC.Chat> arrayList2 = tL_messages_messageReactionsList.chats;
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            TLRPC.Chat chat = arrayList2.get(i4);
            i4++;
            TLRPC.Chat chat2 = chat;
            TLRPC.Peer peer2 = this.message.messageOwner.from_id;
            if (peer2 != null && chat2.id != peer2.user_id) {
                int i5 = 0;
                while (true) {
                    int size4 = this.users.size();
                    List<UserSeen> list2 = this.users;
                    if (i5 >= size4) {
                        list2.add(new UserSeen(chat2, 0));
                        break;
                    } else if (list2.get(i5).dialogId != (-chat2.id)) {
                        i5++;
                    }
                }
            }
        }
        updateView();
    }


    public /* synthetic */ void opex_lambda$loadReactions$7(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
            TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
            int i = tL_messages_messageReactionsList.count;
            tL_messages_messageReactionsList.users.size();
            post(new b25((Object) this, i, (Object) tL_messages_messageReactionsList, (byte) 4));
        }
    }
}
