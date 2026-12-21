package org.telegram.ui.Opexgram;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public abstract class ut8 {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        uz7.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(wr8.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, f42 f42Var) {
        return list instanceof RandomAccess ? new qx2(list, f42Var) : new rx2(list, f42Var);
    }
}
