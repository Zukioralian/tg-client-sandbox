package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.AvatarSpan;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ButtonSpan;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.TableView;
import org.telegram.ui.Components.UItem;

public final class i94 extends y84 {
    public static final /* synthetic */ int L = 0;
    public ArrayList E;
    public ArrayList F;
    public int G;
    public c84 H;
    public n74 I;
    public boolean J;
    public boolean K;
    public final long p;
    public final long r;
    public final int s;
    public final boolean t;
    public final int v;
    public final FrameLayout w;
    public final h84 x;
    public final j94 z;

    /* JADX WARN: Multi-variable type inference failed */
    public i94(BaseFragment baseFragment, ArrayList arrayList, int i, int i2, String str, String str2) {
        super(baseFragment, false);
        Context context = getContext();
        this.E = arrayList;
        this.s = i;
        int max = Math.max(1, i2);
        this.v = max;
        ChatActivity chatActivity = baseFragment instanceof ChatActivity ? (ChatActivity) baseFragment : null;
        this.p = chatActivity == null ? 0L : chatActivity.getDialogId();
        this.r = chatActivity != null ? chatActivity.getThreadId() : 0L;
        this.t = chatActivity != null && chatActivity.getChatMode() == 0;
        this.F = d94.e(max, this.E);
        ((y84) this).b.a(TextUtils.isEmpty(str2) ? LocaleController.getString(R.string.OpexgramAiSummarySubtitle) : str2, TextUtils.isEmpty(str) ? LocaleController.getString(R.string.OpexgramAiSummaryTitle) : str);
        ((y84) this).b.b(R.drawable.msg_retry, new d44(this, (byte) 4));
        this.w = new FrameLayout(context);
        this.x = new h84(context, baseFragment.getCurrentAccount(), ((BottomSheet) this).resourcesProvider);
        this.z = new j94(context, ((BottomSheet) this).resourcesProvider);
        l0();
        w0();
        ((y84) this).l = true;
        ((y84) this).c.update(false);
        u0();
    }

