package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.style.DynamicDrawableSpan;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import java.lang.ref.WeakReference;
import java.text.BreakIterator;
import java.util.ArrayList;
import org.telegram.messenger.LiteMode;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.EditTextBoldCursor;

public final class bl2 implements TextWatcher {
    public final de6 a;
    public final EditTextBoldCursor b;
    public ep4 n;
    public cs4 p;
    public bs4 r;
    public String s;
    public int t;
    public boolean x;
    public long y;
    public long z;
    public final e82 c = new e82();
    public final p62 d = new p62();
    public final ia0 e = new ia0();
    public final wn5 f = new wn5();
    public final v30 h = new v30();
    public final ArrayList l = new ArrayList();
    public int v = -1;
    public long w = -1;

    public bl2(de6 de6Var, EditTextBoldCursor editTextBoldCursor, ep4 ep4Var) {
        this.a = de6Var;
        this.b = editTextBoldCursor;
        this.n = ep4Var;
        this.x = ep4Var.m;
        editTextBoldCursor.addTextChangedListener(this);
    }

    public final void a(Canvas canvas, boolean z) {
        Throwable th = null;
        Canvas canvas2;
        long j;
        de6 de6Var = this.a;
        int i = this.v;
        if (i >= 0) {
            canvas.restoreToCount(i);
            this.v = -1;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int save = canvas.save();
        try {
            canvas2 = canvas;
            try {
                boolean a = this.d.a(this.b, canvas2, this.n, currentAnimationTimeMillis) | this.c.c(this.b, canvas2, this.n, currentAnimationTimeMillis);
                boolean z2 = this.x;
                EditTextBoldCursor editTextBoldCursor = this.b;
                if (z2 && z && editTextBoldCursor.isCursorVisible()) {
                    boolean z3 = (de6Var.f || de6Var.a.isFocused()) && Float.isNaN(this.f.g);
                    ia0 ia0Var = this.e;
                    EditTextBoldCursor editTextBoldCursor2 = this.b;
                    ep4 ep4Var = this.n;
                    j = ia0Var.a(editTextBoldCursor2, canvas2, ep4Var, de6Var.c(ep4Var), z3, currentAnimationTimeMillis);
                    currentAnimationTimeMillis = currentAnimationTimeMillis;
                } else {
                    j = -1;
                }
                canvas2.restoreToCount(save);
                long j2 = this.w;
                if (j2 == 0) {
                    j = 0;
                } else if (j2 > 0) {
                    if (j > 0) {
                        j2 = Math.min(j, j2);
                    }
                    j = j2;
                }
                if (a || j == 0) {
                    editTextBoldCursor.postInvalidateOnAnimation();
                    return;
                }
                if (j > 0) {
                    long j3 = this.z;
                    if (j3 <= currentAnimationTimeMillis || j3 > currentAnimationTimeMillis + j) {
                        this.z = currentAnimationTimeMillis + j;
                        editTextBoldCursor.postInvalidateDelayed(j);
                    }
                }
            } catch (Throwable th$1) {
                th = th$1;
                Throwable th2 = th;
                canvas2.restoreToCount(save);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            canvas2 = canvas;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        e82 e82Var;
        this.v = -1;
        this.w = -1L;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        boolean z = this.n.q;
        boolean z2 = true;
        boolean z3 = false;
        EditTextBoldCursor editTextBoldCursor = this.b;
        if (z) {
            wn5 wn5Var = this.f;
            wn5Var.getClass();
            int highlightColor = editTextBoldCursor.getHighlightColor();
            if (highlightColor != 0) {
                wn5Var.j = highlightColor;
                editTextBoldCursor.setHighlightColor(0);
            }
            wn5Var.k = true;
            ep4 ep4Var = this.n;
            de6 de6Var = this.a;
            this.w = this.f.b(this.b, canvas, ep4Var, de6Var.c(ep4Var), de6Var.f || de6Var.a.isFocused(), currentAnimationTimeMillis);
        }
        ep4 ep4Var2 = this.n;
        e82 e82Var2 = this.c;
        ArrayList arrayList = e82Var2.a;
        if (!arrayList.isEmpty()) {
            Layout layout = editTextBoldCursor.getLayout();
            if (layout != null) {
                Editable text = editTextBoldCursor.getText();
                TextPaint paint = editTextBoldCursor.getPaint();
                int length = text.length();
                float compoundPaddingLeft = editTextBoldCursor.getCompoundPaddingLeft();
                float totalPaddingTop = editTextBoldCursor.getTotalPaddingTop();
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    d82 d82Var = (d82) arrayList.get(size);
                    boolean z4 = z2;
                    e82 e82Var3 = e82Var2;
                    long j = d82Var.g;
                    AnimatedEmojiSpan animatedEmojiSpan = d82Var.f;
                    long j2 = currentAnimationTimeMillis - j;
                    TextPaint textPaint = paint;
                    int i = ep4Var2.c;
                    long j3 = currentAnimationTimeMillis;
                    if (j2 >= i || d82Var.b > length) {
                        if (animatedEmojiSpan != null) {
                            animatedEmojiSpan.extraScale = 1.0f;
                        }
                        arrayList.remove(size);
                    } else if (animatedEmojiSpan != null) {
                        animatedEmojiSpan.extraScale = al8.b(j2 / i, ep4Var2.d);
                    } else {
                        int lineForOffset = layout.getLineForOffset(d82Var.a);
                        float primaryHorizontal = layout.getPrimaryHorizontal(d82Var.a);
                        float primaryHorizontal2 = layout.getLineForOffset(d82Var.b) == lineForOffset ? layout.getPrimaryHorizontal(d82Var.b) : primaryHorizontal;
                        if (primaryHorizontal == primaryHorizontal2) {
                            TextPaint textPaint2 = d82Var.e;
                            if (textPaint2 == null) {
                                textPaint2 = textPaint;
                            }
                            float measureText = textPaint2.measureText(text, d82Var.a, d82Var.b);
                            primaryHorizontal2 = layout.isRtlCharAt(d82Var.a) ? primaryHorizontal - measureText : measureText + primaryHorizontal;
                        }
                        d82Var.h = Math.min(primaryHorizontal, primaryHorizontal2) + compoundPaddingLeft;
                        d82Var.j = Math.max(primaryHorizontal, primaryHorizontal2) + compoundPaddingLeft;
                        d82Var.i = layout.getLineTop(lineForOffset) + totalPaddingTop;
                        d82Var.k = layout.getLineBottom(lineForOffset) + totalPaddingTop;
                        d82Var.l = layout.getLineBaseline(lineForOffset) + totalPaddingTop;
                    }
                    size--;
                    e82Var2 = e82Var3;
                    z2 = z4;
                    paint = textPaint;
                    currentAnimationTimeMillis = j3;
                }
                e82Var = e82Var2;
                z3 = !arrayList.isEmpty();
                if (z3) {
                    return;
                }
                this.v = canvas.save();
                e82Var.b(canvas);
                return;
            }
            e82Var2.a();
        }
        e82Var = e82Var2;
        if (z3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0108  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        Layout layout;
        int i5;
        TextPaint textPaint;
        ReplacementSpan replacementSpan;
        boolean z = false;
        float measureText = 0.0f;
        boolean z2;
        ReplacementSpan replacementSpan2;
        boolean z3;
        AnimatedEmojiSpan animatedEmojiSpan;
        this.s = null;
        ArrayList arrayList = this.l;
        arrayList.clear();
        EditTextBoldCursor editTextBoldCursor = this.b;
        if ((editTextBoldCursor.getTransformationMethod() instanceof PasswordTransformationMethod) || i < 0 || i2 < 0 || (i4 = i + i2) > charSequence.length()) {
            return;
        }
        this.s = charSequence.subSequence(i, i4).toString();
        this.t = i;
        if (i2 > 0) {
            ep4 ep4Var = this.n;
            if ((ep4Var.i || ep4Var.j) && editTextBoldCursor.isShown() && (layout = editTextBoldCursor.getLayout()) != null) {
                String charSequence2 = charSequence.toString();
                ni3 ni3Var = de6.i;
                if (ni3Var == null) {
                    ni3Var = new ni3((byte) 15);
                    de6.i = ni3Var;
                }
                BreakIterator breakIterator = (BreakIterator) ni3Var.b;
                ni3Var.c = charSequence2;
                breakIterator.setText(charSequence2);
                TextPaint paint = editTextBoldCursor.getPaint();
                float compoundPaddingLeft = editTextBoldCursor.getCompoundPaddingLeft();
                int totalPaddingTop = editTextBoldCursor.getTotalPaddingTop();
                int scrollY = editTextBoldCursor.getScrollY();
                int lineForVertical = layout.getLineForVertical(scrollY - totalPaddingTop);
                int lineForVertical2 = layout.getLineForVertical((editTextBoldCursor.getHeight() + scrollY) - totalPaddingTop);
                int max = Math.max(ni3Var.p(i), layout.getLineStart(lineForVertical));
                int min = Math.min(i4, layout.getLineEnd(lineForVertical2));
                v30 v30Var = this.h;
                v30Var.c = null;
                int i6 = 0;
                v30Var.a = 0;
                v30Var.d = null;
                v30Var.b = false;
                int i7 = max;
                while (i7 < min && arrayList.size() < 160) {
                    int following = breakIterator.following(i7);
                    int i8 = (following == -1 || following > min) ? min : following;
                    int i9 = i7;
                    while (true) {
                        if (i9 >= i8) {
                            i5 = i6;
                            break;
                        }
                        char charAt = charSequence2.charAt(i9);
                        if (Character.isWhitespace(charAt) || Character.isSpaceChar(charAt)) {
                            i9++;
                            i6 = i6;
                        } else {
                            TextPaint c = v30Var.c(charSequence, i7, i8, paint);
                            boolean z4 = v30Var.b;
                            TextPaint textPaint2 = c != null ? c : paint;
                            boolean z5 = charSequence instanceof Spanned;
                            int i10 = i6;
                            if (z5) {
                                ReplacementSpan[] replacementSpanArr = (ReplacementSpan[]) ((Spanned) charSequence).getSpans(i7, i8, ReplacementSpan.class);
                                textPaint = textPaint2;
                                if (replacementSpanArr.length > 0) {
                                    replacementSpan = replacementSpanArr[i10];
                                    if (replacementSpan == null) {
                                        i5 = i10;
                                        z = z5;
                                        measureText = replacementSpan.getSize(textPaint, charSequence, i7, i8, null);
                                    } else {
                                        i5 = i10;
                                        z = z5;
                                        measureText = textPaint.measureText(charSequence2, i7, i8);
                                    }
                                    float f = measureText;
                                    float primaryHorizontal = layout.getPrimaryHorizontal(i7) + compoundPaddingLeft;
                                    if (layout.isRtlCharAt(i7)) {
                                        primaryHorizontal -= f;
                                    }
                                    float f2 = primaryHorizontal;
                                    int lineForOffset = layout.getLineForOffset(i7);
                                    z2 = z;
                                    String substring = charSequence2.substring(i7, i8);
                                    float lineBaseline = layout.getLineBaseline(lineForOffset) + totalPaddingTop;
                                    float lineTop = layout.getLineTop(lineForOffset) + totalPaddingTop;
                                    float lineTop2 = layout.getLineTop(lineForOffset + 1) + totalPaddingTop;
                                    boolean m = ni3.m(charSequence, i7, i8);
                                    boolean h = ni3.h(charSequence, i7, i8);
                                    if (z2) {
                                        ReplacementSpan[] replacementSpanArr2 = (ReplacementSpan[]) ((Spanned) charSequence).getSpans(i7, i8, ReplacementSpan.class);
                                        int length = replacementSpanArr2.length;
                                        int i11 = i5;
                                        while (i11 < length) {
                                            int i12 = i11;
                                            replacementSpan2 = replacementSpanArr2[i12];
                                            z3 = z2;
                                            if (replacementSpan2 instanceof DynamicDrawableSpan) {
                                                break;
                                            }
                                            i11 = i12 + 1;
                                            z2 = z3;
                                        }
                                    }
                                    z3 = z2;
                                    replacementSpan2 = null;
                                    if (z3) {
                                        AnimatedEmojiSpan[] animatedEmojiSpanArr = (AnimatedEmojiSpan[]) ((Spanned) charSequence).getSpans(i7, i8, AnimatedEmojiSpan.class);
                                        if (animatedEmojiSpanArr.length > 0) {
                                            animatedEmojiSpan = animatedEmojiSpanArr[i5];
                                            arrayList.add(new o62(i7, substring, f2, lineBaseline, f, lineTop, lineTop2, m, h, (DynamicDrawableSpan) replacementSpan2, animatedEmojiSpan, c, z4));
                                        }
                                    }
                                    animatedEmojiSpan = null;
                                    arrayList.add(new o62(i7, substring, f2, lineBaseline, f, lineTop, lineTop2, m, h, (DynamicDrawableSpan) replacementSpan2, animatedEmojiSpan, c, z4));
                                }
                            } else {
                                textPaint = textPaint2;
                            }
                            replacementSpan = null;
                            if (replacementSpan == null) {
                            }
                            float f3 = measureText;
                            float primaryHorizontal2 = layout.getPrimaryHorizontal(i7) + compoundPaddingLeft;
                            if (layout.isRtlCharAt(i7)) {
                            }
                            float f22 = primaryHorizontal2;
                            int lineForOffset2 = layout.getLineForOffset(i7);
                            z2 = z;
                            String substring2 = charSequence2.substring(i7, i8);
                            float lineBaseline2 = layout.getLineBaseline(lineForOffset2) + totalPaddingTop;
                            float lineTop3 = layout.getLineTop(lineForOffset2) + totalPaddingTop;
                            float lineTop22 = layout.getLineTop(lineForOffset2 + 1) + totalPaddingTop;
                            boolean m2 = ni3.m(charSequence, i7, i8);
                            boolean h2 = ni3.h(charSequence, i7, i8);
                            if (z2) {
                            }
                            z3 = z2;
                            replacementSpan2 = null;
                            if (z3) {
                            }
                            animatedEmojiSpan = null;
                            arrayList.add(new o62(i7, substring2, f22, lineBaseline2, f3, lineTop3, lineTop22, m2, h2, (DynamicDrawableSpan) replacementSpan2, animatedEmojiSpan, c, z4));
                        }
                    }
                    i7 = i8;
                    i6 = i5;
                }
            }
        }
    }

    public final void c(ep4 ep4Var) {
        cs4 cs4Var;
        this.n = ep4Var;
        boolean z = this.x;
        boolean z2 = ep4Var.m;
        if (z != z2) {
            this.x = z2;
            this.e.c();
        }
        if (!ep4Var.q) {
            wn5 wn5Var = this.f;
            if (wn5Var.k) {
                wn5Var.k = false;
                wn5Var.g = Float.NaN;
                wn5Var.l = 0L;
                if (wn5Var.j != 0) {
                    EditTextBoldCursor editTextBoldCursor = this.b;
                    if (editTextBoldCursor.getHighlightColor() == 0) {
                        editTextBoldCursor.setHighlightColor(wn5Var.j);
                    }
                }
            }
        }
        if (!ep4Var.i) {
            p62 p62Var = this.d;
            ArrayList arrayList = p62Var.a;
            for (int i = 0; i < arrayList.size(); i++) {
                o62 o62Var = (o62) arrayList.get(i);
                AnimatedEmojiDrawable animatedEmojiDrawable = o62Var.n;
                if (animatedEmojiDrawable != null) {
                    animatedEmojiDrawable.removeView(p62Var.g);
                    o62Var.n = null;
                }
            }
            arrayList.clear();
        }
        if (ep4Var.j || (cs4Var = this.p) == null) {
            return;
        }
        cs4Var.b();
        this.r.a();
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        int following;
        String str4 = this.s;
        this.s = null;
        ArrayList arrayList = this.l;
        e82 e82Var = this.c;
        if (str4 == null || i != this.t || i2 != str4.length() || (i4 = i + i3) > charSequence.length()) {
            e82Var.a();
        } else {
            String charSequence2 = charSequence.toString();
            ni3 ni3Var = de6.i;
            if (ni3Var == null) {
                ni3Var = new ni3((byte) 15);
                de6.i = ni3Var;
            }
            BreakIterator breakIterator = (BreakIterator) ni3Var.b;
            ni3Var.c = charSequence2;
            breakIterator.setText(charSequence2);
            int min = Math.min(str4.length(), i3);
            int i11 = 0;
            while (i11 < min && str4.charAt(i11) == charSequence2.charAt(i + i11)) {
                i11++;
            }
            int i12 = 0;
            while (i12 < min - i11 && str4.charAt((str4.length() - 1) - i12) == charSequence2.charAt((i4 - 1) - i12)) {
                i12++;
            }
            int p = ni3Var.p(i + i11);
            int i13 = i4 - i12;
            if (i13 <= 0) {
                i13 = 0;
            } else if (i13 >= ((String) ni3Var.c).length()) {
                i13 = ((String) ni3Var.c).length();
            } else if (!breakIterator.isBoundary(i13) && (following = breakIterator.following(i13)) != -1) {
                i13 = following;
            }
            int length = str4.length() + (i13 - i3);
            int i14 = length - p;
            int i15 = i13 - p;
            if (i14 != 0 || i15 != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                int i16 = p + i14;
                int i17 = i15 - i14;
                ArrayList arrayList2 = e82Var.a;
                int size2 = arrayList2.size() - 1;
                while (size2 >= 0) {
                    d82 d82Var = (d82) arrayList2.get(size2);
                    int i18 = d82Var.b;
                    int i19 = i14;
                    if (i18 > p) {
                        int i20 = d82Var.a;
                        if (i20 >= i16) {
                            d82Var.a = i20 + i17;
                            d82Var.b = i18 + i17;
                        } else {
                            AnimatedEmojiSpan animatedEmojiSpan2 = d82Var.f;
                            if (animatedEmojiSpan2 != null) {
                                animatedEmojiSpan2.extraScale = 1.0f;
                            }
                            arrayList2.remove(size2);
                        }
                    }
                    size2--;
                    i14 = i19;
                }
                EditTextBoldCursor editTextBoldCursor = this.b;
                if (i14 > 0) {
                    boolean suppressRemoval = false;
                    if (charSequence2.isEmpty()) {
                        long lastClear = this.y;
                        suppressRemoval = lastClear != 0L && currentAnimationTimeMillis - lastClear < 1500L;
                        this.y = 0L;
                    }
                    boolean replacing = i15 > 0;
                    for (int index = arrayList.size() - 1; index >= 0; index--) {
                        int offset = ((o62) arrayList.get(index)).a;
                        if (offset < p || offset >= length) {
                            arrayList.remove(index);
                        }
                    }
                    if (!arrayList.isEmpty() && !suppressRemoval) {
                        boolean overlay = this.n.j && LiteMode.isEnabled(0x20000);
                        boolean overlayOnly = overlay && this.n.k == 4;
                        boolean stagger = overlay && !replacing && arrayList.size() >= 5;
                        if (stagger) {
                            float left = Float.MAX_VALUE;
                            float right = -Float.MAX_VALUE;
                            for (int index = 0; index < arrayList.size(); index++) {
                                o62 item = (o62) arrayList.get(index);
                                left = Math.min(left, item.c);
                                right = Math.max(right, item.c + item.e);
                            }
                            float width = Math.max(1.0f, right - left);
                            float duration = Math.min(900L, arrayList.size() * 14L + 260L);
                            for (int index = 0; index < arrayList.size(); index++) {
                                o62 item = (o62) arrayList.get(index);
                                item.p = Math.round((item.c - left) * duration / width);
                                item.q = Math.max(1L, Math.round(Math.max(1.0f, item.e) * duration / width));
                            }
                        }
                        if ((this.n.i || stagger) && !overlayOnly) {
                            for (int index = 0; index < arrayList.size(); index++) {
                                o62 item = (o62) arrayList.get(index);
                                AnimatedEmojiSpan span = item.k;
                                if (item.m || (item.i && span == null) || this.d.a.size() >= 160) {
                                    continue;
                                }
                                if (span != null) {
                                    int cacheType = span.standard ? 8 : span.cacheType;
                                    if (cacheType < 0) {
                                        cacheType = AnimatedEmojiDrawable.getCacheTypeForEnterView();
                                    }
                                    if (span.documentAbsolutePath != null) {
                                        item.n = AnimatedEmojiDrawable.make(UserConfig.selectedAccount, cacheType,
                                                span.getDocumentId(), span.documentAbsolutePath);
                                    } else {
                                        TLRPC.Document document = span.document;
                                        if (document != null) {
                                            item.n = AnimatedEmojiDrawable.make(UserConfig.selectedAccount, cacheType, document);
                                        } else {
                                            long documentId = span.documentId;
                                            item.n = documentId != 0L ? AnimatedEmojiDrawable.make(UserConfig.selectedAccount, cacheType, documentId) : null;
                                        }
                                    }
                                    if (item.n == null) {
                                        continue;
                                    }
                                    item.n.addView(editTextBoldCursor);
                                }
                                this.d.g = editTextBoldCursor;
                                item.r = currentAnimationTimeMillis + item.p;
                                item.o = replacing || stagger;
                                this.d.a.add(item);
                            }
                        }
                        if (overlay) {
                            if (this.p == null) {
                                this.p = new cs4();
                                this.r = new bs4(this.p);
                            }
                            if (this.p.a(editTextBoldCursor, this.n, arrayList)) {
                                bs4 drawable = this.r;
                                View rootView = editTextBoldCursor.getRootView();
                                WeakReference reference = drawable.d;
                                if (rootView == (reference == null ? null : (ViewGroup) reference.get())) {
                                    drawable.invalidateSelf();
                                } else {
                                    drawable.a();
                                    if (rootView instanceof ViewGroup && editTextBoldCursor.getWindowToken() != null) {
                                        ViewGroup viewGroup = (ViewGroup) rootView;
                                        drawable.d = new WeakReference<>(viewGroup);
                                        drawable.e = 0L;
                                        drawable.setBounds(0, 0, viewGroup.getWidth(), viewGroup.getHeight());
                                        viewGroup.getOverlay().add(drawable);
                                    } else {
                                        drawable.a.b();
                                    }
                                }
                                if (this.n.u) {
                                    editTextBoldCursor.performHapticFeedback(3);
                                }
                            }
                        }
                    }
                }
                ia0 cursor = this.e;
                if (i15 > 0) {
                    Editable text = editTextBoldCursor.getText();
                    TextPaint paint = editTextBoldCursor.getPaint();
                    v30 styles = e82Var.c;
                    styles.c = null;
                    styles.a = 0;
                    styles.d = null;
                    styles.b = false;
                    int start = p;
                    while (start < i13 && arrayList2.size() < 160) {
                        int end = breakIterator.following(start);
                        if (end == -1 || end > i13) {
                            end = i13;
                        }
                        for (int offset = start; offset < end; offset++) {
                            char ch = charSequence2.charAt(offset);
                            if (Character.isWhitespace(ch) || Character.isSpaceChar(ch)) {
                                continue;
                            }
                            TextPaint style = styles.c(text, start, end, paint);
                            if (!styles.b) {
                                if (!ni3.h(text, start, end)) {
                                    arrayList2.add(new d82(start, end, charSequence2.substring(start, end),
                                            ni3.m(text, start, end), style, null, currentAnimationTimeMillis));
                                } else if (yz4.z(text)) {
                                    AnimatedEmojiSpan[] spans = text.getSpans(start, end, AnimatedEmojiSpan.class);
                                    AnimatedEmojiSpan span = spans.length > 0 ? spans[0] : null;
                                    if (span != null) {
                                        span.extraScale = 0.0f;
                                        arrayList2.add(new d82(start, end, null, true, style, span, currentAnimationTimeMillis));
                                    }
                                }
                            }
                            break;
                        }
                        start = end;
                    }
                    boolean foundSpace = false;
                    boolean foundNewline = false;
                    for (int offset = p; offset < i13 && (!foundSpace || !foundNewline); offset++) {
                        char ch = charSequence2.charAt(offset);
                        if (ch == ' ' && !foundSpace) {
                            cursor.p = offset;
                            cursor.q = currentAnimationTimeMillis;
                            foundSpace = true;
                        } else if (ch == '\n' && !foundNewline) {
                            cursor.r = currentAnimationTimeMillis;
                            foundNewline = true;
                        }
                    }
                } else {
                    cursor.s = currentAnimationTimeMillis;
                }
                cursor.v = currentAnimationTimeMillis;
                editTextBoldCursor.invalidate();
            }
        }
        arrayList.clear();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }
}
