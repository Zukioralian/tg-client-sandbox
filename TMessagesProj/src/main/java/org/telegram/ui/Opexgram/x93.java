package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;

import java.util.ArrayList;

public abstract /* synthetic */ class x93 {
    public static boolean A(String str, long j, SharedPreferences sharedPreferences, boolean z) {
        return sharedPreferences.getBoolean(str + j, z);
    }

    public static float B(float f, float f2, float f3) {
        return (AndroidUtilities.dpf2(f) * f2) + f3;
    }

    public static int C(float f, int i, int i2) {
        return (i - AndroidUtilities.dp(f)) - i2;
    }

    public static void D(int i, int i2, ArrayList<UItem> arrayList) {
        arrayList.add(UItem.asButton(i2, LocaleController.getString(i)));
    }

    public static /* synthetic */ int E(String str) {
        if (str != null) {
            if (str.equals("GET")) return 1;
            if (str.equals("PUT")) return 2;
            if (str.equals("POST")) return 3;
            if (str.equals("DELETE")) return 4;
            if (str.equals("HEAD")) return 5;
            if (str.equals("OPTIONS")) return 6;
            if (str.equals("TRACE")) return 7;
            if (str.equals("CONNECT")) return 8;
            if (str.equals("PATCH")) return 9;
            if (str.equals("PROPFIND")) return 10;
            if (str.equals("PROPPATCH")) return 11;
            if (str.equals("MKCOL")) return 12;
            if (str.equals("MOVE")) return 13;
            if (str.equals("COPY")) return 14;
            if (str.equals("LOCK")) return 15;
            if (str.equals("UNLOCK")) return 16;
            bq2.j("No enum constant fi.iki.elonen.NanoHTTPD.Method.".concat(str));
            return 0;
        }
        f67.j("Name is null");
        return 0;
    }

    public static int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return E(str);
        } catch (IllegalArgumentException unused) {
            return 0;
        }
    }

    public static float b(float f, float f2, float f3) {
        return Utilities.clamp01((f - f2) / f3);
    }

    public static float c(float f, float f2, float f3, float f4) {
        return ((f * f2) / f3) + f4;
    }

    public static int d(float f, int i, int i2) {
        return Math.max(i2, AndroidUtilities.dp(f) + i);
    }

    public static int e(int i, int i2, int i3, int i4) {
        return jv0.h(i) + i2 + i3 + i4;
    }

    public static SharedPreferences.Editor f(SharedPreferences.Editor editor, String str, String str2, String str3, String str4) {
        return editor.remove(str).remove(str2).remove(str3).remove(str4);
    }

    public static String g(long j, long j2, StringBuilder sb) {
        sb.append(NotificationsController.getSharedPrefKey(j, j2));
        return sb.toString();
    }

    public static String h(long j, String str) {
        return str + j;
    }

    public static String i(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String j(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String k(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static void w(long j, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(li7.a(j));
    }

    public static String l(StringBuilder sb, long j) {
        sb.append(li7.a(j));
        return sb.toString();
    }

    public static ArrayList m(long j, m33 m33Var) {
        ArrayList arrayList = new ArrayList();
        m33Var.k(j, arrayList);
        return arrayList;
    }

    public static ArrayList<MessageObject> n(MessageObject messageObject) {
        ArrayList<MessageObject> arrayList = new ArrayList<>();
        arrayList.add(messageObject);
        return arrayList;
    }

    public static TLRPC.EncryptedChat o(MessagesController messagesController, long j) {
        return messagesController.getEncryptedChat(Integer.valueOf(DialogObject.getEncryptedChatId(j)));
    }

    public static AlertDialog p(int i, AlertDialog.Builder builder, AlertDialog.OnButtonClickListener onButtonClickListener) {
        builder.setNegativeButton(LocaleController.getString(i), onButtonClickListener);
        return builder.create();
    }

    public static RecyclerListView.Holder q(View view, View view2, int i, int i2) {
        view.setLayoutParams(new m95(i, i2));
        return new RecyclerListView.Holder(view2);
    }

    public static void r(int i, int i2, ArrayList<UItem> arrayList) {
        arrayList.add(UItem.asShadow(i2, LocaleController.getString(i)));
    }

    public static void s(int i, ArrayList<UItem> arrayList) {
        arrayList.add(UItem.asHeader(LocaleController.getString(i)));
    }

    public static void t(int i, BulletinFactory bulletinFactory, int i2) {
        bulletinFactory.createSimpleBulletin(i2, LocaleController.getString(i)).show();
    }

    public static void u(int i, Object[] objArr, BulletinFactory bulletinFactory, int i2) {
        bulletinFactory.createSimpleBulletin(i2, LocaleController.formatString(i, objArr)).show();
    }

    public static void x(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void y(ViewPropertyAnimator viewPropertyAnimator, CubicBezierInterpolator cubicBezierInterpolator, long j) {
        viewPropertyAnimator.setInterpolator(cubicBezierInterpolator).setDuration(j).start();
    }

    public static void z(TextView textView, int i, float f) {
        textView.setTextSize(i, f);
        textView.setTypeface(AndroidUtilities.bold());
    }


    public static void v(long j, long j2, StringBuilder sb) {
        sb.append(li7.a(j));
        sb.append(li7.a(j2));
    }
}
