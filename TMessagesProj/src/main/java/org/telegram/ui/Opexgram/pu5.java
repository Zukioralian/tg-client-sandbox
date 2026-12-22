package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

public final class pu5 {
    public final qu5 a;

    public pu5(Context context, ShortcutInfo shortcutInfo) {
        xu4[] xu4VarArr;
        String string;
        qu5 qu5Var = new qu5();
        this.a = qu5Var;
        qu5Var.a = context;
        qu5Var.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        qu5Var.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        qu5Var.d = shortcutInfo.getActivity();
        qu5Var.e = shortcutInfo.getShortLabel();
        qu5Var.f = shortcutInfo.getLongLabel();
        qu5Var.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        qu5Var.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        p03 p03Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            xu4VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            xu4VarArr = new xu4[i];
            int i2 = 0;
            while (i2 < i) {
                StringBuilder sb = new StringBuilder("extraPerson_");
                int i3 = i2 + 1;
                sb.append(i3);
                PersistableBundle persistableBundle = extras.getPersistableBundle(sb.toString());
                String string2 = persistableBundle.getString("name");
                String string3 = persistableBundle.getString("uri");
                String string4 = persistableBundle.getString("key");
                boolean z = persistableBundle.getBoolean("isBot");
                boolean z2 = persistableBundle.getBoolean("isImportant");
                xu4 xu4Var = new xu4();
                xu4Var.a = string2;
                xu4Var.b = null;
                xu4Var.c = string3;
                xu4Var.d = string4;
                xu4Var.e = z;
                xu4Var.f = z2;
                xu4VarArr[i2] = xu4Var;
                i2 = i3;
            }
        }
        qu5Var.i = xu4VarArr;
        shortcutInfo.getUserHandle();
        shortcutInfo.getLastChangedTimestamp();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            shortcutInfo.isCached();
        }
        shortcutInfo.isDynamic();
        shortcutInfo.isPinned();
        shortcutInfo.isDeclaredInManifest();
        shortcutInfo.isImmutable();
        shortcutInfo.isEnabled();
        shortcutInfo.hasKeyFieldsOnly();
        qu5 qu5Var2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                p03Var = new p03(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            yy8.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                bq2.j("id cannot be empty");
                throw null;
            }
            p03Var = new p03(id);
        }
        qu5Var2.k = p03Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final qu5 a() {
        qu5 qu5Var = this.a;
        if (TextUtils.isEmpty(qu5Var.e)) {
            bq2.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = qu5Var.c;
        if (intentArr != null && intentArr.length != 0) {
            return qu5Var;
        }
        bq2.j("Shortcut must have an intent");
        return null;
    }
}