    public static String v0(String str) {
        String string = LocaleController.getString(R.string.OpexgramAiSummaryFailed);
        if (TextUtils.isEmpty(str)) {
            return string;
        }
        StringBuilder n = nv1.n(string);
        n.append("\n");
        n.append(str);
        return n.toString();
    }

    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramAiSummaryShort);
    }

    public final void m0(ArrayList arrayList) {
        arrayList.add(UItem.asCustom(((y84) this).b));
        arrayList.add(UItem.asCustom(this.w));
        arrayList.add(UItem.asCustom(this.J ? this.x : this.z));
    }

    public final void n0() {
        this.G++;
        this.J = false;
        c84 c84Var = this.H;
        if (c84Var != null) {
            c84Var.c = true;
            this.H = null;
        }
        n74 n74Var = this.I;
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
            this.I = null;
        }
    }

    public final void t0() {
        this.F = d94.e(this.v, this.E);
        w0();
        String str = (d94.c != null && d94.a == this.p && TextUtils.equals(d94.b, d94.d(this.F))) ? d94.c : null;
        if (TextUtils.isEmpty(str)) {
            x0();
        } else {
            this.G++;
            z0(str, false);
        }
    }

    public final void u0() {
        int i;
        int i2;
        if (this.E.size() >= this.v || !this.t || this.s <= 0) {
            t0();
            return;
        }
        int i3 = this.G + 1;
        this.G = i3;
        y0();
        int currentAccount = ((y84) this).a.getCurrentAccount();
        h94 h94Var = new h94(this, i3);
        c84 c84Var = new c84(200000);
        TLRPC.InputPeer inputPeer = MessagesController.getInstance(currentAccount).getInputPeer(this.p);
        if (inputPeer == null || (i = this.s) <= 0 || (i2 = this.v) <= 0) {
            h94Var.a(null, null);
        } else {
            d84.a(currentAccount, i, i2, 0, this.r, null, h94Var, c84Var, new ArrayList(), inputPeer);
        }
        this.H = c84Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0() {
        String a;
        int i;
        int currentAccount = ((y84) this).a.getCurrentAccount();
        FrameLayout frameLayout = this.w;
        frameLayout.removeAllViews();
        Context context = getContext();
        ArrayList arrayList = this.F;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        c94 c94Var = new c94(currentAccount, this.p, arrayList);
        Theme.ResourcesProvider resourcesProvider = ((BottomSheet) this).resourcesProvider;
        TableView tableView = new TableView(context, resourcesProvider);
        boolean z = c94Var.a;
        int i2 = c94Var.b;
        ArrayList arrayList2 = c94Var.h;
        if (z) {
            tableView.addRow(LocaleController.getString(R.string.OpexgramAiSummaryStatPosts), String.valueOf(i2));
            int i3 = c94Var.d;
            if (i3 > 0) {
                tableView.addRow(LocaleController.getString(R.string.OpexgramAiSummaryStatViews), LocaleController.formatShortNumber(i3, null));
            }
            int i4 = c94Var.e;
            if (i4 > 0) {
                tableView.addRow(LocaleController.getString(R.string.OpexgramAiSummaryStatReactions), LocaleController.formatShortNumber(i4, null));
            }
        } else {
            tableView.addRow(LocaleController.getString(R.string.OpexgramAiSummaryStatMessages), String.valueOf(i2));
            tableView.addRow(LocaleController.getString(R.string.OpexgramAiSummaryStatPeople), String.valueOf(arrayList2.size()));
            int i5 = c94Var.c;
            if (i5 > 0) {
                tableView.addRow(LocaleController.getString(R.string.OpexgramAiSummaryStatMentions), String.valueOf(i5));
            }
        }
        String string = LocaleController.getString(R.string.OpexgramAiSummaryStatSpan);
        int i6 = c94Var.f;
        if (i6 <= 0 || (i = c94Var.g) <= 0) {
            a = "\u2014";
        } else {
            int max = Math.max(1, (i - i6) / 60);
            if (max < 60) {
                a = LocaleController.formatPluralString("Minutes", max, new Object[0]);
            } else {
                int i7 = max / 60;
                a = i7 < 24 ? LocaleController.formatPluralString("Hours", i7, new Object[0]) : LocaleController.formatPluralString("Days", i7 / 24, new Object[0]);
            }
        }
        tableView.addRow(string, a);
        if (!z && arrayList2.size() >= 2) {
            a94 a94Var = (a94) arrayList2.get(0);
            ButtonSpan.TextViewButtons textViewButtons = new ButtonSpan.TextViewButtons(context, resourcesProvider);
            textViewButtons.setPadding(AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f), AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f));
            textViewButtons.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider));
            textViewButtons.setTextSize(1, 14.0f);
            textViewButtons.setSingleLine(true);
            textViewButtons.setEllipsize(TextUtils.TruncateAt.END);
            textViewButtons.setDisablePaddingsOffsetY(true);
            AvatarSpan avatarSpan = new AvatarSpan(textViewButtons, currentAccount, 24.0f);
            TLRPC.User user = a94Var.a;
            if (user != null) {
                avatarSpan.setUser(user);
            } else {
                TLRPC.Chat chat = a94Var.b;
                if (chat != null) {
                    avatarSpan.setChat(chat);
                }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(avatarSpan, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) a94Var.c).append((CharSequence) " \u00b7 ").append((CharSequence) LocaleController.formatPluralString("OpexgramAiSummaryMessages", a94Var.d, new Object[0]));
            textViewButtons.setText(Emoji.replaceEmoji(spannableStringBuilder, textViewButtons.getPaint().getFontMetricsInt(), false));
            tableView.addRowUnpadded(LocaleController.getString(R.string.OpexgramAiSummaryTop), textViewButtons);
        }
        frameLayout.addView((View) tableView, (ViewGroup.LayoutParams) LayoutHelper.createFrame(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 4.0f));
    }

    public final void x0() {
        String a;
        String a2;
        n74 e;
        int i = this.G + 1;
        this.G = i;
        y0();
        int currentAccount = ((y84) this).a.getCurrentAccount();
        ArrayList arrayList = this.F;
        h94 h94Var = new h94(this, i);
        String d = d94.d(arrayList);
        long j = this.p;
        if (arrayList == null || arrayList.isEmpty()) {
            a = "";
        } else {
            boolean b = c94.b(currentAccount, j);
            ArrayList arrayList2 = new ArrayList();
            int i2 = 0;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                MessageObject messageObject = (MessageObject) arrayList.get(size);
                String f = d94.f(messageObject);
                if (!TextUtils.isEmpty(f)) {
                    if (!b) {
                        f = d94.c(currentAccount, messageObject) + ": " + f;
                    }
                    int length = f.length() + 1 + i2;
                    if (length > 200000) {
                        break;
                    }
                    arrayList2.add(f);
                    i2 = length;
                }
            }
            StringBuilder sb = new StringBuilder();
            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                if (b) {
                    sb.append("Post ");
                    sb.append(arrayList2.size() - size2);
                    sb.append(": ");
                }
                sb.append((String) arrayList2.get(size2));
                sb.append('\n');
            }
            a = sb.toString().trim();
        }
        if (TextUtils.isEmpty(a)) {
            e = null;
            h94Var.b(null, "empty");
        } else {
            boolean b2 = c94.b(currentAccount, j);
            SharedPreferences sharedPreferences = p74.a;
            String x = p74.x("summary_prompt", "");
            if (TextUtils.isEmpty(x)) {
                x = d94.a(b2);
            }
            int size3 = arrayList.size();
            StringBuilder sb2 = new StringBuilder(li7.a(b2 ? -27017365034536L : -27060314707496L));
            MessagesController messagesController = MessagesController.getInstance(currentAccount);
            if (j > 0) {
                TLRPC.User user = messagesController.getUser(Long.valueOf(j));
                a2 = user == null ? "" : UserObject.getUserName(user);
            } else {
                TLRPC.Chat chat = messagesController.getChat(Long.valueOf(-j));
                a2 = chat == null ? "" : chat.title;
            }
            sb2.append(a2);
            sb2.append('\n');
            sb2.append(li7.a(b2 ? -27090379478568L : -27154803988008L));
            sb2.append(size3);
            sb2.append("\n\n");
            sb2.append(a);
            e = o74.e(x, sb2.toString(), new r10(j, d, h94Var));
        }
        this.I = e;
    }

    public final void y0() {
        this.J = true;
        ((y84) this).b.c(false);
        h84 h84Var = this.x;
        h84Var.c = 0;
        h84Var.a.setText(LocaleController.getString(h84.d[0]), false);
        e74 e74Var = h84Var.b;
        AndroidUtilities.cancelRunOnUIThread(e74Var);
        if (h84Var.isAttachedToWindow()) {
            AndroidUtilities.runOnUIThread(e74Var, 2400L);
        }
        p0(true);
        if (((y84) this).n == null) {
            ((y84) this).n = fh4.b(((BottomSheet) this).containerView, ((BottomSheet) this).resourcesProvider);
        }
    }

    public final void z0(String str, boolean z) {
        if (z) {
            eh4 eh4Var = ((y84) this).n;
            if (eh4Var != null) {
                eh4Var.c(true);
                ((y84) this).n = null;
            }
        } else {
            r0(0, this.x);
        }
        this.J = false;
        ((y84) this).b.c(true);
        int i = z ? Theme.key_dialogTextGray3 : Theme.key_dialogTextBlack;
        j94 j94Var = this.z;
        j94Var.setTextColor(Theme.getColor(i, j94Var.a));
        if (!z) {
            str = j94.b(str);
        }
        j94Var.c(str);
        p0(true);
        j94Var.animate().cancel();
        j94Var.setAlpha(0.0f);
        j94Var.setTranslationY(AndroidUtilities.dp(8.0f));
        x93.y(j94Var.animate().alpha(1.0f).translationY(0.0f), CubicBezierInterpolator.EASE_OUT_QUINT, 260L);
    }
}
