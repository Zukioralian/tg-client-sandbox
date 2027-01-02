package org.telegram.messenger;

import android.os.Looper;
import android.util.LongSparseArray;

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.ui.Storage.CacheModel;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.ui.Opexgram.mn1;
import org.telegram.ui.Opexgram.nu1;
import org.telegram.ui.Opexgram.rq5;
import org.telegram.ui.Opexgram.ui1;
import org.telegram.ui.Opexgram.uk1;
import org.telegram.ui.Opexgram.xu0;
import org.telegram.ui.Opexgram.yz4;
import org.telegram.messenger.CacheByChatsController;

public class FilePathDatabase {
    public static void h(FilePathDatabase owner, File file, FilePathDatabase.FileMeta fileMeta) {
        owner.ensureDatabaseCreated();
        SQLitePreparedStatement state = null;
        try {
            state = owner.database.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
            state.requery();
            state.bindString(1, owner.shield(file.getPath()));
            state.bindLong(2, fileMeta.dialogId);
            state.bindInteger(3, fileMeta.messageId);
            state.bindInteger(4, fileMeta.messageType);
            state.step();
        } catch (Exception e) {
            FileLog.e(e);
        } finally {
            if (state != null) {
                state.dispose();
            }
        }
    }

    public final static int FLAG_LOCALLY_CREATED = 1; //file is locally created, skip file size check in FileLoader

    private DispatchQueue2 dispatchQueue;
    private final int currentAccount;

    private SQLiteDatabase database;
    private File cacheFile;
    private File shmCacheFile;

    private final String NULL_PATH = "~null~";
    private final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();

    private final static int LAST_DB_VERSION = 7;

    private final static String DATABASE_NAME = "file_to_path";
    private final static String DATABASE_BACKUP_NAME = "file_to_path_backup";

    public final static int MESSAGE_TYPE_VIDEO_MESSAGE = 0;

    private final FileMeta metaTmp = new FileMeta();
    boolean databaseCreated;

    private static final class DirCacheEntry {
        final long lastModified;
        final HashSet<String> entries;

        DirCacheEntry(long lastModified, HashSet<String> entries) {
            this.lastModified = lastModified;
            this.entries = entries;
        }
    }

    private static final HashSet<String> EMPTY_DIR = new HashSet<>(0);
    private static final ConcurrentHashMap<String, DirCacheEntry> dirListingCache = new ConcurrentHashMap<>();
    private static final ThreadLocal<HashSet<String>> batchValidatedDirs = new ThreadLocal<>();

    public static void invalidateDirCache(String filePath) {
        if (filePath != null) {
            File parent = new File(filePath).getParentFile();
            if (parent != null) {
                dirListingCache.remove(parent.getAbsolutePath());
            }
        }
    }

    public static boolean fileExists(File file) {
        if (file == null) {
            return false;
        }
        HashSet<String> validated = batchValidatedDirs.get();
        if (validated != null) {
            File parent = file.getParentFile();
            if (parent != null) {
                String parentPath = parent.getAbsolutePath();
                DirCacheEntry cached = dirListingCache.get(parentPath);
                if (!validated.contains(parentPath)) {
                    validated.add(parentPath);
                    long lastModified = parent.lastModified();
                    if (cached == null || lastModified == 0 || cached.lastModified != lastModified) {
                        String[] list = parent.list();
                        if (list != null) {
                            HashSet<String> entries = new HashSet<>(Math.max(16, (int) (list.length / 0.75f) + 1));
                            Collections.addAll(entries, list);
                            if (dirListingCache.size() > 32) {
                                dirListingCache.clear();
                            }
                            cached = new DirCacheEntry(lastModified, entries);
                            dirListingCache.put(parentPath, cached);
                        } else if (lastModified == 0 && !parent.exists()) {
                            cached = new DirCacheEntry(0, EMPTY_DIR);
                            dirListingCache.put(parentPath, cached);
                        } else {
                            dirListingCache.remove(parentPath);
                            cached = null;
                        }
                    }
                }
                if (cached != null && !cached.entries.contains(file.getName())) {
                    return false;
                }
            }
        }
        return file.exists();
    }

