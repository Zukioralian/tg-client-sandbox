package org.telegram.ui.Opexgram;
import android.graphics.Point;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;

import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

public abstract class zh4 {
    public static final Map a = Collections.synchronizedMap(new WeakHashMap());
    public static long b;
    public static long c;

    public static boolean a() {
        return !TextUtils.isEmpty(SharedConfig.passcodeHash);
    }

    public static boolean b() {
        if (!a()) {
            return false;
        }
        ai4.b();
        return ai4.d;
    }

    public static void c(BaseFragment baseFragment) {
        if (baseFragment.getParentActivity() == null) {
            return;
        }
        BulletinFactory.of(baseFragment).createSimpleBulletin(R.raw.passcode_lock_close, LocaleController.getString(R.string.OpexgramLockNeedPasscode), LocaleController.getString(R.string.OpexgramLockSetPasscode), new mj0(baseFragment, (byte) 3)).show();
    }

    public static boolean d(int i, long j) {
        if (j != 0 && a()) {
            if (ai4.a(i, j)) {
                return true;
            }
            ai4.b();
            if (ai4.e && DialogObject.isEncryptedDialog(j)) {
                return true;
            }
            ai4.b();
            if (ai4.f && j == UserConfig.getInstance(i).getClientUserId()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [android.app.Activity, org.telegram.ui.LaunchActivity] */
    public static void e(Runnable runnable, String str) {
        yh4 yh4Var = new yh4(runnable);
        boolean z = kk4.f;
        LaunchActivity r10 = LaunchActivity.instance;
        if (kk4.f || r10 == 0 || r10.isFinishing()) {
            return;
        }
        kk4.f = true;
        kk4 kk4Var = new kk4((LaunchActivity) r10, str, yh4Var);
        try {
            kk4Var.show();
            Point point = AndroidUtilities.displaySize;
            int i = point.x / 2;
            int i2 = point.y / 2;
            di4 di4Var = kk4Var.b;
            di4Var.onShow(false, true, i, i2, (Runnable) null, (Runnable) null);
            di4Var.onResume();
        } catch (Throwable unused) {
            if (kk4Var.e) {
                return;
            }
            kk4Var.e = true;
            kk4.f = false;
            boolean z2 = kk4Var.d;
            Runnable runnable2 = kk4Var.c.a;
            if (z2) {
                b = SystemClock.elapsedRealtime();
                runnable2.run();
            }
        }
    }

    public static boolean f(int i, long j) {
        return d(i, j) || j(i, j);
    }

    public static void g(int i, View view, DialogsActivity dialogsActivity) {
        Map map = a;
        if (map.containsKey(dialogsActivity) || i == 0 || !b()) {
            return;
        }
        int currentAccount = dialogsActivity.getCurrentAccount();
        StringBuilder sb = new StringBuilder();
        sb.append(currentAccount);
        String l = x93.l(sb, -165615959676456L);
        long j = b;
        ai4.b();
        long j2 = ai4.h * 1000;
        if ((j == 0 || j2 <= 0 || SystemClock.elapsedRealtime() - j >= j2) && !n(dialogsActivity, l)) {
            ei4.a(dialogsActivity, view, LocaleController.getString(R.string.OpexgramLockArchiveLocked), l);
        } else {
            map.put(dialogsActivity, l);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:

        if (n(r9, r10 + ":archive") == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void h(BaseFragment baseFragment, int i, long j, View view) {
        Map map = a;
        if (map.containsKey(baseFragment)) {
            return;
        }
        boolean d = d(i, j);
        boolean z = !d && j(i, j);
        if (d || z) {
            String str = i + ":" + j;
            long j2 = b;
            ai4.b();
            long j3 = ai4.h * 1000;
            if ((j2 == 0 || j3 <= 0 || SystemClock.elapsedRealtime() - j2 >= j3) && !n(baseFragment, str)) {
                if (z) {
                }
                ei4.a(baseFragment, view, LocaleController.getString(R.string.OpexgramLockChatLocked), str);
                return;
            }
            map.put(baseFragment, str);
        }
    }

    public static void i(ProfileActivity profileActivity, int i, long j, View view) {
        Bundle arguments = profileActivity.getArguments();
        if (arguments == null || !arguments.getBoolean("my_profile", false)) {
            h(profileActivity, i, j, view);
        }
    }

    public static boolean j(int i, long j) {
        if (j != 0 && b()) {
            try {
                TLRPC.Dialog dialog = (TLRPC.Dialog) MessagesController.getInstance(i).dialogs_dict.get(j);
                if (dialog != null) {
                    if (dialog.folder_id != 0) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean k() {
        ai4.b();
        if (!ai4.g || !a()) {
            return false;
        }
        long j = c;
        if (j != 0 && SystemClock.elapsedRealtime() - j < 60000) {
            return false;
        }
        long j2 = b;
        ai4.b();
        long j3 = ai4.h * 1000;
        return j2 == 0 || j3 <= 0 || SystemClock.elapsedRealtime() - j2 >= j3;
    }

    public static void l(Runnable runnable) {
        if (!k()) {
            runnable.run();
        } else {
            e(new a01(runnable, (byte) 9), LocaleController.getString(R.string.OpexgramLockDeleteTitle));
        }
    }

    public static void m(Runnable runnable) {
        if (a()) {
            e(runnable, LocaleController.getString(R.string.OpexgramLockPromptSubtitle));
        } else {
            runnable.run();
        }
    }

    public static boolean n(BaseFragment baseFragment, String str) {
        List<BaseFragment> fragmentStack;
        INavigationLayout parentLayout = baseFragment.getParentLayout();
        if (parentLayout == null || (fragmentStack = parentLayout.getFragmentStack()) == null) {
            return false;
        }
        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
            BaseFragment baseFragment2 = fragmentStack.get(size);
            if (baseFragment2 != baseFragment && str.equals(a.get(baseFragment2))) {
                return true;
            }
        }
        return false;
    }
}
