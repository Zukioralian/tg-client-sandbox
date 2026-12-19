package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.opengl.GLUtils;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.egl.EGL10;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.SimpleTextView;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.UItem;

public abstract /* synthetic */ class w80 {
    public static void A(int i, int i2, ArrayList arrayList, ArrayList arrayList2) {
        arrayList.add(LocaleController.getString(i));
        arrayList2.add(Integer.valueOf(i2));
    }

    public static void B(int i, ArrayList arrayList, ArrayList arrayList2, Integer num) {
        arrayList.add(LocaleController.getString(i));
        arrayList2.add(num);
    }

    public static int C(Drawable drawable, int i, int i2) {
        return i2 - (drawable.getIntrinsicHeight() / i);
    }

    public static int D(Drawable drawable, int i, int i2) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }

    public static void a(ChatMessageCell chatMessageCell, String str) {
        Browser.openUrl(chatMessageCell.getContext(), str);
    }

    public static boolean b(MessageObject messageObject) {
        return messageObject != null && messageObject.getDialogId() == 1271266957;
    }

    public static float c(float f, float f2, float f3, float f4) {
        return ((f / f2) * f3) + f4;
    }

    public static float d(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) + f3) * f4) + f5;
    }

    public static int e(float f, int i, int i2) {
        return (i - AndroidUtilities.dp(f)) + i2;
    }

    public static int f(Drawable drawable, int i, int i2) {
        return (drawable.getIntrinsicHeight() / i) + i2;
    }

    public static LinearLayout g(Context context, int i, int i2) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(i);
        linearLayout.setGravity(i2);
        return linearLayout;
    }

    public static CharSequence h(SimpleTextView simpleTextView, String str, boolean z) {
        return Emoji.replaceEmoji(str, simpleTextView.getPaint().getFontMetricsInt(), z);
    }

    public static Object i(int i, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i);
    }

    public static Object j(int i, List list) {
        return list.get(list.size() - i);
    }

    public static String k(long j, char c, StringBuilder sb) {
        sb.append(LocaleController.formatNumber(j, c));
        return sb.toString();
    }

    public static String l(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static void n(int i, int i2, ArrayList arrayList, ArrayList arrayList2) {
        arrayList.add(Integer.valueOf(i));
        arrayList2.add(Integer.valueOf(i2));
    }

    public static void o(int i, String str, StringBuilder sb) {
        sb.append(LocaleController.getString(i));
        sb.append(str);
    }

    public static void p(int i, StringBuilder sb) {
        sb.append(i);
        FileLog.d(sb.toString());
    }

    public static void q(int i, ArrayList arrayList) {
        arrayList.add(UItem.asShadow(LocaleController.getString(i)));
    }

    public static void r(int i, ArrayList arrayList, ArrayList arrayList2, Integer num) {
        arrayList.add(Integer.valueOf(i));
        arrayList2.add(num);
    }

    public static void s(int i, AlertDialog.Builder builder, AlertDialog.OnButtonClickListener onButtonClickListener) {
        builder.setPositiveButton(LocaleController.getString(i), onButtonClickListener).show();
    }

    public static void t(int i, LinkSpanDrawable.LinksTextView linksTextView) {
        linksTextView.setText(AndroidUtilities.replaceTags(LocaleController.getString(i)));
    }

    public static void u(ir5 ir5Var) {
        bd5.a().getClass();
        bd5.b(ir5Var);
    }

    public static void v(EGL10 egl10, StringBuilder sb) {
        sb.append(GLUtils.getEGLErrorString(egl10.eglGetError()));
        FileLog.e(sb.toString());
    }

    public static void w(BulletinFactory bulletinFactory, int i) {
        bulletinFactory.createErrorBulletin(LocaleController.getString(i)).show();
    }

    public static /* synthetic */ boolean x(TLRPC.TL_game tL_game) {
        return tL_game != null;
    }

    public static /* synthetic */ boolean y(ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout) {
        return actionBarPopupWindowLayout != null;
    }

    public static int z(Drawable drawable, int i, int i2) {
        return (drawable.getIntrinsicWidth() / i) + i2;
    }
}