    public FilePathDatabase(int currentAccount) {
        this.currentAccount = currentAccount;
    }

    public void createDatabase(int tryCount, boolean fromBackup) {
        File filesDir = ApplicationLoader.getFilesDirFixed();
        if (currentAccount != 0) {
            filesDir = new File(filesDir, "account" + currentAccount + "/");
            filesDir.mkdirs();
        }
        cacheFile = new File(filesDir, DATABASE_NAME + ".db");
        shmCacheFile = new File(filesDir, DATABASE_NAME + ".db-shm");

        boolean createTable = false;

        if (!cacheFile.exists()) {
            createTable = true;
        }
        try {
            database = new SQLiteDatabase(cacheFile.getPath());
            database.executeFast("PRAGMA secure_delete = ON").stepThis().dispose();
            database.executeFast("PRAGMA temp_store = MEMORY").stepThis().dispose();

            if (createTable) {
                database.executeFast("CREATE TABLE paths(document_id INTEGER, dc_id INTEGER, type INTEGER, path TEXT, flags INTEGER, PRIMARY KEY(document_id, dc_id, type));").stepThis().dispose();
                database.executeFast("CREATE INDEX IF NOT EXISTS path_in_paths ON paths(path);").stepThis().dispose();

                database.executeFast("CREATE TABLE paths_by_dialog_id(path TEXT PRIMARY KEY, dialog_id INTEGER, message_id INTEGER, message_type INTEGER);").stepThis().dispose();

                database.executeFast("PRAGMA user_version = " + LAST_DB_VERSION).stepThis().dispose();
            } else {
                int version = database.executeInt("PRAGMA user_version");
                if (BuildVars.LOGS_ENABLED) {
                    FileLog.d("current files db version = " + version);
                }
                if (version == 0) {
                    throw new Exception("malformed");
                }
                migrateDatabase(version);
                //migration
            }
            if (!fromBackup) {
                createBackup();
            }
            FileLog.d("files db created from_backup= " + fromBackup);
        } catch (Exception e) {
            if (tryCount < 4) {
                if (!fromBackup && restoreBackup()) {
                    createDatabase(tryCount + 1, true);
                    return;
                } else {
                    cacheFile.delete();
                    shmCacheFile.delete();
                    createDatabase(tryCount + 1, false);
                }
            }
            if (BuildVars.DEBUG_VERSION) {
                FileLog.e(e);
            }
        }
    }

    private void migrateDatabase(int version) throws SQLiteException {
        if (version == 1) {
            database.executeFast("CREATE INDEX IF NOT EXISTS path_in_paths ON paths(path);").stepThis().dispose();
            database.executeFast("PRAGMA user_version = " + 2).stepThis().dispose();
            version = 2;
        }
        if (version == 2) {
            database.executeFast("CREATE TABLE paths_by_dialog_id(path TEXT PRIMARY KEY, dialog_id INTEGER);").stepThis().dispose();
            database.executeFast("PRAGMA user_version = " + 3).stepThis().dispose();
            version = 3;
        }
        if (version == 3) {
            database.executeFast("ALTER TABLE paths_by_dialog_id ADD COLUMN message_id INTEGER default 0").stepThis().dispose();
            database.executeFast("ALTER TABLE paths_by_dialog_id ADD COLUMN message_type INTEGER default 0").stepThis().dispose();
            database.executeFast("PRAGMA user_version = " + 4).stepThis().dispose();
            version = 4;
        }
        if (version == 4 || version == 5 || version == 6) {
            try {
                database.executeFast("ALTER TABLE paths ADD COLUMN flags INTEGER default 0").stepThis().dispose();
            } catch (Throwable ignore) {
                FileLog.e(ignore);
            }
            database.executeFast("PRAGMA user_version = " + 7).stepThis().dispose();
        }
    }

