package org.telegram.ui.Opexgram;

import android.util.Pair;
import java.util.Comparator;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeColors;
import org.telegram.ui.Adapters.SearchAdapterHelper;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Stars.StarsReactionsSheet;

public final class oj5 implements Comparator {
    public final byte a;

    public oj5(byte kind) {
        this.a = kind;
    }

    @Override
    public final int compare(Object first, Object second) {
        switch (this.a) {
            case 0: {
                SavedMessagesController.SavedDialog left = (SavedMessagesController.SavedDialog) first;
                SavedMessagesController.SavedDialog right = (SavedMessagesController.SavedDialog) second;
                return right.getDate() - left.getDate();
            }
            case 1:
                return SearchAdapterHelper.compareHashtags((SearchAdapterHelper.HashtagObject) first, (SearchAdapterHelper.HashtagObject) second);
            case 2: {
                TLRPC.Message left = (TLRPC.Message) first;
                TLRPC.Message right = (TLRPC.Message) second;
                return AndroidUtilities.compare(left.seq_out, right.seq_out);
            }
            case 3: {
                SecretChatHelper.TL_decryptedMessageHolder left = (SecretChatHelper.TL_decryptedMessageHolder) first;
                SecretChatHelper.TL_decryptedMessageHolder right = (SecretChatHelper.TL_decryptedMessageHolder) second;
                int leftSequence = left.layer.out_seq_no;
                int rightSequence = right.layer.out_seq_no;
                return leftSequence > rightSequence ? 1 : leftSequence < rightSequence ? -1 : 0;
            }
            case 4:
            case 5:
            case 24:
                return compareTimestamps((Pair) first, (Pair) second);
            case 6:
            case 23:
            case 25:
                return compareAccounts((Integer) first, (Integer) second);
            case 7: {
                ShareAlert.DialogSearchResult left = (ShareAlert.DialogSearchResult) first;
                ShareAlert.DialogSearchResult right = (ShareAlert.DialogSearchResult) second;
                int leftDate = left.date;
                int rightDate = right.date;
                return leftDate < rightDate ? 1 : leftDate > rightDate ? -1 : 0;
            }
            case 8: {
                SharedConfig.ProxyInfo left = (SharedConfig.ProxyInfo) first;
                SharedConfig.ProxyInfo right = (SharedConfig.ProxyInfo) second;
                SharedConfig.ProxyInfo current = SharedConfig.currentProxy;
                long leftBias = current == left ? -200000 : 0;
                if (!left.available) {
                    leftBias += 100000;
                }
                long rightBias = current == right ? -200000 : 0;
                if (!right.available) {
                    rightBias += 100000;
                }
                return Long.compare(left.ping + leftBias, right.ping + rightBias);
            }
            case 9:
                return SharedMediaLayout.comparePeriods((SharedMediaLayout.Period) first, (SharedMediaLayout.Period) second);
            case 10: {
                fw5 left = (fw5) first;
                fw5 right = (fw5) second;
                return left.a - right.a;
            }
            case 11: {
                fw5 left = (fw5) first;
                fw5 right = (fw5) second;
                return Float.compare(left.c, right.c);
            }
            case 12:
            case 13: {
                TL_stars.SavedStarGift left = (TL_stars.SavedStarGift) first;
                TL_stars.SavedStarGift right = (TL_stars.SavedStarGift) second;
                return right.date - left.date;
            }
            case 14: {
                StarsReactionsSheet.SenderData left = (StarsReactionsSheet.SenderData) first;
                StarsReactionsSheet.SenderData right = (StarsReactionsSheet.SenderData) second;
                return (int) (right.stars - left.stars);
            }
            case 15: {
                a56 left = (a56) first;
                a56 right = (a56) second;
                return Double.compare(right.b, left.b);
            }
            case 16: {
                Long left = (Long) first;
                Long right = (Long) second;
                return (int) (right.longValue() - left.longValue());
            }
            case 17:
                return compareAccents((Theme.ThemeAccent) first, (Theme.ThemeAccent) second);
            case 18: {
                Theme.ThemeInfo left = (Theme.ThemeInfo) first;
                Theme.ThemeInfo right = (Theme.ThemeInfo) second;
                if (left.pathToFile == null && left.assetName == null) {
                    return -1;
                }
                if (right.pathToFile == null && right.assetName == null) {
                    return 1;
                }
                return left.name.compareTo(right.name);
            }
            case 19: {
                Theme.ThemeInfo left = (Theme.ThemeInfo) first;
                Theme.ThemeInfo right = (Theme.ThemeInfo) second;
                return Integer.compare(left.sortIndex, right.sortIndex);
            }
            case 20: {
                Integer left = (Integer) first;
                Integer right = (Integer) second;
                return String.valueOf(ThemeColors.getStringName(left.intValue())).compareTo(String.valueOf(ThemeColors.getStringName(right.intValue())));
            }
            case 21: {
                TLRPC.PollAnswer left = (TLRPC.PollAnswer) first;
                TLRPC.PollAnswer right = (TLRPC.PollAnswer) second;
                return Long.compare(left.shuffle_hash ^ Long.MIN_VALUE, right.shuffle_hash ^ Long.MIN_VALUE);
            }
            case 22: {
                TLRPC.TL_forumTopic left = (TLRPC.TL_forumTopic) first;
                TLRPC.TL_forumTopic right = (TLRPC.TL_forumTopic) second;
                if (left.hidden != right.hidden) {
                    return left.hidden ? -1 : 1;
                }
                if (left.pinned != right.pinned) {
                    return left.pinned ? -1 : 1;
                }
                if (left.pinned && right.pinned) {
                    return left.pinnedOrder - right.pinnedOrder;
                }
                return (right.topMessage != null ? right.topMessage.date : 0) - (left.topMessage != null ? left.topMessage.date : 0);
            }
            case 26: {
                m57 left = (m57) first;
                m57 right = (m57) second;
                return Integer.compare(left.a.b, right.a.b);
            }
            default: {
                l57 left = (l57) first;
                l57 right = (l57) second;
                return Long.compare(left.b, right.b);
            }
        }
    }

