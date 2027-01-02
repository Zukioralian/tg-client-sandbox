package org.telegram.ui.Opexgram;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class k53 {
    public static final td2 a;

    static {
        Object obj;
        int i = fc6.a;
        try {
            System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
        }
        try {
            Iterator it = Arrays.asList(new dd()).iterator();
            it.getClass();
            Iterator it2 = cr5.a(new h01(new dr5(it, (byte) 1))).iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    ((dd) next).getClass();
                    do {
                        ((dd) it2.next()).getClass();
                    } while (it2.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            if (((dd) obj) == null) {
                le6.f("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            } else {
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper != null) {
                    a = new td2(ud2.a(mainLooper), false);
                } else {
                    le6.f("The main looper is not available");
                }
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
