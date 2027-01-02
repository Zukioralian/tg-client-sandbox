package org.telegram.ui.Opexgram;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.Theme;

public final class b56 {
    public static final int[] p = {Theme.key_color_orange, Theme.key_color_purple, Theme.key_color_green, Theme.key_color_yellow, Theme.key_color_cyan, Theme.key_color_red, Theme.key_color_blue, Theme.key_color_lightblue, Theme.key_color_lightgreen};
    public static final int[] q = {R.drawable.menu_gift, R.drawable.msg_settings_premium, R.drawable.msg_calendar2, R.drawable.msg_reactions2, R.drawable.msg_photos, R.drawable.msg_msgbubble3, R.drawable.msg_bots, R.drawable.msg_search, R.drawable.msg_list};
    public static final int[] r = {R.string.OpexgramStarsCatGifts, R.string.OpexgramStarsCatPremium, R.string.OpexgramStarsCatSubscriptions, R.string.OpexgramStarsCatReactions, R.string.OpexgramStarsCatMedia, R.string.OpexgramStarsCatMessages, R.string.OpexgramStarsCatBots, R.string.StarsTransactionPostsSearch, R.string.OpexgramStarsCatOther};
    public double g;
    public double h;
    public int i;
    public double j;
    public long l;
    public byte m;
    public long[][] n;
    public long[] o;
    public final double[] a = new double[9];
    public final int[] b = new int[9];
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public int k = -1;

    public static int a(int i, Theme.ResourcesProvider resourcesProvider) {
        int color = Theme.getColor(p[i], resourcesProvider);
        vh4.a();
        return vh4.c == 2 ? uh4.m(color) : color;
    }

    public static long b(long j) {
        long timestamp = (j * 86400000) + 43200000;
        return timestamp - TimeZone.getDefault().getOffset(timestamp);
    }

    public static String c(long j) {
        Locale currentLocale = LocaleController.getInstance().getCurrentLocale();
        String a = "d MMM";
        if (currentLocale == null) {
            currentLocale = Locale.getDefault();
        }
        return new SimpleDateFormat(a, currentLocale).format(new Date(j));
    }

    public static long d(TL_stars.StarsTransaction starsTransaction) {
        TLGen_Peer peer;
        TLGen_StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TLGen_StarsTransactionPeer_starsTransactionPeer) || (peer = starsTransactionPeer.peer) == null) {
            return 0L;
        }
        return DialogObject.getPeerDialogId(peer);
    }

    public static int e(TL_stars.StarsTransaction starsTransaction) {
        TL_stars.StarsAmount starsAmount;
        if (starsTransaction != null && (starsAmount = starsTransaction.amount) != null && !starsTransaction.failed && !starsTransaction.refund) {
            if (starsAmount.negative()) {
                return !(starsTransaction.peer instanceof TLGen_StarsTransactionPeer_starsTransactionPeerFragment) ? 1 : 0;
            }
            if (starsTransaction.amount.positive()) {
                return 2;
            }
        }
        return 0;
    }

    public static long f(long j) {
        long offset = j + TimeZone.getDefault().getOffset(j);
        long j2 = offset / 86400000;
        return (offset - (86400000 * j2) == 0 || (((offset ^ 86400000) >> 63) | 1) >= 0) ? j2 : j2 - 1;
    }

    public static int g(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return calendar.get(2) + (calendar.get(1) * 12);
    }

    public static String h(int i) {
        Locale currentLocale = LocaleController.getInstance().getCurrentLocale();
        String a = "LLLL";
        if (currentLocale == null) {
            currentLocale = Locale.getDefault();
        }
        return new SimpleDateFormat(a, currentLocale).format(new Date(j(i) * 1000));
    }

    public static String i(int i) {
        Locale currentLocale = LocaleController.getInstance().getCurrentLocale();
        String a = "LLL yyyy";
        if (currentLocale == null) {
            currentLocale = Locale.getDefault();
        }
        return new SimpleDateFormat(a, currentLocale).format(new Date(j(i) * 1000));
    }

    public static long j(int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(i / 12, i % 12, 1, 0, 0, 0);
        return calendar.getTimeInMillis() / 1000;
    }

    public static String k(int i) {
        Locale currentLocale = LocaleController.getInstance().getCurrentLocale();
        String a = "LLLL yyyy";
        if (currentLocale == null) {
            currentLocale = Locale.getDefault();
        }
        return new SimpleDateFormat(a, currentLocale).format(new Date(j(i) * 1000));
    }

    public static double l(ArrayList arrayList, long j, long j2) {
        int size = arrayList.size();
        double d = 0.0d;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj;
            long j3 = starsTransaction.date;
            if (j3 >= j && j3 < j2 && e(starsTransaction) == 1) {
                d = Math.abs(starsTransaction.amount.toDouble()) + d;
            }
        }
        return d;
    }

    public static String m(double d) {
        return "\u2b50\ufe0f " + LocaleController.formatNumber(Math.round(d), ' ');
    }

    public static long n(long j) {
        long j2 = 4 + j;
        long j3 = j2 % 7;
        if (j3 == 0) {
            j3 = 0;
        } else if ((((j2 ^ 7) >> 63) | 1) <= 0) {
            j3 += 7;
        }
        int firstDayOfWeek = (((int) j3) + 1) - Calendar.getInstance().getFirstDayOfWeek();
        int i = firstDayOfWeek % 7;
        if (i == 0) {
            i = 0;
        } else if ((((firstDayOfWeek ^ 7) >> 31) | 1) <= 0) {
            i += 7;
        }
        return j - i;
    }

    public static int o(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return calendar.get(1);
    }
}
