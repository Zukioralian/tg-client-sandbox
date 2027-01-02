package org.telegram.ui.Stories;

import android.text.TextUtils;

import androidx.collection.LongSparseArray;

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Timer;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.telegram.ui.Opexgram.c16;
import org.telegram.ui.Opexgram.dt3;
import org.telegram.ui.Opexgram.dz;
import org.telegram.ui.Opexgram.ek7;
import org.telegram.ui.Opexgram.kj;
import org.telegram.ui.Opexgram.kj3;
import org.telegram.ui.Opexgram.m33;
import org.telegram.ui.Opexgram.nv1;
import org.telegram.ui.Opexgram.w80;
import org.telegram.ui.Opexgram.yz4;
import org.telegram.tgnet.TLObject;

public class StoriesStorage {

    private static final int EXPIRE_AFTER = 60 * 60 * 24;//one day
    int currentAccount;
    MessagesStorage storage;

    public StoriesStorage(int currentAccount) {
        this.currentAccount = currentAccount;
        storage = MessagesStorage.getInstance(currentAccount);

    }

    public static int o(TL_stories.PeerStories peer) {
        ArrayList<TL_stories.StoryItem> stories = peer.stories;
        return -stories.get(stories.size() - 1).date;
    }

    public void getAllStories(Utilities.Callback<TL_stories.TL_stories_allStories> consumer) {
        storage.getStorageQueue().postRunnable(() -> {
            SQLiteDatabase database = storage.getDatabase();
            SQLiteCursor cursor = null;
            ArrayList<TL_stories.PeerStories> userStoriesArray = new ArrayList<>();
            ArrayList<Long> usersToLoad = new ArrayList<>();
            ArrayList<Long> chatsToLoad = new ArrayList<>();
            final int now = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            boolean failed = false;
            try {
                cursor = database.queryFinalized("SELECT dialog_id, max_read FROM stories_counter");
                LongSparseIntArray dialogsCounter = new LongSparseIntArray();

                while (cursor.next()) {
                    long dialogId = cursor.longValue(0);
                    int maxReadId = cursor.intValue(1);
                    dialogsCounter.put(dialogId, maxReadId);
                    if (dialogId > 0) {
                        usersToLoad.add(dialogId);
                    } else {
                        chatsToLoad.add(dialogId);
                    }
                }
                cursor.dispose();
                cursor = null;

                for (int i = 0; i < dialogsCounter.size(); i++) {
                    long dialogId = dialogsCounter.keyAt(i);
                    int maxReadId = dialogsCounter.valueAt(i);
                    cursor = database.queryFinalized(String.format(Locale.US, "SELECT data, custom_params FROM stories WHERE dialog_id = %d", dialogId));
                    ArrayList<TL_stories.StoryItem> storyItems = new ArrayList<>();
                    while (cursor.next()) {
                        NativeByteBuffer data = cursor.byteBufferValue(0);
                        NativeByteBuffer customData = cursor.byteBufferValue(1);
                        if (data != null) {
                            TL_stories.StoryItem storyItem = TL_stories.StoryItem.TLdeserialize(data, data.readInt32(true), true);
                            storyItem.dialogId = dialogId;
                            if (storyItem.fwd_from != null && storyItem.fwd_from.from != null) {
                                MessagesStorage.addLoadPeerInfo(storyItem.fwd_from.from, usersToLoad, chatsToLoad);
                            }
                            for (int j = 0; j < storyItem.media_areas.size(); ++j) {
                                if (storyItem.media_areas.get(j) instanceof TL_stories.TL_mediaAreaChannelPost) {
                                    long channel_id = ((TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(j)).channel_id;
                                    if (!chatsToLoad.contains(channel_id))
                                        chatsToLoad.add(channel_id);
                                }
                            }
                            if (storyItem.from_id != null) {
                                MessagesStorage.addLoadPeerInfo(storyItem.from_id, usersToLoad, chatsToLoad);
                            }
                            StoryCustomParamsHelper.readLocalParams(storyItem, customData);
                            storyItems.add(storyItem);
                            data.reuse();
                        }
                        if (customData != null) {
                            customData.reuse();
                        }
                    }
                    cursor.dispose();
                    cursor = null;
                    TL_stories.PeerStories userStories;
                    userStories = new TL_stories.TL_peerStories();
                    userStories.stories = storyItems;
                    userStories.max_read_id = maxReadId;
                    userStories.peer = MessagesController.getInstance(currentAccount).getPeer(dialogId);
                    userStoriesArray.add(userStories);
                }
            } catch (Throwable e) {
                FileLog.e(e);
                failed = true;
            } finally {
                if (cursor != null) {
                    cursor.dispose();
                }
            }
            if (failed) {
                AndroidUtilities.runOnUIThread(() -> consumer.run(null));
                return;
            }
            TL_stories.TL_stories_allStories storiesResponse = new TL_stories.TL_stories_allStories();
            storiesResponse.peer_stories = userStoriesArray;
            storiesResponse.users = storage.getUsers(usersToLoad);
            storiesResponse.chats = storage.getChats(chatsToLoad);
            for (int i = 0; i < storiesResponse.peer_stories.size(); i++) {
                TL_stories.PeerStories userStories = storiesResponse.peer_stories.get(i);
                long dialogId = DialogObject.getPeerDialogId(userStories.peer);
                checkExpiredStories(dialogId, userStories.stories);
                if (userStories.stories.isEmpty()) {
                    storiesResponse.peer_stories.remove(i);
                    i--;
                }

                Collections.sort(userStories.stories, StoriesController.storiesComparator);
            }
            Collections.sort(storiesResponse.peer_stories, Comparator.comparingInt(StoriesStorage::o));

            AndroidUtilities.runOnUIThread(() -> consumer.run(storiesResponse));
        });
    }

    private void checkExpiredStories(long dialogId, ArrayList<TL_stories.StoryItem> stories) {
        int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
        SQLiteDatabase database = storage.getDatabase();
        ArrayList<Integer> storiesToDeleteIds = null;
        ArrayList<TL_stories.StoryItem> storiesToDelete = null;
        for (int i = 0; i < stories.size(); i++) {
            TL_stories.StoryItem storyItem = stories.get(i);
            if (currentTime > stories.get(i).expire_date) {
                if (storiesToDeleteIds == null) {
                    storiesToDeleteIds = new ArrayList<>();
                    storiesToDelete = new ArrayList<>();
                }
                storiesToDeleteIds.add(storyItem.id);
                storiesToDelete.add(storyItem);
                stories.remove(i);
                i--;
            }
        }

        if (storiesToDelete != null) {
            String ids = TextUtils.join(", ", storiesToDeleteIds);
            try {
                database.executeFast(String.format(Locale.US, "DELETE FROM stories WHERE dialog_id = %d AND story_id IN (%s)", dialogId, ids)).stepThis().dispose();
            } catch (SQLiteException e) {
                FileLog.e(e);
            }
            ArrayList<TL_stories.StoryItem> finalStoriesToDelete = storiesToDelete;
        }

    }

    public void putStoriesInternal(long dialogId, TL_stories.PeerStories userStories) {
        SQLiteDatabase database = storage.getDatabase();
        try {
            if (userStories != null) {
                ArrayList<TL_stories.StoryItem> storyItems = userStories.stories;
                SQLitePreparedStatement state = database.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
                for (int i = 0; i < storyItems.size(); i++) {
                    state.requery();
                    TL_stories.StoryItem storyItem = storyItems.get(i);
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        FileLog.e("try write deleted story");
                        continue;
                    }
                    state.bindLong(1, dialogId);
                    state.bindLong(2, storyItem.id);

                    NativeByteBuffer data = new NativeByteBuffer(storyItem.getObjectSize());
                    storyItem.serializeToStream(data);
                    state.bindByteBuffer(3, data);
                    NativeByteBuffer nativeByteBuffer = StoryCustomParamsHelper.writeLocalParams(storyItem);
                    if (nativeByteBuffer != null) {
                        state.bindByteBuffer(4, nativeByteBuffer);
                    } else {
                        state.bindNull(4);
                    }
                    if (nativeByteBuffer != null) {
                        nativeByteBuffer.reuse();
                    }
                    state.step();
                    data.reuse();
                }
                state.dispose();
                database.executeFast(String.format(Locale.US, "REPLACE INTO stories_counter VALUES(%d, %d, %d)", dialogId, 0, userStories.max_read_id)).stepThis().dispose();
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    public void putStoryInternal(long dialogId, TL_stories.StoryItem storyItem) {
        SQLiteDatabase database = storage.getDatabase();
        try {
            SQLitePreparedStatement state = database.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                FileLog.e("putStoryInternal: try write deleted story");
                return;
            }
            state.bindLong(1, dialogId);
            state.bindLong(2, storyItem.id);

            NativeByteBuffer data = new NativeByteBuffer(storyItem.getObjectSize());
            storyItem.serializeToStream(data);
            state.bindByteBuffer(3, data);
            NativeByteBuffer nativeByteBuffer = StoryCustomParamsHelper.writeLocalParams(storyItem);
            if (nativeByteBuffer != null) {
                state.bindByteBuffer(4, nativeByteBuffer);
            } else {
                state.bindNull(4);
            }
            if (nativeByteBuffer != null) {
                nativeByteBuffer.reuse();
            }
            state.step();
            data.reuse();
            state.dispose();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    public void saveAllStories(ArrayList<TL_stories.PeerStories> user_stories, boolean isNext, boolean hidden, Runnable callback) {
        storage.getStorageQueue().postRunnable(() -> {
            SQLiteDatabase database = storage.getDatabase();
            for (int i = 0; i < user_stories.size(); i++) {
                TL_stories.PeerStories stories = user_stories.get(i);
                fillSkippedStories(DialogObject.getPeerDialogId(stories.peer), stories);
            }
            if (!isNext) {
                try {
                    SQLiteCursor cursor = database.queryFinalized("SELECT DISTINCT dialog_id FROM stories");

                    ArrayList<Long> dialogsToDelete = new ArrayList<>();
                    while (cursor.next()) {
                        long dialogId = cursor.longValue(0);
                        if (dialogId > 0) {
                            TLRPC.User user = MessagesController.getInstance(currentAccount).getUser(dialogId);
                            if (user == null) {
                                user = MessagesStorage.getInstance(currentAccount).getUser(dialogId);
                            }
                            if (user == null || user.stories_hidden == hidden && !dialogsToDelete.contains(dialogId)) {
                                dialogsToDelete.add(dialogId);
                            }
                        } else {
                            TLRPC.Chat chat = MessagesController.getInstance(currentAccount).getChat(-dialogId);
                            if (chat == null) {
                                chat = MessagesStorage.getInstance(currentAccount).getChat(-dialogId);
                            }
                            if (chat == null || chat.stories_hidden == hidden && !dialogsToDelete.contains(dialogId)) {
                                dialogsToDelete.add(dialogId);
                            }
                        }
                    }
                    if (BuildVars.LOGS_ENABLED) {
                        FileLog.d("StoriesStorage delete dialogs " + TextUtils.join(",", dialogsToDelete));
                    }
                    database.executeFast(String.format(Locale.US, "DELETE FROM stories WHERE dialog_id IN(%s)", TextUtils.join(",", dialogsToDelete))).stepThis().dispose();
                } catch (Throwable e) {
                    storage.checkSQLException(e);
                }
            }
            for (int i = 0; i < user_stories.size(); i++) {
                TL_stories.PeerStories stories = user_stories.get(i);
                putStoriesInternal(DialogObject.getPeerDialogId(stories.peer), stories);
            }
            if (callback != null) {
                AndroidUtilities.runOnUIThread(callback);
            }
        });
    }

    private void fillSkippedStories(long user_id, TL_stories.PeerStories userStories) {
        try {
            if (userStories != null) {
                ArrayList<TL_stories.StoryItem> storyItems = userStories.stories;
                for (int i = 0; i < storyItems.size(); i++) {
                    TL_stories.StoryItem storyItem = storyItems.get(i);
                    if (storyItem instanceof TL_stories.TL_storyItemSkipped) {
                        TL_stories.StoryItem storyInDatabase = getStoryInternal(user_id, storyItems.get(i).id);
                        if (storyInDatabase instanceof TL_stories.TL_storyItem) {
                            storyItems.set(i, storyInDatabase);
                        }
                    }
                }
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    private TL_stories.StoryItem getStoryInternal(long user_id, int storyId) {
        SQLiteDatabase database = storage.getDatabase();
        SQLiteCursor cursor = null;
        TL_stories.StoryItem storyItem = null;
        try {
            cursor = database.queryFinalized(String.format(Locale.US, "SELECT data, custom_params FROM stories WHERE dialog_id = %d AND story_id = %d", user_id, storyId));

            if (cursor.next()) {
                NativeByteBuffer data = cursor.byteBufferValue(0);
                NativeByteBuffer customData = cursor.byteBufferValue(1);
                if (data != null) {
                    storyItem = TL_stories.StoryItem.TLdeserialize(data, data.readInt32(true), true);
                    storyItem.dialogId = user_id;
                    data.reuse();
                }
                if (storyItem != null) {
                    StoryCustomParamsHelper.readLocalParams(storyItem, customData);
                }
                if (customData != null) {
                    customData.reuse();
                }
            }
            cursor.dispose();
        } catch (SQLiteException e) {
            FileLog.e(e);
        }
        return storyItem;
    }


    public void getStories(long dialogId, Utilities.Callback<TL_stories.PeerStories> consumer) {
        storage.getStorageQueue().postRunnable(() -> {
            TL_stories.PeerStories finalUserStories = getStoriesInternal(dialogId);
            AndroidUtilities.runOnUIThread(() -> consumer.run(finalUserStories));
        });
    }

    private TL_stories.PeerStories getStoriesInternal(long dialogId) {
        SQLiteDatabase database = storage.getDatabase();
        SQLiteCursor cursor = null;
        TL_stories.PeerStories userStories = null;
        try {
            cursor = database.queryFinalized(String.format(Locale.US, "SELECT count, max_read FROM stories_counter WHERE dialog_id = %d", dialogId));
            int count = 0;
            int maxReadId = 0;
            while (cursor.next()) {
                count = cursor.intValue(1);
                maxReadId = cursor.intValue(2);
            }
            cursor.dispose();
            cursor = null;

            cursor = database.queryFinalized(String.format(Locale.US, "SELECT data, custom_params FROM stories WHERE dialog_id = %d", dialogId));
            ArrayList<TL_stories.StoryItem> storyItems = new ArrayList<>();
            while (cursor.next()) {
                NativeByteBuffer data = cursor.byteBufferValue(0);
                NativeByteBuffer customData = cursor.byteBufferValue(1);
                if (data != null) {
                    TL_stories.StoryItem storyItem = TL_stories.StoryItem.TLdeserialize(data, data.readInt32(true), true);
                    StoryCustomParamsHelper.readLocalParams(storyItem, customData);
                    storyItems.add(storyItem);
                    data.reuse();
                }
                if (customData != null) {
                    customData.reuse();
                }
            }
            cursor.dispose();
            cursor = null;
            userStories = new TL_stories.TL_peerStories();
            userStories.max_read_id = maxReadId;
            userStories.stories = storyItems;
            userStories.peer = MessagesController.getInstance(currentAccount).getPeer(dialogId);

        } catch (Exception e) {
            FileLog.e(e);
        } finally {
            if (cursor != null) {
                cursor.dispose();
            }
        }
        return userStories;
    }

    public void updateStoryItem(long dialogId, TL_stories.StoryItem storyItem) {
        if (dialogId == 0) {
            return;
        }
        storage.getStorageQueue().postRunnable(() -> {
            updateStoryItemInternal(dialogId, storyItem);
        });
    }

    private void updateStoryItemInternal(long dialogId, TL_stories.StoryItem storyItem) {
        if (dialogId == 0 || storyItem == null) {
            return;
        }
        if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
            FileLog.e("StoriesStorage: try write deleted story");
        }
        if (StoriesUtilities.isExpired(currentAccount, storyItem)) {
            FileLog.e("StoriesStorage: try write expired story");
        }
        SQLiteDatabase database = storage.getDatabase();
        SQLitePreparedStatement state;
        try {
            state = database.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            state.requery();

            state.bindLong(1, dialogId);
            state.bindLong(2, storyItem.id);

            NativeByteBuffer data = new NativeByteBuffer(storyItem.getObjectSize());
            storyItem.serializeToStream(data);
            state.bindByteBuffer(3, data);
            NativeByteBuffer nativeByteBuffer = StoryCustomParamsHelper.writeLocalParams(storyItem);
            if (nativeByteBuffer != null) {
                state.bindByteBuffer(4, nativeByteBuffer);
            } else {
                state.bindNull(4);
            }
            if (nativeByteBuffer != null) {
                nativeByteBuffer.reuse();
            }
            state.step();
            data.reuse();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    public void updateMaxReadId(long dialogId, int max_read_id) {
        if (dialogId > 0) {
            TLRPC.UserFull userFull = MessagesController.getInstance(currentAccount).getUserFull(dialogId);
            if (userFull != null && userFull.stories != null) {
                userFull.stories.max_read_id = max_read_id;
                storage.updateUserInfo(userFull, false);
            }
        } else {
            TLRPC.ChatFull chatFull = MessagesController.getInstance(currentAccount).getChatFull(-dialogId);
            if (chatFull != null && chatFull.stories != null) {
                chatFull.stories.max_read_id = max_read_id;
                storage.updateChatInfo(chatFull, false);
            }
        }
        storage.getStorageQueue().postRunnable(() -> {
            SQLiteDatabase database = storage.getDatabase();
            try {
                database.executeFast(String.format(Locale.US, "REPLACE INTO stories_counter VALUES(%d, 0, %d)", dialogId, max_read_id)).stepThis().dispose();
            } catch (Throwable e) {
                storage.checkSQLException(e);
            }
        });
    }

    public void processUpdate(TL_stories.TL_updateStory updateStory) {
        storage.getStorageQueue().postRunnable(() -> {
            SQLiteDatabase database = storage.getDatabase();
            SQLiteCursor cursor = null;
            try {
                long dialogId = DialogObject.getPeerDialogId(updateStory.peer);
                int count = 0;
                int storyId = updateStory.story.id;
                boolean storyExist = false;
                if (updateStory.story instanceof TL_stories.TL_storyItemDeleted) {
                    cursor = database.queryFinalized(String.format(Locale.US, "SELECT data, custom_params FROM stories WHERE dialog_id = %d AND story_id = %d", dialogId, storyId));
                    if (cursor.next()) {
                        NativeByteBuffer data = cursor.byteBufferValue(0);
                        NativeByteBuffer customData = cursor.byteBufferValue(1);
                        if (data != null) {
                            TL_stories.StoryItem storyItem = TL_stories.StoryItem.TLdeserialize(data, data.readInt32(true), true);
                            StoryCustomParamsHelper.readLocalParams(storyItem, customData);
                            data.reuse();
                        }
                        if (customData != null) {
                            customData.reuse();
                        }
                        storyExist = true;
                    }
                    cursor.dispose();
                    database.executeFast(String.format(Locale.US, "DELETE FROM stories WHERE dialog_id = %d AND story_id = %d", dialogId, storyId)).stepThis().dispose();
                    if (storyExist) {
                        count--;
                    }
                } else if (updateStory.story instanceof TL_stories.TL_storyItem) {
                    updateStoryItemInternal(dialogId, updateStory.story);
                    cursor = database.queryFinalized(String.format(Locale.US, "SELECT story_id FROM stories WHERE dialog_id = %d AND story_id = %d", dialogId, storyId));
                    if (cursor.next()) {
                        storyExist = true;
                    }
                    cursor.dispose();
                    if (!storyExist) {
                        count++;
                    }
                }
                cursor = database.queryFinalized("SELECT count, max_read FROM stories_counter WHERE dialog_id = " + dialogId);
                int totalCount = 0;
                if (cursor.next()) {
                    totalCount = cursor.intValue(1);
                }
                cursor.dispose();
                cursor = null;
                database.executeFast(String.format(Locale.US, "UPDATE stories_counter SET count = %d WHERE dialog_id = %d",
                        totalCount + count,
                        dialogId)
                ).stepThis().dispose();
            } catch (Throwable e) {
                storage.checkSQLException(e);
            }
        });
    }

    public void updateStories(TL_stories.PeerStories currentStories) {
        storage.getStorageQueue().postRunnable(() -> {
            for (int i = 0; i < currentStories.stories.size(); i++) {
                updateStoryItemInternal(DialogObject.getPeerDialogId(currentStories.peer), currentStories.stories.get(i));
            }
        });
    }

    public void deleteStory(long dialogId, int storyId) {
        storage.getStorageQueue().postRunnable(() -> {
            SQLiteDatabase database = storage.getDatabase();
            try {
                database.executeFast(String.format(Locale.US, "DELETE FROM stories WHERE dialog_id = %d AND story_id = %d", dialogId, storyId)).stepThis().dispose();
            } catch (Throwable e) {
                storage.checkSQLException(e);
            }
        });
    }

    public void deleteStories(long dialogId, ArrayList<Integer> storyIds) {
        storage.getStorageQueue().postRunnable(() -> {
            SQLiteDatabase database = storage.getDatabase();
            try {
                String ids = TextUtils.join(", ", storyIds);
                database.executeFast(String.format(Locale.US, "DELETE FROM stories WHERE dialog_id = %d AND story_id IN (%s)", dialogId, ids)).stepThis().dispose();
            } catch (Throwable e) {
                storage.checkSQLException(e);
            }
        });
    }

    //storage queue
    public void fillMessagesWithStories(m33 messagesWithUnknownStories, Runnable runnable, int classGuid, boolean updateDatabase, Timer timer) {
        LongSparseArray<ArrayList<MessageObject>> converted = new LongSparseArray<>();
        for (int i = 0; i < messagesWithUnknownStories.m(); i++) {
            long key = messagesWithUnknownStories.j(i);
            converted.put(key, (ArrayList<MessageObject>) messagesWithUnknownStories.f(key));
        }
        fillMessagesWithStories(converted, runnable, classGuid, updateDatabase, timer);
    }

    public void fillMessagesWithStories(LongSparseArray<ArrayList<MessageObject>> messagesWithUnknownStories, Runnable runnable, int classGuid, Timer timer) {
        fillMessagesWithStories(messagesWithUnknownStories, runnable, classGuid, true, timer);
    }
    public void fillMessagesWithStories(LongSparseArray<ArrayList<MessageObject>> messagesWithUnknownStories, Runnable runnable, int classGuid, boolean updateDatabase, Timer timer) {
        if (runnable == null) {
            return;
        }
        if (messagesWithUnknownStories == null) {
            runnable.run();
            return;
        }
        ArrayList<MessageObject> updatedMessages = new ArrayList<>();
        Timer.Task t1 = Timer.start(timer, "fillMessagesWithStories: applying stories for existing array");
        for (int i = 0; i < messagesWithUnknownStories.size(); i++) {
            long dialogId = messagesWithUnknownStories.keyAt(i);
            ArrayList<MessageObject> messageObjects = messagesWithUnknownStories.valueAt(i);
            for (int j = 0; j < messageObjects.size(); j++) {
                MessageObject messageObject = messageObjects.get(j);
                int storyId = getStoryId(messageObject);
                TL_stories.StoryItem storyItem = getStoryInternal(dialogId, storyId);
                if (storyItem != null && !(storyItem instanceof TL_stories.TL_storyItemSkipped)) {
                    applyStory(currentAccount, dialogId, messageObject, storyItem);

                    updatedMessages.add(messageObject);
                    messageObjects.remove(j);
                    j--;
                    if (messageObjects.isEmpty()) {
                        messagesWithUnknownStories.removeAt(i);
                        i--;
                    }
                }
            }
        }
        Timer.done(t1);

        if (updateDatabase) {
            updateMessagesWithStories(updatedMessages);
        }

        if (!messagesWithUnknownStories.isEmpty()) {
            int requestsCount[] = new int[]{messagesWithUnknownStories.size()};
            for (int i = 0; i < messagesWithUnknownStories.size(); i++) {
                long dialogId = messagesWithUnknownStories.keyAt(i);
                ArrayList<MessageObject> messageObjects = messagesWithUnknownStories.valueAt(i);
                TL_stories.TL_stories_getStoriesByID request = new TL_stories.TL_stories_getStoriesByID();
                request.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
                for (int j = 0; j < messageObjects.size(); j++) {
                    request.id.add(getStoryId(messageObjects.get(j)));
                }
                Timer.Task t2 = Timer.start(timer, "fillMessagesWithStories: getStoriesByID did=" + dialogId + " ids=" + TextUtils.join(",", request.id));
                int reqId = ConnectionsManager.getInstance(currentAccount).sendRequest(request, (response, error) -> {
                    Timer.done(t2);
                    if (response != null) {
                        TL_stories.TL_stories_stories stories = (TL_stories.TL_stories_stories) response;
                        for (int j = 0; j < messageObjects.size(); j++) {
                            MessageObject messageObject = messageObjects.get(j);
                            boolean found = false;
                            for (int k = 0; k < stories.stories.size(); k++) {
                                if (stories.stories.get(k).id == getStoryId(messageObject)) {
                                    applyStory(currentAccount, dialogId, messageObject, stories.stories.get(k));
                                    found = true;
                                    break;
                                }
                            }
                            if (!found) {
                                TL_stories.TL_storyItemDeleted storyItemDeleted = new TL_stories.TL_storyItemDeleted();
                                storyItemDeleted.id = getStoryId(messageObject);
                                applyStory(currentAccount, dialogId, messageObject, storyItemDeleted);
                            }
                            if (updateDatabase) {
                                storage.getStorageQueue().postRunnable(() -> {
                                    updateMessagesWithStories(messageObjects);
                                });
                            }
                        }
                    } else if (error != null) {
                        Timer.log(timer, "fillMessagesWithStories: getStoriesByID error " + error.code + " " + error.text);
                    }
                    requestsCount[0]--;
                    if (requestsCount[0] == 0) {
                        runnable.run();
                    }
                });
                if (classGuid != 0) {
                    ConnectionsManager.getInstance(currentAccount).bindRequestToGuid(reqId, classGuid);
                }
            }
        } else {
            runnable.run();
        }
    }

    public static void applyStory(int currentAccount, long dialogId, MessageObject messageObject, TL_stories.StoryItem storyItem) {
        if (messageObject.messageOwner.reply_to instanceof TLRPC.TL_messageReplyStoryHeader && messageObject.messageOwner.reply_to.story_id == storyItem.id) {
            messageObject.messageOwner.replyStory = checkExpiredStateLocal(currentAccount, dialogId, storyItem);
        }
        if (messageObject.type == MessageObject.TYPE_STORY || messageObject.type == MessageObject.TYPE_STORY_MENTION) {
            MessageMediaStoryFull mediaStoryFull = new MessageMediaStoryFull();
            mediaStoryFull.user_id = DialogObject.getPeerDialogId(messageObject.messageOwner.media.peer);
            mediaStoryFull.peer = messageObject.messageOwner.media.peer;
            mediaStoryFull.id = messageObject.messageOwner.media.id;
            mediaStoryFull.storyItem = checkExpiredStateLocal(currentAccount, dialogId, storyItem);
            mediaStoryFull.via_mention = messageObject.messageOwner.media.via_mention;
            messageObject.messageOwner.media = mediaStoryFull;
        }
        if (
            messageObject.messageOwner.media != null &&
            messageObject.messageOwner.media.webpage != null &&
            messageObject.messageOwner.media.webpage.attributes != null
        ) {
            for (int i = 0; i < messageObject.messageOwner.media.webpage.attributes.size(); ++i) {
                TLRPC.WebPageAttribute attr = messageObject.messageOwner.media.webpage.attributes.get(i);
                if (attr instanceof TLRPC.TL_webPageAttributeStory && ((TLRPC.TL_webPageAttributeStory) attr).id == storyItem.id) {
                    attr.flags |= 1;
                    ((TLRPC.TL_webPageAttributeStory) attr).storyItem = checkExpiredStateLocal(currentAccount, dialogId, storyItem);
                }
            }
        }
    }

    private static int getStoryId(MessageObject messageObject) {
        if (messageObject.type == MessageObject.TYPE_STORY || messageObject.type == MessageObject.TYPE_STORY_MENTION) {
            return messageObject.messageOwner.media.id;
        } else if (
            messageObject.messageOwner.media != null &&
            messageObject.messageOwner.media.webpage != null &&
            messageObject.messageOwner.media.webpage.attributes != null
        ) {
            for (int i = 0; i < messageObject.messageOwner.media.webpage.attributes.size(); ++i) {
                TLRPC.WebPageAttribute attr = messageObject.messageOwner.media.webpage.attributes.get(i);
                if (attr instanceof TLRPC.TL_webPageAttributeStory) {
                    return ((TLRPC.TL_webPageAttributeStory) attr).id;
                }
            }
        }
        return messageObject.messageOwner.reply_to.story_id;
    }

    public void updateMessagesWithStories(List<MessageObject> updatedMessages) {
        try {
            SQLiteDatabase database = storage.getDatabase();
            if (!updatedMessages.isEmpty()) {
                SQLitePreparedStatement state = database.executeFast("UPDATE messages_v2 SET replydata = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement topicState = database.executeFast("UPDATE messages_topics SET replydata = ? WHERE mid = ? AND uid = ?");

                SQLitePreparedStatement state2 = database.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                SQLitePreparedStatement topicState2 = database.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                for (int i = 0; i < updatedMessages.size(); i++) {
                    MessageObject messageObject = updatedMessages.get(i);
                    for (int k = 0; k < 2; k++) {
                        if (messageObject.messageOwner.replyStory != null) {
                            SQLitePreparedStatement localState = k == 0 ? state : topicState;
                            if (localState == null) {
                                continue;
                            }
                            NativeByteBuffer data = new NativeByteBuffer(messageObject.messageOwner.replyStory.getObjectSize());
                            messageObject.messageOwner.replyStory.serializeToStream(data);
                            localState.requery();
                            localState.bindByteBuffer(1, data);
                            localState.bindInteger(2, messageObject.getId());
                            localState.bindLong(3, messageObject.getDialogId());
                            localState.step();
                        } else {
                            SQLitePreparedStatement localState = k == 0 ? state2 : topicState2;
                            if (localState == null) {
                                continue;
                            }
                            NativeByteBuffer data = new NativeByteBuffer(messageObject.messageOwner.getObjectSize());
                            messageObject.messageOwner.serializeToStream(data);
                            localState.requery();
                            localState.bindByteBuffer(1, data);
                            localState.bindInteger(2, messageObject.getId());
                            localState.bindLong(3, messageObject.getDialogId());
                            localState.step();
                        }
                    }
                }

                state.dispose();
                topicState.dispose();
                state2.dispose();
                topicState2.dispose();
            }
        } catch (Throwable e) {
            storage.checkSQLException(e);
        }
    }

    public static TL_stories.StoryItem checkExpiredStateLocal(int currentAccount, long dialogId, TL_stories.StoryItem storyItem) {
        if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
            return storyItem;
        }
        int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
        boolean expired = false;
        if (storyItem.expire_date > 0) {
            expired = currentTime > storyItem.expire_date;
        } else {
            expired = currentTime - storyItem.date > EXPIRE_AFTER;
        }
        if (!storyItem.pinned && expired && dialogId != 0 && dialogId != UserConfig.getInstance(currentAccount).clientUserId) {
            TL_stories.TL_storyItemDeleted storyItemDeleted = new TL_stories.TL_storyItemDeleted();
            storyItemDeleted.id = storyItem.id;
            return storyItemDeleted;
        }
        return storyItem;
    }

    public void getMaxReadIds(Utilities.Callback<LongSparseIntArray> consumer) {
        storage.getStorageQueue().postRunnable(() -> {
            SQLiteDatabase database = storage.getDatabase();
            SQLiteCursor cursor = null;
            LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
            try {
                cursor = database.queryFinalized("SELECT dialog_id, max_read FROM stories_counter");
                while (cursor.next()) {
                    long dialogId = cursor.longValue(0);
                    int maxReadId = cursor.intValue(1);
                    longSparseIntArray.put(dialogId, maxReadId);
                }
            } catch (Exception e) {
                storage.checkSQLException(e);
            }
            AndroidUtilities.runOnUIThread(() -> {
                consumer.run(longSparseIntArray);
            });
        });
    }

    public void putPeerStories(TL_stories.PeerStories userStories) {
        storage.getStorageQueue().postRunnable(() -> {
            putStoriesInternal(DialogObject.getPeerDialogId(userStories.peer), userStories);
        });
    }

    public void deleteAllUserStories(long dialogId) {
        storage.getStorageQueue().postRunnable(() -> {
            SQLiteDatabase database = storage.getDatabase();
            try {
                database.executeFast(String.format(Locale.US, "DELETE FROM stories WHERE dialog_id = %d", dialogId)).stepThis().dispose();
            } catch (Throwable e) {
                storage.checkSQLException(e);
            }
        });
    }


        public void opex_lambda$fillMessagesWithStories$13(List<MessageObject> list) {
        try {
            SQLiteDatabase database = this.storage.getDatabase();
            if (list.isEmpty()) {
                return;
            }
            SQLitePreparedStatement executeFast = database.executeFast("UPDATE messages_v2 SET replydata = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast2 = database.executeFast("UPDATE messages_topics SET replydata = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast3 = database.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast4 = database.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
            for (int i = 0; i < list.size(); i++) {
                MessageObject messageObject = list.get(i);
                int i2 = 0;
                while (i2 < 2) {
                    if (messageObject.messageOwner.replyStory != null) {
                        SQLitePreparedStatement sQLitePreparedStatement = i2 == 0 ? executeFast : executeFast2;
                        if (sQLitePreparedStatement != null) {
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(messageObject.messageOwner.replyStory.getObjectSize());
                            messageObject.messageOwner.replyStory.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.bindInteger(2, messageObject.getId());
                            sQLitePreparedStatement.bindLong(3, messageObject.getDialogId());
                            sQLitePreparedStatement.step();
                        }
                    } else {
                        SQLitePreparedStatement sQLitePreparedStatement2 = i2 == 0 ? executeFast3 : executeFast4;
                        if (sQLitePreparedStatement2 != null) {
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(messageObject.messageOwner.getObjectSize());
                            messageObject.messageOwner.serializeToStream(nativeByteBuffer2);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer2);
                            sQLitePreparedStatement2.bindInteger(2, messageObject.getId());
                            sQLitePreparedStatement2.bindLong(3, messageObject.getDialogId());
                            sQLitePreparedStatement2.step();
                        }
                    }
                    i2++;
                }
            }
            executeFast.dispose();
            executeFast2.dispose();
            executeFast3.dispose();
            executeFast4.dispose();
        } catch (Throwable th) {
            this.storage.checkSQLException(th);
        }
    }


        public /* synthetic */ void opex_lambda$processUpdate$9(org.telegram.tgnet.tl.TL_stories.TL_updateStory r14) {
        /*
            r13 = this;
            java.lang.String r0 = "UPDATE stories_counter SET count = "
            java.lang.String r1 = "SELECT count, max_read FROM stories_counter WHERE dialog_id = "
            java.lang.String r2 = "SELECT story_id FROM stories WHERE dialog_id = "
            java.lang.String r3 = "DELETE FROM stories WHERE dialog_id = "
            java.lang.String r4 = "SELECT data, custom_params FROM stories WHERE dialog_id = "
            org.telegram.messenger.MessagesStorage r5 = r13.storage
            org.telegram.SQLite.SQLiteDatabase r5 = r5.getDatabase()
            org.telegram.tgnet.TLRPC$Peer r6 = r14.peer     // Catch: java.lang.Throwable -> Lf5
            long r6 = org.telegram.messenger.DialogObject.getPeerDialogId(r6)     // Catch: java.lang.Throwable -> Lf5
            org.telegram.tgnet.tl.TL_stories$StoryItem r14 = r14.story     // Catch: java.lang.Throwable -> Lf5
            int r8 = r14.id     // Catch: java.lang.Throwable -> Lf5
            boolean r9 = r14 instanceof org.telegram.tgnet.tl.TL_stories.TL_storyItemDeleted     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r10 = " AND story_id = "
            r11 = 1
            r12 = 0
            if (r9 == 0) goto L86
            java.util.Locale r14 = java.util.Locale.US     // Catch: java.lang.Throwable -> Lf5
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf5
            r14.<init>(r4)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r6)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r10)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r8)     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r14 = r14.toString()     // Catch: java.lang.Throwable -> Lf5
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch: java.lang.Throwable -> Lf5
            org.telegram.SQLite.SQLiteCursor r14 = r5.queryFinalized(r14, r2)     // Catch: java.lang.Throwable -> Lf5
            boolean r2 = r14.next()     // Catch: java.lang.Throwable -> Lf5
            if (r2 == 0) goto L61
            org.telegram.tgnet.NativeByteBuffer r2 = r14.byteBufferValue(r12)     // Catch: java.lang.Throwable -> Lf5
            org.telegram.tgnet.NativeByteBuffer r4 = r14.byteBufferValue(r11)     // Catch: java.lang.Throwable -> Lf5
            if (r2 == 0) goto L5a
            int r9 = r2.readInt32(r11)     // Catch: java.lang.Throwable -> Lf5
            org.telegram.tgnet.tl.TL_stories$StoryItem r9 = org.telegram.tgnet.tl.TL_stories.StoryItem.TLdeserialize(r2, r9, r11)     // Catch: java.lang.Throwable -> Lf5
            org.telegram.ui.Stories.StoryCustomParamsHelper.readLocalParams(r9, r4)     // Catch: java.lang.Throwable -> Lf5
            r2.reuse()     // Catch: java.lang.Throwable -> Lf5
        L5a:
            if (r4 == 0) goto L5f
            r4.reuse()     // Catch: java.lang.Throwable -> Lf5
        L5f:
            r2 = r11
            goto L62
        L61:
            r2 = r12
        L62:
            r14.dispose()     // Catch: java.lang.Throwable -> Lf5
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf5
            r14.<init>(r3)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r6)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r10)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r8)     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r14 = r14.toString()     // Catch: java.lang.Throwable -> Lf5
            org.telegram.SQLite.SQLitePreparedStatement r14 = r5.executeFast(r14)     // Catch: java.lang.Throwable -> Lf5
            org.telegram.SQLite.SQLitePreparedStatement r14 = r14.stepThis()     // Catch: java.lang.Throwable -> Lf5
            r14.dispose()     // Catch: java.lang.Throwable -> Lf5
            if (r2 == 0) goto Lb2
            r14 = -1
            goto Lb3
        L86:
            boolean r3 = r14 instanceof org.telegram.tgnet.tl.TL_stories.TL_storyItem     // Catch: java.lang.Throwable -> Lf5
            if (r3 == 0) goto Lb2
            r13.lambda$updateStoryItem$7(r6, r14)     // Catch: java.lang.Throwable -> Lf5
            java.util.Locale r14 = java.util.Locale.US     // Catch: java.lang.Throwable -> Lf5
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf5
            r14.<init>(r2)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r6)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r10)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r8)     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r14 = r14.toString()     // Catch: java.lang.Throwable -> Lf5
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch: java.lang.Throwable -> Lf5
            org.telegram.SQLite.SQLiteCursor r14 = r5.queryFinalized(r14, r2)     // Catch: java.lang.Throwable -> Lf5
            boolean r2 = r14.next()     // Catch: java.lang.Throwable -> Lf5
            r14.dispose()     // Catch: java.lang.Throwable -> Lf5
            if (r2 != 0) goto Lb2
            r14 = r11
            goto Lb3
        Lb2:
            r14 = r12
        Lb3:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf5
            r2.<init>(r1)     // Catch: java.lang.Throwable -> Lf5
            r2.append(r6)     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> Lf5
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch: java.lang.Throwable -> Lf5
            org.telegram.SQLite.SQLiteCursor r1 = r5.queryFinalized(r1, r2)     // Catch: java.lang.Throwable -> Lf5
            boolean r2 = r1.next()     // Catch: java.lang.Throwable -> Lf5
            if (r2 == 0) goto Lcf
            int r12 = r1.intValue(r11)     // Catch: java.lang.Throwable -> Lf5
        Lcf:
            r1.dispose()     // Catch: java.lang.Throwable -> Lf5
            java.util.Locale r1 = java.util.Locale.US     // Catch: java.lang.Throwable -> Lf5
            int r12 = r12 + r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf5
            r14.<init>(r0)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r12)     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r0 = " WHERE dialog_id = "
            r14.append(r0)     // Catch: java.lang.Throwable -> Lf5
            r14.append(r6)     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r14 = r14.toString()     // Catch: java.lang.Throwable -> Lf5
            org.telegram.SQLite.SQLitePreparedStatement r14 = r5.executeFast(r14)     // Catch: java.lang.Throwable -> Lf5
            org.telegram.SQLite.SQLitePreparedStatement r14 = r14.stepThis()     // Catch: java.lang.Throwable -> Lf5
            r14.dispose()     // Catch: java.lang.Throwable -> Lf5
            return
        Lf5:
            r14 = move-exception
            org.telegram.messenger.MessagesStorage r13 = r13.storage
            r13.checkSQLException(r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Stories.StoriesStorage.lambda$processUpdate$9(org.telegram.tgnet.tl.TL_stories$TL_updateStory):void");
    }


public static void q(org.telegram.ui.Stories.StoriesStorage p0, java.util.ArrayList p1, boolean p2, boolean p3, java.lang.Runnable p4) {
        p0.opex_lambda$saveAllStories$4(p1, p2, p3, p4);
    }


    public /* synthetic */ void opex_lambda$saveAllStories$4(ArrayList arrayList, boolean z, boolean z2, Runnable runnable) {
        SQLiteDatabase database = this.storage.getDatabase();
        for (int i = 0; i < arrayList.size(); i++) {
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList.get(i);
            fillSkippedStories(DialogObject.getPeerDialogId(peerStories.peer), peerStories);
        }
        if (!z) {
            try {
                SQLiteCursor queryFinalized = database.queryFinalized("SELECT DISTINCT dialog_id FROM stories", new Object[0]);
                ArrayList arrayList2 = new ArrayList();
                while (queryFinalized.next()) {
                    long longValue = queryFinalized.longValue(0);
                    int i2 = this.currentAccount;
                    if (longValue > 0) {
                        TLRPC.User user = MessagesController.getInstance(i2).getUser(Long.valueOf(longValue));
                        if (user == null) {
                            user = MessagesStorage.getInstance(this.currentAccount).getUser(longValue);
                        }
                        if (user == null || (user.stories_hidden == z2 && !arrayList2.contains(Long.valueOf(longValue)))) {
                            arrayList2.add(Long.valueOf(longValue));
                        }
                    } else {
                        MessagesController messagesController = MessagesController.getInstance(i2);
                        long j = -longValue;
                        TLRPC.Chat chat = messagesController.getChat(Long.valueOf(j));
                        if (chat == null) {
                            chat = MessagesStorage.getInstance(this.currentAccount).getChat(j);
                        }
                        if (chat == null || (chat.stories_hidden == z2 && !arrayList2.contains(Long.valueOf(longValue)))) {
                            arrayList2.add(Long.valueOf(longValue));
                        }
                    }
                }
                if (BuildVars.LOGS_ENABLED) {
                    FileLog.d("StoriesStorage delete dialogs " + TextUtils.join(",", arrayList2));
                }
                Locale locale = Locale.US;
                database.executeFast("DELETE FROM stories WHERE dialog_id IN(" + TextUtils.join(",", arrayList2) + ")").stepThis().dispose();
            } catch (Throwable th) {
                this.storage.checkSQLException(th);
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) arrayList.get(i3);
            putStoriesInternal(DialogObject.getPeerDialogId(peerStories2.peer), peerStories2);
        }
        if (runnable != null) {
            AndroidUtilities.runOnUIThread(runnable);
        }
    }


public static void h(org.telegram.ui.Stories.StoriesStorage p0, long p1, org.telegram.tgnet.tl.TL_stories.StoryItem p2) {
        p0.opex_lambda$updateStoryItem$7(p1, p2);
    }


public static void n(org.telegram.ui.Stories.StoriesStorage p0, java.util.ArrayList p1, long p2) {
        p0.opex_lambda$deleteStories$12(p1, p2);
    }


    public /* synthetic */ void opex_lambda$deleteStories$12(ArrayList arrayList, long j) {
        SQLiteDatabase database = this.storage.getDatabase();
        try {
            String join = TextUtils.join(", ", arrayList);
            Locale locale = Locale.US;
            database.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id IN (" + join + ")").stepThis().dispose();
        } catch (Throwable th) {
            this.storage.checkSQLException(th);
        }
    }


public void opex_lambda$updateStoryItem$7(long p0, org.telegram.tgnet.tl.TL_stories.StoryItem p1) {
        this.updateStoryItemInternal(p0, p1);
    }


public static void i(org.telegram.ui.Stories.StoriesStorage p0, long p1) {
        p0.opex_lambda$deleteAllUserStories$18(p1);
    }


    public /* synthetic */ void opex_lambda$deleteAllUserStories$18(long j) {
        SQLiteDatabase database = this.storage.getDatabase();
        try {
            Locale locale = Locale.US;
            database.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
        } catch (Throwable th) {
            this.storage.checkSQLException(th);
        }
    }


public static void c(org.telegram.messenger.Utilities.Callback p0) {
        p0.run(null);
    }
}
