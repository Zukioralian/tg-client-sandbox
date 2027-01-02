package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.TelegramMediaSession;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC$TL_error;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Components.AvatarDrawable;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.WearAuthSheet;
import org.telegram.utils.wallpaper.WallpaperMaskLoader;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes4.dex */
public final /* synthetic */ class a46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ a46(int i, String str, VoIPService voIPService, TLObject tLObject, TLRPC$TL_error tLRPC$TL_error) {
        this.a = (byte) 3;
        this.c = voIPService;
        this.e = tLObject;
        this.b = i;
        this.f = str;
        this.d = tLRPC$TL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        int i = this.b;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                StarsIntroActivity.lambda$showSubscriptionSheet$74((ButtonWithCounterView) obj4, (BottomSheet[]) obj3, i, (TLObject) obj2, (String) obj);
                break;
            case 1:
                StickerMakerView.u((StickerMakerView) obj4, i, (List) obj3, (ArrayList) obj2, (Utilities.Callback) obj);
                break;
            case 2:
                TelegramMediaSession.a((TelegramMediaSession) obj4, i, (ArrayList) obj3, (m33) obj2, (m33) obj);
                break;
            case 3:
                VoIPService.g(i, (String) obj, (VoIPService) obj4, (TLObject) obj2, (TLRPC$TL_error) obj3);
                break;
            case 4:
                WallpaperMaskLoader.lambda$load$1(i, (String) obj, (TLRPC.Document) obj4, obj3, (Utilities.Callback) obj2);
                break;
            default:
                WearAuthSheet.c((int[]) obj4, i, (AvatarDrawable) obj3, (TLRPC.User) obj2, (BackupImageView) obj);
                break;
        }
    }

    public /* synthetic */ a46(int i, String str, TLRPC.Document document, Object obj, Utilities.Callback callback) {
        this.a = (byte) 4;
        this.b = i;
        this.f = str;
        this.c = document;
        this.d = obj;
        this.e = callback;
    }

    public /* synthetic */ a46(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ a46(ButtonWithCounterView buttonWithCounterView, BottomSheet[] bottomSheetArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 0;
        this.c = buttonWithCounterView;
        this.d = bottomSheetArr;
        this.b = i;
        this.e = tLObject;
        this.f = str;
    }
}
