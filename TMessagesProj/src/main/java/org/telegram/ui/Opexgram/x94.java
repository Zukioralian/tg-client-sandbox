package org.telegram.ui.Opexgram;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.system.OsConstants;
import android.text.TextUtils;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public abstract class x94 {

    public static DispatchQueue a;
    public static qk b;
    public static mk c;
    public static boolean d;
    public static volatile mk e;
    public static volatile long f = -1L;
    public static final wq2 g = new wq2((byte) 22);

    public static boolean a(long timestamp) {
        ActivityManager am = (ActivityManager) ApplicationLoader.applicationContext.getSystemService("activity");
        if (am == null) {
            return true;
        }
        String processName = Application.getProcessName();
        List<ApplicationExitInfo> list = am.getHistoricalProcessExitReasons(null, 0, 0);
        ApplicationExitInfo latest = null;
        for (int i = 0; i < list.size(); i++) {
            ApplicationExitInfo info = (ApplicationExitInfo) list.get(i);
            if (info.getTimestamp() >= timestamp && TextUtils.equals(processName, info.getProcessName())) {
                if (latest == null || info.getTimestamp() < latest.getTimestamp()) {
                    latest = info;
                }
            }
        }
        if (latest == null) {
            return false;
        }
        int reason = latest.getReason();
        if (reason != 2) {
            return reason == 5;
        }
        int status = latest.getStatus();
        return status == OsConstants.SIGSEGV
                || status == OsConstants.SIGABRT
                || status == OsConstants.SIGBUS
                || status == OsConstants.SIGILL
                || status == OsConstants.SIGFPE;
    }

    public static synchronized DispatchQueue b() {
        DispatchQueue queue = a;
        if (queue == null) {
            queue = new DispatchQueue("opexgramAsr");
            a = queue;
        }
        return queue;
    }

    public static void c() {
        qk recognizer = b;
        if (recognizer == null) {
            return;
        }
        try {
            if (recognizer.d != null) {
                recognizer.d.release();
                recognizer.d = null;
            }
        } catch (Throwable t) {
            FileLog.e(t, false);
        }
        b = null;
        c = null;
    }

    public static String d(File file, File file2) throws IOException {
        mk model = f();
        if (model == null || !rk.f(model.f) || !rk.g(pk.b())) {
            throw new fk(LocaleController.getString(R.string.OpexgramAsrNoModel));
        }
        if (!d) {
            d = true;
            String running = null;
            try {
                running = y94.c().getString("running", null);
            } catch (Throwable ignored) {
            }
            if (running != null) {
                long since = 0L;
                try {
                    since = y94.c().getLong("running_since", 0L);
                } catch (Throwable ignored) {
                }
                boolean crashed = true;
                if (Build.VERSION.SDK_INT >= 30 && since > 0L) {
                    try {
                        crashed = a(since);
                    } catch (Throwable t) {
                        FileLog.e(t, false);
                    }
                }
                if (crashed) {
                    y94.d(y94.a(running) + 1, running);
                }
                y94.e(null);
            }
        }
        if (model != null && y94.a(model.f.a) >= 2) {
            throw new fk(LocaleController.getString(R.string.OpexgramAsrCrashed));
        }
        eh audio;
        try {
            audio = eh.d(file, file2);
        } catch (Throwable t) {
            FileLog.e(t, false);
            throw new fk(LocaleController.getString(R.string.OpexgramAsrBadAudio));
        }
        int len = audio.a;
        if (len < 4000 || audio.k(0, len)) {
            return "";
        }
        String modelId = model.f.a;
        y94.e(modelId);
        String result;
        try {
            qk recognizer = b;
            if (recognizer == null || c != model) {
                c();
                recognizer = new qk(model);
                b = recognizer;
                c = model;
            }
            result = recognizer.b(audio);
        } finally {
            y94.e(null);
        }
        if (y94.a(modelId) != 0) {
            y94.d(0, modelId);
        }
        return result == null ? "" : result.trim();
    }

    public static void e(mk model) {
        if (model == null) {
            return;
        }
        String id = model.a;
        y94.b();
        if (!TextUtils.equals(y94.e, id)) {
            y94.e = id;
            SharedPreferences.Editor editor;
            synchronized (y94.class) {
                if (y94.b == null) {
                    y94.b = y94.c().edit();
                }
                editor = y94.b;
            }
            editor.putString("model", id);
            y94.d.incrementAndGet();
            AndroidUtilities.cancelRunOnUIThread(y94.f);
            AndroidUtilities.runOnUIThread(y94.f, 250L);
        }
    }

    public static mk f() {
        Exception e = null;
        long ver = y94.d.get();
        mk cached = e;
        if (cached != null && f == ver) {
            return cached;
        }
        y94.b();
        String saved = y94.e;
        mk found = null;
        if (!TextUtils.isEmpty(saved)) {
            for (mk item : mk.g) {
                if (item.a.equals(saved)) {
                    found = item;
                    break;
                }
            }
        }
        if (found == null || pk.b() == null || ("zh-TW".equals(found.b) && Build.VERSION.SDK_INT < 29)) {
            String lang = null;
            try {
                LocaleController.LocaleInfo info = LocaleController.getInstance().getCurrentLocaleInfo();
                if (info != null) {
                    lang = info.pluralLangCode;
                }
            } catch (Throwable ignored) {
            }
            ArrayList<mk> list = mk.a();
            found = null;
            if (!list.isEmpty()) {
                if (lang != null) {
                    for (int i = 0; i < list.size(); i++) {
                        mk item = list.get(i);
                        if (item.b.equals(lang)) {
                            found = item;
                            break;
                        }
                    }
                }
                if (found == null) {
                    found = list.get(0);
                }
            }
        }
        e = found;
        f = ver;
        return found;
    }

    public static void b(mk mkVar) {
        e(mkVar);
        kk kkVar = mkVar.f;
        HashMap hashMap = jk.b;
        String str = kkVar.a;
        if (!hashMap.containsKey(str) && jk.o(mkVar) != 3) {
            jk.c.remove(str);
            ik ikVar = new ik(kkVar);
            hashMap.put(str, ikVar);
            jk.l().postRunnable(new p(ikVar, (byte) 20));
            jk.j();
        }
    }

    public static void d(mk mkVar) {
        b(mkVar);
    }
}
