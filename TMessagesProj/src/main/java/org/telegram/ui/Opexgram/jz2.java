package org.telegram.ui.Opexgram;
import android.os.LocaleList;
import java.util.Locale;

public final class jz2 implements iz2 {
    public final LocaleList a;

    public jz2(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // iz2
    public final String a() {
        return this.a.toLanguageTags();
    }

    @Override // iz2
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((iz2) obj).b());
    }

    @Override // iz2
    public final Locale get(int i) {
        return this.a.get(i);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // iz2
    public final int size() {
        return this.a.size();
    }

    public final String toString() {
        return this.a.toString();
    }
}
