package org.telegram.ui.Opexgram;
import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;

public final class k01 implements wh7 {
    public String a;

    public k01() {
    }

    public k01(String str) {
        this.a = str;
    }

    public static void a(String str) {
        try {
        if (str == null || str.length() == 0) {
            throw new vp("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new vp("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // wh7
    public final Object zzp() {
        Object obj;
        boolean z;
        String str = this.a;
        ContentResolver contentResolver = uf7.g.getContentResolver();
        Uri uri = qr9.a;
        synchronized (qr9.class) {
            qr9.c(contentResolver);
            obj = qr9.k;
        }
        HashMap hashMap = qr9.g;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) qr9.a(hashMap, str, bool);
        if (bool2 != null) {
            z = bool2.booleanValue();
        } else {
            String b = qr9.b(contentResolver, str);
            boolean z2 = false;
            if (b != null && !b.equals("")) {
                if (qr9.c.matcher(b).matches()) {
                    bool = Boolean.TRUE;
                    z2 = true;
                } else if (!qr9.d.matcher(b).matches()) {
                    Log.w("Gservices", w80.l("attempt to read gservices key ", str, " (value \"", b, "\") as boolean"));
                }
                qr9.e(obj, hashMap, str, bool);
                z = z2;
            }
            bool = bool2;
            qr9.e(obj, hashMap, str, bool);
            z = z2;
        }
        return Boolean.valueOf(z);
    }
}
