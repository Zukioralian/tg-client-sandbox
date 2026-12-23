package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.content.Context;
import android.os.StatFs;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AvatarDrawable;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.BottomSheetWithRecyclerListView;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public final class mo0 extends BottomSheetWithRecyclerListView {
    public static final int[] x = {1, 2, 3};
    public static final int[] z = {1, 2, 4, 8, 16, 32, 64};
    public final BaseFragment a;
    public final zp0 b;
    public final LinearLayout c;
    public final String d;
    public UniversalAdapter e;
    public int f;
    public int h;
    public int l;
    public boolean n;
    public int p;
    public int r;
    public int s;
    public boolean t;
    public int v;
    public int w;

    /* JADX WARN: Multi-variable type inference failed */
    public mo0(BaseFragment baseFragment, zp0 zp0Var) {
        super(baseFragment.getParentActivity(), baseFragment, false, true, false, false, false, BottomSheetWithRecyclerListView.ActionBarType.SLIDING, baseFragment.getResourceProvider());
        float f;
        TextView textView;
        String string;
        long j;
        File filesDirFixed;
        this.a = baseFragment;
        this.b = zp0Var;
        int i = df4.b().getInt("format", 1) & 3;
        this.f = i == 0 ? 1 : i;
        int i2 = df4.b().getInt("media_types", 1) & 127;
        this.h = i2;
        this.l = i2 == 0 ? 1 : i2;
        this.p = Math.max(0, Math.min(7, df4.b().getInt("size_limit_step", 1)));
        this.r = Math.max(0, Math.min(7, df4.b().getInt("message_limit_step", 7)));
        this.s = Math.max(0, df4.b().getInt("message_limit_custom", 0));
        this.t = df4.b().getBoolean("use_takeout", true);
        ((BottomSheetWithRecyclerListView) this).ignoreTouchActionBar = false;
        ((BottomSheetWithRecyclerListView) this).centerTitle = true;
        ((BottomSheetWithRecyclerListView) this).headerMoveTop = AndroidUtilities.dp(12.0f);
        setShowHandle(true);
        ((BottomSheetWithRecyclerListView) this).actionBar.setTitle(getTitle());
        setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray, ((BottomSheet) this).resourcesProvider));
        Context context = getContext();
        LinearLayout g = w80.g(context, 1, 1);
        g.setPadding(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(4.0f), AndroidUtilities.dp(16.0f), AndroidUtilities.dp(6.0f));
        View backupImageView = new BackupImageView(context);
        g.addView(backupImageView, LayoutHelper.createLinear(72, 72, 1));
        TextView makeTextView = TextHelper.makeTextView(context, 18.0f, Theme.key_windowBackgroundWhiteBlackText, true, ((BottomSheet) this).resourcesProvider);
        makeTextView.setGravity(17);
        makeTextView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        makeTextView.setEllipsize(truncateAt);
        g.addView(makeTextView, LayoutHelper.createLinear(-1, -2, 0.0f, 10.0f, 0.0f, 0.0f));
        TextView makeTextView2 = TextHelper.makeTextView(context, 14.0f, Theme.key_windowBackgroundWhiteGrayText, false, ((BottomSheet) this).resourcesProvider);
        makeTextView2.setGravity(17);
        makeTextView2.setSingleLine(true);
        makeTextView2.setEllipsize(truncateAt);
        g.addView(makeTextView2, LayoutHelper.createLinear(-1, -2, 0.0f, 2.0f, 0.0f, 0.0f));
        int i3 = zp0Var.a;
        String str = zp0Var.f;
        String str2 = zp0Var.e;
        MessagesController messagesController = MessagesController.getInstance(i3);
        AvatarDrawable avatarDrawable = new AvatarDrawable();
        backupImageView.setRoundRadius(AndroidUtilities.dp(36.0f));
        String str3 = null;
        if (zp0Var.g == 1) {
            avatarDrawable.setAvatarType(1);
            backupImageView.setImageDrawable(avatarDrawable);
            f = 12.0f;
            textView = makeTextView2;
            str = str2;
            str2 = null;
        } else {
            f = 12.0f;
            textView = makeTextView2;
            long j2 = zp0Var.b;
            if (j2 > 0) {
                TLRPC.User user = messagesController.getUser(Long.valueOf(j2));
                avatarDrawable.setInfo(i3, user);
                backupImageView.setForUserOrChat(user, avatarDrawable);
                if (user != null) {
                    string = user.bot ? LocaleController.getString(R.string.Bot) : LocaleController.formatUserStatus(i3, user);
                    str = str2;
                    str2 = string;
                }
                string = null;
                str = str2;
                str2 = string;
            } else {
                TLRPC.Chat chat = messagesController.getChat(Long.valueOf(-j2));
                avatarDrawable.setInfo(i3, chat);
                backupImageView.setForUserOrChat(chat, avatarDrawable);
                if (ChatObject.isForum(chat)) {
                    backupImageView.setRoundRadius(AndroidUtilities.dp(21.6f));
                }
                if (zp0Var.c == 0 || TextUtils.isEmpty(str)) {
                    TLRPC.ChatFull chatFull = chat == null ? null : messagesController.getChatFull(chat.id);
                    if (chat != null) {
                        boolean isChannelAndNotMegaGroup = ChatObject.isChannelAndNotMegaGroup(chat);
                        int i4 = (chatFull == null || (i4 = chatFull.participants_count) <= 0) ? chat.participants_count : i4;
                        if (i4 > 0) {
                            string = LocaleController.formatPluralStringComma(li7.a(isChannelAndNotMegaGroup ? -53873795536424L : -53925335143976L), i4);
                        } else if (ChatObject.isPublic(chat)) {
                            string = LocaleController.getString(isChannelAndNotMegaGroup ? R.string.ChannelPublic : R.string.MegaPublic);
                        } else {
                            string = LocaleController.getString(isChannelAndNotMegaGroup ? R.string.ChannelPrivate : R.string.MegaPrivate);
                        }
                        str = str2;
                        str2 = string;
                    }
                    string = null;
                    str = str2;
                    str2 = string;
                }
            }
        }
        makeTextView.setText(Emoji.replaceEmoji(str, makeTextView.getPaint().getFontMetricsInt(), false));
        textView.setText(str2);
        textView.setVisibility(TextUtils.isEmpty(str2) ? 8 : 0);
        this.c = g;
        long d = ip0.d();
        try {
            filesDirFixed = ApplicationLoader.getFilesDirFixed("chatexport");
        } catch (Throwable th) {
            FileLog.e("ChatExport: StatFs failed", th);
        }
        if (filesDirFixed != null) {
            StatFs statFs = new StatFs(filesDirFixed.getAbsolutePath());
            j = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
            if (j > 0 && d >= 0 && d <= j) {
                str3 = LocaleController.formatString(R.string.OpexgramExportSpace, new Object[]{ip0.c(d), ip0.c(j)});
            }
            this.d = str3;
            RecyclerListView recyclerListView = ((BottomSheetWithRecyclerListView) this).recyclerListView;
            int i5 = ((BottomSheet) this).backgroundPaddingLeft;
            recyclerListView.setPadding(i5, 0, i5, AndroidUtilities.dp(64.0f) + AndroidUtilities.navigationBarHeight);
            ((BottomSheetWithRecyclerListView) this).recyclerListView.setSections();
            ((BottomSheetWithRecyclerListView) this).recyclerListView.setClipToPadding(false);
            ((BottomSheetWithRecyclerListView) this).recyclerListView.setOnItemClickListener(new b0(this, (byte) 8));
            View buttonWithCounterView = new ButtonWithCounterView(getContext(), ((BottomSheet) this).resourcesProvider);
            buttonWithCounterView.setText(LocaleController.getString(R.string.OpexgramExportStart), false);
            buttonWithCounterView.setOnClickListener(new lo0(this, (byte) 0));
            ((BottomSheet) this).containerView.addView(buttonWithCounterView, LayoutHelper.createFrameMarginPx(-1, 48.0f, 80, AndroidUtilities.dp(f) + ((BottomSheet) this).backgroundPaddingLeft, 0, AndroidUtilities.dp(f) + ((BottomSheet) this).backgroundPaddingLeft, AndroidUtilities.dp(f) + AndroidUtilities.navigationBarHeight));
            this.e.update(false);
        }
        j = 0;
        if (j > 0) {
            str3 = LocaleController.formatString(R.string.OpexgramExportSpace, new Object[]{ip0.c(d), ip0.c(j)});
        }
        this.d = str3;
        RecyclerListView recyclerListView2 = ((BottomSheetWithRecyclerListView) this).recyclerListView;
        int i52 = ((BottomSheet) this).backgroundPaddingLeft;
        recyclerListView2.setPadding(i52, 0, i52, AndroidUtilities.dp(64.0f) + AndroidUtilities.navigationBarHeight);
        ((BottomSheetWithRecyclerListView) this).recyclerListView.setSections();
        ((BottomSheetWithRecyclerListView) this).recyclerListView.setClipToPadding(false);
        ((BottomSheetWithRecyclerListView) this).recyclerListView.setOnItemClickListener(new b0(this, (byte) 8));
        View buttonWithCounterView2 = new ButtonWithCounterView(getContext(), ((BottomSheet) this).resourcesProvider);
        buttonWithCounterView2.setText(LocaleController.getString(R.string.OpexgramExportStart), false);
        buttonWithCounterView2.setOnClickListener(new lo0(this, (byte) 0));
        ((BottomSheet) this).containerView.addView(buttonWithCounterView2, LayoutHelper.createFrameMarginPx(-1, 48.0f, 80, AndroidUtilities.dp(f) + ((BottomSheet) this).backgroundPaddingLeft, 0, AndroidUtilities.dp(f) + ((BottomSheet) this).backgroundPaddingLeft, AndroidUtilities.dp(f) + AndroidUtilities.navigationBarHeight));
        this.e.update(false);
    }

    public static String m0(int i) {
        return LocaleController.getInstance().getFormatterYearMax().format(i * 1000);
    }

    public static String p0(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(LocaleController.getString(i));
        sb.append(" \u00b7 ");
        sb.append((Object) (i2 == 0 ? LocaleController.getString(R.string.OpexgramExportAnyDate) : m0(i2)));
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RecyclerListView.SelectionAdapter createAdapter(RecyclerListView recyclerListView) {
        UniversalAdapter universalAdapter = new UniversalAdapter(((BottomSheetWithRecyclerListView) this).recyclerListView, getContext(), ((BottomSheet) this).currentAccount, 0, false, new g(this, (byte) 29), ((BottomSheet) this).resourcesProvider);
        this.e = universalAdapter;
        universalAdapter.setApplyBackground(false);
        return this.e;
    }

    public final CharSequence getTitle() {
        zp0 zp0Var = this.b;
        return LocaleController.getString((zp0Var == null || zp0Var.c == 0) ? R.string.OpexgramExportChat : R.string.OpexgramExportTopic);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        Context context = getContext();
        Theme.ResourcesProvider resourcesProvider = ((BottomSheet) this).resourcesProvider;
        int i = R.string.OpexgramExportCountTitle;
        int i2 = this.s;
        wh4.a(context, resourcesProvider, i, i2 > 0 ? String.valueOf(i2) : "", LocaleController.getString(R.string.OpexgramExportCountHint), 2, false, new ko0(this, (byte) 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n0(int i, View view) {
        int i2;
        String str;
        UItem item = this.e.getItem(i - 1);
        if (item != null) {
            int i3 = item.id;
            if (i3 == 100) {
                ItemOptions a = kh5.a(ItemOptions.makeOptions(this.container, ((BottomSheet) this).resourcesProvider, view), ((BottomSheetWithRecyclerListView) this).recyclerListView, view, (im4) null);
                for (int i4 = 0; i4 < 3; i4++) {
                    int i5 = x[i4];
                    a.addChecked(this.f == i5, i5 == 3 ? LocaleController.getString(R.string.OpexgramExportFormatBoth) : li7.a(i5 == 2 ? -53968284816936L : -53989759653416L), new io0(this, i5, (byte) 1));
                }
                a.show();
                return;
            }
            int i6 = 7;
            if (i3 == 101) {
                ItemOptions a2 = kh5.a(ItemOptions.makeOptions(this.container, ((BottomSheet) this).resourcesProvider, view), ((BottomSheetWithRecyclerListView) this).recyclerListView, view, (im4) null);
                while (i6 >= 0) {
                    boolean z2 = this.s == 0 && this.r == i6;
                    int i7 = aq0.j[i6];
                    a2.addChecked(z2, i7 == 0 ? LocaleController.getString(R.string.OpexgramExportCountAll) : LocaleController.formatNumber(i7, ' '), new io0(this, i6, (byte) 0));
                    i6--;
                }
                a2.addGap();
                int i8 = this.s;
                boolean z3 = i8 > 0;
                int i9 = R.string.OpexgramExportCountCustom;
                if (i8 > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(LocaleController.getString(i9));
                    sb.append(" \u00b7 ");
                    str = w80.k(this.s, ' ', sb);
                } else {
                    str = LocaleController.getString(i9) + "\u2026";
                }
                a2.addChecked(z3, str, new jo0(this, (byte) 0));
                a2.show();
                return;
            }
            if (i3 == 102) {
                ItemOptions a3 = kh5.a(ItemOptions.makeOptions(this.container, ((BottomSheet) this).resourcesProvider, view), ((BottomSheetWithRecyclerListView) this).recyclerListView, view, (im4) null);
                a3.addChecked(this.v == 0 && this.w == 0, LocaleController.getString(R.string.OpexgramExportRangeAll), new jo0(this, (byte) 1));
                int i10 = this.v;
                a3.addChecked(i10 != 0, p0(R.string.OpexgramExportRangeStart, i10), new jo0(this, (byte) 2));
                int i11 = this.w;
                a3.addChecked(i11 != 0, p0(R.string.OpexgramExportRangeEnd, i11), new jo0(this, (byte) 3));
                a3.show();
                return;
            }
            if (i3 == 103) {
                boolean z4 = !this.t;
                this.t = z4;
                if (view instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) view).setChecked(z4);
                    return;
                }
                return;
            }
            if (i3 == 200) {
                this.n = !this.n;
                this.e.update(true);
                return;
            }
            if (i3 < 210 || i3 >= 217 || (i2 = i3 - 210) < 0 || i2 >= 7) {
                return;
            }
            int i12 = this.h;
            int i13 = z[i2];
            int i14 = i12 ^ i13;
            this.h = i14;
            if (i14 != 0) {
                this.l = i14;
            }
            if (view instanceof CheckBoxCell) {
                ((CheckBoxCell) view).setChecked((i14 & i13) != 0, true);
            }
            this.e.update(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(boolean z2) {
        if (getContext() == null) {
            return;
        }
        AlertsCreator.createCalendarPickerDialog(getContext(), 0L, new tg0((byte) 2, this, z2), ((BottomSheet) this).resourcesProvider).show();
    }
}
