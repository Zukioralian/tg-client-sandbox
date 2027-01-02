package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;

import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.OpexgramStatusDrawable;

public abstract class ua4 {
    public static final ColorDrawable a = new ColorDrawable(0);
    public static WeakReference b;

    public static Object a(TLGen_User user, TLGen_Chat chat, Object obj) {
        return obj == null ? lb4.h(f(user, chat)) == 0 ? obj : a : obj;
    }

    public static void b(Drawable drawable, int i, TLGen_User user, TLGen_Chat chat) {
        long f = f(user, chat);
        OpexgramStatusDrawable e = e(drawable);
        if (e != null) {
            e.bindPeer(i, f);
        }
    }

    public static boolean c(Drawable drawable, int i, long j, boolean z) {
        OpexgramStatusDrawable e = e(drawable);
        if (e != null) {
            if (j == UserConfig.getInstance(i).getClientUserId()) {
                j = 0;
            }
            e.bindPeer(i, j);
            if (!z && e.hasBadge()) {
                e.set((Drawable) null, false);
                e.setParticles(false, false);
                return true;
            }
        }
        return z;
    }

    public static OpexgramStatusDrawable d(Drawable drawable, float f, float f2) {
        OpexgramStatusDrawable e = e(drawable);
        if (e != null && e.hasBadge()) {
            android.graphics.Rect r1 = e.getBadgeBounds();
            if (r1.isEmpty()) {
                return null;
            }
            int dp = AndroidUtilities.dp(6.0f);
            if (f >= r1.left - dp && f <= r1.right + dp && f2 >= r1.top - dp && f2 <= r1.bottom + dp) {
                return e;
            }
        }
        return null;
    }

    public static OpexgramStatusDrawable e(Drawable drawable) {
        if (drawable instanceof OpexgramStatusDrawable) {
            return (OpexgramStatusDrawable) drawable;
        }
        return null;
    }

    public static long f(TLGen_User user, TLGen_Chat chat) {
        if (user != null) {
            return user.id;
        }
        if (chat == null) {
            return 0L;
        }
        return -chat.id;
    }

    public static void g(long j) {
        BulletinFactory global;
        long h = lb4.h(j);
        if (h == 0 || (global = BulletinFactory.global()) == null) {
            return;
        }
        ib4 c = lb4.c(lb4.b, j);
        String a2 = c == null ? "" : c.d;
        if (TextUtils.isEmpty(a2)) {
            a2 = LocaleController.getString(R.string.OpexgramBadgeInfo);
        }
        TLRPC.Document findDocument = AnimatedEmojiDrawable.findDocument(UserConfig.selectedAccount, h);
        if (findDocument == null) {
            global.createEmojiBulletin(h, LocaleController.getString(R.string.OpexgramBadge), a2.toString()).show();
        } else {
            global.createEmojiBulletin(findDocument, a2, LocaleController.getString(R.string.OpexgramBadgeLearnMore), new sk3((byte) 1, j)).show();
        }
    }
}
