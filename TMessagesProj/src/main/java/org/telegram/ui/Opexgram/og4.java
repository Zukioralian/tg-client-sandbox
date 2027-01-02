package org.telegram.ui.Opexgram;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import org.telegram.messenger.ApplicationLoader;

public final class og4 {
    public static final og4[] h;
    public static final int[] i;
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int[] f;
    public final File g;

    static {
        h = new og4[]{new og4("roboto", "Roboto", true, 300, 400, 500, 600, 700, 800), new og4("inter", "Inter", true, 300, 400, 550, 650, 700, 800), new og4("onest", "Onest", false, 300, 425, 575, 650, 725, 800), new og4("manrope", "Manrope", false, 300, 450, 625, 700, 775, 800), new og4("rubik", "Rubik", true, 300, 400, 475, 550, 625, 725), new og4("nunito", "Nunito", true, 300, 500, 700, 750, 825, 900)};
        i = new int[]{300, 400, 500, 600, 700, 800};
    }

    public og4(rg4 rg4Var) {
        String str = rg4Var.a;
        this.a = str;
        this.b = rg4Var.b;
        this.c = true;
        this.d = false;
        this.g = a(str);
        int i2 = rg4Var.c;
        int i3 = rg4Var.d;
        this.e = i2 == i3 && i2 >= 600;
        if (i2 <= 0 || i3 <= i2) {
            this.f = null;
            return;
        }
        int[] iArr = i;
        this.f = new int[iArr.length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            this.f[i4] = Math.max(i2, Math.min(i3, iArr[i4]));
        }
    }

    public static File a(String str) {
        return new File(new File(ApplicationLoader.applicationContext.getFilesDir(), "opexgram_fonts"), x93.l(nv1.n(str), -192506749916712L));
    }

    public static og4 b(String str) {
        if (str == null) {
            return null;
        }
        for (og4 og4Var : h) {
            if (og4Var.a.equals(str)) {
                return og4Var;
            }
        }
        sg4.b();
        Iterator it = sg4.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            rg4 rg4Var = (rg4) it.next();
            if (rg4Var.a.equals(str)) {
                if (a(rg4Var.a).isFile()) {
                    return new og4(rg4Var);
                }
            }
        }
        return null;
    }

    public static ByteBuffer e(String str) {
        try {
        InputStream open = ApplicationLoader.applicationContext.getAssets().open(str);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(16384, open.available()));
            byte[] bArr = new byte[16384];
            while (true) {
                int read = open.read(bArr);
                if (read <= 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
                    allocateDirect.put(byteArrayOutputStream.toByteArray());
                    allocateDirect.rewind();
                    open.close();
                    return allocateDirect;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static boolean g(int i2, boolean z) {
        return z || i2 == 1 || i2 == 2;
    }

    public final Font c(ByteBuffer byteBuffer, int i2, int i3) {
        try {
        Font.Builder f;
        File file = this.g;
        if (file != null) {
            oe0.v();
            f = oe0.e(file);
        } else {
            f = oe0.f(byteBuffer);
        }
        return f.setFontVariationSettings("'wght' " + this.f[i2]).setWeight(i[i2]).setSlant(i3).build();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final ng4 d(boolean z) {
        try {
        long j;
        FontFamily.Builder builder;
        Font.Builder f;
        long j2 = -192618419066408L;
        FontFamily.Builder builder2 = null;
        if (Build.VERSION.SDK_INT < 29) {
            AssetManager assets = ApplicationLoader.applicationContext.getAssets();
            ng4 ng4Var = new ng4();
            if (this.f == null) {
                Typeface f2 = f(assets, null, 1, false);
                Typeface create = this.e ? f2 : Typeface.create(f2, 1);
                int i2 = 0;
                while (i2 < i.length) {
                    if (g(i2, z)) {
                        boolean z2 = i2 >= 2 && !this.e;
                        ng4Var.a[i2] = z2 ? create : f2;
                        if (z) {
                            ng4Var.b[i2] = Typeface.create(f2, z2 ? 3 : 2);
                        }
                    }
                    i2++;
                }
            } else {
                int i3 = 0;
                while (i3 < i.length) {
                    boolean z3 = i3 == 1 || i3 == 2 || i3 == 4;
                    if (g(i3, z) && (z3 || i3 == 5)) {
                        j = j2;
                        ng4Var.a[i3] = f(assets, "fonts/opexgram/" + this.a + ".ttf", i3, false);
                        if (z && z3) {
                            ng4Var.b[i3] = this.d ? f(assets, "fonts/opexgram/" + this.a + "_italic.ttf", i3, true) : Typeface.create(ng4Var.a[i3], 2);
                        }
                    } else {
                        j = j2;
                    }
                    i3++;
                    j2 = j;
                }
            }
            return ng4Var;
        }
        int[] iArr = this.f;
        int[] iArr2 = i;
        File file = this.g;
        ByteBuffer e = file == null ? e("fonts/opexgram/" + this.a + ".ttf") : null;
        ByteBuffer e2 = (file == null && z && this.d) ? e("fonts/opexgram/" + this.a + "_italic.ttf") : null;
        if (iArr == null) {
            File file2 = this.g;
            if (file2 != null) {
                oe0.v();
                f = oe0.e(file2);
            } else {
                f = oe0.f(e);
            }
            builder = oe0.g(f.setWeight(iArr2[1]).setSlant(0).build());
        } else {
            for (int i4 = 0; i4 < iArr2.length; i4++) {
                if (g(i4, z)) {
                    Font c = c(e, i4, 0);
                    FontFamily.Builder g = builder2 == null ? oe0.g(c) : builder2.addFont(c);
                    if (e2 != null) {
                        Font c2 = c(e2, i4, 1);
                        g = g == null ? oe0.g(c2) : g.addFont(c2);
                    }
                    builder2 = g;
                }
            }
            builder = builder2;
        }
        Typeface build = new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle(iArr2[1], 0)).setSystemFallback("sans-serif").build();
        ng4 ng4Var2 = new ng4();
        int i5 = 0;
        while (i5 < iArr2.length) {
            if (g(i5, z)) {
                int max = iArr != null ? iArr2[i5] : (i5 < 2 || this.e) ? iArr2[1] : Math.max(700, iArr2[i5]);
                ng4Var2.a[i5] = max == iArr2[1] ? build : Typeface.create(build, max, false);
                if (z) {
                    ng4Var2.b[i5] = Typeface.create(build, max, true);
                }
            }
            i5++;
        }
        return ng4Var2;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final Typeface f(AssetManager assetManager, String str, int i2, boolean z) {
        try {
        Typeface.Builder d;
        File file = this.g;
        if (file != null) {
            gd.f();
            d = new Typeface.Builder(file);
        } else {
            d = gd.d(assetManager, str);
        }
        int[] iArr = this.f;
        if (iArr != null) {
            d.setFontVariationSettings("'wght' " + iArr[i2]);
        }
        int[] iArr2 = i;
        Typeface build = d.setWeight(iArr != null ? iArr2[i2] : iArr2[1]).setItalic(z).build();
        if (build != null) {
            return build;
        }
        StringBuilder sb = new StringBuilder("Typeface.Builder failed for ");
        if (file != null) {
            str = file.getName();
        }
        sb.append(str);
        throw new IOException(sb.toString());

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public og4(String str, String str2, boolean z, int... iArr) {
        this.a = str;
        this.b = str2;
        this.c = false;
        this.d = z;
        this.e = false;
        this.f = iArr;
        this.g = null;
    }
}
