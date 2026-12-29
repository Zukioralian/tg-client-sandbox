package org.telegram.ui.Opexgram;
 import android.content.Context;
 import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
 import com.google.mlkit.nl.languageid.LanguageIdentificationOptions;
 import com.google.mlkit.nl.languageid.bundled.internal.ThickLanguageIdentifier;
 import com.google.mlkit.nl.languageid.bundled.internal.zbb;
import java.util.concurrent.atomic.AtomicReference;

public final class xf8 extends xv3 {
    public ThickLanguageIdentifier d;
    public final Context e;
    public final ld7 f;

    public xf8(Context context, ld7 ld7Var) {
        this.e = context;
        this.f = ld7Var;
        ld7Var.getClass();
    }

    @Override // xv3
    public final void b() {
        vy8.k(Thread.currentThread().equals(((AtomicReference) this.a.d).get()));
        if (this.d == null) {
            this.f.getClass();
            // The bundled creator owns the package-private constructor in language-id 17.0.6.
            this.d = (ThickLanguageIdentifier) new zbb().create(this.e, LanguageIdentificationOptions.zza);
            try {
                this.d.init();
            } catch (MlKitException failure) {
                // xv3.b() has no throws clause; preserve the checked failure for xv3.a().
                throw xf8.<RuntimeException>throwUnchecked(failure);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    @Override // xv3
    public final void c() {
        vy8.k(Thread.currentThread().equals(((AtomicReference) this.a.d).get()));
        ThickLanguageIdentifier thickLanguageIdentifier = this.d;
        if (thickLanguageIdentifier != null) {
            thickLanguageIdentifier.release();
            this.d = null;
        }
    }

    public final String e(String str) {
        if (this.d == null) {
            b();
        }
        if (str.isEmpty()) {
            return "und";
        }
        ThickLanguageIdentifier thickLanguageIdentifier = this.d;
        vy8.h(thickLanguageIdentifier);
        for (Object result : thickLanguageIdentifier.identifyPossibleLanguages(str, 0.5f)) {
            String tag = ((IdentifiedLanguage) result).getLanguageTag();
            if (!"unknown".equals(tag)) {
                return tag.isEmpty() ? "und" : "iw".equals(tag) ? "he" : tag;
            }
        }
        return "und";
    }
}
