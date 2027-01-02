package org.telegram.ui.Business;

import android.text.TextUtils;

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;

import java.util.ArrayList;
import org.telegram.ui.Opexgram.a4;
import org.telegram.ui.Opexgram.d7;
import org.telegram.ui.Opexgram.l;
import org.telegram.ui.Opexgram.o;
import org.telegram.ui.Opexgram.wd;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Opexgram.j20;

public class BusinessLinksController {

    private static volatile BusinessLinksController[] Instance = new BusinessLinksController[UserConfig.MAX_ACCOUNT_COUNT];
    private static final Object[] lockObjects = new Object[UserConfig.MAX_ACCOUNT_COUNT];

    static {
        for (int i = 0; i < UserConfig.MAX_ACCOUNT_COUNT; i++) {
            lockObjects[i] = new Object();
        }
    }

    public static BusinessLinksController getInstance(int num) {
        BusinessLinksController localInstance = Instance[num];
        if (localInstance == null) {
            synchronized (lockObjects[num]) {
                localInstance = Instance[num];
                if (localInstance == null) {
                    Instance[num] = localInstance = new BusinessLinksController(num);
                }
            }
        }
        return localInstance;
    }

    public final int currentAccount;

    public final ArrayList<TL_account.TL_businessChatLink> links = new ArrayList<>();

    private boolean loading = false;
    private boolean loaded = false;

    private BusinessLinksController(int currentAccount) {
        this.currentAccount = currentAccount;
    }

    public static String stripHttps(String link) {
        if (link.startsWith("https://")) {
            return link.substring(8);
        }
        return link;
    }

    public boolean canAddNew() {
        return links.size() < MessagesController.getInstance(currentAccount).config.businessChatLinksLimit.get();
    }

    public void load(boolean forceReload) {
        if (!loaded) {
            load(true, forceReload);
        } else if (forceReload) {
            load(false, true);
        }
    }

    private void load(boolean fromCache, boolean forceReload) {
        if (loading || loaded && (!forceReload || fromCache)) {
            return;
        }

        loading = true;

        if (fromCache) {
            MessagesStorage storage = MessagesStorage.getInstance(currentAccount);
            storage.getStorageQueue().postRunnable(() -> {
                final ArrayList<TL_account.TL_businessChatLink> result = new ArrayList<>();
                final ArrayList<TLRPC.User> users = new ArrayList<>();
                final ArrayList<TLRPC.Chat> chats = new ArrayList<>();

                SQLiteCursor cursor = null;
                try {
                    SQLiteDatabase db = storage.getDatabase();
                    cursor = db.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC");
                    while (cursor.next()) {
                        NativeByteBuffer data = cursor.byteBufferValue(0);
                        TL_account.TL_businessChatLink link = TL_account.TL_businessChatLink.TLdeserialize(data, data.readInt32(false), false);
                        result.add(link);
                    }
                    cursor.dispose();

                    final ArrayList<Long> usersToLoad = new ArrayList<>();
                    final ArrayList<Long> chatsToLoad = new ArrayList<>();
                    for (int i = 0; i < result.size(); ++i) {
                        TL_account.TL_businessChatLink link = result.get(i);
                        if (!link.entities.isEmpty()) {
                            for (int a = 0; a < link.entities.size(); a++) {
                                TLRPC.MessageEntity entity = link.entities.get(a);
                                if (entity instanceof TLRPC.TL_messageEntityMentionName) {
                                    usersToLoad.add(((TLRPC.TL_messageEntityMentionName) entity).user_id);
                                } else if (entity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                    usersToLoad.add(((TLRPC.TL_inputMessageEntityMentionName) entity).user_id.user_id);
                                }
                            }
                        }
                    }
                    if (!usersToLoad.isEmpty()) {
                        storage.getUsersInternal(usersToLoad, users);
                    }
                    if (!chatsToLoad.isEmpty()) {
                        storage.getChatsInternal(TextUtils.join(",", chatsToLoad), chats);
                    }
                } catch (Exception e) {
                    FileLog.e(e);
                } finally {
                    if (cursor != null) {
                        cursor.dispose();
                    }
                }

                AndroidUtilities.runOnUIThread(() -> {
                    links.clear();
                    links.addAll(result);
                    MessagesController.getInstance(currentAccount).putUsers(users, true);
                    MessagesController.getInstance(currentAccount).putChats(chats, true);

                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.quickRepliesUpdated);
                    loading = false;
                    load(false, forceReload);
                });
            });
        } else {
            TL_account.getBusinessChatLinks req = new TL_account.getBusinessChatLinks();
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                if (res instanceof TL_account.businessChatLinks) {
                    TL_account.businessChatLinks businessChatLinks = (TL_account.businessChatLinks) res;

                    links.clear();
                    links.addAll(businessChatLinks.links);

                    MessagesController.getInstance(currentAccount).putUsers(businessChatLinks.users, false);
                    MessagesController.getInstance(currentAccount).putChats(businessChatLinks.chats, false);
                    MessagesStorage.getInstance(currentAccount).putUsersAndChats(businessChatLinks.users, businessChatLinks.chats, true, true);

                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.businessLinksUpdated);

                    saveToCache();
                } else {
                    FileLog.e(new RuntimeException("Unexpected response from server!"));
                }

