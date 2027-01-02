package org.telegram.ui.Opexgram;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class x21 {
    public static final Collection a;

    static {
        try {
            Iterator it = Arrays.asList(new ed()).iterator();
            it.getClass();
            a = cr5.a(new h01(new dr5(it, (byte) 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
