package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.ArrayList;

public final class jd9 implements td9 {
    public final ArrayList a;

    public jd9(Context context, cd9 cd9Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        cd9Var.getClass();
        arrayList.add(new me9(context, cd9Var));
    }

    @Override // td9
    public final void a(zk zkVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((td9) obj).a(zkVar);
        }
    }
}