                loading = false;
                loaded = true;
            }));
        }
    }

    public void createEmptyLink() {
        TL_account.createBusinessChatLink req = new TL_account.createBusinessChatLink();
        req.link = new TL_account.TL_inputBusinessChatLink();
        req.link.message = "";

        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            if (res instanceof TL_account.TL_businessChatLink) {
                TL_account.TL_businessChatLink businessChatLink = (TL_account.TL_businessChatLink) res;
                links.add(businessChatLink);

                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.businessLinksUpdated);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.businessLinkCreated, businessChatLink);

                saveToCache();
            }
        }));
    }

    public static void l(BusinessLinksController owner, int index, TL_account.TL_businessChatLink link) {
        owner.links.add(index, link);
        NotificationCenter.getInstance(owner.currentAccount).postNotificationName(NotificationCenter.businessLinksUpdated);
    }


    public void deleteLinkUndoable(BaseFragment fragment, String slug) {
        TL_account.TL_businessChatLink link = findLink(slug);
        if (link != null) {
            int index = links.indexOf(link);
            links.remove(link);
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.businessLinksUpdated);

            BulletinFactory.of(fragment).createUndoBulletin(LocaleController.getString(R.string.BusinessLinkDeleted), true,
                    () -> l(this, index, link),
                    () -> {
                        TL_account.deleteBusinessChatLink req = new TL_account.deleteBusinessChatLink();
                        req.slug = slug;

                        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                            if (res instanceof TLRPC.TL_boolTrue) {
                                if (links.contains(link)) {
                                    links.remove(link);
                                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.businessLinksUpdated);
                                }
                                saveToCache();
                            } else {
                                FileLog.e(new RuntimeException("Unexpected response from server!"));
                            }
                        }));
                    }).show();
        }
    }

    public void editLinkMessage(String slug, String message, ArrayList<TLRPC.MessageEntity> entities, Runnable onDone) {
        TL_account.TL_businessChatLink link = findLink(slug);
        if (link == null) {
            return;
        }

        TL_account.TL_inputBusinessChatLink inputLink = new TL_account.TL_inputBusinessChatLink();
        inputLink.message = message;
        inputLink.entities = entities;
        inputLink.title = link.title;

        editLink(link, inputLink, onDone);
    }

    public void editLinkTitle(String slug, String title) {
        TL_account.TL_businessChatLink link = findLink(slug);
        if (link == null) {
            return;
        }

        TL_account.TL_inputBusinessChatLink inputLink = new TL_account.TL_inputBusinessChatLink();
        inputLink.message = link.message;
        inputLink.entities = link.entities;
        inputLink.title = title;

        editLink(link, inputLink, null);
    }

    private void saveToCache() {
        ArrayList<TL_account.TL_businessChatLink> linksCopy = new ArrayList<>(links);

        MessagesStorage storage = MessagesStorage.getInstance(currentAccount);
        storage.getStorageQueue().postRunnable(() -> {
            SQLitePreparedStatement state = null;
            try {
                SQLiteDatabase db = storage.getDatabase();
                db.executeFast("DELETE FROM business_links").stepThis().dispose();
                state = db.executeFast("REPLACE INTO business_links VALUES(?, ?)");
                for (int i = 0; i < linksCopy.size(); i++) {
                    TL_account.TL_businessChatLink link = linksCopy.get(i);
                    NativeByteBuffer data = new NativeByteBuffer(link.getObjectSize());
                    link.serializeToStream(data);
                    state.requery();
                    state.bindByteBuffer(1, data);
                    state.bindInteger(2, i);
                    state.step();
                }
            } catch (Exception e) {
                FileLog.e(e);
            } finally {
                if (state != null) {
                    state.dispose();
                }
            }
        });
    }

    private void editLink(TL_account.TL_businessChatLink link, TL_account.TL_inputBusinessChatLink inputLink, Runnable onDone) {
        TL_account.editBusinessChatLink req = new TL_account.editBusinessChatLink();
        req.slug = link.link;

        if (!inputLink.entities.isEmpty()) {
            inputLink.flags |= 1;
        }
        if (!TextUtils.isEmpty(inputLink.title)) {
            inputLink.flags |= 2;
        }
        req.link = inputLink;

        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            if (res instanceof TL_account.TL_businessChatLink) {
                TL_account.TL_businessChatLink updatedLink = (TL_account.TL_businessChatLink) res;
                int index = links.indexOf(link);
                if (index != -1) {
                    links.set(index, updatedLink);
                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.businessLinksUpdated);

                    if (onDone != null) {
                        onDone.run();
                    }

                    saveToCache();
                }
            }
        }));
    }

    public TL_account.TL_businessChatLink findLink(String slug) {
        for (int i = 0; i < links.size(); i++) {
            TL_account.TL_businessChatLink chatLink = links.get(i);
            if (TextUtils.equals(chatLink.link, slug) ||
                    TextUtils.equals(chatLink.link, "https://" + slug) ||
                    TextUtils.equals(chatLink.link, "https://t.me/m/" + slug) ||
                    TextUtils.equals(chatLink.link, "tg://message?slug=" + slug)) {
                return chatLink;
            }
        }

        return null;
    }


