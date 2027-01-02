package org.telegram.ui.Opexgram;
import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

public final class nb9 implements ia9 {
    public final ut2 a;
    public final da9 b;

    public nb9(Context context, da9 da9Var) {
        this.b = da9Var;
        w60 w60Var = w60.e;
        pn6.b(context);
        nn6 c = pn6.a().c(w60Var);
        if (w60.d.contains(new lp1("json"))) {
            new ut2(new c89(c, (byte) 2));
        }
        this.a = new ut2(new c89(c, (byte) 3));
    }

    @Override // ia9
    public final void a(by5 by5Var) {
        nh7 nh7Var = null;
        l44 l44Var = null;
        da9 da9Var = this.b;
        da9Var.getClass();
        on6 on6Var = (on6) this.a.get();
        da9Var.getClass();
        wv3 wv3Var = wv3.h;
        nv8 nv8Var = (nv8) by5Var.b;
        ((i29) by5Var.c).h = false;
        i29 i29Var = (i29) by5Var.c;
        i29Var.f = Boolean.FALSE;
        nv8Var.a = new i69(i29Var);
        try { if (false) OpexgramThrow.declare(UnsupportedEncodingException.class);
            dc9.k();
            zv8 zv8Var = new zv8(nv8Var);
            x45 x45Var = new x45((byte) 1);
            wv3Var.k(x45Var);
            HashMap hashMap = new HashMap(x45Var.b);
            HashMap hashMap2 = new HashMap(x45Var.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try { if (false) OpexgramThrow.declare(IOException.class);
                nh7Var = new nh7(byteArrayOutputStream, hashMap, hashMap2);
                l44Var = (l44) hashMap.get(zv8.class);
            } catch (IOException unused) {
            }
            if (l44Var == null) {
                throw new mp1("No encoder for ".concat(String.valueOf(zv8.class)));
            }
            l44Var.a(zv8Var, nh7Var);
            on6Var.a(new gr(null, byteArrayOutputStream.toByteArray(), o05.b, null));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
