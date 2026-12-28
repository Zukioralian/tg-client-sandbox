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

    public final CharSequence e(CharSequence charSequence, int i2, int i3) {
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
            }
            try {
                if (z || charSequence instanceof Spannable) {
                    vr6Var = new vr6((Spannable) charSequence);
                } else if (charSequence instanceof Spanned && ((Spanned) charSequence).nextSpanTransition(i2 - 1, i3 + 1, rq6.class) <= i3) {
                    vr6Var = new vr6(charSequence);
                }
                if (vr6Var != null) {
                    rq6[] spans = vr6Var.b.getSpans(i2, i3, rq6.class);
                    if (spans != null) {
                        for (rq6 span : spans) {
                            int start = vr6Var.b.getSpanStart(span);
                            int end = vr6Var.b.getSpanEnd(span);
                            if (start != i3) {
                                vr6Var.removeSpan(span);
                            }
                            i2 = Math.min(i2, start);
                            i3 = Math.max(i3, end);
                        }
                    }
                }
                if (i2 == i3 || i2 >= charSequence.length()) {
                    return charSequence;
                }
                eo1 state = new eo1((av3) ((ir5) ni3Var.b).d);
                int codePoint = Character.codePointAt(charSequence, i2);
                int count = 0;
                int start = i2;
                while (i2 < i3 && count < Integer.MAX_VALUE) {
                    int action = state.a(codePoint);
                    if (action == 1) {
                        start += Character.charCount(Character.codePointAt(charSequence, start));
                        if (start < i3) {
                            codePoint = Character.codePointAt(charSequence, start);
                        }
                        i2 = start;
                    } else if (action == 2) {
                        i2 += Character.charCount(codePoint);
                        if (i2 < i3) {
                            codePoint = Character.codePointAt(charSequence, i2);
                        }
                    } else if (action == 3) {
                        if (!ni3Var.u(charSequence, start, i2, ((av3) state.f).b)) {
                            if (vr6Var == null) {
                                vr6Var = new vr6((Spannable) new SpannableString(charSequence));
                            }
                            vr6Var.setSpan(new rq6(((av3) state.f).b), start, i2, 33);
                            count++;
                        }
                        start = i2;
                    }
                }
                if (state.a == 2 && ((av3) state.e).b != null && (state.c > 1 || state.d())
                        && count < Integer.MAX_VALUE && !ni3Var.u(charSequence, start, i2, ((av3) state.e).b)) {
                    if (vr6Var == null) {
                        vr6Var = new vr6(charSequence);
                    }
                    vr6Var.setSpan(new rq6(((av3) state.e).b), start, i2, 33);
                }
                if (vr6Var != null) {
                    return vr6Var.b;
                }
            } finally {
                if (z) {
                    ((ix5) charSequence).b();
                }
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
