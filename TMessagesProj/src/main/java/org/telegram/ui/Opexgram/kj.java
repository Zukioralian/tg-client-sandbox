package org.telegram.ui.Opexgram;
import com.opexgram.core.OpexgramSecrets;


import android.text.TextUtils;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Calendar;
import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.broadcast.BroadcastController;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.CacheControlActivity;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.PostsSearchContainer;
import org.telegram.ui.Components.Premium.boosts.SelectorBottomSheet;
import org.telegram.ui.Gifts.OnchainGiftOffers;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.MessageAuthorView;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.StatisticActivity;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.StoriesStorage;
import org.telegram.ui.Stories.recorder.TimelineView;
import org.telegram.ui.community.CommunitySheet;
import org.telegram.ui.community.CommunityUtils;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;
import org.telegram.ui.iv.RichEditor;
import org.telegram.utils.file.pkpass.PkPass;
import org.telegram.utils.file.pkpass.PkPassLoader;

public final /* synthetic */ class kj implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kj(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        try {
        va0 c;
        FileOutputStream fileOutputStream = null;
        byte[] bArr;
        byte[] bArr2;
        byte b = this.a;
        String a = null;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ArticleViewer.X((ArticleViewer.Sheet) obj, j);
                return;
            case 1:
                qo qoVar = ((po) obj).b;
                String str = et6.a;
                xa1 xa1Var = ((sr1) qoVar).a.s;
                wc K = xa1Var.K();
                xa1Var.L(K, 1010, new wa1(K, j));
                return;
            case 2:
                ((BroadcastController.LiveEdgeCallback) obj).onLiveEdge(j);
                return;
            case 3:
                CacheControlActivity.C((CacheControlActivity) obj, j);
                return;
            case 4:
                ChatAttachAlertGramLayout.n((ChatAttachAlertGramLayout) obj, j);
                return;
            case 5:
                ChatAttachAlertRichLayout.o((ChatAttachAlertRichLayout) obj, j);
                return;
            case 6:
                CommunitySheet.u0((CommunitySheet) obj, j);
                return;
            case 7:
                CommunityUtils.PendingRequests.f((CommunityUtils.PendingRequests) obj, j);
                return;
            case 8:
                ConnectionsManager.opex_lambda$getHostByName$21((String) obj, j);
                return;
            case 9:
                DialogStoriesCell.j((DialogStoriesCell) obj, j);
                return;
            case 10:
                DialogsSearchAdapter.z((DialogsSearchAdapter) obj, j);
                return;
            case 11:
                GroupCallActivity.j1((GroupCallActivity) obj, j);
                return;
            case 12:
                GroupCallMessagesController.a((GroupCallMessagesController) obj, j);
                return;
            case 13:
                ((LocationController) obj).opex_lambda$removeSharingLocation$21(j);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                MessageAuthorView.b((MessageAuthorView) obj, j);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                OnchainGiftOffers.i(j, (b04) obj);
                return;
            case 16:
                r15 r15Var = (r15) obj;
                k50 a2 = h74.a(j);
                if (((g74) a2.c) == null && a2.b) {
                    a2 = h74.a(j);
                }
                g74 g74Var = (g74) a2.c;
                boolean z = g74Var != null;
                if (!z) {
                    va0 d = h74.d();
                    if (d == null) {
                        g74Var = null;
                    } else {
                        int i = d.a;
                        long[] jArr = (long[]) d.c;
                        int length = jArr.length;
                        int i2 = length - 1;
                        int length2 = jArr.length;
                        int i3 = 0;
                        while (i3 < length2) {
                            int i4 = (i3 + length2) >>> 1;
                            if (jArr[i4] <= j) {
                                i3 = i4 + 1;
                            } else {
                                length2 = i4;
                            }
                        }
                        int i5 = i3 - 1;
                        if (i5 >= 0) {
                            if (i5 < i2) {
                                i += i5;
                            } else {
                                i += i2;
                                long j2 = jArr[i2];
                                long j3 = (j2 - jArr[length - 13]) / 12;
                                if (j3 > 0) {
                                    i += (int) Math.min((j - j2) / j3, 1200L);
                                }
                            }
                        }
                        Calendar calendar = Calendar.getInstance();
                        int min = Math.min(i, calendar.get(2) + (calendar.get(1) * 12));
                        g74Var = new g74((min % 12) + 1, min / 12, 0, true);
                    }
                }
                AndroidUtilities.runOnUIThread(new dt3(j, g74Var, r15Var));
                if (!z) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - h74.f < 21600000) {
                    return;
                }
                File filesDirFixed = ApplicationLoader.getFilesDirFixed("opexgram");
                File file = filesDirFixed != null ? new File(filesDirFixed, "account_age_table.json") : null;
                if (file == null) {
                    return;
                }
                if (file.exists() && currentTimeMillis - file.lastModified() < 86400000) {
                    return;
                }
                h74.f = currentTimeMillis;
                gg b2 = cy8.b("GET", h74.e("/v1/age/table"), null, null, "X-Opexgram-Client", OpexgramSecrets.a(), null, 15000);
                if (b2 == null) {
                    return;
                }
                byte[] bArr3 = (byte[]) b2.c;
                if (b2.b / 100 != 2 || bArr3 == null || (c = h74.c(bArr3)) == null) {
                    return;
                }
                File file2 = new File(file.getParentFile(), "account_age_table.json.tmp");
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable th) {
                    FileLog.e(th, false);
                    file2.delete();
                }
                try {
                    fileOutputStream.write(bArr3);
                    fileOutputStream.close();
                    if (!file2.renameTo(file)) {
                        file.delete();
                        if (!file2.renameTo(file)) {
                            file2.delete();
                        }
                    }
                    va0 d2 = h74.d();
                    if (d2 != null && c.b < d2.b) {
                        c = d2;
                    }
                    h74.d = c;
                    return;
                } finally {
                }
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                xa4 xa4Var = (xa4) obj;
                gg b3 = cy8.b("POST", lb4.r("/v1/link/dev"), null, null, "X-Opexgram-Dev-Key", "", "{\"user_id\":" + j + "}", 15000);
                String a3 = "network";
                if (b3 != null && b3.b / 100 == 2 && (bArr = (byte[]) b3.c) != null) {
                    try {
                        String optString = lb4.k(bArr).optString("token");
                        if (TextUtils.isEmpty(optString)) {
                            a = "parse";
                        } else {
                            mb4.b(j, optString);
                        }
                        a3 = a;
                    } catch (Throwable th2) {
                        FileLog.e(th2, false);
                        a3 = "parse";
                    }
                } else if (b3 != null) {
                    a3 = "http " + b3.b;
                }
                AndroidUtilities.runOnUIThread(new ra4((Object) xa4Var, (Object) a3, (byte) 7));
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                xa4 xa4Var2 = (xa4) obj;
                jb4 jb4Var = null;
                gg b4 = cy8.b("GET", lb4.r("/v1/me"), null, lb4.q(), null, null, null, 15000);
                if (b4 != null && b4.b == 401) {
                    mb4.b(j, null);
                }
                if (b4 != null) {
                    try {
                        if (b4.b / 100 == 2 && (bArr2 = (byte[]) b4.c) != null) {
                            JSONObject k = lb4.k(bArr2);
                            k.optInt("tier");
                            k.optLong("document_id");
                            jb4Var = new jb4(k.optInt("change_available_at"), k.optString("caption"), k.optBoolean("changeable"), k.optBoolean("has_caption"));
                        }
                    } catch (Throwable th3) {
                        FileLog.e(th3, false);
                    }
                }
                AndroidUtilities.runOnUIThread(new ra4((Object) xa4Var2, (Object) jb4Var, (byte) 9));
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((ld4) obj).g(j);
                return;
            case 20:
                PeerStoriesView.L((Runnable) obj, j);
                return;
            case 21:
                PkPassLoader.a((PkPass) obj, j);
                return;
            case 22:
                PostsSearchContainer.d((PostsSearchContainer) obj, j);
                return;
            case 23:
                RichEditor.Y((RichEditor) obj, j);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                SelectorBottomSheet.m0((SelectorBottomSheet) obj, j);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                StarGiftSheet.q4((StarsIntroActivity) obj, j);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                StarGiftSheet.L4((StatisticActivity) obj, j);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                StoriesController.C((StoriesController) obj, j);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                StoriesStorage.i((StoriesStorage) obj, j);
                return;
            default:
                TimelineView.h((TimelineView) obj, j);
                return;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public /* synthetic */ kj(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
