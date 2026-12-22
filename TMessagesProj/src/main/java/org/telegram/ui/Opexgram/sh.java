package org.telegram.ui.Opexgram;
import android.text.StaticLayout;
import android.widget.TextView;

public final class sh extends rh {
    @Override // rh, th
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // th
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
