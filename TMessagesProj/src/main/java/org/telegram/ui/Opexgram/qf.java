package org.telegram.ui.Opexgram;
import android.content.res.Configuration;
import android.os.LocaleList;

public abstract class qf {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static gz2 b(Configuration configuration) {
        return gz2.b(configuration.getLocales().toLanguageTags());
    }

    public static void c(gz2 gz2Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(gz2Var.a.a()));
    }

    public static void d(Configuration configuration, gz2 gz2Var) {
        configuration.setLocales(LocaleList.forLanguageTags(gz2Var.a.a()));
    }
}
