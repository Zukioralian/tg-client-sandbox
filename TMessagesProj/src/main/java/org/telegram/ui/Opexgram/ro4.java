package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.BulletinFactory;

public abstract class ro4 {
    public static final /* synthetic */ int a = 0;

    static {
    }

    public static File a(int i, TLRPC.Document document) {
        try {
            File pathToAttach = FileLoader.getInstance(i).getPathToAttach(document, true);
            if (pathToAttach == null || !pathToAttach.exists()) {
                return null;
            }
            if (pathToAttach.length() > 0) {
                return pathToAttach;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean b(TLRPC.Document document) {
        return (document == null || document.id == 0) ? false : true;
    }

    public static void c(File file, OutputStream outputStream) {
        try {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, read);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static oo4 d(int i, TLRPC.Document document, Object obj, Utilities.Callback callback) {
        File a2 = a(i, document);
        if (a2 != null) {
            callback.run(a2);
            return null;
        }
        String attachFileName = FileLoader.getAttachFileName(document);
        if (TextUtils.isEmpty(attachFileName)) {
            callback.run((Object) null);
            return null;
        }
        oo4 oo4Var = new oo4(i, document, attachFileName, callback);
        oo4Var.f = SystemClock.elapsedRealtime();
        NotificationCenter notificationCenter = NotificationCenter.getInstance(i);
        notificationCenter.addObserver(oo4Var, NotificationCenter.fileLoaded);
        notificationCenter.addObserver(oo4Var, NotificationCenter.fileLoadFailed);
        notificationCenter.addObserver(oo4Var, NotificationCenter.fileLoadProgressChanged);
        AndroidUtilities.runOnUIThread(oo4Var.e, 5000L);
        try {
            FileLoader.getInstance(i).loadFile(document, obj, 3, 1);
        } catch (Throwable unused) {
            oo4Var.a((File) null, false);
        }
        if (oo4Var.h) {
            return null;
        }
        return oo4Var;
    }

    public static boolean e(Context context) {
        Activity findActivity;
        if (Build.VERSION.SDK_INT > 28 || (findActivity = AndroidUtilities.findActivity(context)) == null || findActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        try {
            findActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void f(BulletinFactory bulletinFactory) {
        if (bulletinFactory != null) {
            w80.w(bulletinFactory, R.string.OpexgramStickerSaveFailed);
        }
    }

    public static String g(TLRPC.Document document) {
        String str;
        return li7.a("image/gif".equals((document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase()) ? -184423621465640L : -184466571138600L);
    }

    public static String h(int i, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(i == 0 ? Environment.DIRECTORY_PICTURES : i == 2 ? Environment.DIRECTORY_MOVIES : Environment.DIRECTORY_DOWNLOADS);
        String str2 = File.separator;
        x93.w(-185029211854376L, str2, sb);
        sb.append(str == null ? "" : nv1.k(str2, str));
        return sb.toString();
    }

    public static void i(Activity activity, int i, final TLRPC.Document document, Object obj, final BulletinFactory bulletinFactory) {
        if (!b(document)) {
            f(bulletinFactory);
        } else if (e(activity)) {
            final byte b = 0;
            d(i, document, obj, new Utilities.Callback() { // from class: mo4
                public final void run(Object obj2) {
                    long j;
                    switch (b) {
                        case 0:
                            BulletinFactory bulletinFactory2 = bulletinFactory;
                            TLRPC.Document document2 = document;
                            File file = (File) obj2;
                            if (file == null) {
                                ro4.f(bulletinFactory2);
                                break;
                            } else {
                                StringBuilder sb = new StringBuilder();
                                if (document2 != null && document2.attributes != null) {
                                    int i2 = 0;
                                    while (i2 < document2.attributes.size()) {
                                        if (document2.attributes.get(i2) instanceof TLRPC.TL_documentAttributeCustomEmoji) {
                                            j = -184719974209064L;
                                            sb.append(li7.a(j));
                                            sb.append(document2.id);
                                            Utilities.globalQueue.postRunnable(new o13(file, document2, (Object) null, sb.toString(), new kc4((Object) bulletinFactory2, (byte) 4), (byte) 19));
                                            break;
                                        } else {
                                            i2++;
                                        }
                                    }
                                }
                                j = -184750038980136L;
                                sb.append(li7.a(j));
                                sb.append(document2.id);
                                Utilities.globalQueue.postRunnable(new o13(file, document2, (Object) null, sb.toString(), new kc4((Object) bulletinFactory2, (byte) 4), (byte) 19));
                            }
                            break;
                        default:
                            BulletinFactory bulletinFactory3 = bulletinFactory;
                            TLRPC.Document document3 = document;
                            File file2 = (File) obj2;
                            if (file2 != null) {
                                boolean equals = "image/gif".equals(ro4.g(document3));
                                int i2 = equals ? 0 : 2;
                                StringBuilder sb2 = new StringBuilder("gif_");
                                sb2.append(document3.id);
                                sb2.append(li7.a(equals ? -185518838126120L : -185540312962600L));
                                Utilities.globalQueue.postRunnable(new gc3(i2, sb2.toString(), ro4.g(document3), new no4(file2, (byte) 1), new jn4(bulletinFactory3, i2)));
                                break;
                            } else {
                                ro4.f(bulletinFactory3);
                                break;
                            }
                    }
                }
            });
        }
    }

    public static void j(Context context, int i, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, BulletinFactory bulletinFactory) {
        ArrayList arrayList;
        if (tL_messages_stickerSet == null || (arrayList = ((TLRPC.messages_StickerSet) tL_messages_stickerSet).documents) == null || arrayList.isEmpty()) {
            f(bulletinFactory);
        } else if (e(context)) {
            po4 po4Var = new po4(context, i, tL_messages_stickerSet, bulletinFactory);
            try {
                po4Var.f.show();
            } catch (Throwable unused) {
            }
            po4Var.b();
        }
    }

    public static File k(File file, String str) {
        String substring;
        File file2 = new File(file, str);
        if (!file2.exists()) {
            return file2;
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf < 0) {
            substring = "";
        } else {
            String substring2 = str.substring(0, lastIndexOf);
            substring = str.substring(lastIndexOf);
            str = substring2;
        }
        for (int i = 1; i < 100; i++) {
            file2 = new File(file, str + "(" + i + ")" + substring);
            if (!file2.exists()) {
                return file2;
            }
        }
        return file2;
    }

    public static boolean l(int i, String str, String str2, String str3, qo4 qo4Var) {
        Uri uri;
        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver contentResolver = ApplicationLoader.applicationContext.getContentResolver();
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", str2);
                contentValues.put("mime_type", str3);
                contentValues.put("relative_path", h(i, str) + File.separator);
                uri = contentResolver.insert(i == 0 ? MediaStore.Images.Media.getContentUri("external_primary") : i == 2 ? MediaStore.Video.Media.getContentUri("external_primary") : MediaStore.Downloads.getContentUri("external_primary"), contentValues);
                if (uri != null) {
                    try {
                        OutputStream openOutputStream = contentResolver.openOutputStream(uri);
                        if (openOutputStream != null) {
                            try {
                                qo4Var.c(openOutputStream);
                                openOutputStream.close();
                                return true;
                            } finally {
                            }
                        } else if (openOutputStream != null) {
                            openOutputStream.close();
                            return false;
                        }
                    } catch (Throwable unused) {
                        if (uri != null) {
                            try {
                                contentResolver.delete(uri, null, null);
                            } catch (Throwable unused2) {
                            }
                        }
                        return false;
                    }
                }
            } catch (Throwable unused3) {
                uri = null;
            }
            return false;
        }
        try {
            File file = new File(Environment.getExternalStoragePublicDirectory(i == 0 ? Environment.DIRECTORY_PICTURES : i == 2 ? Environment.DIRECTORY_MOVIES : Environment.DIRECTORY_DOWNLOADS), "Opexgram");
            if (str != null) {
                file = new File(file, str);
            }
            file.mkdirs();
            File k = k(file, str2);
            FileOutputStream fileOutputStream = new FileOutputStream(k);
            try {
                qo4Var.c(fileOutputStream);
                fileOutputStream.close();
                if (i != 1) {
                    AndroidUtilities.addMediaToGallery(k);
                    return true;
                }
                try {
                    ((DownloadManager) ApplicationLoader.applicationContext.getSystemService("download")).addCompletedDownload(k.getName(), k.getName(), false, str3, k.getAbsolutePath(), k.length(), true);
                    return true;
                } catch (Throwable unused4) {
                    return true;
                }
            } finally {
            }
        } catch (Throwable unused5) {
            return false;
        }
    }
}
