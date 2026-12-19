package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.Locale;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.UserConfig;

public abstract class rc4 {
    public static final String[] a = {"en", "ru", "uk", "be", "kk", "uz", "de", "fr", "es", "it", "pt", "nl", "pl", "cs", "ro", "hu", "sr", "bg", "el", "sv", "tr", "az", "hy", "ka", "ar", "fa", "he", "hi", "id", "ms", "vi", "th", "ko", "ja", "zh"};
    public static final qc4[] b = new qc4[5];

    public static qc4 a(int i) {
        if (i < 0 || i >= 5) {
            return null;
        }
        long clientUserId = UserConfig.getInstance(i).getClientUserId();
        qc4[] qc4VarArr = b;
        qc4 qc4Var = qc4VarArr[i];
        if (qc4Var != null && qc4Var.a == clientUserId) {
            return qc4Var;
        }
        qc4 qc4Var2 = new qc4();
        qc4Var2.a = clientUserId;
        qc4VarArr[i] = qc4Var2;
        return qc4Var2;
    }

    public static String b(String str) {
        Locale currentLocale = LocaleController.getInstance().getCurrentLocale();
        String displayLanguage = new Locale(str).getDisplayLanguage(currentLocale != null ? currentLocale : Locale.getDefault());
        if (TextUtils.isEmpty(displayLanguage) || displayLanguage.equals(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String substring = displayLanguage.substring(0, 1);
        if (currentLocale == null) {
            currentLocale = Locale.getDefault();
        }
        sb.append(substring.toUpperCase(currentLocale));
        sb.append(displayLanguage.substring(1));
        return sb.toString();
    }
}
