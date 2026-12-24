package org.telegram.ui.Opexgram;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.ui.Components.TextStyleSpan;

public final class v30 {
    public int a;
    public boolean b;
    public Object c;
    public Object d;

    public v30(byte b) {
        switch (b) {
            case 2:
                this.c = new Object();
                this.d = new qi(0);
                break;
            default:
                this.c = "";
                this.d = new ArrayList();
                break;
        }
    }

    public final br5 a(rr5 rr5Var) {
        br5 br5Var;
        synchronized (this.c) {
            int b = b();
            br5Var = new br5(b, rr5Var);
            if (this.b) {
                br5Var.o();
            } else {
                ((qi) this.d).put(Integer.valueOf(b), br5Var);
            }
        }
        return br5Var;
    }

    public final int b() {
        int i;
        synchronized (this.c) {
            i = this.a;
            this.a = i + 1;
        }
        return i;
    }

    public final TextPaint c(CharSequence charSequence, int i, int i2, TextPaint textPaint) {
        this.b = false;
        if (!(charSequence instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] textStyleSpanArr = (CharacterStyle[]) spanned.getSpans(i, i2, CharacterStyle.class);
        int i3 = 0;
        for (CharacterStyle textStyleSpan : textStyleSpanArr) {
            if (!(textStyleSpan instanceof ReplacementSpan) && (spanned.getSpanFlags(textStyleSpan) & FontInfo.NUMBER_OF_CHAR_CODES) == 0) {
                if (textStyleSpan instanceof TextStyleSpan && ((TextStyleSpan) textStyleSpan).isSpoiler()) {
                    this.b = true;
                }
                textStyleSpanArr[i3] = textStyleSpan;
                i3++;
            }
        }
        if (i3 == 0) {
            return null;
        }
        if (((CharacterStyle[]) this.c) != null && this.a == i3) {
            for (int i4 = 0; i4 < i3; i4++) {
                if (((CharacterStyle[]) this.c)[i4] == textStyleSpanArr[i4]) {
                }
            }
            return (TextPaint) this.d;
        }
        TextPaint textPaint2 = new TextPaint();
        textPaint2.set(textPaint);
        for (int i5 = 0; i5 < i3; i5++) {
            textStyleSpanArr[i5].updateDrawState(textPaint2);
        }
        this.c = textStyleSpanArr;
        this.a = i3;
        this.d = textPaint2;
        return textPaint2;
    }
    public v30() {
    }

}
