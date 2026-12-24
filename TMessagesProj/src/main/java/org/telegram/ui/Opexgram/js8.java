package org.telegram.ui.Opexgram;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class js8 {
    public static final Object a(by3 by3Var, pz4 pz4Var, Serializable serializable) {
        by3Var.getClass();
        pz4Var.getClass();
        Object obj = by3Var.a.get(pz4Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
