package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.widget.TextView;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.Components.UItem;

public final class x74 extends y84 {
    public final MessageObject p;
    public final g84 r;
    public final j94 s;
    public final TextView t;
    public t74 v;
    public boolean w;
    public int x;
    public n74 z;

    static {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x74(BaseFragment baseFragment, MessageObject messageObject) {
        super(baseFragment, false);
        this.p = messageObject;
        Context context = getContext();
        this.r = new g84(context, ((BottomSheet) this).resourcesProvider);
        this.s = new j94(context, ((BottomSheet) this).resourcesProvider);
        TextView makeTextView = TextHelper.makeTextView(context, 13.0f, Theme.key_dialogTextGray3, false, ((BottomSheet) this).resourcesProvider);
        this.t = makeTextView;
        makeTextView.setPadding(AndroidUtilities.dp(22.0f), AndroidUtilities.dp(6.0f), AndroidUtilities.dp(22.0f), AndroidUtilities.dp(8.0f));
        ((y84) this).b.a(null, LocaleController.getString(R.string.OpexgramAiFactCheckTitle));
        ((y84) this).b.b(R.drawable.msg_retry, new gb2(this, baseFragment, messageObject, (byte) 8));
        l0();
        ((y84) this).l = true;
        ((y84) this).c.update(false);
        t74 l = u74.l(baseFragment.getCurrentAccount(), messageObject);
        if (l != null) {
            u0(l);
        } else {
            request();
        }
    }

    public static String t0(String str) {
        return str.replace("**", "").trim();
    }

    public static void v0(BaseFragment baseFragment, MessageObject messageObject) {
        if (baseFragment == null || baseFragment.getContext() == null || messageObject == null) {
            return;
        }
        baseFragment.showDialog(new x74(baseFragment, messageObject));
    }

    public final void m0(ArrayList arrayList) {
        t74 t74Var;
        arrayList.add(UItem.asCustom(((y84) this).b));
        arrayList.add(UItem.asCustom(this.w ? this.r : this.s));
        if (this.w || (t74Var = this.v) == null) {
            return;
        }
        if (!t74Var.l.isEmpty()) {
            x93.s(R.string.OpexgramAiFactCheckSourcesHeader, arrayList);
            for (int i = 0; i < this.v.l.size(); i++) {
                z84 z84Var = (z84) this.v.l.get(i);
                int i2 = i + 100;
                int i3 = R.drawable.msg_link;
                String str = z84Var.a;
                if (TextUtils.isEmpty(str)) {
                    str = z84Var.a();
                }
                String str2 = z84Var.a;
                String str3 = null;
                if (!z84Var.a().equalsIgnoreCase("vertexaisearch.cloud.google.com")) {
                    String a = z84Var.a();
                    if (!TextUtils.isEmpty(str2) && !str2.equalsIgnoreCase(a) && !str2.equalsIgnoreCase("www.".concat(a))) {
                        str3 = a;
                    }
                }
                arrayList.add(UItem.asButton(i2, i3, str, str3));
            }
        }
        arrayList.add(UItem.asCustom(this.t));
    }

    public final void n0() {
        this.x++;
        this.w = false;
        n74 n74Var = this.z;
        if (n74Var != null) {
            n74Var.a = true;
            HttpURLConnection httpURLConnection = n74Var.b;
            if (httpURLConnection != null) {
                n74Var.b = null;
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused) {
                }
            }
            this.z = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(UItem uItem) {
        int i;
        int i2;
        t74 t74Var = this.v;
        if (t74Var == null || (i = uItem.id) < 100 || (i2 = i - 100) >= t74Var.l.size()) {
            return;
        }
        String str = ((z84) this.v.l.get(i2)).b;
        dismiss();
        Browser.openUrl(getContext(), str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x029c, code lost:

        if (android.text.TextUtils.isEmpty(r3) != false) goto L82;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void request() {
        String str;
        long j;
        String a;
        String a2;
        String sb;
        boolean z;
        String l;
        ed1 ed1Var;
        StringBuilder sb2;
        String a3;
        String str2;
        int i = this.x + 1;
        this.x = i;
        this.w = true;
        n74 d = null;
        this.v = null;
        String string = LocaleController.getString(R.string.OpexgramAiFactCheckTitle);
        Pattern pattern = u74.a;
        SharedPreferences sharedPreferences = p74.a;
        String string2 = LocaleController.getString((!p74.h("web_search") || p74.s() == 0) ? R.string.OpexgramAiFactCheckRunningOffline : R.string.OpexgramAiFactCheckRunningWeb);
        y74 y74Var = ((y84) this).b;
        y74Var.a(string2, string);
        y74Var.d.setTextColor(Theme.getColor(Theme.key_player_actionBarSubtitle, y74Var.a));
        y74Var.c(false);
        MessageObject messageObject = this.p;
        TLRPC.Message message = messageObject.messageOwner;
        CharSequence charSequence = message == null ? null : message.message;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = messageObject.messageText;
        }
        g84 g84Var = this.r;
        g84Var.getClass();
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = " ";
        }
        g84Var.setText(Emoji.replaceEmoji(charSequence, g84Var.getPaint().getFontMetricsInt(), false));
        p0(true);
        if (((y84) this).n == null) {
            ((y84) this).n = fh4.b(((BottomSheet) this).containerView, ((BottomSheet) this).resourcesProvider);
        }
        int currentAccount = ((y84) this).a.getCurrentAccount();
        yb ybVar = new yb(this, i, (byte) 15);
        String r = u74.r(messageObject);
        if (TextUtils.isEmpty(r)) {
            sb = null;
            j = -103648171529768L;
        } else {
            StringBuilder sb3 = new StringBuilder("Chat: ");
            long dialogId = messageObject.getDialogId();
            MessagesController messagesController = MessagesController.getInstance(currentAccount);
            if (dialogId > 0) {
                str = "private chat";
            } else {
                TLRPC.Chat chat = messagesController.getChat(Long.valueOf(-dialogId));
                if (chat == null) {
                    str = "group";
                } else {
                    str = li7.a(ChatObject.isChannelAndNotMegaGroup(chat) ? -14235542361640L : -14274197067304L) + chat.title;
                }
            }
            sb3.append(str);
            sb3.append('\n');
            sb3.append("Author: ");
            if (messageObject.isOutOwner()) {
                a = "the user themselves";
                j = -103648171529768L;
            } else {
                j = -103648171529768L;
                long senderId = messageObject.getSenderId();
                if (senderId > 0) {
                    TLRPC.User user = MessagesController.getInstance(currentAccount).getUser(Long.valueOf(senderId));
                    a = user == null ? "someone" : UserObject.getUserName(user);
                } else {
                    TLRPC.Chat chat2 = MessagesController.getInstance(currentAccount).getChat(Long.valueOf(-senderId));
                    a = chat2 == null ? "someone" : chat2.title;
                }
            }
            sb3.append(a);
            sb3.append('\n');
            sb3.append("Posted: ");
            try {
                a2 = LocaleController.getInstance().getFormatterYear().format(messageObject.messageOwner.date * 1000);
            } catch (Throwable unused) {
                a2 = "";
            }
            sb3.append(a2);
            sb3.append('\n');
            MessageObject messageObject2 = messageObject.replyMessageObject;
            if (messageObject2 != null) {
                String r2 = u74.r(messageObject2);
                if (!TextUtils.isEmpty(r2)) {
                    sb3.append("In reply to: ");
                    sb3.append(u74.g(400, r2));
                    sb3.append('\n');
                }
            }
            sb3.append("\nMessage:\n");
            sb3.append(u74.g(2000, r));
            sb = sb3.toString();
        }
        if (TextUtils.isEmpty(sb)) {
            ybVar.a(null, LocaleController.getString(R.string.OpexgramAiFactCheckEmpty));
        } else {
            z = p74.h(li7.a(j)) && p74.s() != 0;
            l = p74.l();
            ed1Var = new ed1();
            sb2 = new StringBuilder("You are a fact checking engine built into a Telegram client. ");
            x93.v(-9867560621608L, -10082308986408L, sb2);
            if (z) {
                sb2.append("Search the web first and rely on recent, primary and reputable sources. ");
            } else {
                sb2.append("You have no web access, so rely on your own knowledge and stay careful. ");
            }
            sb2.append("Today is ");
            try {
                a3 = LocaleController.getInstance().getFormatterYear().format(new Date());
            } catch (Throwable unused2) {
                a3 = "";
            }
            x93.w(-10928417543720L, a3, sb2);
            sb2.append("Write every text field in ");
            try {
                Locale currentLocale = LocaleController.getInstance().getCurrentLocale();
                str2 = currentLocale != null ? currentLocale.getDisplayLanguage(Locale.ENGLISH) : null;
            } catch (Throwable unused3) {
            }
        }
        this.z = d;
        str2 = "English";
        x93.w(-11057266562600L, str2, sb2);
        x93.v(-11070151464488L, -11353619306024L, sb2);
        x93.v(-11615612311080L, -11701511657000L, sb2);
        x93.v(-11959209694760L, -12285627209256L, sb2);
        x93.v(-12513260475944L, -12667879298600L, sb2);
        x93.v(-12947052172840L, -13294944523816L, sb2);
        ed1Var.c = x93.l(sb2, -13668606678568L);
        ed1Var.b(sb);
        ed1Var.a = z;
        ed1Var.b = true;
        d = o74.d(ed1Var, new ez(ybVar, l, currentAccount, messageObject, (byte) 4));
        this.z = d;
    }

    public final void u0(t74 t74Var) {
        r0(Theme.getColor(u74.f(t74Var.a), ((BottomSheet) this).resourcesProvider), this.r);
        this.w = false;
        this.v = t74Var;
        StringBuilder sb = new StringBuilder((CharSequence) u74.u(t74Var.a));
        if (t74Var.b > 0) {
            sb.append(" \u00b7 ");
            sb.append(LocaleController.formatString(R.string.OpexgramAiFactCheckConfidence, Integer.valueOf(t74Var.b)));
        }
        String string = LocaleController.getString(R.string.OpexgramAiFactCheckTitle);
        y74 y74Var = ((y84) this).b;
        y74Var.a(sb, string);
        y74Var.d.setTextColor(Theme.getColor(u74.f(t74Var.a), y74Var.a));
        y74Var.c(true);
        int i = Theme.key_dialogTextBlack;
        j94 j94Var = this.s;
        j94Var.setTextColor(Theme.getColor(i, j94Var.a));
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(t74Var.c)) {
            sb2.append("**");
            sb2.append(t0(t74Var.c));
            sb2.append("**");
        }
        if (!TextUtils.isEmpty(t74Var.d)) {
            if (sb2.length() > 0) {
                sb2.append("\n\n");
            }
            sb2.append(t0(t74Var.d));
        }
        ArrayList arrayList = t74Var.k;
        int size = arrayList.size();
        int i2 = 0;
        boolean z = true;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            if (!TextUtils.isEmpty(str)) {
                if (sb2.length() > 0) {
                    sb2.append(li7.a(z ? -17280674174504L : -17293559076392L));
                }
                sb2.append("\u2022 ");
                sb2.append(t0(str));
                z = false;
            }
        }
        j94Var.c(AndroidUtilities.replaceTags(sb2.toString()));
        this.t.setText(u74.d(t74Var));
        p0(true);
    }
}