    private void createBackup() {
        File filesDir = ApplicationLoader.getFilesDirFixed();
        if (currentAccount != 0) {
            filesDir = new File(filesDir, "account" + currentAccount + "/");
            filesDir.mkdirs();
        }
        File backupCacheFile = new File(filesDir, DATABASE_BACKUP_NAME + ".db");
        try {
            AndroidUtilities.copyFile(cacheFile, backupCacheFile);
            FileLog.d("file db backup created " + backupCacheFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private boolean restoreBackup() {
        File filesDir = ApplicationLoader.getFilesDirFixed();
        if (currentAccount != 0) {
            filesDir = new File(filesDir, "account" + currentAccount + "/");
            filesDir.mkdirs();
        }
        File backupCacheFile = new File(filesDir, DATABASE_BACKUP_NAME + ".db");
        if (!backupCacheFile.exists()) {
            return false;
        }
        try {
            return AndroidUtilities.copyFile(backupCacheFile, cacheFile);
        } catch (IOException e) {
            FileLog.e(e);
        }
        return false;
    }

    public String getPath(long documentId, int dc, int type, boolean useQueue) {
        final long start = System.currentTimeMillis();
        final String key = documentId + "_" + dc + "_" + type;
        String path = cache.get(key);
        if (path == NULL_PATH) {
            if (BuildVars.DEBUG_VERSION) {
                FileLog.d("get file path cached null id=" + documentId + " dc=" + dc + " type=" + type + " path=" + null + " in " + (System.currentTimeMillis() - start) + "ms");
            }
            return null;
        } else if (path != null) {
            if (BuildVars.DEBUG_VERSION) {
                FileLog.d("get file path cached id=" + documentId + " dc=" + dc + " type=" + type + " path=" + path + " in " + (System.currentTimeMillis() - start) + "ms");
            }
            return path;
        }
        if (dispatchQueue != null && Thread.currentThread() == dispatchQueue) {
            useQueue = false;
        }
        if (useQueue) {

            CountDownLatch syncLatch = new CountDownLatch(1);
            String[] res = new String[1];

            postRunnable(() -> {
                ensureDatabaseCreated();
                if (database != null) {
                    SQLiteCursor cursor = null;
                    try {
                        cursor = database.queryFinalized("SELECT path FROM paths WHERE document_id = " + documentId + " AND dc_id = " + dc + " AND type = " + type);
                        if (cursor.next()) {
                            res[0] = cursor.stringValue(0);
                            if (BuildVars.DEBUG_VERSION) {
                                FileLog.d("get file path id=" + documentId + " dc=" + dc + " type=" + type + " path=" + res[0] + " in " + (System.currentTimeMillis() - start) + "ms");
                            }
                        }
                    } catch (Throwable e) {
                        FileLog.e(e);
                    } finally {
                        if (cursor != null) {
                            cursor.dispose();
                        }
                    }
                }
                syncLatch.countDown();
            });
            try {
                syncLatch.await();
            } catch (Exception ignore) {
            }
            if (res[0] != null) {
                cache.put(key, res[0]);
            } else {
                cache.put(key, NULL_PATH);
            }
            return res[0];
        } else {
            if (database == null) {
                return null;
            }
            SQLiteCursor cursor = null;
            String res = null;
            try {
                cursor = database.queryFinalized("SELECT path FROM paths WHERE document_id = " + documentId + " AND dc_id = " + dc + " AND type = " + type);
                if (cursor.next()) {
                    res = cursor.stringValue(0);
                    if (BuildVars.DEBUG_VERSION) {
                        FileLog.d("get file path id=" + documentId + " dc=" + dc + " type=" + type + " path=" + res + " in " + (System.currentTimeMillis() - start) + "ms");
                    }
                }
            } catch (SQLiteException e) {
                FileLog.e(e);
            } finally {
                if (cursor != null) {
                    cursor.dispose();
                }
            }
            if (res != null) {
                cache.put(key, res);
            } else {
                cache.put(key, NULL_PATH);
            }
            return res;
        }
    }

    public void ensureDatabaseCreated() {
        if (!databaseCreated) {
            if (!NativeLoader.loaded()) {
                int tryCount = 0;
                while (!NativeLoader.loaded()) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    tryCount++;
                    if (tryCount > 5) {
                        break;
                    }
                }
            }
            createDatabase(0, false);
            databaseCreated = true;
        }
    }

    public void putPath(long id, int dc, int type, int flags, String path) {
        postRunnable(() -> {
            if (BuildVars.DEBUG_VERSION) {
                FileLog.d("put file path id=" + id + " dc=" + dc + " type=" + type + " path=" + path);
            }
            ensureDatabaseCreated();
            if (database == null) {
                return;
            }
            SQLitePreparedStatement state = null;
            SQLitePreparedStatement deleteState = null;
            try {
                if (path != null) {
                    deleteState = database.executeFast("DELETE FROM paths WHERE path = ?");
                    deleteState.bindString(1, path);
                    deleteState.step();

                    state = database.executeFast("REPLACE INTO paths VALUES(?, ?, ?, ?, ?)");
                    state.requery();
                    state.bindLong(1, id);
                    state.bindInteger(2, dc);
                    state.bindInteger(3, type);
                    state.bindString(4, path);
                    state.bindInteger(5, flags);
                    state.step();
                    state.dispose();
                    cache.put(id + "_" + dc + "_" + type, path);
                    invalidateDirCache(path);
                } else {
                    database.executeFast("DELETE FROM paths WHERE document_id = " + id + " AND dc_id = " + dc + " AND type = " + type).stepThis().dispose();
                    String prev = cache.put(id + "_" + dc + "_" + type, NULL_PATH);
                    if (prev != null && prev != NULL_PATH) {
                        invalidateDirCache(prev);
                    }
                }
            } catch (SQLiteException e) {
                FileLog.e(e);
            } finally {
                if (deleteState != null) {
                    deleteState.dispose();
                }
                if (state != null) {
                    state.dispose();
                }
            }
        });
    }

    public void checkMediaExistance(ArrayList<MessageObject> messageObjects) {
        if (messageObjects.isEmpty()) {
            return;
        }
        ArrayList<MessageObject> arrayListFinal = new ArrayList<>(messageObjects);

        CountDownLatch syncLatch = new CountDownLatch(1);
        long time = System.currentTimeMillis();
        long[] threadTime = new long[1];
        postToFrontRunnable(() -> {
            long threadTimeLocal = System.currentTimeMillis();
            ensureDatabaseCreated();
            boolean useBatchCache = arrayListFinal.size() > 1;
            if (useBatchCache) {
                batchValidatedDirs.set(new HashSet<>());
            }
            try {
                for (int i = 0; i < arrayListFinal.size(); i++) {
                    MessageObject messageObject = arrayListFinal.get(i);
                    messageObject.checkMediaExistance(false);
                }
                threadTime[0] = System.currentTimeMillis() - threadTimeLocal;
            } catch (Throwable e) {
                FileLog.e(e);
            } finally {
                if (useBatchCache) {
                    batchValidatedDirs.remove();
                }
                syncLatch.countDown();
            }

        });

        try {
            syncLatch.await();
        } catch (InterruptedException e) {
            FileLog.e(e);
        }

        FileLog.d("checkMediaExistance size=" + messageObjects.size() + " time=" + (System.currentTimeMillis() - time) + " thread_time=" + threadTime[0]);

        if (BuildVars.DEBUG_VERSION) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                FileLog.e(new Exception("warning, not allowed in main thread"));
            }
        }
    }

