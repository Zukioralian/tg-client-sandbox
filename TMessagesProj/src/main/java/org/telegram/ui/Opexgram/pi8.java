package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public abstract class pi8 {
    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static h02 a(Context context) {
        ProviderInfo providerInfo;
        f02 f02Var = null;
        ApplicationInfo applicationInfo;
        b99 yb1Var = Build.VERSION.SDK_INT >= 28 ? new yb1((byte) 16) : new b99((byte) 16);
        PackageManager packageManager = context.getPackageManager();
        yy8.a(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo != null) {
            try { if (false) OpexgramThrow.declare(PackageManager.NameNotFoundException.class);
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] k = yb1Var.k(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : k) {
                    arrayList.add(signature.toByteArray());
                }
                f02Var = new f02(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
            }
            if (f02Var == null) {
                return new h02(new g02(context, f02Var));
            }
            return null;
        }
        f02Var = null;
        if (f02Var == null) {
        }

        return null;
}
}
