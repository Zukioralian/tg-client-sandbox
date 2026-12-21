package org.telegram.ui.Opexgram;
import java.util.Collection;

public abstract class qv0 extends pv0 {
    public static int c(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
