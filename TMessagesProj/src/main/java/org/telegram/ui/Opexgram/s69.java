package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.ArrayList;

public final class s69 implements i79 {
    public final ArrayList a;

    public s69(Context context, a69 a69Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        a69Var.getClass();
        arrayList.add(new m89(context, a69Var));
    }

    @Override // i79
    public final void a(zk zkVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((i79) obj).a(zkVar);
        }
    }
}
