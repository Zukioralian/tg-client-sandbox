package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.Components.URLSpanNoUnderline;

public final class ik4 extends URLSpanNoUnderline {
    public final /* synthetic */ Runnable a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik4(String str, Runnable runnable) {
        super(str);
        this.a = runnable;
    }

    @Override // org.telegram.ui.Components.URLSpanNoUnderline, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a.run();
    }
}