    public void clear() {
        cache.clear();
        dirListingCache.clear();
        postRunnable(() -> {
            ensureDatabaseCreated();
            try {
                database.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                database.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
            } catch (Exception e) {
                FileLog.e(e);
            }
        });
    }

    public boolean hasAnotherRefOnFile(String path) {
        CountDownLatch syncLatch = new CountDownLatch(1);
        boolean[] res = new boolean[]{false};
        postRunnable(() -> {
            ensureDatabaseCreated();
            SQLiteCursor cursor = null;
            try {
                cursor = database.queryFinalized("SELECT document_id FROM paths WHERE path = ?", path);
                if (cursor.next()) {
                    res[0] = true;
                }
            } catch (Exception e) {
                FileLog.e(e);
            } finally {
                if (cursor != null) {
                    cursor.dispose();
                }
                syncLatch.countDown();
            }
        });

        try {
            syncLatch.await();
        } catch (InterruptedException e) {
            FileLog.e(e);
        }
        return res[0];
    }

    public void saveFileDialogId(File file, FileMeta fileMeta) {
        if (file == null || fileMeta == null) {
            return;
        }
        postRunnable(() -> h(this, file, fileMeta));
    }

    public FileMeta getFileDialogId(File file, FileMeta metaTmp) {
        if (file == null) {
            return null;
        }
        if (metaTmp == null) {
            metaTmp = this.metaTmp;
        }
        long dialogId = 0;
        int messageId = 0;
        int messageType = 0;
        SQLiteCursor cursor = null;
        try {
            cursor = database.queryFinalized("SELECT dialog_id, message_id, message_type FROM paths_by_dialog_id WHERE path = ?", shield(file.getPath()));
            if (cursor.next()) {
                dialogId = cursor.longValue(0);
                messageId = cursor.intValue(1);
                messageType = cursor.intValue(2);
            }
        } catch (Exception e) {
            FileLog.e(e);
        } finally {
            if (cursor != null) {
                cursor.dispose();
            }
        }
        metaTmp.dialogId = dialogId;
        metaTmp.messageId = messageId;
        metaTmp.messageType = messageType;
        return metaTmp;
    }

