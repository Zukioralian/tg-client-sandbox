package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class sn1 {
    public static final Object i = new Object();
    public static volatile sn1 j;
    public final ReentrantReadWriteLock a;
    public final ri b;
    public volatile byte c;
    public final Handler d;
    public final wv e;
    public final rn1 f;
    public final boolean g;
    public final dc1 h;

    public sn1(h02 h02Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = (byte) 3;
        rn1 rn1Var = h02Var.a;
        this.f = rn1Var;
        boolean z = h02Var.b;
        this.g = z;
        this.h = h02Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new ri(0);
        wv wvVar = new wv(this);
        this.e = wvVar;
        reentrantReadWriteLock.writeLock().lock();
        if (!z) {
            try {
                this.c = (byte) 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                rn1Var.a(new on1(wvVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static sn1 a() {
        sn1 sn1Var;
        synchronized (i) {
            sn1Var = j;
            if (!(sn1Var != null)) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return sn1Var;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.g)) {
            le6.f("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                return;
            }
            this.c = (byte) 0;
            this.a.writeLock().unlock();
            wv wvVar = this.e;
            sn1 sn1Var = (sn1) wvVar.a;
            try {
                sn1Var.f.a(new on1(wvVar));
            } catch (Throwable th) {
                sn1Var.d(th);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = (byte) 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new qn1(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0163, code lost:

        if (r0 != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0168, code lost:

        ((ix5) r11).b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x016e, code lost:

        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0166, code lost:

        if (r0 == false) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086 A[Catch: all -> 0x016f, TryCatch #0 {all -> 0x016f, blocks: (B:28:0x0054, B:30:0x0075, B:32:0x007f, B:34:0x0082, B:36:0x0086, B:38:0x0096, B:40:0x0099, B:44:0x00a6, B:46:0x00ac, B:51:0x00cb, B:73:0x00d6, B:77:0x00e4, B:78:0x00ee, B:63:0x00ff, B:66:0x0106, B:54:0x010b, B:56:0x0116, B:84:0x011d, B:86:0x0121, B:88:0x0129, B:90:0x012d, B:93:0x0135, B:96:0x0143, B:97:0x0149, B:99:0x0159, B:114:0x0050, B:116:0x005d, B:118:0x0061, B:120:0x006e), top: B:113:0x0050 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence e(CharSequence charSequence, int i2, int i3) {
        int i4;
        rq6[] rq6VarArr;
        vr6 vr6Var = null;
        if (!(b() == 1)) {
            le6.f("Not initialized yet");
            return null;
        }
        if (i2 < 0) {
            bq2.j("start cannot be negative");
            return null;
        }
        if (i3 < 0) {
            bq2.j("end cannot be negative");
            return null;
        }
        if (!(i2 <= i3)) {
            bq2.j("start should be <= than end");
            return null;
        }
        if (charSequence == null) {
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            bq2.j("start should be < than charSequence length");
            return null;
        }
        if (!(i3 <= charSequence.length())) {
            bq2.j("end should be < than charSequence length");
            return null;
        }
        if (charSequence.length() != 0 && i2 != i3) {
            ni3 ni3Var = (ni3) this.e.b;
            ni3Var.getClass();
            boolean z = charSequence instanceof ix5;
            if (z) {
                ((ix5) charSequence).a();
            } else {
                try {
                    if (!(charSequence instanceof Spannable)) {
                        if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i2 - 1, i3 + 1, rq6.class) <= i3) {
                            vr6Var = new vr6(charSequence);
                        }
                        if (vr6Var != null && (rq6VarArr = (rq6[]) vr6Var.b.getSpans(i2, i3, rq6.class)) != null && rq6VarArr.length > 0) {
                            for (rq6 rq6Var : rq6VarArr) {
                                int spanStart = vr6Var.b.getSpanStart(rq6Var);
                                int spanEnd = vr6Var.b.getSpanEnd(rq6Var);
                                if (spanStart != i3) {
                                    vr6Var.removeSpan(rq6Var);
                                }
                                i2 = Math.min(spanStart, i2);
                                i3 = Math.max(spanEnd, i3);
                            }
                        }
                        if (i2 == i3 && i2 < charSequence.length()) {
                            eo1 eo1Var = new eo1((av3) ((ir5) ni3Var.b).d);
                            int codePointAt = Character.codePointAt(charSequence, i2);
                            vr6 vr6Var2 = vr6Var;
                            int i5 = 0;
                            loop1: while (true) {
                                i4 = i2;
                                while (i2 < i3 && i5 < Integer.MAX_VALUE) {
                                    int a = eo1Var.a(codePointAt);
                                    if (a == 1) {
                                        i4 += Character.charCount(Character.codePointAt(charSequence, i4));
                                        if (i4 < i3) {
                                            codePointAt = Character.codePointAt(charSequence, i4);
                                        }
                                        i2 = i4;
                                    } else if (a == 2) {
                                        i2 += Character.charCount(codePointAt);
                                        if (i2 < i3) {
                                            codePointAt = Character.codePointAt(charSequence, i2);
                                        }
                                    } else if (a == 3) {
                                        if (!ni3Var.u(charSequence, i4, i2, ((av3) eo1Var.f).b)) {
                                            if (vr6Var2 == null) {
                                                vr6Var2 = new vr6((Spannable) new SpannableString(charSequence));
                                            }
                                            vr6Var2.setSpan(new rq6(((av3) eo1Var.f).b), i4, i2, 33);
                                            i5++;
                                        }
                                    }
                                }
                            }
                            if (eo1Var.a == 2 && ((av3) eo1Var.e).b != null && ((eo1Var.c > 1 || eo1Var.d()) && i5 < Integer.MAX_VALUE && !ni3Var.u(charSequence, i4, i2, ((av3) eo1Var.e).b))) {
                                if (vr6Var2 == null) {
                                    vr6Var2 = new vr6(charSequence);
                                }
                                vr6Var2.setSpan(new rq6(((av3) eo1Var.e).b), i4, i2, 33);
                            }
                            if (vr6Var2 != null) {
                                return vr6Var2.b;
                            }
                        }
                    }
                } finally {
                    if (z) {
                        ((ix5) charSequence).b();
                    }
                }
            }
            vr6Var = new vr6((Spannable) charSequence);
            if (vr6Var != null) {
                while (r6 < r5) {
                }
            }
            if (i2 == i3) {
            }
        }
        return charSequence;
    }

    public final void f(pn1 pn1Var) {
        yy8.a(pn1Var, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new qn1(Arrays.asList(pn1Var), this.c, null));
            } else {
                this.b.add(pn1Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