public static void f(org.telegram.ui.Business.BusinessLinksController p0, org.telegram.tgnet.tl.TL_account.TL_businessChatLink p1, org.telegram.tgnet.TLObject p2, org.telegram.tgnet.TLRPC.TL_error p3) {
        p0.opex_lambda$deleteLinkUndoable$8(p1, p2, p3);
    }


    public /* synthetic */ void opex_lambda$deleteLinkUndoable$8(TL_account.TL_businessChatLink tL_businessChatLink, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new o(this, tLObject, tL_businessChatLink, (byte) 21));
    }


        public /* synthetic */ void opex_lambda$deleteLinkUndoable$9(String str, TL_account.TL_businessChatLink tL_businessChatLink) {
        TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
        deletebusinesschatlink.slug = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deletebusinesschatlink, new wd(this, tL_businessChatLink, (byte) 6));
    }


        public /* synthetic */ void opex_lambda$deleteLinkUndoable$7(TLObject tLObject, TL_account.TL_businessChatLink tL_businessChatLink) {
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            FileLog.e(new RuntimeException("Unexpected response from server!"));
            return;
        }
        if (this.links.contains(tL_businessChatLink)) {
            this.links.remove(tL_businessChatLink);
            NotificationCenter.getInstance(this.currentAccount).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.businessLinksUpdated, new Object[0]);
        }
        saveToCache();
    }


    public /* synthetic */ void opex_lambda$editLink$12(TL_account.TL_businessChatLink tL_businessChatLink, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new l((Object) this, (Object) tLObject, (Object) tL_businessChatLink, (Object) runnable, (byte) 7));
    }


public static void m(org.telegram.ui.Business.BusinessLinksController p0, org.telegram.tgnet.TLObject p1, org.telegram.tgnet.tl.TL_account.TL_businessChatLink p2, java.lang.Runnable p3) {
        p0.opex_lambda$editLink$11(p1, p2, p3);
    }


    public /* synthetic */ void opex_lambda$editLink$11(TLObject tLObject, TL_account.TL_businessChatLink tL_businessChatLink, Runnable runnable) {
        if (tLObject instanceof TL_account.TL_businessChatLink) {
            TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject;
            int indexOf = this.links.indexOf(tL_businessChatLink);
            if (indexOf != -1) {
                this.links.set(indexOf, tL_businessChatLink2);
                NotificationCenter.getInstance(this.currentAccount).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.businessLinksUpdated, new Object[0]);
                if (runnable != null) {
                    runnable.run();
                }
                saveToCache();
            }
        }
    }


