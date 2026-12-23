package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ScrollView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.Paint.Painting;
import org.telegram.ui.Components.Paint.Shape;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.utils.recorder.round.RoundVideoSession;
import org.telegram.utils.settings.SharedSettings;

public final class ra4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ra4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ra4(we4 we4Var, Object obj, byte b) {
        this.a = b;
        this.b = we4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ((PasscodeActivity) this.c).opexFinishSuccessAnimation((Runnable) this.b);
                return;
            case 1:
                ((Painting) this.c).opexUpdateHelperShape((Shape) this.b);
                return;
            case 2:
                ((PaintView) this.c).opexEntityAppeared((View) this.b);
                return;
            case 3:
                ((nn4) this.c).g.run((BaseFragment) this.b);
                return;
            case 4:
                MessagesController.getInstance(((om4) this.c).a).processUpdates(((TLRPC.TL_payments_paymentResult) this.b).updates, false);
                return;
            case 5: {
                File file = (File) this.c;
                Utilities.Callback callback = (Utilities.Callback) this.b;
                Uri uri = null;
                try {
                    uri = nk4.d(file);
                } catch (Throwable th) {
                    FileLog.e(th);
                }
                AndroidUtilities.runOnUIThread(new r93(callback, uri, (byte) 2));
                return;
            }
            case 6: {
                wj4 wj4Var = (wj4) this.c;
                ActionBarMenuSubItem subItem = (ActionBarMenuSubItem) this.b;
                ScrollView scrollView = wj4Var.b;
                if (subItem.getParent() == wj4Var.c && subItem.getVisibility() == 0) {
                    int height = (scrollView.getHeight() - scrollView.getPaddingTop()) - scrollView.getPaddingBottom();
                    int top = wj4Var.c.getTop() + subItem.getTop();
                    scrollView.smoothScrollTo(0, Math.max(0, (top + (subItem.getHeight() / 2)) - (height / 2)));
                }
                return;
            }
            case 7: {
                ah4 ah4Var = (ah4) this.c;
                og4 log4Var = (og4) this.b;
                if (ah4Var.getContext() != null) {
                    new AlertDialog.Builder(ah4Var.getContext(), ah4Var.getResourceProvider())
                        .setTitle(LocaleController.getString(R.string.OpexgramFontDeleteTitle))
                        .setMessage(LocaleController.formatString(R.string.OpexgramFontDeleteMessage, log4Var.b))
                        .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                        .setPositiveButton(LocaleController.getString(R.string.Delete), new e94(ah4Var, log4Var, (byte) 5))
                        .makeRed(-1)
                        .show();
                }
                return;
            }
            case 8:
                ((kc4) this.c).run((vg4) this.b);
                return;
            case 9: {
                Uri uri = (Uri) this.c;
                kc4 kc4Var = (kc4) this.b;
                vg4 result;
                if (Build.VERSION.SDK_INT >= 26 && uri != null) {
                    try {
                        byte[] bytes = xg4.a(uri);
                        try {
                            gd2 parsed = ug4.d(bytes);
                            String name = (String) parsed.d;
                            if (TextUtils.isEmpty(name)) {
                                String resolved = null;
                                try (Cursor cursor = ApplicationLoader.applicationContext.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null)) {
                                    if (cursor != null && cursor.moveToFirst()) {
                                        String displayName = cursor.getString(0);
                                        if (!TextUtils.isEmpty(displayName)) {
                                            int dot = displayName.lastIndexOf('.');
                                            if (dot > 0) {
                                                displayName = displayName.substring(0, dot);
                                            }
                                            resolved = displayName;
                                        }
                                    }
                                } catch (Throwable ignored) {
                                }
                                name = resolved;
                            }
                            String key = "custom_" + Long.toString(System.currentTimeMillis(), 36);
                            File outFile = og4.a(key);
                            try {
                                File dir = new File(ApplicationLoader.applicationContext.getFilesDir(), "opexgram_fonts");
                                if (!dir.isDirectory() && !dir.mkdirs()) {
                                    throw new IOException("cannot create " + dir);
                                }
                                try (FileOutputStream fos = new FileOutputStream(outFile)) {
                                    fos.write(bytes);
                                }
                                rg4 fontInfo = new rg4(key, TextUtils.isEmpty(name) ? key : name, parsed.a, parsed.b);
                                new og4(fontInfo).d(false);
                                result = new vg4(0, fontInfo, parsed.c);
                            } catch (Throwable th) {
                                FileLog.e("OpexgramFontImport: the font does not load", th);
                                if (!outFile.delete()) {
                                    FileLog.e("OpexgramFontImport: cannot remove " + outFile);
                                }
                                result = vg4.a(1);
                            }
                        } catch (tg4 e) {
                            result = vg4.a(e.a);
                        } catch (Throwable th) {
                            FileLog.e("OpexgramFontImport: cannot parse the picked file", th);
                            result = vg4.a(1);
                        }
                    } catch (wg4 e) {
                        result = vg4.a(4);
                    } catch (Throwable th) {
                        FileLog.e("OpexgramFontImport: cannot read the picked file", th);
                        result = vg4.a(1);
                    }
                } else {
                    result = vg4.a(1);
                }
                AndroidUtilities.runOnUIThread(new ra4(kc4Var, result, (byte) 20));
                return;
            }
            case 10: {
                BaseFragment fragment = (BaseFragment) ((WeakReference) this.c).get();
                TL_chatlists.chatlist_ChatlistInvite invite = (TL_chatlists.chatlist_ChatlistInvite) this.b;
                if (pf4.a(fragment)) {
                    if (invite != null) {
                        fragment.showDialog(new FolderBottomSheet(fragment, "lCHXizqqHB4xODFk", invite));
                    } else {
                        Browser.openUrl(fragment.getContext(), "https://t.me/addlist/lCHXizqqHB4xODFk");
                    }
                }
                return;
            }
            case 11: {
                we4 we4Var = (we4) this.b;
                ((Runnable) this.c).run();
                UniversalRecyclerView listView = we4Var.listView;
                if (listView != null) {
                    listView.adapter.update(true);
                }
                return;
            }
            case 12: {
                qe4 qe4Var = (qe4) this.c;
                SharedSettings.roundVideoFrameRate.set((RoundVideoSession.FrameRate) this.b);
                qe4Var.listView.adapter.update(true);
                return;
            }
            case 13: {
                qe4 qe4Var = (qe4) this.c;
                SharedSettings.roundVideoOutputResolution.set((RoundVideoSession.OutputResolution) this.b);
                qe4Var.listView.adapter.update(true);
                return;
            }
            case 14: {
                od4 od4Var = (od4) this.c;
                TLRPC.TL_error error = (TLRPC.TL_error) this.b;
                if (error != null) {
                    BulletinFactory.of(od4Var).showForError(error);
                } else {
                    x93.t(R.string.StarsSubscriptionCancelledToast, BulletinFactory.of(od4Var), R.raw.done);
                }
                return;
            }
            case 15: {
                gd4 gd4Var = (gd4) this.c;
                TLObject response = (TLObject) this.b;
                if (response instanceof sb4) {
                    String str = ((sb4) response).c;
                    if (str == null) {
                        str = "";
                    }
                    gd4Var.c = str;
                    if (!gd4Var.e) {
                        gd4Var.a.setText(str);
                    }
                }
                gd4Var.d = true;
                gd4Var.b.run();
                return;
            }
            case 16: {
                bd4 bd4Var = (bd4) this.c;
                TLRPC.TL_error error = (TLRPC.TL_error) this.b;
                bd4Var.f = false;
                if (error != null) {
                    bd4Var.g();
                    BulletinFactory.of(bd4Var).showForError(error);
                } else {
                    bd4Var.finishFragment();
                }
                return;
            }
            case 17: {
                hc4 hc4Var = (hc4) this.c;
                TLRPC.TL_error error = (TLRPC.TL_error) this.b;
                if (error != null) {
                    BulletinFactory.of(hc4Var).showForError(error);
                }
                hc4Var.e = false;
                hc4Var.a.clear();
                UniversalRecyclerView listView = hc4Var.listView;
                if (listView != null) {
                    listView.adapter.update(true);
                }
                hc4Var.h();
                return;
            }
            case 18: {
                pb4 pb4Var = (pb4) this.c;
                TLRPC.TL_error error = (TLRPC.TL_error) this.b;
                pb4Var.c = false;
                if (error != null) {
                    pb4Var.d = false;
                    BulletinFactory.of(pb4Var).showForError(error);
                    TLRPC.TL_users_getFullUser req = new TLRPC.TL_users_getFullUser();
                    req.id = new TLRPC.TL_inputUserSelf();
                    pb4Var.getConnectionsManager().sendRequest(req, new ob4(pb4Var, (byte) 0));
                } else if (pb4Var.d) {
                    pb4Var.save();
                }
                return;
            }
            case 19:
                ((xa4) this.c).run((jb4) this.b);
                return;
            case 20: {
                xa4 xa4Var = (xa4) this.c;
                xa4 xa4Var2 = (xa4) this.b;
                String[] arr = lb4.p();
                if (arr[0] == null) {
                    AndroidUtilities.runOnUIThread(new ra4(xa4Var, arr, (byte) 5));
                } else {
                    AndroidUtilities.runOnUIThread(new ra4(xa4Var2, arr, (byte) 6));
                    lb4.m(0, arr[0], xa4Var);
                }
                return;
            }
            case 21: {
                xa4 xa4Var = (xa4) this.c;
                String str = (String) this.b;
                xa4Var.run(str);
                if (str == null) {
                    lb4.n(true);
                }
                return;
            }
            case 22:
                ((xa4) this.c).run(((String[]) this.b)[1]);
                return;
            case 23:
                ((xa4) this.c).run(((String[]) this.b)[1]);
                return;
            case 24:
                sa4.a((BaseFragment) this.c, (bo) this.b);
                return;
            case 25: {
                we4 we4Var = (we4) this.b;
                Activity activity = (Activity) this.c;
                File dir = new File(ApplicationLoader.applicationContext.getCacheDir(), "backup");
                try {
                    File[] files = dir.listFiles();
                    if (files != null) {
                        for (File f : files) {
                            if (f.isFile()) {
                                f.delete();
                            }
                        }
                    }
                } catch (Throwable ignored) {
                }
                File outFile = null;
                try {
                    if (dir.exists() || dir.mkdirs()) {
                        String dateStr = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
                        File candidate = new File(dir, "opexgram-settings-" + dateStr + ".opex");
                        JSONObject json = qa4.a();
                        byte[] bytes = json.toString(2).getBytes("UTF-8");
                        try (FileOutputStream fos = new FileOutputStream(candidate)) {
                            fos.write(bytes);
                            fos.flush();
                        }
                        outFile = candidate;
                    }
                } catch (Throwable th) {
                    FileLog.e("OpexgramBackup: writing the file failed", th);
                }
                AndroidUtilities.runOnUIThread(new b04(outFile, we4Var, activity, (byte) 14));
                return;
            }
            case 26: {
                File file = (File) this.c;
                BaseFragment fragment = (BaseFragment) this.b;
                bo parsed = null;
                if (file.exists() && file.length() <= 0x400000L) {
                    try (FileInputStream fis = new FileInputStream(file)) {
                        parsed = qa4.e(fis);
                    } catch (Throwable th) {
                        FileLog.e("OpexgramBackup: reading the file failed", th);
                    }
                }
                AndroidUtilities.runOnUIThread(new ra4(fragment, parsed, (byte) 4));
                return;
            }
            case 27:
                sa4.a((we4) this.b, (bo) this.c);
                return;
            case 28: {
                Uri uri = (Uri) this.c;
                we4 we4Var = (we4) this.b;
                bo parsed = null;
                try (InputStream is = ApplicationLoader.applicationContext.getContentResolver().openInputStream(uri)) {
                    parsed = qa4.e(is);
                } catch (Throwable th) {
                    FileLog.e("OpexgramBackup: cannot open the picked file", th);
                }
                AndroidUtilities.runOnUIThread(new ra4(we4Var, parsed, (byte) 1));
                return;
            }
            default:
                ((PasskeysActivity) this.c).added((TL_account.Passkey) this.b);
                return;
        }
    }
}
