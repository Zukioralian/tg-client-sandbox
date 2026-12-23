package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.opexgram.core.OpexgramSecrets;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.LocaleController;

import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.OutlineTextContainerView;
import org.telegram.ui.Components.SlideView;

public final class wc4 extends SlideView {
    public final vc4 a;
    public final FrameLayout b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final OutlineTextContainerView f;
    public final EditTextBoldCursor h;
    public final TextView l;
    public boolean n;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wc4(Context context, vc4 vc4Var) {
        super(context);
        int i;
        this.a = vc4Var;
        setOrientation(1);
        setGravity(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_bot);
        frameLayout.addView(imageView, LayoutHelper.createFrame(40, 40, 17));
        if (!AndroidUtilities.isSmallScreen()) {
            Point point = AndroidUtilities.displaySize;
            if (point.x <= point.y || AndroidUtilities.isTablet()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, LayoutHelper.createLinear(72, 72, 1, 0, 8, 0, 0));
                TextView textView = new TextView(context);
                this.d = textView;
                x93.z(textView, 1, 18.0f);
                textView.setText(LocaleController.getString(R.string.OpexgramBotLoginTitle));
                textView.setGravity(17);
                textView.setLineSpacing(AndroidUtilities.dp(2.0f), 1.0f);
                addView(textView, LayoutHelper.createLinear(-1, -2, 1, 32, 18, 32, 0));
                TextView textView2 = new TextView(context);
                this.e = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(AndroidUtilities.dp(2.0f), 1.0f);
                textView2.setText(LocaleController.getString(R.string.OpexgramBotLoginInfo));
                addView(textView2, LayoutHelper.createLinear(-1, -2, 1, 24, 8, 24, 0));
                OutlineTextContainerView outlineTextContainerView = new OutlineTextContainerView(context);
                this.f = outlineTextContainerView;
                outlineTextContainerView.setText(LocaleController.getString(R.string.OpexgramBotToken));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.h = editTextBoldCursor;
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setCursorSize(AndroidUtilities.dp(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setTextSize(1, 17.0f);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setInputType(145);
                editTextBoldCursor.setImeOptions(268435462);
                editTextBoldCursor.setGravity(!LocaleController.isRTL ? 5 : 3);
                editTextBoldCursor.setPadding(0, AndroidUtilities.dp(16.0f), 0, AndroidUtilities.dp(16.0f));
                editTextBoldCursor.setOnFocusChangeListener(new v10(this, (byte) 14));
                editTextBoldCursor.setOnEditorActionListener(new x4(this, (byte) 16));
                editTextBoldCursor.addTextChangedListener(new uc4(this, (byte) 0));
                outlineTextContainerView.attachEditText(editTextBoldCursor);
                outlineTextContainerView.addView(editTextBoldCursor, LayoutHelper.createFrame(-1, -2.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
                TextView textView3 = new TextView(context);
                this.l = textView3;
                textView3.setText(LocaleController.getString(R.string.Paste));
                textView3.setTextSize(1, 14.0f);
                textView3.setTypeface(AndroidUtilities.bold());
                textView3.setPadding(AndroidUtilities.dp(10.0f), AndroidUtilities.dp(5.0f), AndroidUtilities.dp(10.0f), AndroidUtilities.dp(5.0f));
                textView3.setOnClickListener(new d44(this, (byte) 5));
                outlineTextContainerView.addView(textView3, LayoutHelper.createFrame(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                addView((View) outlineTextContainerView, LayoutHelper.createLinear(-1, -2, 1, 16, 24, 16, 0));
                updateColors();
                a();
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, LayoutHelper.createLinear(72, 72, 1, 0, 8, 0, 0));
        TextView textView4 = new TextView(context);
        this.d = textView4;
        x93.z(textView4, 1, 18.0f);
        textView4.setText(LocaleController.getString(R.string.OpexgramBotLoginTitle));
        textView4.setGravity(17);
        textView4.setLineSpacing(AndroidUtilities.dp(2.0f), 1.0f);
        addView(textView4, LayoutHelper.createLinear(-1, -2, 1, 32, 18, 32, 0));
        TextView textView22 = new TextView(context);
        this.e = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(AndroidUtilities.dp(2.0f), 1.0f);
        textView22.setText(LocaleController.getString(R.string.OpexgramBotLoginInfo));
        addView(textView22, LayoutHelper.createLinear(-1, -2, 1, 24, 8, 24, 0));
        OutlineTextContainerView outlineTextContainerView2 = new OutlineTextContainerView(context);
        this.f = outlineTextContainerView2;
        outlineTextContainerView2.setText(LocaleController.getString(R.string.OpexgramBotToken));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.h = editTextBoldCursor2;
        editTextBoldCursor2.setBackground(null);
        editTextBoldCursor2.setCursorSize(AndroidUtilities.dp(20.0f));
        editTextBoldCursor2.setCursorWidth(1.5f);
        editTextBoldCursor2.setTextSize(1, 17.0f);
        editTextBoldCursor2.setMaxLines(1);
        editTextBoldCursor2.setSingleLine(true);
        editTextBoldCursor2.setInputType(145);
        editTextBoldCursor2.setImeOptions(268435462);
        editTextBoldCursor2.setGravity(!LocaleController.isRTL ? 5 : 3);
        editTextBoldCursor2.setPadding(0, AndroidUtilities.dp(16.0f), 0, AndroidUtilities.dp(16.0f));
        editTextBoldCursor2.setOnFocusChangeListener(new v10(this, (byte) 14));
        editTextBoldCursor2.setOnEditorActionListener(new x4(this, (byte) 16));
        editTextBoldCursor2.addTextChangedListener(new uc4(this, (byte) 0));
        outlineTextContainerView2.attachEditText(editTextBoldCursor2);
        outlineTextContainerView2.addView(editTextBoldCursor2, LayoutHelper.createFrame(-1, -2.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        TextView textView32 = new TextView(context);
        this.l = textView32;
        textView32.setText(LocaleController.getString(R.string.Paste));
        textView32.setTextSize(1, 14.0f);
        textView32.setTypeface(AndroidUtilities.bold());
        textView32.setPadding(AndroidUtilities.dp(10.0f), AndroidUtilities.dp(5.0f), AndroidUtilities.dp(10.0f), AndroidUtilities.dp(5.0f));
        textView32.setOnClickListener(new d44(this, (byte) 5));
        outlineTextContainerView2.addView(textView32, LayoutHelper.createFrame(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        addView((View) outlineTextContainerView2, LayoutHelper.createLinear(-1, -2, 1, 16, 24, 16, 0));
        updateColors();
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ClipboardManager clipboardManager;
        ClipDescription primaryClipDescription;
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor.length() == 0) {
            try {
                clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            } catch (Throwable unused) {
            }
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
                if (primaryClipDescription.hasMimeType("text/plain")) {
                    z = true;
                    this.l.setVisibility(z ? 0 : 8);
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    int dp = AndroidUtilities.dp(!z ? 92.0f : 16.0f);
                    if (marginLayoutParams != null || marginLayoutParams.rightMargin == dp) {
                    }
                    marginLayoutParams.rightMargin = dp;
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    return;
                }
            }
        }
        z = false;
        this.l.setVisibility(z ? 0 : 8);
        marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
        int dp2 = AndroidUtilities.dp(!z ? 92.0f : 16.0f);
        if (marginLayoutParams != null) {
        }
    }

    @Override // org.telegram.ui.Components.SlideView
    public String getHeaderName() {
        return LocaleController.getString(R.string.OpexgramBotLoginTitle);
    }

    @Override // org.telegram.ui.Components.SlideView
    public final boolean needBackButton() {
        return true;
    }

    @Override // org.telegram.ui.Components.SlideView
    public final boolean onBackPressed(boolean z) {
        this.n = false;
        this.h.setText("");
        return true;
    }

    @Override // org.telegram.ui.Components.SlideView
    public final void onCancelPressed() {
        this.n = false;
    }

    @Override // org.telegram.ui.Components.SlideView
    public final void onHide() {
        super.onHide();
        AndroidUtilities.hideKeyboard(this.h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0077, code lost:

        if (r6 <= 0) goto L42;
     */
    @Override // org.telegram.ui.Components.SlideView
    /* renamed from: onNextPressed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void lambda$onNextPressed$17(String str) {
        long j;
        int indexOf;
        if (this.n) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.h;
        String a = tc4.a(editTextBoldCursor.getText());
        if (!TextUtils.isEmpty(a) && (indexOf = a.indexOf(58)) >= 4 && indexOf <= 19) {
            int i = 0;
            while (true) {
                if (i < indexOf) {
                    char charAt = a.charAt(i);
                    if (charAt < '0' || charAt > '9') {
                        break;
                    } else {
                        i++;
                    }
                } else if ((a.length() - indexOf) - 1 >= 20) {
                    int i2 = indexOf + 1;
                    while (true) {
                        if (i2 < a.length()) {
                            char charAt2 = a.charAt(i2);
                            if ((charAt2 < '0' || charAt2 > '9') && ((charAt2 < 'a' || charAt2 > 'z') && !((charAt2 >= 'A' && charAt2 <= 'Z') || charAt2 == '_' || charAt2 == '-'))) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            try {
                                j = Long.parseLong(a.substring(0, indexOf));
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            }
        }
        j = 0;
        vc4 vc4Var = this.a;
        if (j == 0) {
            vc4Var.showFieldError(this.f);
            return;
        }
        int i3 = -1;
        if (j != 0) {
            int i4 = 0;
            while (true) {
                if (i4 >= 5) {
                    break;
                }
                UserConfig userConfig = UserConfig.getInstance(i4);
                if (userConfig.isClientActivated() && userConfig.getClientUserId() == j) {
                    i3 = i4;
                    break;
                }
                i4++;
            }
        }
        if (i3 >= 0) {
            vc4Var.onAlreadyLoggedIn(i3);
            return;
        }
        this.n = true;
        AndroidUtilities.hideKeyboard(editTextBoldCursor);
        int account = vc4Var.getAccount();
        xx3 xx3Var = new xx3(this, (byte) 14);
        ConnectionsManager.getInstance(account).cleanup(false);
        pc6 pc6Var = new pc6();
        pc6Var.a = BuildVars.APP_ID;
        pc6Var.b = OpexgramSecrets.b();
        pc6Var.c = a;
        vc4Var.showProgress(ConnectionsManager.getInstance(account).sendRequest(pc6Var, new gn3(xx3Var, (byte) 9), 27));
    }

    @Override // org.telegram.ui.Components.SlideView
    public final void onShow() {
        super.onShow();
        this.n = false;
        a();
        AndroidUtilities.runOnUIThread(new e74(this, (byte) 5), 120L);
    }

    @Override // org.telegram.ui.Components.SlideView
    public final void updateColors() {
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteBlueText4);
        this.b.setBackground(Theme.createCircleDrawable(AndroidUtilities.dp(72.0f), Theme.multAlpha(color, Theme.isCurrentThemeDark() ? 0.18f : 0.1f)));
        this.c.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        int i = Theme.key_windowBackgroundWhiteBlackText;
        this.d.setTextColor(Theme.getColor(i));
        this.e.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText6));
        int color2 = Theme.getColor(i);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setTextColor(color2);
        editTextBoldCursor.setCursorColor(Theme.getColor(i));
        editTextBoldCursor.setHintTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteHintText));
        TextView textView = this.l;
        textView.setTextColor(color);
        textView.setBackground(Theme.createSelectorDrawable(Theme.getColor(Theme.key_listSelector), 7));
        this.f.updateColor();
    }

    @Override // org.telegram.ui.Components.SlideView
    public final void restoreStateParams(Bundle bundle) {
    }

    @Override // org.telegram.ui.Components.SlideView
    public final void saveStateParams(Bundle bundle) {
    }
}
