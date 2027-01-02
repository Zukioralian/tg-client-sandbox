package org.telegram.ui.Opexgram;
import com.opexgram.core.OpexgramSecrets;


import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.Components.Paint.PaintTypeface;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.QrShare.QrShareActivity;
import org.telegram.ui.Stories.recorder.PaintView;

public final /* synthetic */ class tf4 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ tf4(byte b) {
        this.a = b;
    }

    private final void a() {
        synchronized (rj4.class) {
            AndroidUtilities.cancelRunOnUIThread(rj4.h);
            SharedPreferences.Editor editor = rj4.c;
            if (editor != null) {
                editor.apply();
                rj4.c = null;
            }
        }
    }

    private final void b() {
        synchronized (pm4.class) {
            AndroidUtilities.cancelRunOnUIThread(pm4.f);
            SharedPreferences.Editor editor = pm4.b;
            if (editor != null) {
                editor.apply();
                pm4.b = null;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        File[] listFiles;
        int i = 0;
        switch (this.a) {
            case 0:
                uf4.e();
                return;
            case 1:
                og4[] og4VarArr = og4.h;
                File[] listFiles2 = new File(ApplicationLoader.applicationContext.getFilesDir(), "opexgram_fonts").listFiles();
                if (listFiles2 != null) {
                    HashSet hashSet = new HashSet();
                    sg4.b();
                    Iterator it = sg4.c.iterator();
                    while (it.hasNext()) {
                        hashSet.add(((rg4) it.next()).a + ".ttf");
                    }
                    StringBuilder sb = new StringBuilder();
                    og4 og4Var = bh4.d;
                    sb.append(og4Var == null ? "system" : og4Var.a);
                    sb.append(".ttf");
                    String sb2 = sb.toString();
                    long currentTimeMillis = System.currentTimeMillis();
                    int length = listFiles2.length;
                    while (i < length) {
                        File file = listFiles2[i];
                        if (!hashSet.contains(file.getName()) && !sb2.equals(file.getName()) && currentTimeMillis - file.lastModified() >= 60000 && !file.delete()) {
                            FileLog.e("OpexgramFontImport: cannot remove " + file);
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 2:
                try {
                    boolean z = sg4.a;
                    ApplicationLoader.applicationContext.getSharedPreferences("opexgram_font_guard", 0).edit().putInt("strikes", 0).apply();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 3:
                if (!OpexgramSecrets.c() || (!(tx8.b || mb4.a().getBoolean("snapshot_seen", false)) || tx8.a())) {
                    hl7.a();
                    return;
                } else {
                    AndroidUtilities.runOnUIThread(new tf4((byte) 4));
                    return;
                }
            case 4:
                throw new RuntimeException("render pipeline state invalid");
            case 5:
                gh4.b();
                return;
            case 6:
                synchronized (jh4.class) {
                    jh4.d = false;
                    while (true) {
                        SharedPreferences.Editor[] editorArr = jh4.c;
                        if (i < editorArr.length) {
                            SharedPreferences.Editor editor = editorArr[i];
                            if (editor != null) {
                                editor.apply();
                                editorArr[i] = null;
                            }
                            i++;
                        } else {
                            break;
                        }
                    }
                }
                return;
            case 7:
                nh4.f();
                return;
            case 8:
                int i2 = d43.a;
                File filesDirFixed = ApplicationLoader.getFilesDirFixed("opexgram/lyrics");
                if (filesDirFixed != null && (listFiles = filesDirFixed.listFiles()) != null) {
                    for (File file2 : listFiles) {
                        file2.delete();
                    }
                    d43.a = 0;
                }
                gi4.b = null;
                gi4.a = 0L;
                return;
            case 9:
                fj4.c();
                return;
            case 10:
                a();
                return;
            case 11:
                if (fl4.i) {
                    return;
                }
                fl4.i = true;
                fl4.b();
                NotificationCenter.getGlobalInstance().addObserver(fl4.k, NotificationCenter.proxySettingsChanged);
                if (fl4.c) {
                    fl4.f();
                    fl4.d();
                    return;
                }
                return;
            case 12:
                fl4.d();
                return;
            case 13:
                ql4.d();
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                xl4.i();
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                break;
            case 16:
                b();
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                fp4.e();
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                OpusDred.a();
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                PaintTypeface.i();
                return;
            case 20:
                PaintView.J();
                return;
            case 21:
                PhotoViewer.o();
                return;
            case 22:
                if (SystemClock.elapsedRealtime() - vy4.c >= 250) {
                    vy4.a = null;
                    vy4.b = null;
                    return;
                }
                return;
            case 23:
                PrivacyControlActivity.F();
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                QrShareActivity.q();
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                QuickRepliesController.r();
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                QuickRepliesController.o();
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                QuickRepliesController.z();
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                File b = a75.b();
                a75.c(b, System.currentTimeMillis() - 86400000);
                File file3 = new File(ApplicationLoader.applicationContext.getCacheDir(), "quote");
                if (file3.equals(b)) {
                    return;
                }
                a75.c(file3, Long.MAX_VALUE);
                return;
            default:
                GiftRecipientSheet.open();
                return;
        }
        while (i < 5) {
            if (UserConfig.getInstance(i).isClientActivated()) {
                om4.d(i).j();
            }
            i++;
        }
    }
}