    private static int compareTimestamps(Pair left, Pair right) {
        if (((Float) left.first).floatValue() > ((Float) right.first).floatValue()) {
            return 1;
        }
        if (((Float) right.first).floatValue() > ((Float) left.first).floatValue()) {
            return -1;
        }
        return 0;
    }

    private static int compareAccounts(Integer left, Integer right) {
        long leftTime = UserConfig.getInstance(left.intValue()).loginTime;
        long rightTime = UserConfig.getInstance(right.intValue()).loginTime;
        return leftTime > rightTime ? 1 : leftTime < rightTime ? -1 : 0;
    }

    private static int compareAccents(Theme.ThemeAccent left, Theme.ThemeAccent right) {
        boolean leftMonet = isMonetAccent(left);
        boolean rightMonet = isMonetAccent(right);
        if (leftMonet != rightMonet) {
            return leftMonet ? -1 : 1;
        }
        if (leftMonet) {
            return Integer.compare(right.id, left.id);
        }
        if (Theme.isHome(left)) {
            return -1;
        }
        if (Theme.isHome(right)) {
            return 1;
        }
        if (left.isDefault == right.isDefault) {
            if (left.isDefault) {
                return left.id > right.id ? 1 : left.id < right.id ? -1 : 0;
            }
            return left.id > right.id ? -1 : left.id < right.id ? 1 : 0;
        }
        return left.isDefault ? -1 : 1;
    }

    private static boolean isMonetAccent(Theme.ThemeAccent accent) {
        return accent != null && (accent.id == 91 || accent.id == 90 || accent.id == 89);
    }
}
