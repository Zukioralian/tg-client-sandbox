package org.telegram.ui.QrShare;

import android.content.SharedPreferences;
import android.text.TextUtils;

import androidx.annotation.Nullable;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tlgen.*;

import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.Opexgram.be2;
import org.telegram.ui.Opexgram.p7;

/**
 * The palette of the QR themes: the backdrops of the collectible gifts, from {@link TLMethod_messages_getShareThemeBackdrops}.
 * Kept in memory and in the settings of the account, and refreshed by the hash like the peer colors,
 * so the saved theme is drawn right away on the next opening.
 */
public final class QrBackdrops {

    private static final String KEY = "qrBackdrops";

    private static final QrBackdrops[] instances = new QrBackdrops[UserConfig.MAX_ACCOUNT_COUNT];

    private final int account;
    private @Nullable TLGen_ShareThemeBackdrops_shareThemeBackdrops backdrops;
    private boolean loading, refreshed;
    private final ArrayList<Runnable> callbacks = new ArrayList<>();

    public static QrBackdrops get(int account) {
        if (instances[account] == null) {
            instances[account] = new QrBackdrops(account);
        }
        return instances[account];
    }

    private QrBackdrops(int account) {
        this.account = account;
        final String saved = getPrefs().getString(KEY, null);
        if (!TextUtils.isEmpty(saved)) {
            try {
                final SerializedData data = new SerializedData(Utilities.hexToBytes(saved));
                final TLGen_ShareThemeBackdrops result = TLGen_ShareThemeBackdrops.TLdeserialize(data, data.readInt32(false), false);
                if (result instanceof TLGen_ShareThemeBackdrops_shareThemeBackdrops) {
                    backdrops = (TLGen_ShareThemeBackdrops_shareThemeBackdrops) result;
                }
                data.cleanup();
            } catch (Exception e) {
                FileLog.e(e);
            }
        }
    }

    private SharedPreferences getPrefs() {
        return MessagesController.getMainSettings(account);
    }

    /** The cached palette, possibly stale; null before the first load. */
    @Nullable
    public List<TLGen_ShareThemeBackdropOption> getList() {
        return backdrops != null ? backdrops.backdrops : null;
    }

    @Nullable
    public TLGen_ShareThemeBackdropOption find(int id) {
        if (backdrops == null) {
            return null;
        }
        for (TLGen_ShareThemeBackdropOption option : backdrops.backdrops) {
            if (option.backdrop_id == id) {
                return option;
            }
        }
        return null;
    }

    /** Checks the palette against the server once per launch; {@code onDone} runs on the UI thread either way. */
    public void load(@Nullable Runnable onDone) {
        if (refreshed) {
            if (onDone != null) {
                onDone.run();
            }
            return;
        }
        if (onDone != null) {
            callbacks.add(onDone);
        }
        if (loading) {
            return;
        }
        loading = true;
        final TLMethod_messages_getShareThemeBackdrops req = new TLMethod_messages_getShareThemeBackdrops();
        req.hash = backdrops != null ? backdrops.hash : 0;
        ConnectionsManager.getInstance(account).sendRequestTyped(req, AndroidUtilities::runOnUIThread, (res, err) -> {
            loading = false;
            if (res instanceof TLGen_ShareThemeBackdrops_shareThemeBackdrops) {
                backdrops = (TLGen_ShareThemeBackdrops_shareThemeBackdrops) res;
                save();
            }
            refreshed = res != null;
            final ArrayList<Runnable> done = new ArrayList<>(callbacks);
            callbacks.clear();
            for (Runnable r : done) {
                r.run();
            }
        });
    }

    private void save() {
        try {
            final SerializedData data = new SerializedData(backdrops.getObjectSize());
            backdrops.serializeToStream(data);
            getPrefs().edit().putString(KEY, Utilities.bytesToHex(data.toByteArray())).apply();
            data.cleanup();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }


public static void a(org.telegram.ui.QrShare.QrBackdrops p0, TLGen_ShareThemeBackdrops p1, org.telegram.tgnet.TLRPC.TL_error p2) {
        p0.opex_lambda$load$0(p1, p2);
    }


    public /* synthetic */ void opex_lambda$load$0(TLGen_ShareThemeBackdrops shareThemeBackdrops, TLRPC.TL_error tL_error) {
        int i = 0;
        this.loading = false;
        if (shareThemeBackdrops instanceof TLGen_ShareThemeBackdrops_shareThemeBackdrops) {
            this.backdrops = (TLGen_ShareThemeBackdrops_shareThemeBackdrops) shareThemeBackdrops;
            save();
        }
        this.refreshed = shareThemeBackdrops != null;
        ArrayList arrayList = new ArrayList(this.callbacks);
        this.callbacks.clear();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }
}