    private String shield(String path) {
        return path.replace("'","").replace("\"","");
    }

    public DispatchQueue2 getQueue() {
        ensureQueueExist();
        return dispatchQueue;
    }

    public void removeFiles(List<CacheModel.FileInfo> filesToRemove) {
        postRunnable(() -> {
            SQLitePreparedStatement state = null;
            try {
                ensureDatabaseCreated();
                database.beginTransaction();
                state = database.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                for (int i = 0; i < filesToRemove.size(); i++) {
                    state.requery();
                    state.bindString(1, shield(filesToRemove.get(i).file.getPath()));
                    state.step();
                }
            } catch (Throwable e) {
                FileLog.e(e);
            } finally {
                if (state != null) {
                    state.dispose();
                }
                database.commitTransaction();
            }
        });
    }

    public LongSparseArray<ArrayList<CacheByChatsController.KeepMediaFile>> lookupFiles(ArrayList<? extends CacheByChatsController.KeepMediaFile> keepMediaFiles) {
        CountDownLatch syncLatch = new CountDownLatch(1);
        LongSparseArray<ArrayList<CacheByChatsController.KeepMediaFile>> filesByDialogId = new LongSparseArray<>();
        postRunnable(() -> {
            try {
                ensureDatabaseCreated();
                FileMeta fileMetaTmp = new FileMeta();
                for (int i = 0; i < keepMediaFiles.size(); i++) {
                    FileMeta fileMeta = getFileDialogId(keepMediaFiles.get(i).file, fileMetaTmp);
                    if (fileMeta != null && fileMeta.dialogId != 0) {
                        ArrayList<CacheByChatsController.KeepMediaFile> list = filesByDialogId.get(fileMeta.dialogId);
                        if (list == null) {
                            list = new ArrayList<>();
                            filesByDialogId.put(fileMeta.dialogId, list);
                        }
                        keepMediaFiles.get(i).isStory = fileMeta.messageType == MessageObject.TYPE_STORY;
                        list.add(keepMediaFiles.get(i));
                    }
                }
            } catch (Throwable e) {
                FileLog.e(e);
            } finally {
                syncLatch.countDown();
            }
        });
        try {
            syncLatch.await();
        } catch (InterruptedException e) {
            FileLog.e(e);
        }
        return filesByDialogId;
    }

