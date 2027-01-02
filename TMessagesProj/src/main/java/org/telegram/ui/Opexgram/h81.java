package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

public final class h81 extends qb6 implements v32 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h81(Object obj, j21 j21Var, byte b) {
        super(1, j21Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ju
    public final j21 create(j21 j21Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new h81((gu5) obj, j21Var, (byte) 0);
            default:
                return new h81((v91) obj, j21Var, (byte) 1);
        }
    }

    @Override // v32
    public final Object invoke(Object obj) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        j21 j21Var = (j21) obj;
        switch (b) {
        }
        return ((h81) create(j21Var)).invokeSuspend(kr6Var);
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        try {
        byte b = this.a;
        Object obj2 = this.c;
        c31 c31Var = c31.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                kr6 kr6Var = kr6.a;
                if (z) {
                    if (z) {
                        a09.b(obj);
                        return kr6Var;
                    }
                    le6.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a09.b(obj);
                gu5 gu5Var = (gu5) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) gu5Var.e.a()).edit();
                LinkedHashSet linkedHashSet = gu5Var.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    cn1.f("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) gu5Var.e.a()).getAll().isEmpty()) {
                    Context context = gu5Var.c;
                    String str = gu5Var.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        eu5.a(context, str);
                    } else {
                        File file = new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str.concat(".xml"));
                        File file2 = new File(file.getPath() + ".bak");
                        file.delete();
                        file2.delete();
                    }
                }
                if (linkedHashSet != null) {
                    linkedHashSet.clear();
                }
                if ((Object) kr6Var == c31Var) {
                    return c31Var;
                }
                return kr6Var;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    a09.b(obj);
                    this.b = true;
                    Object invoke = ((v91) obj2).invoke(this);
                    return invoke == c31Var ? c31Var : invoke;
                }
                if (z2) {
                    a09.b(obj);
                    return obj;
                }
                le6.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
