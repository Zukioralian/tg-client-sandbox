package org.telegram.ui.Opexgram;
import android.text.Layout;
import android.text.Spanned;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;

public abstract class ll7 {
    public static final am0 a = new am0((byte) 13);

    public static boolean a(TextView textView, sh4 sh4Var, float f, float f2) {
        if (sh4Var == null) {
            return false;
        }
        Layout layout = textView.getLayout();
        int spanStart = ((Spanned) textView.getText()).getSpanStart(sh4Var);
        if (layout != null && spanStart >= 0) {
            float dpf2 = AndroidUtilities.dpf2(13.0f) / 2.0f;
            float dpf22 = AndroidUtilities.dpf2(4.0f) + layout.getPrimaryHorizontal(spanStart) + textView.getPaddingLeft() + dpf2;
            float descent = ((textView.getPaint().descent() + textView.getPaint().ascent()) / 2.0f) + layout.getLineBaseline(layout.getLineForOffset(spanStart)) + textView.getPaddingTop();
            float dpf23 = AndroidUtilities.dpf2(8.0f) + dpf2;
            if (Math.abs(f - dpf22) <= dpf23 && Math.abs(f2 - descent) <= dpf23) {
                return true;
            }
        }
        return false;
    }

    public static sh4 b(TextView textView) {
        CharSequence text = textView.getText();
        if (textView.getLayout() == null || !(text instanceof Spanned)) {
            return null;
        }
        sh4[] sh4VarArr = (sh4[]) ((Spanned) text).getSpans(0, text.length(), sh4.class);
        if (sh4VarArr.length == 0) {
            return null;
        }
        return sh4VarArr[0];
    }
}
