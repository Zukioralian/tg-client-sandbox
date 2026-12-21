package org.telegram.ui.Opexgram;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseArray;
import java.util.WeakHashMap;

public abstract class fe5 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static void a(ee5 ee5Var, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (c) {
            WeakHashMap weakHashMap = b;
            SparseArray sparseArray = (SparseArray) weakHashMap.get(ee5Var);
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                weakHashMap.put(ee5Var, sparseArray);
            }
            sparseArray.append(i, new de5(colorStateList, ee5Var.a.getConfiguration(), theme));
        }
    }
}
