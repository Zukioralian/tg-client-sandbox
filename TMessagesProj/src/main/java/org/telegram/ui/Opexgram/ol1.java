package org.telegram.ui.Opexgram;
import android.widget.AbsListView;
import java.lang.reflect.Field;

public abstract class ol1 {
    public static final Field a;

    static {
        Field field = null;
        try {
            field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            field.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
        a = field;
    }
}
