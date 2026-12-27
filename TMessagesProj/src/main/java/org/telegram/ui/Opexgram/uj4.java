package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.ApplicationLoader;

public abstract class uj4 {
    public static final LinkedHashMap a;
    public static SharedPreferences b;
    public static final ArrayList c;
    public static final HashSet d;
    public static boolean e;

    static {
        a = new LinkedHashMap();
        d("reply", 0, R.string.Reply, R.drawable.menu_reply, 8);
        d("copy", 1, R.string.Copy, R.drawable.msg_copy, 3, 16);
        d("copy_link", 1, R.string.CopyLink, R.drawable.msg_link, 22);
        d("forward", 0, R.string.Forward, R.drawable.msg_forward, 2);
        d("quote", 0, R.string.OpexgramQuoteMake, R.drawable.msg_screencast, 1006);
        d("pin", 2, R.string.PinMessage, R.drawable.msg_pin, 13, 14);
        d("translate", 3, R.string.TranslateMessage, R.drawable.msg_translate, 29);
        d("ai_fact_check", 3, R.string.OpexgramAiFactCheckAction, R.drawable.menu_factcheck, 1004);
        d("ai_image", 3, R.string.OpexgramAiImageAction, R.drawable.premium_ai_editor, 1005);
        d("edit", 2, R.string.Edit, R.drawable.msg_edit, 12);
        d("delete", 2, R.string.Delete, R.drawable.msg_delete, 1);
        d("save_gallery", 4, R.string.SaveToGallery, R.drawable.msg_gallery, 4, 7);
        d("copy_photo", 1, R.string.OpexgramCopyPhoto, R.drawable.msg_copy, 1002);
        d("save_downloads", 4, R.string.SaveToDownloads, R.drawable.msg_download, 10);
        d("share", 0, R.string.ShareFile, R.drawable.msg_shareout, 6);
        d("gifs", 4, R.string.SaveToGIFs, R.drawable.msg_gif, 11);
        d("stickers", 4, R.string.AddToStickers, R.drawable.msg_sticker, 9);
        d("favorites", 4, R.string.AddToFavorites, R.drawable.msg_fave, 20, 21);
        d("save_sticker", 4, R.string.OpexgramSaveSticker, R.drawable.msg_download, 1003);
        d("thread", 5, R.string.ViewThread, R.drawable.msg_viewreplies, 27);
        d("topic", 5, R.string.ViewInTopic, R.drawable.msg_viewintopic, 32);
        d("fact_check", 2, R.string.AddFactCheck, R.drawable.menu_factcheck, 106);
        d("add_contact", 5, R.string.AddContactTitle, R.drawable.msg_addcontact, 15);
        d("call", 5, R.string.Call, R.drawable.msg_callback, 17, 18);
        d("send_now", 5, R.string.MessageScheduleSend, R.drawable.msg_send, 100);
        d("reschedule", 5, R.string.MessageScheduleEditTime, R.drawable.msg_calendar2, 102);
        d("report", 2, R.string.ReportChat, R.drawable.msg_report, 23);
        c = new ArrayList();
        d = new HashSet();
    }

