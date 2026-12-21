package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

public abstract class c39 {
    public static r02 e(r02[] r02VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        r02 r02Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (r02 r02Var2 : r02VarArr) {
            int abs = (Math.abs(r02Var2.c - i2) << 1) + (r02Var2.d == z ? 0 : 1);
            if (r02Var == null || i3 > abs) {
                r02Var = r02Var2;
                i3 = abs;
            }
        }
        return r02Var;
    }

    public abstract Typeface a(Context context, n02 n02Var, Resources resources, int i);

    public abstract Typeface b(Context context, r02[] r02VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = d39.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (d39.a(c, resources, i)) {
                typeface = Typeface.createFromFile(c.getPath());
            }
        } catch (RuntimeException unused) {
        } catch (Throwable th) {
            c.delete();
            throw th;
        }
        c.delete();
        return typeface;
    }
}
