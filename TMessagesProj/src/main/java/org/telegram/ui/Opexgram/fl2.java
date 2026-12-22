package org.telegram.ui.Opexgram;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.utils.CopyUtilities;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.QuoteSpan;

public final class fl2 extends InputConnectionWrapper {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl2(InputConnection inputConnection, Object obj, byte b) {
        super(inputConnection, false);
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        String str;
        switch (this.a) {
            case 1:
                EditTextCaption editTextCaption = (EditTextCaption) this.b;
                SpannableStringBuilder spannableStringBuilder = null;
                if (charSequence != null) {
                    try {
                        if (charSequence.length() >= 2 && !(charSequence instanceof Spannable)) {
                            synchronized (tl4.class) {
                                String str2 = tl4.a;
                                if (str2 != null && str2.contentEquals(charSequence)) {
                                    if (tl4.c != tl4.c()) {
                                        tl4.a();
                                    } else {
                                        str = tl4.b;
                                    }
                                }
                                str = null;
                            }
                            if (str != null) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(CopyUtilities.fromHTML(str));
                                if (TextUtils.equals(spannableStringBuilder2, charSequence)) {
                                    Emoji.replaceEmoji((CharSequence) spannableStringBuilder2, editTextCaption.getPaint().getFontMetricsInt(), false, (int[]) null);
                                    AnimatedEmojiSpan[] animatedEmojiSpanArr = (AnimatedEmojiSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), AnimatedEmojiSpan.class);
                                    if (animatedEmojiSpanArr != null) {
                                        for (AnimatedEmojiSpan animatedEmojiSpan : animatedEmojiSpanArr) {
                                            animatedEmojiSpan.applyFontMetrics(editTextCaption.getPaint().getFontMetricsInt(), AnimatedEmojiDrawable.getCacheTypeForEnterView());
                                        }
                                    }
                                    QuoteSpan.QuoteStyleSpan[] quoteStyleSpanArr = (QuoteSpan.QuoteStyleSpan[]) editTextCaption.getText().getSpans(Math.max(0, editTextCaption.getSelectionStart()), Math.min(editTextCaption.getText().length(), editTextCaption.getSelectionEnd()), QuoteSpan.QuoteStyleSpan.class);
                                    if (quoteStyleSpanArr == null || quoteStyleSpanArr.length <= 0) {
                                        QuoteSpan.normalizeQuotes(spannableStringBuilder2);
                                    } else {
                                        QuoteSpan.QuoteStyleSpan[] quoteStyleSpanArr2 = (QuoteSpan.QuoteStyleSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), QuoteSpan.QuoteStyleSpan.class);
                                        for (int i2 = 0; i2 < quoteStyleSpanArr2.length; i2++) {
                                            spannableStringBuilder2.removeSpan(quoteStyleSpanArr2[i2]);
                                            spannableStringBuilder2.removeSpan(quoteStyleSpanArr2[i2].span);
                                        }
                                    }
                                    spannableStringBuilder = spannableStringBuilder2;
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (spannableStringBuilder != null) {
                    charSequence = spannableStringBuilder;
                }
                return super.commitText(charSequence, i);
            default:
                return super.commitText(charSequence, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        Object[] objArr;
        ResultReceiver resultReceiver;
        switch (this.a) {
            case 0:
                gl2 gl2Var = (gl2) this.b;
                boolean z = false;
                z = false;
                z = false;
                z = false;
                if (bundle != null) {
                    if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                        objArr = false;
                    } else if (TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                        objArr = true;
                    }
                    try {
                        resultReceiver = (ResultReceiver) bundle.getParcelable(objArr != false ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
                        try {
                            Uri uri = (Uri) bundle.getParcelable(objArr != false ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
                            ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(objArr != false ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
                            Uri uri2 = (Uri) bundle.getParcelable(objArr != false ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
                            int i = bundle.getInt(objArr != false ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
                            Bundle bundle2 = (Bundle) bundle.getParcelable(objArr != false ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
                            if (uri != null && clipDescription != null) {
                                z = gl2Var.a(new jl2(uri, clipDescription, uri2), i, bundle2);
                            }
                            if (resultReceiver != null) {
                                resultReceiver.send(z ? 1 : 0, null);
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (resultReceiver != null) {
                                resultReceiver.send(0, null);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        resultReceiver = null;
                    }
                }
                if (z) {
                    return true;
                }
                return super.performPrivateCommand(str, bundle);
            default:
                return super.performPrivateCommand(str, bundle);
        }
    }
}