    public static void a(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        sj4 sj4Var;
        int i;
        int size = arrayList2.size();
        if (size == 0 || arrayList.size() != size || arrayList3.size() != size || e()) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (int i2 = 0; i2 < size; i2++) {
            int intValue = ((Integer) arrayList2.get(i2)).intValue();
            Iterator it = a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    sj4Var = null;
                    break;
                }
                sj4Var = (sj4) it.next();
                for (int i3 : sj4Var.e) {
                    if (i3 == intValue) {
                        break;
                    }
                }
            }
            if (sj4Var != null) {
                arrayList4.add(Integer.valueOf(i2));
                if (f(sj4Var.b)) {
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    int intValue2 = ((Integer) arrayList2.get(i2)).intValue();
                    int intValue3 = ((Integer) arrayList3.get(i2)).intValue();
                    String str = sj4Var.b;
                    synchronized (uj4.class) {
                        ArrayList arrayList6 = c;
                        int indexOf = arrayList6.indexOf(str);
                        if (indexOf < 0) {
                            indexOf = arrayList6.size();
                        }
                        i = indexOf;
                    }
                    arrayList5.add(new tj4(intValue2, intValue3, i, arrayList5.size(), charSequence));
                } else {
                    continue;
                }
            }
        }
        if (arrayList4.isEmpty()) {
            return;
        }
        Collections.sort(arrayList5, new oo3((byte) 17));
        for (int i4 = 0; i4 < arrayList5.size(); i4++) {
            int intValue4 = ((Integer) arrayList4.get(i4)).intValue();
            tj4 tj4Var = (tj4) arrayList5.get(i4);
            arrayList.set(intValue4, tj4Var.a);
            arrayList2.set(intValue4, Integer.valueOf(tj4Var.b));
            arrayList3.set(intValue4, Integer.valueOf(tj4Var.c));
        }
        int size2 = arrayList4.size();
        while (true) {
            size2--;
            if (size2 < arrayList5.size()) {
                return;
            }
            int intValue5 = ((Integer) arrayList4.get(size2)).intValue();
            arrayList.remove(intValue5);
            arrayList2.remove(intValue5);
            arrayList3.remove(intValue5);
        }
    }

    public static synchronized void b() {
        synchronized (uj4.class) {
            if (e) {
                return;
            }
            e = true;
            String a2 = "";
            String a3 = "";
            try {
                a2 = g().getString("order", "");
                a3 = g().getString("hidden", "");
            } catch (Throwable unused) {
            }
            ArrayList k = k(a2);
            int size = k.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = k.get(i2);
                i2++;
                String str = (String) obj;
                if (a.containsKey(str)) {
                    ArrayList arrayList = c;
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
            for (Object key : a.keySet()) {
                String str2 = (String) key;
                ArrayList arrayList2 = c;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                }
            }
            ArrayList k2 = k(a3);
            int size2 = k2.size();
            while (i < size2) {
                Object obj2 = k2.get(i);
                i++;
                String str3 = (String) obj2;
                if (a.containsKey(str3)) {
                    d.add(str3);
                }
            }
        }
    }

    public static synchronized ArrayList c() {
        ArrayList arrayList;
        synchronized (uj4.class) {
            b();
            ArrayList arrayList2 = c;
            arrayList = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                sj4 sj4Var = (sj4) a.get((String) obj);
                if (sj4Var != null) {
                    arrayList.add(sj4Var);
                }
            }
        }
        return arrayList;
    }

    public static void d(String str, int i, int i2, int i3, int... iArr) {
        a.put(str, new sj4(str, i, i2, i3, iArr));
    }

    public static synchronized boolean e() {
        synchronized (uj4.class) {
            b();
            if (!d.isEmpty()) {
                return false;
            }
            int i = 0;
            for (Object key : a.keySet()) {
                String str = (String) key;
                ArrayList arrayList = c;
                if (i >= arrayList.size() || !str.equals(arrayList.get(i))) {
                    return false;
                }
                i++;
            }
            return true;
        }
    }

    public static synchronized boolean f(String str) {
        boolean z;
        synchronized (uj4.class) {
            b();
            z = !d.contains(str);
        }
        return z;
    }

    public static synchronized SharedPreferences g() {
        SharedPreferences sharedPreferences;
        synchronized (uj4.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_message_menu", 0);
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized void h() {
        synchronized (uj4.class) {
            b();
            d.clear();
            ArrayList arrayList = c;
            arrayList.clear();
            arrayList.addAll(a.keySet());
            i();
        }
    }

    public static synchronized void i() {
        synchronized (uj4.class) {
            try {
                g().edit().putString("order", TextUtils.join(",", c)).putString("hidden", TextUtils.join(",", d)).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void j(ArrayList arrayList) {
        synchronized (uj4.class) {
            b();
            ArrayList arrayList2 = new ArrayList(c.size());
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                String str = (String) obj;
                if (a.containsKey(str) && !arrayList2.contains(str)) {
                    arrayList2.add(str);
                }
            }
            ArrayList arrayList3 = c;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                String str2 = (String) obj2;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                }
            }
            ArrayList arrayList4 = c;
            if (arrayList2.equals(arrayList4)) {
                return;
            }
            arrayList4.clear();
            arrayList4.addAll(arrayList2);
            i();
        }
    }

    public static ArrayList k(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String trim = str2.trim();
                if (!trim.isEmpty()) {
                    arrayList.add(trim);
                }
            }
        }
        return arrayList;
    }
}