public static void b(org.telegram.ui.Business.BusinessLinksController p0, org.telegram.messenger.MessagesStorage p1, boolean p2) {
        p0.opex_lambda$load$1(p1, p2);
    }


    public /* synthetic */ void opex_lambda$load$1(org.telegram.messenger.MessagesStorage r13, boolean r14) {
        /*
            r12 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r1 = 0
            org.telegram.SQLite.SQLiteDatabase r0 = r13.getDatabase()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            java.lang.String r5 = "SELECT data FROM business_links ORDER BY order_value ASC"
            r6 = 0
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            org.telegram.SQLite.SQLiteCursor r1 = r0.queryFinalized(r5, r7)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
        L1d:
            boolean r0 = r1.next()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            if (r0 == 0) goto L33
            org.telegram.tgnet.NativeByteBuffer r0 = r1.byteBufferValue(r6)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            int r5 = r0.readInt32(r6)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            org.telegram.tgnet.tl.TL_account$TL_businessChatLink r0 = org.telegram.tgnet.tl.TL_account.TL_businessChatLink.TLdeserialize(r0, r5, r6)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            r2.add(r0)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            goto L1d
        L33:
            r1.dispose()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            r0.<init>()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            r5.<init>()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            r7 = r6
        L41:
            int r8 = r2.size()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            if (r7 >= r8) goto L8d
            java.lang.Object r8 = r2.get(r7)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            org.telegram.tgnet.tl.TL_account$TL_businessChatLink r8 = (org.telegram.tgnet.tl.TL_account.TL_businessChatLink) r8     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            java.util.ArrayList<org.telegram.tgnet.TLRPC$MessageEntity> r9 = r8.entities     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            boolean r9 = r9.isEmpty()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            if (r9 != 0) goto L8a
            r9 = r6
        L56:
            java.util.ArrayList<org.telegram.tgnet.TLRPC$MessageEntity> r10 = r8.entities     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            int r10 = r10.size()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            if (r9 >= r10) goto L8a
            java.util.ArrayList<org.telegram.tgnet.TLRPC$MessageEntity> r10 = r8.entities     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            java.lang.Object r10 = r10.get(r9)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            org.telegram.tgnet.TLRPC$MessageEntity r10 = (org.telegram.tgnet.TLRPC.MessageEntity) r10     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            boolean r11 = r10 instanceof org.telegram.tgnet.TLRPC.TL_messageEntityMentionName     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            if (r11 == 0) goto L76
            org.telegram.tgnet.TLRPC$TL_messageEntityMentionName r10 = (org.telegram.tgnet.TLRPC.TL_messageEntityMentionName) r10     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            long r10 = r10.user_id     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            r0.add(r10)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            goto L87
        L76:
            boolean r11 = r10 instanceof org.telegram.tgnet.TLRPC.TL_inputMessageEntityMentionName     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            if (r11 == 0) goto L87
            org.telegram.tgnet.TLRPC$TL_inputMessageEntityMentionName r10 = (org.telegram.tgnet.TLRPC.TL_inputMessageEntityMentionName) r10     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            org.telegram.tgnet.TLRPC$InputUser r10 = r10.user_id     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            long r10 = r10.user_id     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            r0.add(r10)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
        L87:
            int r9 = r9 + 1
            goto L56
        L8a:
            int r7 = r7 + 1
            goto L41
        L8d:
            boolean r6 = r0.isEmpty()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            if (r6 != 0) goto L96
            r13.getUsersInternal(r0, r3)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
        L96:
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            if (r0 != 0) goto Lad
            java.lang.String r0 = ","
            java.lang.String r0 = android.text.TextUtils.join(r0, r5)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            r13.getChatsInternal(r0, r4)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbc
            goto Lad
        La6:
            r0 = move-exception
            r13 = r0
            org.telegram.messenger.FileLog.e(r13)     // Catch: java.lang.Throwable -> Lbc
            if (r1 == 0) goto Lb0
        Lad:
            r1.dispose()
        Lb0:
            my r0 = new my
            r6 = 1
            r1 = r12
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            org.telegram.messenger.AndroidUtilities.runOnUIThread(r0)
            return
        Lbc:
            r0 = move-exception
            r12 = r0
            if (r1 == 0) goto Lc3
            r1.dispose()
        Lc3:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Business.BusinessLinksController.lambda$load$1(org.telegram.messenger.MessagesStorage, boolean):void");
    }


public static void j(org.telegram.ui.Business.BusinessLinksController p0, java.util.ArrayList p1, java.util.ArrayList p2, java.util.ArrayList p3, boolean p4) {
        p0.opex_lambda$load$0(p1, p2, p3, p4);
    }


    public /* synthetic */ void opex_lambda$load$0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z) {
        this.links.clear();
        this.links.addAll(arrayList);
        MessagesController.getInstance(this.currentAccount).putUsers(arrayList2, true);
        MessagesController.getInstance(this.currentAccount).putChats(arrayList3, true);
        NotificationCenter.getInstance(this.currentAccount).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.quickRepliesUpdated, new Object[0]);
        this.loading = false;
        load(false, z);
    }
}
