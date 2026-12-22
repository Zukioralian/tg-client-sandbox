package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class tu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zd5 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ tu5(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, zd5 zd5Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = zd5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:

        if (r10 != 5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0116 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        qu5 qu5Var;
        xu4[] xu4VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        zd5 zd5Var = this.c;
        ArrayList arrayList = this.b;
        ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = this.d;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str3 = (String) obj;
                    shortcutInfoCompatSaverImpl.b.remove(str3);
                    hx2 hx2Var = (hx2) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (hx2Var != null) {
                        hx2Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(zd5Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    qu5 qu5Var2 = (qu5) obj2;
                    Set set = qu5Var2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = qu5Var2.h;
                        byte b2 = 1;
                        if (iconCompat != null) {
                            int i3 = iconCompat.getType();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.getResId());
                                    str2 = null;
                                    qu5Var = new qu5();
                                    qu5Var.a = qu5Var2.a;
                                    qu5Var.b = qu5Var2.b;
                                    Intent[] intentArr = qu5Var2.c;
                                    qu5Var.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    qu5Var.d = qu5Var2.d;
                                    qu5Var.e = qu5Var2.e;
                                    qu5Var.f = qu5Var2.f;
                                    qu5Var.g = qu5Var2.g;
                                    qu5Var.h = qu5Var2.h;
                                    qu5Var.k = qu5Var2.k;
                                    qu5Var.l = qu5Var2.l;
                                    qu5Var.m = qu5Var2.m;
                                    xu4VarArr = qu5Var2.i;
                                    if (xu4VarArr != null) {
                                        qu5Var.i = (xu4[]) Arrays.copyOf(xu4VarArr, xu4VarArr.length);
                                    }
                                    if (qu5Var2.j != null) {
                                        qu5Var.j = new HashSet(qu5Var2.j);
                                    }
                                    persistableBundle = qu5Var2.n;
                                    if (persistableBundle != null) {
                                        qu5Var.n = persistableBundle;
                                    }
                                    qu5Var.h = null;
                                    if (TextUtils.isEmpty(qu5Var.e)) {
                                        bq2.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = qu5Var.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            bq2.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            wu5 wu5Var = new wu5(qu5Var, str, str2);
                                            Bitmap f = str2 != null ? qu5Var2.h.f() : null;
                                            String str4 = qu5Var2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, wu5Var);
                                            if (f != null) {
                                                gv7 gv7Var = new gv7((Object) shortcutInfoCompatSaverImpl, (Object) f, (Object) str2, (byte) 12);
                                                zd5 zd5Var2 = new zd5();
                                                shortcutInfoCompatSaverImpl.e.submit(new z42(zd5Var2, gv7Var, (byte) 11));
                                                hx2 hx2Var2 = (hx2) shortcutInfoCompatSaverImpl.c.put(str4, zd5Var2);
                                                if (hx2Var2 != null) {
                                                    hx2Var2.cancel(false);
                                                }
                                                zd5Var2.a(new ad5(this, str4, zd5Var2, b2), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            qu5Var = new qu5();
                            qu5Var.a = qu5Var2.a;
                            qu5Var.b = qu5Var2.b;
                            Intent[] intentArr3 = qu5Var2.c;
                            qu5Var.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            qu5Var.d = qu5Var2.d;
                            qu5Var.e = qu5Var2.e;
                            qu5Var.f = qu5Var2.f;
                            qu5Var.g = qu5Var2.g;
                            qu5Var.h = qu5Var2.h;
                            qu5Var.k = qu5Var2.k;
                            qu5Var.l = qu5Var2.l;
                            qu5Var.m = qu5Var2.m;
                            xu4VarArr = qu5Var2.i;
                            if (xu4VarArr != null) {
                            }
                            if (qu5Var2.j != null) {
                            }
                            persistableBundle = qu5Var2.n;
                            if (persistableBundle != null) {
                            }
                            qu5Var.h = null;
                            if (TextUtils.isEmpty(qu5Var.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        qu5Var = new qu5();
                        qu5Var.a = qu5Var2.a;
                        qu5Var.b = qu5Var2.b;
                        Intent[] intentArr32 = qu5Var2.c;
                        qu5Var.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        qu5Var.d = qu5Var2.d;
                        qu5Var.e = qu5Var2.e;
                        qu5Var.f = qu5Var2.f;
                        qu5Var.g = qu5Var2.g;
                        qu5Var.h = qu5Var2.h;
                        qu5Var.k = qu5Var2.k;
                        qu5Var.l = qu5Var2.l;
                        qu5Var.m = qu5Var2.m;
                        xu4VarArr = qu5Var2.i;
                        if (xu4VarArr != null) {
                        }
                        if (qu5Var2.j != null) {
                        }
                        persistableBundle = qu5Var2.n;
                        if (persistableBundle != null) {
                        }
                        qu5Var.h = null;
                        if (TextUtils.isEmpty(qu5Var.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(zd5Var);
                break;
        }
    }
}
