package org.telegram.ui.Opexgram;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messages_getHistory;
import org.telegram.tgnet.TLRPC.TL_messages_getReplies;
import org.telegram.tgnet.tl.TL_takeout;

public final class uo0 {
    public static volatile uo0 H;
    public volatile int A;
    public volatile int B;
    public volatile boolean C;
    public volatile boolean D;
    public boolean E;
    public volatile boolean F;
    public volatile to0 G;
    public final zp0 a;
    public final aq0 b;
    public final DispatchQueue c;
    public final mt6 d;
    public final fo0 e;
    public final xp0 f;
    public final vp0 g;
    public volatile sp0 h;
    public final ArrayList i;
    public final ArrayList j;
    public final long k;
    public ip0 l;
    public int m;
    public ArrayList n;
    public int o;
    public boolean p;
    public int q;
    public boolean r;
    public long s;
    public int t;
    public int u;
    public volatile int v;
    public volatile int w;
    public volatile int x;
    public volatile long y;
    public volatile long z;

    public uo0(zp0 zp0Var, aq0 aq0Var) {
        DispatchQueue dispatchQueue = new DispatchQueue("opexgram_export");
        this.c = dispatchQueue;
        xp0 xp0Var = new xp0();
        this.f = xp0Var;
        up0 up0Var = new up0();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = System.currentTimeMillis();
        this.m = 1;
        this.a = zp0Var;
        this.b = aq0Var;
        this.G = new to0(0, this, null, null, 0L, 0);
        long j = zp0Var.h;
        xp0Var.b = j;
        this.g = new vp0(xp0Var, j, aq0Var, up0Var);
        this.e = new fo0(zp0Var, dispatchQueue);
        int i = zp0Var.a;
        mt6 mt6Var = new mt6();
        mt6Var.a = i;
        this.d = mt6Var;
    }

    public static String i(Throwable th) {
        String message = th.getMessage();
        return TextUtils.isEmpty(message) ? LocaleController.getString(R.string.OpexgramExportErrorUnknown) : message;
    }

    public final void a() {
        TLObject d;
        int i = this.b.d;
        if (i <= 0) {
            this.s = System.currentTimeMillis();
            h(1);
            j();
            return;
        }
        po0 po0Var = new po0();
        po0Var.a = this;
        int max = Math.max(0, i - 1);
        fo0 fo0Var = this.e;
        zp0 zp0Var = fo0Var.b;
        boolean z = zp0Var.c != 0;
        TLRPC.InputPeer inputPeer = zp0Var.d;
        if (z) {
            TLRPC.TL_messages_getReplies tLRPC$TL_messages_getReplies = new TLRPC.TL_messages_getReplies();
            tLRPC$TL_messages_getReplies.peer = inputPeer;
            tLRPC$TL_messages_getReplies.msg_id = zp0Var.c;
            tLRPC$TL_messages_getReplies.offset_id = 0;
            tLRPC$TL_messages_getReplies.add_offset = max;
            tLRPC$TL_messages_getReplies.limit = 1;
            d = fo0Var.d(tLRPC$TL_messages_getReplies);
        } else {
            TLRPC.TL_messages_getHistory tLRPC$TL_messages_getHistory = new TLRPC.TL_messages_getHistory();
            tLRPC$TL_messages_getHistory.peer = inputPeer;
            tLRPC$TL_messages_getHistory.offset_id = 0;
            tLRPC$TL_messages_getHistory.add_offset = max;
            tLRPC$TL_messages_getHistory.limit = 1;
            d = fo0Var.d(tLRPC$TL_messages_getHistory);
        }
        fo0Var.c(d, 0, new ub0(fo0Var, po0Var, (byte) 21));
    }

    public final void b() {
        if (this.F) {
            return;
        }
        this.D = true;
        sp0 sp0Var = this.h;
        if (sp0Var != null) {
            sp0Var.z = true;
            sp0Var.h(new op0(sp0Var, (byte) 2));
        }
        this.e.b(false);
        this.e.a();
        this.c.postRunnable(new oo0(this, (byte) 0));
    }

