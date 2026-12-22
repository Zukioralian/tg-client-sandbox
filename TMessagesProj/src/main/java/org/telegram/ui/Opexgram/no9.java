package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.ArrayList;

public final class no9 implements mo9 {
    public final ArrayList a;

    public no9(Context context, fo9 fo9Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        fo9Var.getClass();
        arrayList.add(new xo9(context, fo9Var));
    }

    @Override // mo9
    public final void a(zk zkVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mo9) obj).a(zkVar);
        }
    }
}
