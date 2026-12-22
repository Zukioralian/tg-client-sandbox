package org.telegram.ui.Opexgram;
import java.util.Collection;
import java.util.Comparator;
import java.util.SortedSet;

public abstract class w69 {
    public static boolean a(Comparator comparator, Collection collection) {
        Object obj;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            obj = ((SortedSet) collection).comparator();
            if (obj == null) {
                obj = qu7.b;
            }
        } else {
            if (!(collection instanceof jt7)) {
                return false;
            }
            obj = ((jt7) collection).p;
        }
        return comparator.equals(obj);
    }
}
