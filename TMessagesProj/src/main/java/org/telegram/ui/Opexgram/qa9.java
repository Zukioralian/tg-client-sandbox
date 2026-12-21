package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.ArrayList;

public final class qa9 implements ia9 {
    public final ArrayList a;

    public qa9(Context context, da9 da9Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        da9Var.getClass();
        arrayList.add(new nb9(context, da9Var));
    }

    @Override // ia9
    public final void a(by5 by5Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ia9) obj).a(by5Var);
        }
    }
}
