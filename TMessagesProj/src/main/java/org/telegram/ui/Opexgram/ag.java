package org.telegram.ui.Opexgram;





import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.util.Objects;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;

public final class ag {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public static boolean c(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList e(Context context, int i) {
        int c = qf6.c(context, 2130968728);
        return new ColorStateList(new int[][]{qf6.b, qf6.d, qf6.c, qf6.f}, new int[]{qf6.b(context, 2130968726), cw0.k(c, i), cw0.k(c, i), i});
    }

    public static uk3 f(xr1 xr1Var, sj2 sj2Var, uk3 uk3Var, hg6 hg6Var) {
        kg6 q0 = xr1Var.q0();
        int s = xr1Var.s();
        Object l = q0.p() ? null : q0.l(s);
        int b = (xr1Var.d() || q0.p()) ? -1 : q0.f(s, hg6Var, false).b(et6.T(xr1Var.getCurrentPosition()) - hg6Var.e);
        for (int i = 0; i < sj2Var.size(); i++) {
            uk3 uk3Var2 = (uk3) sj2Var.get(i);
            if (i(uk3Var2, l, xr1Var.d(), xr1Var.d0(), xr1Var.D(), b)) {
                return uk3Var2;
            }
        }
        if (sj2Var.isEmpty() && uk3Var != null && i(uk3Var, l, xr1Var.d(), xr1Var.d0(), xr1Var.D(), b)) {
            return uk3Var;
        }
        return null;
    }

    public static LayerDrawable g(ce5 ce5Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable f = ce5Var.f(context, 2131230849);
        Drawable f2 = ce5Var.f(context, 2131230850);
        if ((f instanceof BitmapDrawable) && f.getIntrinsicWidth() == dimensionPixelSize && f.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) f;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            f.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            f.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((f2 instanceof BitmapDrawable) && f2.getIntrinsicWidth() == dimensionPixelSize && f2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) f2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            f2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            f2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    public static boolean i(uk3 uk3Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = uk3Var.a;
        int i4 = uk3Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && uk3Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && uk3Var.e == i3;
    }

    public static void k(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = zk1.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = bg.b;
        }
        PorterDuff.Mode mode2 = bg.b;
        synchronized (bg.class) {
            h = ce5.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.f;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            le6.f("Property \"autoMetadata\" has not been set");
        }
    }

    public final void b(gg ggVar, uk3 uk3Var, kg6 kg6Var) {
        if (uk3Var != null) {
            if (kg6Var.b(uk3Var.a) != -1) {
                ggVar.u(uk3Var, kg6Var);
                return;
            }
            kg6 kg6Var2 = (kg6) ((lb5) this.c).get(uk3Var);
            if (kg6Var2 != null) {
                ggVar.u(uk3Var, kg6Var2);
            }
        }
    }

    public final hr d() {
        String str = ((String) this.a) == null ? " transportName" : "";
        if (((hp1) this.c) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.d) == null) {
            str = str.concat(" eventMillis");
        }
        if (((Long) this.e) == null) {
            str = str.concat(" uptimeMillis");
        }
        if (((HashMap) this.f) == null) {
            str = str.concat(" autoMetadata");
        }
        if (str.isEmpty()) {
            return new hr((String) this.a, (Integer) this.b, (hp1) this.c, ((Long) this.d).longValue(), ((Long) this.e).longValue(), (HashMap) this.f);
        }
        le6.f("Missing required properties:".concat(str));
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230806) {
            return fi.e(context, 2131099669);
        }
        if (i == 2131230852) {
            return fi.e(context, 2131099672);
        }
        if (i != 2131230851) {
            if (i == 2131230794) {
                return e(context, qf6.c(context, 2130968726));
            }
            if (i == 2131230788) {
                return e(context, 0);
            }
            if (i == 2131230793) {
                return e(context, qf6.c(context, 2130968724));
            }
            if (i == 2131230847 || i == 2131230848) {
                return fi.e(context, 2131099671);
            }
            if (c(i, (int[]) this.b)) {
                return qf6.d(context, 2130968729);
            }
            if (c(i, (int[]) this.e)) {
                return fi.e(context, 2131099668);
            }
            if (c(i, (int[]) this.f)) {
                return fi.e(context, 2131099667);
            }
            if (i == 2131230844) {
                return fi.e(context, 2131099670);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d = qf6.d(context, 2130968734);
        if (d == null || !d.isStateful()) {
            iArr[0] = qf6.b;
            iArr2[0] = qf6.b(context, 2130968734);
            iArr[1] = qf6.e;
            iArr2[1] = qf6.c(context, 2130968727);
            iArr[2] = qf6.f;
            iArr2[2] = qf6.c(context, 2130968734);
        } else {
            int[] iArr3 = qf6.b;
            iArr[0] = iArr3;
            iArr2[0] = d.getColorForState(iArr3, 0);
            iArr[1] = qf6.e;
            iArr2[1] = qf6.c(context, 2130968727);
            iArr[2] = qf6.f;
            iArr2[2] = d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final void j(String str, Bundle bundle, boolean z) {
        try {
        String str2;
        String str3;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        kx1 kx1Var = (kx1) this.a;
        kx1Var.a();
        bundle.putString("gmp_app_id", kx1Var.c.b);
        bundle.putString("gmsv", Integer.toString(((lk) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((lk) this.b).a());
        lk lkVar = (lk) this.b;
        synchronized (lkVar) {
            if (lkVar.d == null) {
                lkVar.f();
            }
            str2 = lkVar.d;
        }
        bundle.putString("app_ver_name", str2);
        kx1 kx1Var2 = (kx1) this.a;
        kx1Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(kx1Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            kx1 kx1Var3 = (kx1) this.a;
            kx1Var3.a();
            bundle.putString("Goog-Api-Key", kx1Var3.c.a);
        }
        try {
            String str4 = ((lr) Tasks.await(((ox1) ((px1) this.f)).f())).a;
            if (TextUtils.isEmpty(str4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((ox1) ((px1) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        me2 me2Var = (me2) ((a55) this.e).get();
        pe1 pe1Var = (pe1) ((a55) this.d).get();
        if (me2Var == null || pe1Var == null) {
            return;
        }
        int a = ((gc1) me2Var).a();
        int i = 1;
        if (a != 1) {
            if (a == 1) {
                i = 0;
            } else if (a != 2) {
                i = 3;
                if (a == 3) {
                    i = 2;
                } else if (a != 4) {
                    throw null;
                }
            }
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(i));
            bundle.putString("Firebase-Client", pe1Var.a());
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void l(kg6 kg6Var) {
        sj2 sj2Var;
        gg ggVar = new gg(4);
        if (((sj2) this.b).isEmpty()) {
            b(ggVar, (uk3) this.e, kg6Var);
            if (!Objects.equals((uk3) this.f, (uk3) this.e)) {
                b(ggVar, (uk3) this.f, kg6Var);
            }
            if (!Objects.equals((uk3) this.d, (uk3) this.e) && !Objects.equals((uk3) this.d, (uk3) this.f)) {
                b(ggVar, (uk3) this.d, kg6Var);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((sj2) this.b).size();
                sj2Var = (sj2) this.b;
                if (i >= size) {
                    break;
                }
                b(ggVar, (uk3) sj2Var.get(i), kg6Var);
                i++;
            }
            if (!sj2Var.contains((uk3) this.d)) {
                b(ggVar, (uk3) this.d, kg6Var);
            }
        }
        this.c = ggVar.c(true);
    }
}
