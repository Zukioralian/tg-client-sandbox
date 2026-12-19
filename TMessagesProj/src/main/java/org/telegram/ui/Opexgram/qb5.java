package org.telegram.ui.Opexgram;
import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

public final class qb5 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public qb5(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(qb5[] qb5VarArr) {
        if (qb5VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[qb5VarArr.length];
        for (int i = 0; i < qb5VarArr.length; i++) {
            qb5 qb5Var = qb5VarArr[i];
            qb5Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(qb5Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(qb5Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = qb5Var.c.iterator();
                while (it.hasNext()) {
                    vm.g(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                fi.s(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
