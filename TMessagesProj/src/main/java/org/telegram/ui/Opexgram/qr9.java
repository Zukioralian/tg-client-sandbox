package org.telegram.ui.Opexgram;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

public abstract class qr9 {
    public static HashMap f;
    public static Object k;
    public static boolean l;
    public static final Uri a = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Uri b = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern d = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    public static final AtomicBoolean e = new AtomicBoolean();
    public static final HashMap g = new HashMap();
    public static final HashMap h = new HashMap();
    public static final HashMap i = new HashMap();
    public static final HashMap j = new HashMap();
    public static final String[] m = new String[0];

    public static Object a(HashMap hashMap, String str, Object obj) {
        synchronized (qr9.class) {
            if (!hashMap.containsKey(str)) {
                return null;
            }
            Object obj2 = hashMap.get(str);
            if (obj2 != null) {
                obj = obj2;
            }
            return obj;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b5, code lost:
    
        if (r14 != null) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(ContentResolver contentResolver, String str) {
        Object obj;
        synchronized (qr9.class) {
            c(contentResolver);
            obj = k;
            HashMap hashMap = f;
            if (hashMap.containsKey(str)) {
                return (String) hashMap.get(str);
            }
            for (String prefix : m) {
                if (str.startsWith(prefix)) {
                    if (!l || hashMap.isEmpty()) {
                        Cursor query = contentResolver.query(b, null, null, m, null);
                        TreeMap treeMap = new TreeMap();
                        if (query != null) {
                            try {
                                while (query.moveToNext()) {
                                    treeMap.put(query.getString(0), query.getString(1));
                                }
                            } finally {
                                query.close();
                            }
                        }
                        hashMap.putAll(treeMap);
                        l = true;
                    }
                    return (String) hashMap.get(str);
                }
            }
        }
        Cursor query = contentResolver.query(a, null, null, new String[]{str}, null);
        String value = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    value = query.getString(1);
                }
            } finally {
                query.close();
            }
        }
        d(obj, str, value);
        return value;
    }

    public static void c(ContentResolver contentResolver) {
        HashMap hashMap = f;
        AtomicBoolean atomicBoolean = e;
        if (hashMap == null) {
            atomicBoolean.set(false);
            f = new HashMap();
            k = new Object();
            l = false;
            contentResolver.registerContentObserver(a, true, new yr9(null));
            return;
        }
        if (atomicBoolean.getAndSet(false)) {
            f.clear();
            g.clear();
            h.clear();
            i.clear();
            j.clear();
            k = new Object();
            l = false;
        }
    }

    public static void d(Object obj, String str, String str2) {
        synchronized (qr9.class) {
            if (obj == k) {
                f.put(str, str2);
            }
        }
    }

    public static void e(Object obj, HashMap hashMap, String str, Object obj2) {
        synchronized (qr9.class) {
            if (obj == k) {
                hashMap.put(str, obj2);
                f.remove(str);
            }
        }
    }
}
