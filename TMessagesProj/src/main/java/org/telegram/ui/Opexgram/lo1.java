package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import android.text.TextUtils;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ResultCallback;
import org.telegram.ui.ActionBar.EmojiThemes;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.VoiceLive.VoiceLiveController;
import org.telegram.utils.wallpaper.WallpaperBitmapHolder;

public final /* synthetic */ class lo1 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lo1(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public final void run(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                EmojiThemes.opex_lambda$loadWallpaper$0((ResultCallback) obj2, j, (WallpaperBitmapHolder) obj);
                break;
            case 1:
                j84 j84Var = (j84) obj2;
                String str = (String) obj;
                j84Var.d = false;
                p74.r((int) (SystemClock.elapsedRealtime() - j), str);
                if (j84Var.getContext() != null) {
                    j84Var.g();
                    if (!TextUtils.isEmpty(str)) {
                        BulletinFactory.of(j84Var).createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.OpexgramAiTestFailed), str).show();
                        break;
                    } else {
                        x93.t(R.string.OpexgramAiTestOk, BulletinFactory.of(j84Var), R.raw.contact_check);
                        break;
                    }
                }
                break;
            case 2:
                we4 we4Var = (we4) obj2;
                String str2 = (String) obj;
                we4Var.a = false;
                p74.r((int) (SystemClock.elapsedRealtime() - j), str2);
                if (we4Var.getContext() != null) {
                    UniversalRecyclerView universalRecyclerView = ((UniversalFragment) we4Var).listView;
                    if (universalRecyclerView != null) {
                        universalRecyclerView.adapter.update(true);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        BulletinFactory.of(we4Var).createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.OpexgramAiTestFailed), str2).show();
                        break;
                    }
                }
                break;
            default:
                VoiceLiveController.b((VoiceLiveController) obj2, j, (String) obj);
                break;
        }
    }
}
