package org.telegram.ui.Opexgram;
import android.text.StaticLayout;
import android.widget.TextView;

public abstract class th {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) uh.e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
    }
}