    private void postRunnable(Runnable runnable) {
        ensureQueueExist();
        dispatchQueue.postRunnable(runnable);
    }

    private void postToFrontRunnable(Runnable runnable) {
        ensureQueueExist();
        dispatchQueue.postToFrontRunnable(runnable);
    }

    private void ensureQueueExist() {
        if (dispatchQueue == null) {
            synchronized (this) {
                if (dispatchQueue == null) {
                    dispatchQueue = new DispatchQueue2("files_database_queue_" + currentAccount);
                    dispatchQueue.setPriority(Thread.MAX_PRIORITY);
                }
            }
        }
    }

    public boolean isLocallyCreated(String path) {
        CountDownLatch syncLatch = new CountDownLatch(1);
        boolean[] res = new boolean[]{false};
        postRunnable(() -> {
            ensureDatabaseCreated();
            SQLiteCursor cursor = null;
            try {
                cursor = database.queryFinalized("SELECT flags FROM paths WHERE path = ?", path);
                if (cursor.next()) {
                    res[0] = (cursor.intValue(0) & FLAG_LOCALLY_CREATED) != 0;
                }
            } catch (Exception e) {
                FileLog.e(e);
            } finally {
                if (cursor != null) {
                    cursor.dispose();
                }
                syncLatch.countDown();
            }
        });

        try {
            syncLatch.await();
        } catch (InterruptedException e) {
            FileLog.e(e);
        }
        return res[0];
    }

    public static class PathData {
        public final long id;
        public final int dc;
        public final int type;

        public PathData(long documentId, int dcId, int type) {
            this.id = documentId;
            this.dc = dcId;
            this.type = type;
        }
    }

    public static class FileMeta {
        public long dialogId;
        public int messageId;
        public int messageType;
        public long messageSize;
    }


