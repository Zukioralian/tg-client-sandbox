package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.os.Build;
import android.view.ViewParent;
import java.util.ArrayList;
import org.telegram.messenger.FileLog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.CodeNumberField;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Paint.Views.EditTextOutline;

public final class de6 {
    public static ni3 i;
    public final EditTextBoldCursor a;
    public final wm1 b;
    public final boolean c;
    public bl2 d;
    public long e;
    public boolean f;
    public byte g = 0;
    public int h = -11230757;

    public de6(EditTextBoldCursor editTextBoldCursor, wm1 wm1Var) {
        this.a = editTextBoldCursor;
        this.b = wm1Var;
        this.c = (editTextBoldCursor instanceof CodeNumberField) || (editTextBoldCursor instanceof EditTextOutline);
    }

    public final void a(Canvas canvas) {
        long j = fp4.i.get();
        ep4 ep4Var = fp4.m;
        if (ep4Var == null || ep4Var.a != j) {
            ep4Var = new ep4(j);
            fp4.m = ep4Var;
        }
        int i2 = 0;
        if (ep4Var.b && !this.c && ((Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled()) && (ep4Var.v == 0 || b()))) {
            try {
                bl2 bl2Var = this.d;
                if (bl2Var == null) {
                    this.d = new bl2(this, this.a, ep4Var);
                } else if (this.e != ep4Var.a) {
                    bl2Var.c(ep4Var);
                }
                this.e = ep4Var.a;
                this.d.b(canvas);
                return;
            } catch (Throwable th) {
                FileLog.e(th);
                bl2 bl2Var2 = this.d;
                if (bl2Var2 != null) {
                    bl2Var2.c.a();
                    p62 p62Var = bl2Var2.d;
                    ArrayList arrayList = p62Var.a;
                    while (i2 < arrayList.size()) {
                        o62 o62Var = (o62) arrayList.get(i2);
                        AnimatedEmojiDrawable animatedEmojiDrawable = o62Var.n;
                        if (animatedEmojiDrawable != null) {
                            animatedEmojiDrawable.removeView(p62Var.g);
                            o62Var.n = null;
                        }
                        i2++;
                    }
                    arrayList.clear();
                    cs4 cs4Var = bl2Var2.p;
                    if (cs4Var != null) {
                        cs4Var.b();
                        bl2Var2.r.a();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        bl2 bl2Var3 = this.d;
        if (bl2Var3 != null) {
            EditTextBoldCursor editTextBoldCursor = bl2Var3.b;
            editTextBoldCursor.removeTextChangedListener(bl2Var3);
            bl2Var3.x = false;
            bl2Var3.e.c();
            wn5 wn5Var = bl2Var3.f;
            if (wn5Var.k) {
                wn5Var.k = false;
                wn5Var.g = Float.NaN;
                wn5Var.l = 0L;
                if (wn5Var.j != 0 && editTextBoldCursor.getHighlightColor() == 0) {
                    editTextBoldCursor.setHighlightColor(wn5Var.j);
                }
            }
            bl2Var3.c.a();
            p62 p62Var2 = bl2Var3.d;
            ArrayList arrayList2 = p62Var2.a;
            while (i2 < arrayList2.size()) {
                o62 o62Var2 = (o62) arrayList2.get(i2);
                AnimatedEmojiDrawable animatedEmojiDrawable2 = o62Var2.n;
                if (animatedEmojiDrawable2 != null) {
                    animatedEmojiDrawable2.removeView(p62Var2.g);
                    o62Var2.n = null;
                }
                i2++;
            }
            arrayList2.clear();
            cs4 cs4Var2 = bl2Var3.p;
            if (cs4Var2 != null) {
                cs4Var2.b();
                bl2Var3.r.a();
            }
            bl2Var3.l.clear();
            bl2Var3.s = null;
            this.d = null;
        }
    }

    public final boolean b() {
        if (this.g == 0) {
            EditTextBoldCursor editTextBoldCursor = this.a;
            if (editTextBoldCursor.getParent() == null) {
                return false;
            }
            this.g = (byte) 2;
            ViewParent parent = editTextBoldCursor.getParent();
            while (true) {
                if (parent == null) {
                    break;
                }
                if (parent instanceof ChatActivityEnterView) {
                    this.g = (byte) 1;
                    break;
                }
                parent = parent.getParent();
            }
        }
        return this.g == 1;
    }

    public final int c(ep4 ep4Var) {
        return (ep4Var.s == 1 && b()) ? Theme.getColor(Theme.key_chat_messagePanelSend, this.b.b.getResourcesProvider()) : this.h;
    }
}
