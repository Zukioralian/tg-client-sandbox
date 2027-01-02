package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class oe2 {
    public static final pz4 b = new pz4("fire-global");
    public static final pz4 c = new pz4("fire-count");
    public static final pz4 d = new pz4("last-used-date");
    public final co2 a;

    public oe2(Context context, String str) {
        this.a = new co2(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        return Build.VERSION.SDK_INT >= 26 ? new Date(j).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE) : new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static pz4 d(by3 by3Var, String str) {
        for (Map.Entry entry : ((Map<?, ?>) by3Var.a()).entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((pz4) entry.getKey()).a;
                        str2.getClass();
                        return new pz4(str2);
                    }
                }
            }
        }
        return null;
    }

    public static void f(by3 by3Var, String str) {
        pz4 d2 = d(by3Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) js8.a(by3Var, d2, new HashSet()));
        hashSet.remove(str);
        if (!hashSet.isEmpty()) {
            by3Var.d(d2, hashSet);
        } else {
            by3Var.b();
            by3Var.a.remove(d2);
        }
    }

    public final synchronized void a() {
        this.a.a(new u21(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map<?, ?>) ((Map) mw7.a(new f91(this.a, null, (byte) 1)))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new jr(((pz4) entry.getKey()).a, new ArrayList(hashSet)));
                }
            }
        }
        j(System.currentTimeMillis());
        return arrayList;
    }

    public final synchronized void e() {
        this.a.a(new x0(this, c(System.currentTimeMillis())));
    }

    public final synchronized boolean g(long j) {
        return h(b, j);
    }

    public final synchronized boolean h(pz4 pz4Var, long j) {
        if (c(((Long) this.a.b(pz4Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
        Throwable th = null;
        try {
            try {
                String c2 = c(j);
                str.getClass();
                pz4 pz4Var = new pz4(str);
                this.a.a(new h41(this, c2, str, pz4Var, (byte) 2));
            } catch (Throwable th$1) {
                th = th$1;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final synchronized void j(final long j) {
        this.a.a(new v32() { // from class: ne2
            @Override // v32
            public final Object invoke(Object obj) {
                ((by3) obj).c(oe2.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
