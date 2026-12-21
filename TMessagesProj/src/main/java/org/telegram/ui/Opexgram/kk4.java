package org.telegram.ui.Opexgram;
import android.app.Dialog;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.WeakHashMap;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.LaunchActivity;

public final class kk4 extends Dialog {
    public static boolean f;
    public final FrameLayout a;
    public final di4 b;
    public final yh4 c;
    public boolean d;
    public boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, di4, org.telegram.ui.Components.PasscodeView] */
    public kk4(LaunchActivity launchActivity, String str, yh4 yh4Var) {
        super(launchActivity, R.style.TransparentDialog);
        this.c = yh4Var;
        AndroidUtilities.enableEdgeToEdge(getWindow());
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.a = frameLayout;
        be4 be4Var = new be4((byte) 3);
        WeakHashMap weakHashMap = mw6.a;
        ew6.j(frameLayout, be4Var);
        di4 di4Var = new di4(this, launchActivity, str, (byte) 1);
        this.b = di4Var;
        di4Var.setDelegate(new xx3(this, (byte) 19));
        frameLayout.addView((View) di4Var, LayoutHelper.createFrame(-1, -1, 119));
        ImageView imageView = new ImageView(launchActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_back);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(Theme.createSelectorDrawable(654311423, 1));
        imageView.setContentDescription(LocaleController.getString(R.string.Cancel));
        imageView.setOnClickListener(new d44(this, (byte) 6));
        frameLayout.addView(imageView, LayoutHelper.createFrame(54, 54.0f, 51, 3.0f, 3.0f, 0.0f, 0.0f));
        ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).topMargin = AndroidUtilities.dp(3.0f) + AndroidUtilities.statusBarHeight;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        di4 di4Var = this.b;
        if (di4Var.onBackPressed()) {
            di4Var.dismiss();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        cancel();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 1 && keyEvent.getRepeatCount() == 0) {
            cancel();
        }
        return true;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        cancel();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = this.a;
        setContentView(frameLayout, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = i;
        attributes.softInputMode = 16;
        if (!BuildVars.DEBUG_PRIVATE_VERSION) {
            i |= 8192;
            attributes.flags = i;
        }
        attributes.flags = i | (-2013199104);
        window.setAttributes(attributes);
        frameLayout.setSystemUiVisibility(FontInfo.NUMBER_OF_CHAR_CODES);
        AndroidUtilities.setLightNavigationBar((Dialog) this, false);
    }
}
