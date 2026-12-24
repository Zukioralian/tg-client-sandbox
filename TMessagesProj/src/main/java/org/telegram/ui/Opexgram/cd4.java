package org.telegram.ui.Opexgram;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* loaded from: classes2.dex */
public abstract class cd4 {
    public static final Set a;

    static {
        li7.a(-51782146463272L);
        a = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(TLRPC.TL_help_getAppConfig.class, TLRPC.TL_help_getPremiumPromo.class, TLRPC.TL_help_getPromoData.class, TLRPC.TL_help_getPeerColors.class, TLRPC.TL_help_getPeerProfileColors.class, TLRPC.TL_help_getInviteText.class, TLRPC.TL_messages_getTopReactions.class, TLRPC.TL_messages_getRecentReactions.class, TLRPC.TL_messages_getAvailableReactions.class, TLRPC.TL_messages_getAvailableEffects.class, TLRPC.TL_messages_getAttachMenuBots.class, TLRPC.TL_messages_getStickers.class, TLRPC.TL_messages_getFavedStickers.class, TLRPC.TL_messages_getSuggestedDialogFilters.class, TLRPC.TL_messages_getSavedReactionTags.class, TLRPC.TL_messages_getDefaultTagReactions.class, TLRPC.TL_messages_getSearchResultsPositions.class, TLRPC.TL_messages_getSearchCounters.class, TLRPC.TL_messages_getWebPage.class, TLRPC.TL_messages_getPeerDialogs.class, TLRPC.TL_contacts_getTopPeers.class, TLRPC.TL_contacts_getStatuses.class, TLRPC.TL_channels_getAdminedPublicChannels.class, TLRPC.TL_payments_getPremiumGiftCodeOptions.class, TLRPC.TL_payments_getStarsRevenueStats.class, TL_account.getDefaultProfilePhotoEmojis.class, TL_account.getNotifySettings.class, TL_account.getWebBrowserSettings.class, TL_account.getGlobalPrivacySettings.class, TL_account.getReactionsNotifySettings.class, TL_account.getBirthdays.class, TL_bots.getBotRecommendations.class, TL_bots.getPreviewInfo.class, TL_bots.getPreviewMedias.class, TL_stars.TL_payments_getStarsStatus.class, TL_stories.TL_stories_getPeerMaxIDs.class, TL_stories.TL_stories_getAllReadPeerStories.class)));
    }
}