    public final void c() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                ((cq0) obj).finish();
            } catch (Throwable th) {
                FileLog.e("ChatExport: closing a writer failed", th);
            }
        }
        arrayList.clear();
    }

    public final void d() {
        this.C = true;
        try {
            long max = Math.max(1L, System.currentTimeMillis() - this.s);
            StringBuilder sb = new StringBuilder();
            sb.append("ChatExport: ");
            sb.append(this.t);
            sb.append(" messages in ");
            sb.append(max);
            sb.append(" ms (");
            sb.append((this.t * 1000) / max);
            sb.append(" msg/s, depth ");
            sb.append((this.r || this.e.d == 0) ? 1 : Math.max(1, this.b.h));
            sb.append(", takeout ");
            byte b = 0;
            sb.append(this.e.d != 0);
            sb.append(")");
            FileLog.d(sb.toString());
            ArrayList arrayList = this.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cq0 cq0Var = (cq0) obj;
                cq0Var.b();
                cq0Var.finish();
            }
            if (this.h == null) {
                g();
                return;
            }
            h(8);
            sp0 sp0Var = this.h;
            sp0Var.getClass();
            sp0Var.h(new op0(sp0Var, b));
        } catch (Throwable th) {
            FileLog.e("ChatExport: finishing failed", th);
            e(i(th));
        }
    }

    public final void e(String str) {
        if (this.F) {
            return;
        }
        this.F = true;
        sp0 sp0Var = this.h;
        if (sp0Var != null) {
            sp0Var.z = true;
            sp0Var.h(new op0(sp0Var, (byte) 2));
        }
        this.e.b(false);
        this.e.a();
        c();
        ip0 ip0Var = this.l;
        if (ip0Var != null) {
            ip0.b(ip0Var.a);
        }
        to0 to0Var = new to0(5, this, str, null, 0L, 0);
        this.G = to0Var;
        AndroidUtilities.runOnUIThread(new tk0(this, to0Var, (byte) 18));
        k();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        aq0 aq0Var = this.b;
        if (!aq0Var.g) {
            a();
            return;
        }
        SharedPreferences b = df4.b();
        long j = b.getLong("takeout_id", 0L);
        if (j != 0) {
            if (System.currentTimeMillis() - b.getLong("takeout_granted_at", 0L) > 72000000) {
                df4.a();
            }
            fo0 fo0Var = this.e;
            if (j == 0) {
                fo0Var.d = j;
                a();
                return;
            }
            qo0 qo0Var = new qo0(this);
            fo0Var.getClass();
            TL_takeout.account_initTakeoutSession account_inittakeoutsession = new TL_takeout.account_initTakeoutSession();
            switch (fo0Var.b.g) {
                case 4:
                    account_inittakeoutsession.message_chats = true;
                    break;
                case 5:
                case 6:
                    account_inittakeoutsession.message_megagroups = true;
                    break;
                case 7:
                case 8:
                    account_inittakeoutsession.message_channels = true;
                    break;
                default:
                    account_inittakeoutsession.message_users = true;
                    break;
            }
            boolean a = aq0Var.a();
            account_inittakeoutsession.files = a;
            if (a) {
                account_inittakeoutsession.file_max_size = Math.min(aq0Var.c, 4194304000L);
            }
            fo0Var.c(account_inittakeoutsession, 66560, new ub0(fo0Var, qo0Var, (byte) 19));
            return;
        }
        j = 0;
        fo0 fo0Var2 = this.e;
        if (j == 0) {
        }
    }

    public final void g() {
        if (this.E) {
            return;
        }
        this.E = true;
        try {
            h(2);
            File archive = createArchive(this.l.a, this.a.e);
            if (archive == null) {
                throw new IOException("Unable to create export archive");
            }
            h(3);
            Uri uri = storeArchive(archive);
            ip0.b(this.l.a);
            this.F = true;
            this.e.b(true);
            to0 completed = new to0(4, this, null, uri, archive.length(), 0);
            this.G = completed;
            AndroidUtilities.runOnUIThread(new tk0(this, completed, (byte) 18));
            k();
        } catch (Throwable th) {
            FileLog.e("ChatExport: finishing failed", th);
            e(i(th));
        }
    }

    private File createArchive(File source, String name) throws IOException {
        File archive = new File(source.getParentFile(), name);
        if (archive.exists() && !archive.delete()) {
            return null;
        }
        ArrayList<File> files = new ArrayList<>();
        collectFiles(source, files);
        files.sort((first, second) -> first.getAbsolutePath().compareTo(second.getAbsolutePath()));
        String prefix = source.getAbsolutePath() + File.separator;
        byte[] buffer = new byte[65536];
        try (ZipOutputStream output = new ZipOutputStream(new FileOutputStream(archive))) {
            output.setLevel(1);
            for (int index = 0; index < files.size(); index++) {
                File file = files.get(index);
                String entryName = file.getAbsolutePath().substring(prefix.length()).replace(File.separatorChar, '/');
                output.putNextEntry(new ZipEntry(entryName));
                try (FileInputStream input = new FileInputStream(file)) {
                    int count;
                    while ((count = input.read(buffer)) != -1) {
                        output.write(buffer, 0, count);
                    }
                }
                output.closeEntry();
                this.A = index + 1;
                this.B = files.size();
            }
        }
        return archive;
    }

    private static Uri storeArchive(File archive) throws IOException {
        String name = archive.getName();
        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver resolver = org.telegram.messenger.ApplicationLoader.applicationContext.getContentResolver();
            ContentValues values = new ContentValues();
            values.put(MediaStore.MediaColumns.DISPLAY_NAME, name);
            values.put(MediaStore.MediaColumns.MIME_TYPE, "application/zip");
            values.put(MediaStore.MediaColumns.RELATIVE_PATH,
                    Environment.DIRECTORY_DOWNLOADS + File.separator + "Telegram");
            Uri uri = resolver.insert(MediaStore.Downloads.getContentUri("external"), values);
            if (uri == null) {
                throw new IOException("Unable to create export download");
            }
            try (FileInputStream input = new FileInputStream(archive);
                 java.io.OutputStream output = resolver.openOutputStream(uri)) {
                if (output == null) {
                    throw new IOException("Unable to open export download");
                }
                byte[] buffer = new byte[65536];
                int count;
                while ((count = input.read(buffer)) != -1) {
                    output.write(buffer, 0, count);
                }
                output.flush();
            } catch (IOException | RuntimeException exception) {
                resolver.delete(uri, null, null);
                throw exception;
            }
            return uri;
        }

        File directory = new File(Environment.getExternalStoragePublicDirectory(
                Environment.DIRECTORY_DOWNLOADS), "Telegram");
        if (!directory.exists() && !directory.mkdirs()) {
            throw new IOException("Unable to create Telegram downloads directory");
        }
        String baseName = name;
        String extension = "";
        int dot = name.lastIndexOf('.');
        if (dot > 0) {
            baseName = name.substring(0, dot);
            extension = name.substring(dot);
        }
        File destination = null;
        for (int suffix = 1; suffix <= 1000; suffix++) {
            String candidate = suffix == 1 ? name : baseName + " (" + suffix + ")" + extension;
            destination = new File(directory, candidate);
            if (destination.createNewFile()) {
                break;
            }
            destination = null;
        }
        if (destination == null) {
            throw new IOException("Unable to create unique export download");
        }
        try (FileInputStream input = new FileInputStream(archive);
             FileOutputStream output = new FileOutputStream(destination)) {
            byte[] buffer = new byte[65536];
            int count;
            while ((count = input.read(buffer)) != -1) {
                output.write(buffer, 0, count);
            }
            output.flush();
        } catch (IOException exception) {
            destination.delete();
            throw exception;
        }
        return Uri.fromFile(destination);
    }

    private static void collectFiles(File directory, ArrayList<File> files) {
        File[] children = directory.listFiles();
        if (children == null) {
            return;
        }
        for (File child : children) {
            if (child.isDirectory()) {
                collectFiles(child, files);
            } else {
                files.add(child);
            }
        }
    }

    public final void h(int i) {
        to0 to0Var = new to0(i, this, null, null, 0L, 0);
        this.G = to0Var;
        AndroidUtilities.runOnUIThread(new tk0(this, to0Var, (byte) 18));
    }

    public final void j() {
        TLObject d;
        if (this.D) {
            return;
        }
        int max = (this.r || this.e.d == 0) ? 1 : Math.max(1, this.b.h);
        this.n = new ArrayList(max);
        for (int i = 0; i < max; i++) {
            this.n.add(null);
        }
        this.o = max;
        this.p = false;
        int i2 = this.q + 1;
        this.q = i2;
        int i3 = 0;
        while (i3 < max) {
            fo0 fo0Var = this.e;
            int i4 = this.m;
            ro0 ro0Var = new ro0(this, i2, i3);
            i3++;
            int i5 = i3 * (-100);
            zp0 zp0Var = fo0Var.b;
            boolean z = zp0Var.c != 0;
            TLRPC.InputPeer inputPeer = zp0Var.d;
            if (z) {
                TLRPC.TL_messages_getReplies tLRPC$TL_messages_getReplies = new TLRPC.TL_messages_getReplies();
                tLRPC$TL_messages_getReplies.peer = inputPeer;
                tLRPC$TL_messages_getReplies.msg_id = zp0Var.c;
                tLRPC$TL_messages_getReplies.offset_id = i4;
                tLRPC$TL_messages_getReplies.add_offset = i5;
                tLRPC$TL_messages_getReplies.limit = 100;
                d = fo0Var.d(tLRPC$TL_messages_getReplies);
            } else {
                TLRPC.TL_messages_getHistory tLRPC$TL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tLRPC$TL_messages_getHistory.peer = inputPeer;
                tLRPC$TL_messages_getHistory.offset_id = i4;
                tLRPC$TL_messages_getHistory.add_offset = i5;
                tLRPC$TL_messages_getHistory.limit = 100;
                d = fo0Var.d(tLRPC$TL_messages_getHistory);
            }
            fo0Var.c(d, 0, new ub0(fo0Var, ro0Var, (byte) 20));
        }
    }

    public final void k() {
        mt6 mt6Var = this.d;
        mt6Var.getClass();
        AndroidUtilities.runOnUIThread(new ho0(mt6Var, (byte) 0));
        sp0 sp0Var = this.h;
        if (sp0Var != null) {
            sp0Var.z = true;
            sp0Var.h(new op0(sp0Var, (byte) 2));
        }
        synchronized (uo0.class) {
            if (H == this) {
                H = null;
            }
        }
        this.c.recycle();
    }
}