        public /* synthetic */ void opex_lambda$removeFiles$6(java.util.List r5) {
        /*
            r4 = this;
            r0 = 0
            r4.ensureDatabaseCreated()     // Catch: java.lang.Throwable -> L38
            org.telegram.SQLite.SQLiteDatabase r1 = r4.database     // Catch: java.lang.Throwable -> L38
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L38
            org.telegram.SQLite.SQLiteDatabase r1 = r4.database     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = "DELETE FROM paths_by_dialog_id WHERE path = ?"
            org.telegram.SQLite.SQLitePreparedStatement r0 = r1.executeFast(r2)     // Catch: java.lang.Throwable -> L38
            r1 = 0
        L12:
            int r2 = r5.size()     // Catch: java.lang.Throwable -> L38
            if (r1 >= r2) goto L35
            r0.requery()     // Catch: java.lang.Throwable -> L38
            java.lang.Object r2 = r5.get(r1)     // Catch: java.lang.Throwable -> L38
            org.telegram.ui.Storage.CacheModel$FileInfo r2 = (org.telegram.ui.Storage.CacheModel.FileInfo) r2     // Catch: java.lang.Throwable -> L38
            java.io.File r2 = r2.file     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = r2.getPath()     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = r4.shield(r2)     // Catch: java.lang.Throwable -> L38
            r3 = 1
            r0.bindString(r3, r2)     // Catch: java.lang.Throwable -> L38
            r0.step()     // Catch: java.lang.Throwable -> L38
            int r1 = r1 + 1
            goto L12
        L35:
            if (r0 == 0) goto L41
            goto L3e
        L38:
            r5 = move-exception
            org.telegram.messenger.FileLog.e(r5)     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L41
        L3e:
            r0.dispose()
        L41:
            org.telegram.SQLite.SQLiteDatabase r4 = r4.database
            r4.commitTransaction()
            return
        L47:
            r5 = move-exception
            if (r0 == 0) goto L4d
            r0.dispose()
        L4d:
            org.telegram.SQLite.SQLiteDatabase r4 = r4.database
            r4.commitTransaction()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.FilePathDatabase.lambda$removeFiles$6(java.util.List):void");
    }


        public /* synthetic */ void opex_lambda$clear$3() {
        ensureDatabaseCreated();
        try {
            this.database.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
            this.database.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }


public static void i(org.telegram.messenger.FilePathDatabase p0, java.util.ArrayList p1, long[] p2, java.util.concurrent.CountDownLatch p3) {
        p0.opex_lambda$checkMediaExistance$2(p1, p2, p3);
    }


public static void b(org.telegram.messenger.FilePathDatabase p0, java.util.ArrayList p1, android.util.LongSparseArray p2, java.util.concurrent.CountDownLatch p3) {
        p0.opex_lambda$lookupFiles$7(p1, p2, p3);
    }


    public /* synthetic */ void opex_lambda$checkMediaExistance$2(java.util.ArrayList r6, long[] r7, java.util.concurrent.CountDownLatch r8) {
        /*
            r5 = this;
            long r0 = java.lang.System.currentTimeMillis()
            r5.ensureDatabaseCreated()
            int r5 = r6.size()
            r2 = 0
            r3 = 1
            if (r5 > r3) goto L10
            r3 = r2
        L10:
            if (r3 == 0) goto L1c
            java.lang.ThreadLocal<java.util.HashSet<java.lang.String>> r5 = org.telegram.messenger.FilePathDatabase.batchValidatedDirs
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            r5.set(r4)
        L1c:
            r5 = r2
        L1d:
            int r4 = r6.size()     // Catch: java.lang.Throwable -> L39
            if (r5 >= r4) goto L2f
            java.lang.Object r4 = r6.get(r5)     // Catch: java.lang.Throwable -> L39
            org.telegram.messenger.MessageObject r4 = (org.telegram.messenger.MessageObject) r4     // Catch: java.lang.Throwable -> L39
            r4.checkMediaExistance(r2)     // Catch: java.lang.Throwable -> L39
            int r5 = r5 + 1
            goto L1d
        L2f:
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L39
            long r5 = r5 - r0
            r7[r2] = r5     // Catch: java.lang.Throwable -> L39
            if (r3 == 0) goto L44
            goto L3f
        L39:
            r5 = move-exception
            org.telegram.messenger.FileLog.e(r5)     // Catch: java.lang.Throwable -> L48
            if (r3 == 0) goto L44
        L3f:
            java.lang.ThreadLocal<java.util.HashSet<java.lang.String>> r5 = org.telegram.messenger.FilePathDatabase.batchValidatedDirs
            r5.remove()
        L44:
            r8.countDown()
            return
        L48:
            r5 = move-exception
            if (r3 == 0) goto L50
            java.lang.ThreadLocal<java.util.HashSet<java.lang.String>> r6 = org.telegram.messenger.FilePathDatabase.batchValidatedDirs
            r6.remove()
        L50:
            r8.countDown()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.FilePathDatabase.lambda$checkMediaExistance$2(java.util.ArrayList, long[], java.util.concurrent.CountDownLatch):void");
    }


    public /* synthetic */ void opex_lambda$lookupFiles$7(ArrayList arrayList, LongSparseArray longSparseArray, CountDownLatch countDownLatch) {
        try {
            ensureDatabaseCreated();
            FileMeta fileMeta = new FileMeta();
            for (int i = 0; i < arrayList.size(); i++) {
                FileMeta fileDialogId = getFileDialogId(((CacheByChatsController.KeepMediaFile) arrayList.get(i)).file, fileMeta);
                if (fileDialogId != null) {
                    long j = fileDialogId.dialogId;
                    if (j != 0) {
                        ArrayList arrayList2 = (ArrayList) longSparseArray.get(j);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            longSparseArray.put(fileDialogId.dialogId, arrayList2);
                        }
                        ((CacheByChatsController.KeepMediaFile) arrayList.get(i)).isStory = fileDialogId.messageType == 23;
                        arrayList2.add((CacheByChatsController.KeepMediaFile) arrayList.get(i));
                    }
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
